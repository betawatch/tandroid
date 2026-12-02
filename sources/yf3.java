// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface yf3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
