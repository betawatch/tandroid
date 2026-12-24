// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class w46 implements Comparable {
    public static final w46 b = new w46();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        w46 w46Var = (w46) obj;
        w46Var.getClass();
        return this.a - w46Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        w46 w46Var = obj instanceof w46 ? (w46) obj : null;
        return w46Var != null && this.a == w46Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
