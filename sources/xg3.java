// default package

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface xg3 {
    int objectTypeIndication() default -1;

    int[] tags();
}
