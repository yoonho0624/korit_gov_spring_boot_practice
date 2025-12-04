package com.korit.manage.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentJournal {
    private Integer studentJournalId;
    private Integer user_id;
    private String journalContent;
    private LocalDateTime createDt;
    private LocalDateTime updateDt;
}
