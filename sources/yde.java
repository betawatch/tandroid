// default package

import java.io.Serializable;

/* loaded from: classes.dex */
public enum yde {
    b(Void.class, null),
    c(Integer.class, 0),
    d(Long.class, 0L),
    e(Float.class, Float.valueOf(0.0f)),
    f(Double.class, Double.valueOf(0.0d)),
    h(Boolean.class, Boolean.FALSE),
    n(String.class, ""),
    r(v5e.class, v5e.c),
    s(Integer.class, null),
    w(Object.class, null);

    public final Class a;

    yde(Class cls, Serializable serializable) {
        this.a = cls;
    }
}
