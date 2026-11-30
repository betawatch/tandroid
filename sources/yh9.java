// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yh9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof xh9) {
            return ((xh9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yh9) {
            return xt5.a(this.a, ((yh9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof xh9) {
            return ((xh9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
