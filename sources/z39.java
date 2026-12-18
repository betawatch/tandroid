// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z39 {
    public static final y39 Companion = new y39();
    public final int a;
    public final String b;

    public /* synthetic */ z39(int i, int i2, String str) {
        if (3 != (i & 3)) {
            jif.a(i, 3, x39.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z39)) {
            return false;
        }
        z39 z39Var = (z39) obj;
        return this.a == z39Var.a && j36.a(this.b, z39Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public z39(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
