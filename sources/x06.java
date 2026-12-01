// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class x06 implements Comparable {
    public static final x06 b = new x06();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        x06 x06Var = (x06) obj;
        x06Var.getClass();
        return this.a - x06Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        x06 x06Var = obj instanceof x06 ? (x06) obj : null;
        return x06Var != null && this.a == x06Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
