package com.example.lab1_final.DTO;

import java.util.HashMap;

public class ToDo {
    private String Id;
    private String Title;
    private String Content;
    private String Date;
    private String Type;
    private int Status;

    public ToDo() {
    }

    public ToDo(String id, String title, String content, String date, String type, int status) {
        Id = id;
        Title = title;
        Content = content;
        Date = date;
        Type = type;
        Status = status;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public String getContent() {
        return Content;
    }

    public void setContent(String content) {
        Content = content;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String date) {
        Date = date;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }

    public int getStatus() {
        return Status;
    }

    public void setStatus(int status) {
        Status = status;
    }

    public HashMap<String, Object> converHashMap(){
        HashMap<String, Object> work = new HashMap<>();
        work.put("ID",Id);
        work.put("TITLE",Title);
        work.put("CONTENT",Content);
        work.put("DATE",Date);
        work.put("TYPE",Type);
        work.put("STATUS",Status);
        return work;
    }
}
