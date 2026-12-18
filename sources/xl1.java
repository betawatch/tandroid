// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xl1 {
    public static final wl1 b = new wl1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof xl1) {
            return this.a.equals(((xl1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof vl1) {
            return ((vl1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
