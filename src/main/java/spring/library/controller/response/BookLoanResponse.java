package spring.library.controller.response;

import lombok.*;
import spring.library.dto.BookDto;
import spring.library.dto.BookLoanDto;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookLoanResponse {
    private Long bookId;
    private String title;
    private String author;
    private String loanDate;
    private String dueDate;
    private int renewalCount;

    public static BookLoanResponse convertToBookLoanResponse(BookLoanDto bookLoanDto){
        return BookLoanResponse.builder()
                .bookId(bookLoanDto.getBookId())
                .title(bookLoanDto.getBook().getTitle())
                .author(bookLoanDto.getBook().getAuthor())
                .loanDate(bookLoanDto.getLoanDate())
                .dueDate(bookLoanDto.getDueDate())
                .renewalCount(bookLoanDto.getRenewalCount())
                .build();
    }
}
