// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
