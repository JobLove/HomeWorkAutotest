package edu.innotech;

import lombok.SneakyThrows;

public interface GradeCheckService {
    @SneakyThrows
    boolean checkGrade(int grade);
}
