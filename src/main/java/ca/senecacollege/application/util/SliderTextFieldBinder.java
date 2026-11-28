package ca.senecacollege.application.util;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.Property;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class SliderTextFieldBinder {
    /**
     * Synchronizes slider and text field values
     * @param slider The slider to bind to the number property
     * @param textField The text field to bind to the number property
     * @param numberProperty The number property to bind to the slider and text field
     */
    public static void syncSliderTextField(Slider slider, TextField textField, Property<Number> numberProperty) {
        // Slider value updates number property and vice versa
        slider.valueProperty().bindBidirectional(numberProperty);
        // Number property updates text field value
        numberProperty.addListener((observable, oldValue, newValue) -> {
            textField.setText(newValue.toString());
        });
        // Text field changes updates number property value, otherwise sets to previous valid value
        textField.focusedProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue) {
                try {
                    String text = textField.getText();
                    if (numberProperty instanceof IntegerProperty) {
                        numberProperty.setValue(Integer.parseInt(text));
                    }
                    else if (numberProperty instanceof DoubleProperty) {
                        numberProperty.setValue(Double.parseDouble(text.replaceAll("[$,]", "")));
                    }
                } catch (Exception e) {
                    textField.setText(numberProperty.getValue().toString());
                }
            }
        });
    }
}