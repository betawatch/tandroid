// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vy8 {
    public static final uy8 Companion = new uy8();
    public final int a;
    public final String b;

    public /* synthetic */ vy8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            qaf.a(i, 3, ty8.a.d());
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
