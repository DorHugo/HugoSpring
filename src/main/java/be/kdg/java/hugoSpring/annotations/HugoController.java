package be.kdg.java.hugoSpring.annotations;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface HugoController {
    String value() default "";
}
