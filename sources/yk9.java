// default package

import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yk9 implements Serializable {
    public final Object a;

    public static final Throwable a(Object obj) {
        if (obj instanceof xk9) {
            return ((xk9) obj).a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yk9) {
            return yv5.a(this.a, ((yk9) obj).a);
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
        if (obj instanceof xk9) {
            return ((xk9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
