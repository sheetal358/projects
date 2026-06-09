package com.assetmanagement.util;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class Message {
	 public void showTemporaryMessage(Label label, int seconds) {
	        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(seconds), event -> label.setText("")));
	        timeline.setCycleCount(1);
	        timeline.play();
	    }
}
