package com.example.demo.service;

import com.example.demo.Enum.AlarmType;
import lombok.RequiredArgsConstructor;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.InputStream;

@RequiredArgsConstructor
@Service
public class AlarmService {
    private final AlarmFactory alarmFactory;

    public String sendAlarm(AlarmType alarmType){
        Alarm alarm = alarmFactory.getAlarm(alarmType);
        return alarm.send();
    }

    public void test(){
        // PDF를 생성한다.
        PDDocument doc = new PDDocument();

        // 폰트 설정
        InputStream fontStream = new FileInputStream(new File(ROOT_FONT_PATH));
        PDFont font = PDType0Font.load(doc, fontStream);

        // 페이지 생성
        PDPage page = new PDPage();

        // 페이지 그리기 (content) pdf와 page를 매개변수로 넘겨준다.
        PDPageContentStream contentStream = new PDPageContentStream(doc, page);
        contentStream.saveGraphicsState()
        // text 작성 시작
        contentStream.beginText();

        // 해당 text font 설정
        contentStream.setFont(font, 12);

        // x, y 좌표로 시작
        contentStream.newLineAtOffset(25, 500);
        contentStream.showText("신규 PDF 입니다.");

        // text 작성 종료
        contentStream.endText();

        // content 스트림 종료
        contentStream.close();

        // PDF를 doc에 Add 한다.
        doc.addPage(page);

        // 해당 경로에 PDF 파일을 저장한다.
        doc.save(ROOT_PATH+"test.pdf");

        // 파일 스트림 닫기
        doc.close();

        return 1;
        출처: https://dalbyutility.tistory.com/45 [달비의 개발 연구:티스토리]
    }

}
