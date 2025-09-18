package dev.jadnb.timetracking.domain.task.exceptions;

import java.util.UUID;

public class NoTaskFoundException extends RuntimeException {

    private static final String MESSAGE = "No Task found with id %s";

    public NoTaskFoundException(final UUID uuid) {
        super(MESSAGE.formatted(uuid));
    }
}
