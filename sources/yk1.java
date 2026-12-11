// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yk1 {
    public static final xk1 b = new xk1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof yk1) {
            return this.a.equals(((yk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof wk1) {
            return ((wk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
