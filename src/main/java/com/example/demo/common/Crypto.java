package com.example.demo.common;

import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Component
public class Crypto {
    //키
    private final static String AESKey = "abcdefghabcdefghabcdefghabcdefgh"; //32byte


    // 암호화 기능 수행 : 입력받은 문자열을 AES256 알고리즘으로 암호화한 뒤, Base64 인코딩하여 암호화된 문자열을 반환
    // AES-256을 이용한 암호화
    public static String encrypt(String data) {
        try {

            // 키 길이가 256비트여야 하기 때문에, 키의 길이를 32바이트로 설정합니다 (256비트 = 32바이트)
            SecretKeySpec secretKey = new SecretKeySpec(AESKey.getBytes(), "AES");

            // 암호화(Cipher) 객체를 생성
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);

            // 데이터를 암호화
            byte[] encryptedData = cipher.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(encryptedData);

        }
        catch (Exception e){
            return null;
        }
    }

    // AES-256을 이용한 복호화
    public static String decrypt(String encryptedData) {
        try {

            // 키 길이가 256비트여야 하기 때문에, 키의 길이를 32바이트로 설정합니다 (256비트 = 32바이트)
            SecretKeySpec secretKey = new SecretKeySpec(AESKey.getBytes(), "AES");

            // 복호화(Cipher) 객체를 생성
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);

            // Base64로 인코딩된 데이터를 디코딩
            byte[] decodedData = Base64.getDecoder().decode(encryptedData);

            // 복호화
            byte[] decryptedData = cipher.doFinal(decodedData);

            // 복호화된 데이터를 문자열로 변환하여 반환
            return new String(decryptedData);
        } catch (Exception e){
            return null;
        }
    }
}
