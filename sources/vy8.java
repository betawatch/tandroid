// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class vy8 {
    public static final uy8 Companion = new uy8();
    public final int a;
    public final String b;

    public /* synthetic */ vy8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            paf.a(i, 3, ty8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy8)) {
            return false;
        }
        vy8 vy8Var = (vy8) obj;
        return this.a == vy8Var.a && ry5.a(this.b, vy8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public vy8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
