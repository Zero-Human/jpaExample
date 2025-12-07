package com.example.demo.Entity;

import com.example.demo.Entity.QUser;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

import static com.example.demo.Entity.QUser.user;
import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;


@Transactional
@SpringBootTest
class UserTest<T> {
    @Autowired
    EntityManager em;


    JPAQueryFactory queryFactory;

    @BeforeEach
    public void brfore(){
        queryFactory =  new JPAQueryFactory(em);
        User user = User.builder()
                        .email("test@test.com")
                        .phone("01000000000")
                        .role("user")
                        .name("홍길동")
                        .build();
        User user2 = User.builder()
                .email("test@test.com")
                .phone("01000000000")
                .role("user")
                .name("홍길동2")
                .build();
        em.persist(user);
        em.persist(user2);

    }

    @Test
    public void testEntity(){
        // User 생성하는 방법
        QUser user1 = new QUser("user");
        QUser user2 = QUser.user;
        QUser user3 = user; // 가장 권장 깔끔해서


        User findUser = queryFactory.selectFrom(user1).fetchFirst();

        assertThat(findUser.getName()).isEqualTo("홍길동2");
    }


    @Test
    public void search(){

        User findUser = queryFactory.selectFrom(user)
                .where(user.name.eq("홍길동"))
                .fetchFirst();

        assertThat(findUser.getName()).isEqualTo("홍길동");
    }

    @Test
    public void result(){

        User findUser = queryFactory.selectFrom(user)
                .where(user.name.eq("홍길동"))
                .fetchFirst();

        assertThat(findUser.getName()).isEqualTo("홍길동");

    }

    @Test
    public void multiWhere(){

//        User findUser = queryFactory.selectFrom(user)
//                .where(nameAndEmailEq("홍길동","test@test.com"))
//                .fetchFirst();
//        assertThat(findUser.getName()).isEqualTo("홍길동");

        User findUser2 = queryFactory.selectFrom(user)
                .where(userEmailEq("test@test.com"),userNameEq("홍길동"))
                .fetchFirst();
        assertThat(findUser2.getName()).isEqualTo("홍길동");

//        // NPE 문제를 해결한 방법
//        User findUser3 = queryFactory.selectFrom(user)
//                .where(nameAndEmailEq2("홍길동","test@test.com"))
//                .fetchFirst();
//        assertThat(findUser3.getName()).isEqualTo("홍길동");
    }
    // 요런식으로 함수화하여 합성과 조합이 가능해진다.(null 체크는 주의해야한다.)
    private BooleanExpression userNameEq(String username){
        if(username == null){
            return null;
        }
        return  user.name.eq(username);
    }

    private BooleanExpression userEmailEq(String email){
        return nullSafeBooleanExpression(()->user.email.eq(email));
//        if(email == null){
//            return null;
//        }
//        return ;
    }
//    private BooleanExpression userEmailEq3(List<String> email){
//        return new QueryDslUtil<List<String>>().makeBooleanExpression(email,(x)->user.email.in(x));
//    }
//    private BooleanExpression nameAndEmailEq(String name, String email){
//        return userNameEq(name).and(userEmailEq(email));
//    }

    // 요거는 NPE 문제를 해결하는 방법
    private BooleanBuilder userNameEq2(String username){
        return nullSafeBooleanBuilder(()-> user.name.eq(username));
    }
    private BooleanBuilder userEmailEq2(String email){
       return nullSafeBooleanBuilder(()-> user.email.eq(email));
    }
    private BooleanBuilder nameAndEmailEq2(String name, String email){
        return userEmailEq2(email).and(userNameEq2(name));
    }
    private BooleanBuilder nullSafeBooleanBuilder(Supplier<BooleanExpression> supplier) {
        try {
            return new BooleanBuilder(supplier.get());
        } catch (IllegalArgumentException e) {
            return new BooleanBuilder();
        }
    }
    private  BooleanExpression nullSafeBooleanExpression(Supplier<BooleanExpression> supplier){
        try {
            return supplier.get();
        } catch (IllegalArgumentException e) {
            return null;
        }
    }



    @Test
    public void bulkUpdate(){

        long count = queryFactory
                .update(user)
                .set(user.name,"라면")
                .where(userNameEq("홍길동"))
                .execute();
        // bulk 연산은 DB에 넣기 때문에 영속성 영역과 다른 문제가 발생할 수 있어서
        // 동기화를 위해 flush와 clear를 영속성 컨텍스트와 동기화 해야한다.
        em.flush();
        em.clear();
        assertThat(count).isEqualTo(1);

    }
//    class QueryDslUtil<T>{
//
//        public BooleanExpression makeBooleanExpression(T param, Function<T,BooleanExpression> supplier ){
//            return param == null ? null : supplier.apply(param);
//        }
//        public BooleanBuilder
//    }
}