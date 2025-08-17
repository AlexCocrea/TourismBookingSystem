package Tema1;

import com.google.gson.annotations.SerializedName;

public class MyMessage {
    @SerializedName("content")
    private String content;

    public MyMessage(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }
}
