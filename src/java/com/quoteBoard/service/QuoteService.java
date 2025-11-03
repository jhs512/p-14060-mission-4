package com.quoteBoard.service;


import com.quoteBoard.dao.QuoteRepository;
import com.quoteBoard.dao.QuoteRepositoryImpl;
import com.quoteBoard.dto.CreateQuoteDto;
import com.quoteBoard.dto.ResponseQuoteDto;
import com.quoteBoard.dto.SearchQuoteRequest;
import com.quoteBoard.dto.UpdateQuoteDto;
import com.quoteBoard.entity.Quote;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class QuoteService {

    private final QuoteRepository quoteRepository = new QuoteRepositoryImpl();

    /**
     * 생성을 위한 서비스 메서드. repository 에 저장하기 위한 엔티티를 조립
     * @param dto 저장할 데이터
     * @return 만들어진 데이터의 id
     */
    public Long create(CreateQuoteDto dto) {
        Quote quote = new Quote(dto.quote(), dto.writer());
        quoteRepository.create(quote);

        return quote.getId();
    }

    /**
     * 현재 저장된 명언 리스트 검색 및 반환
     * @return 저장된 명언 리스트
     */
    public List<ResponseQuoteDto> getList() {
        List<Quote> quotes = quoteRepository.findAll();

        return quotes.stream()
                .map(entity ->
                        new ResponseQuoteDto(entity.getId(), entity.getWriter(), entity.getQuote()))
                .toList();
    }

    /**
     * id에 대한 단건 조회 메서드
     * @param id 검색할 이이디
     * @return 조회된 데이터 만약 id == -1 이면 검색되지 않은 것
     */
    public ResponseQuoteDto get(Long id) {
        Optional<Quote> quote = quoteRepository.find(id);
        if(quote.isEmpty()) return new ResponseQuoteDto(-1L, null, null);
        else return new ResponseQuoteDto(id, quote.get().getWriter(), quote.get().getQuote());
    }

    /**
     * 삭제
     * @param id 삭제할 아이디
     */
    public void delete(Long id) {
        quoteRepository.delete(id);
    }


    /**
     * 갱신
     * @param dto 갱신 데이터
     */
    public void update(UpdateQuoteDto dto) {
        quoteRepository.update(dto.id(), dto.word(), dto.writer());

    }

    /**
     * 빌드
     */
    public void build() {
        quoteRepository.build();
    }


    /**
     * 검색 / type(author / content) 와 keyword 가 주어진다.
     * @param request 검색할 파라미터
     * @return 검색된 데이터 리스트
     */
    public List<ResponseQuoteDto> search(SearchQuoteRequest request) {
        List<Quote> quotes = quoteRepository.findAll();

        //필터 용 구분자
        Predicate<Quote> predicate = switch (request.type()) {
            case AUTHOR -> q -> q.getWriter().contains(request.keyword());
            case CONTENT -> q -> q.getQuote().contains(request.keyword());
        };

        return quotes.stream()
                .filter(predicate)
                .map(q -> new ResponseQuoteDto(q.getId(), q.getWriter(), q.getQuote()))
                .toList();
    }
}
