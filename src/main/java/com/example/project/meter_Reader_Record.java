package com.example.project;

public class meter_Reader_Record {
    private String value1;
    private String value2;
    private String value3;
    private String value4;
    private String value5;
    private String value6;

    public meter_Reader_Record(String value1, String value2, String value3, String value4) {
        this(value1, value2, value3, value4, "", "");
    }

    public meter_Reader_Record(String value1, String value2, String value3, String value4, String value5) {
        this(value1, value2, value3, value4, value5, "");
    }

    public meter_Reader_Record(String value1, String value2, String value3, String value4, String value5, String value6) {
        this.value1 = value1;
        this.value2 = value2;
        this.value3 = value3;
        this.value4 = value4;
        this.value5 = value5;
        this.value6 = value6;
    }

    public String getValue1() {
        return value1;
    }

    public String getValue2() {
        return value2;
    }

    public String getValue3() {
        return value3;
    }

    public String getValue4() {
        return value4;
    }

    public String getValue5() {
        return value5;
    }

    public String getValue6() {
        return value6;
    }

    public boolean isSame(meter_Reader_Record other) {
        if (value1.equals(other.getValue1()) && value2.equals(other.getValue2())
                && value3.equals(other.getValue3()) && value4.equals(other.getValue4())
                && value5.equals(other.getValue5()) && value6.equals(other.getValue6())) {
            return true;
        }
        return false;
    }
}
