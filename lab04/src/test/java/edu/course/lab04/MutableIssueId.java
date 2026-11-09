package edu.course.lab04;

import java.util.Objects;

class MutableIssueId {
    private final String projectCode;
    private int number;

    public MutableIssueId(String projectCode, int number) {
        this.projectCode = projectCode;
        this.number = number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        MutableIssueId id = (MutableIssueId) other;
        return number == id.number && Objects.equals(projectCode, id.projectCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectCode, number);
    }
}
