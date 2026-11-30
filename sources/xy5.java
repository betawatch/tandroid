// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xy5 implements Comparable {
    public static final xy5 b = new xy5();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        xy5 xy5Var = (xy5) obj;
        xy5Var.getClass();
        return this.a - xy5Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        xy5 xy5Var = obj instanceof xy5 ? (xy5) obj : null;
        return xy5Var != null && this.a == xy5Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
