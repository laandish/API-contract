package edu.rutmiit.demo.booksapicontract.validation;


import edu.rutmiit.demo.booksapicontract.dto.UpdateVotingSessionRequest;
import edu.rutmiit.demo.booksapicontract.dto.VotingSessionRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;

public class VotingSessionValidator implements ConstraintValidator<ValidVotingSession, Object> {

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        String title = null;
        LocalDateTime startTime = null;
        LocalDateTime endTime = null;
        List<Long> candidateMovieIds = null;

        if (value instanceof VotingSessionRequest request) {
            title = request.title();
            startTime = request.startTime();
            endTime = request.endTime();
            candidateMovieIds = request.candidateMovieIds();
        } else if (value instanceof UpdateVotingSessionRequest request) {
            title = request.title();
            startTime = request.startTime();
            endTime = request.endTime();
            candidateMovieIds = request.candidateMovieIds();
        } else {
            return true;
        }

        boolean valid = true;
        context.disableDefaultConstraintViolation();

        if (title != null && title.isBlank()) {
            context.buildConstraintViolationWithTemplate("Название сессии голосования не может быть пустым")
                    .addPropertyNode("title")
                    .addConstraintViolation();
            valid = false;
        }

        if (startTime != null && endTime != null && !startTime.isBefore(endTime)) {
            context.buildConstraintViolationWithTemplate("Дата начала должна быть раньше даты окончания")
                    .addPropertyNode("startTime")
                    .addConstraintViolation();
            valid = false;
        }

        if (candidateMovieIds != null) {
            if (candidateMovieIds.size() < 2) {
                context.buildConstraintViolationWithTemplate("В голосовании должно участвовать минимум 2 фильма")
                        .addPropertyNode("candidateMovieIds")
                        .addConstraintViolation();
                valid = false;
            }

            if (candidateMovieIds.contains(null)) {
                context.buildConstraintViolationWithTemplate("Список фильмов не должен содержать null")
                        .addPropertyNode("candidateMovieIds")
                        .addConstraintViolation();
                valid = false;
            }

            if (new HashSet<>(candidateMovieIds).size() != candidateMovieIds.size()) {
                context.buildConstraintViolationWithTemplate("Список фильмов не должен содержать дубликаты")
                        .addPropertyNode("candidateMovieIds")
                        .addConstraintViolation();
                valid = false;
            }
        }

        return valid;
    }
}
