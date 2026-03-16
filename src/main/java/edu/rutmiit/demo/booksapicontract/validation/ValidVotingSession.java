package edu.rutmiit.demo.booksapicontract.validation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = VotingSessionValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidVotingSession {

    String message() default "Некорректная сессия голосования: проверьте даты и список фильмов";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
