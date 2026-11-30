// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wr8 {
    public static final vr8 Companion = new vr8();
    public final int a;
    public final String b;

    public /* synthetic */ wr8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            n0f.a(i, 3, ur8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wr8)) {
            return false;
        }
        wr8 wr8Var = (wr8) obj;
        return this.a == wr8Var.a && xt5.a(this.b, wr8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public wr8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
