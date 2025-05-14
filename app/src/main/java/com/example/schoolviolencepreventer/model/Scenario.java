//Scenario.java
package com.example.schoolviolencepreventer.model;
public class Scenario {
    public String text;
    public String choice1Text;
    public String choice2Text;
    public String choice3Text;
    public String next1Key;
    public String next2Key;

    public String next3Key;
    public Scenario(String text, String choice1Text, String choice2Text, String choice3Text, String next1Key, String next2Key, String next3Key) {
        this.text = text;
        this.choice1Text = choice1Text;
        this.choice2Text = choice2Text;
        this.choice3Text = choice3Text;
        this.next1Key = next1Key;
        this.next2Key = next2Key;
        this.next3Key = next3Key;
    }
}
