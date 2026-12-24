// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xa6 implements Comparable {
    public static final xa6 b = new xa6();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        xa6 xa6Var = (xa6) obj;
        xa6Var.getClass();
        return this.a - xa6Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        xa6 xa6Var = obj instanceof xa6 ? (xa6) obj : null;
        return xa6Var != null && this.a == xa6Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
