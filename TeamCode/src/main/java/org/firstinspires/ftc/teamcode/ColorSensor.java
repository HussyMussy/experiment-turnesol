package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

public class ColorSensor {
    public NormalizedColorSensor colorSensor;
    public Colors color;

    public enum Colors{
        ACID("substanta acida"),
        NEUTRU("substanta neutra"),
        BAZIC("substanta bazica"),
        NONE("nu a fost detectata o substanta");

        public final String substance;
        Colors(String substance){
            this.substance = substance;
        }
    }
    public ColorSensor(HardwareMap hm){
        colorSensor = hm.get(NormalizedColorSensor.class, "colorSensor");
        color = Colors.NONE;
    }

    public Colors getColor(){
        NormalizedRGBA detectedRGB = colorSensor.getNormalizedColors();

        double red = detectedRGB.red / detectedRGB.alpha;
        double green = detectedRGB.blue / detectedRGB.alpha;
        double blue = detectedRGB.blue / detectedRGB.alpha;

        if(red > 0.43 && blue > 0.27 && green > 0.27)
            color = Colors.ACID;
        else if(red > 0.34 && blue > 0.18 && blue < 0.27 && green > 0.18 && green < 0.27)
            color = Colors.NEUTRU;
        else if(red > 0.2 && red < 0.34 && blue > 0.27 && green > 0.27)
            color = Colors.BAZIC;
        else color = Colors.NONE;

        return this.color;
    }
}