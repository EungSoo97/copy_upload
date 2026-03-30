package com.es.board.review;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ReviewDTO {
    private int no;
    private String title;
    private String txt;
    private Date date;
}
