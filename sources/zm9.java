// default package

import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zm9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof xm9) {
            return ((xm9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zm9) {
            return by5.a(this.a, ((zm9) obj).a);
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
        if (obj instanceof xm9) {
            return ((xm9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
