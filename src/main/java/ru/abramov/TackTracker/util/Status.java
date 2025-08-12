package ru.abramov.TackTracker.util;

public enum Status {
    NEW("Новый"),
    IN_PROGRESS("В работе"),
    DONE("Выполнен");

    private final String displayName;

    Status(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

