package com.example.demo.repository;

import com.example.demo.Entity.Actor;
import com.example.demo.Entity.Movie;
import com.example.demo.Entity.QMovie;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

import static com.example.demo.Entity.QActor.actor;
import static com.example.demo.Entity.QMovie.movie;

@Repository
@AllArgsConstructor
@NoArgsConstructor
public class MovieRepository {

    private EntityManager em;
    private JPAQueryFactory jpaQueryFactory;

    private static final String[] GENRES = {"Action", "Drama", "Comedy", "Sci-Fi", "Romance", "Horror"};
    private Random random = new Random();
    MovieRepository(EntityManager em){
        jpaQueryFactory = new JPAQueryFactory(em);
    }
    public List<String> findMovieByActorName(String actorName){
        BooleanExpression actorNameEq = StringUtils.hasText(actorName) ?
                JPAExpressions
                        .select(actor.id)
                        .from(actor)
                        .where(actor.name.eq(actorName)
                                ,movie.id.eq(actor.movieId))
                        .exists() : null;
        return jpaQueryFactory
                .select(movie.title)
                .from(movie)
                .where(actorNameEq)
                .limit(10)
                .fetch();
    }
    public List<String> findMovieByActorName2(String actorName){
        BooleanExpression actorNameEq = StringUtils.hasText(actorName) ?
                movie.id.in(JPAExpressions
                .select(actor.movieId)
                .from(actor)
                .where(actor.name.eq(actorName))) : null;

        return jpaQueryFactory
                .select(movie.title)
                .from(movie)
                .where(actorNameEq)
                .limit(10)
                .fetch();
    }
    public List<String> findMovieByActorName3(String actorName){
        BooleanExpression actorNameEq = StringUtils.hasText(actorName) ?actor.name.eq(actorName) :null;

        return jpaQueryFactory
                .select(movie.title)
                .from(movie)
                .join(movie.actors,actor)
                .where(actorNameEq)
                .limit(10)
                .fetch();
    }
    private CaseBuilder status(){
        CaseBuilder cb = new CaseBuilder();
        cb.when(movie.genre.eq("ACTIVE")).then("Y")
                .otherwise("N")
                .eq("Y");
        return cb;
    }
    private BooleanBuilder status2(){
        BooleanBuilder builder = new BooleanBuilder();
        builder.and(movie.genre.eq("ACTIVE"));

        return builder;
    }




    @Transactional
    public void seedData() {
        // Movie data generation (100,000)
        List<Movie> movies = new ArrayList<>();
        List<Movie> movies2 = new ArrayList<>();
        for (int i = 1; i <= 100000; i++) {
            Movie movie = new Movie();
            movie.setTitle("Movie " + i);
            movie.setReleaseYear(1980 + random.nextInt(45));  // Release year between 1980 and 2024
            movie.setGenre(GENRES[random.nextInt(GENRES.length)]);
            movies.add(movie);
            movies2.add(movie);
            if (i % 1000 == 0 || i == 100000) {
                saveBatch(movies);
                movies.clear();
            }
        }
    }
    @Transactional
    public void seedData2(){
        em.flush();

        // Actor data generation (300,000)
        List<Actor> actors = new ArrayList<>();
        for (int i = 1; i <= 300000; i++) {
            Actor actor = new Actor();
            actor.setName("Actor " + i);
            actor.setBirthDate(LocalDate.of(1950 + random.nextInt(50), 1+random.nextInt(11), 1+random.nextInt(28)));
            long id = Long.valueOf(1+ random.nextInt(100000));
            System.out.println(id);

            actor.setMovieId(id);  // Random movie assignment
            actors.add(actor);

            if (i % 1000 == 0 || i == 300000) {
                saveBatch(actors);
                actors.clear();
            }
        }
    }

    private <T> void saveBatch(List<T> entities) {
        for (int i = 0; i < entities.size(); i++) {
            em.persist(entities.get(i));

            if (i % 1000 == 0 && i > 0) {
                em.flush();
                em.clear();
            }
        }
    }

}
