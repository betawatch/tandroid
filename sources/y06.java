// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class y06 implements Comparable {
    public static final y06 b = new y06();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        y06 y06Var = (y06) obj;
        y06Var.getClass();
        return this.a - y06Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        y06 y06Var = obj instanceof y06 ? (y06) obj : null;
        return y06Var != null && this.a == y06Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
