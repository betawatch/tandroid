// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vq8 {
    public static final uq8 Companion = new uq8();
    public final int a;
    public final String b;

    public /* synthetic */ vq8(int i, int i2, String str) {
        if (3 != (i & 3)) {
            fze.a(i, 3, tq8.a.d());
            throw null;
        }
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vq8)) {
            return false;
        }
        vq8 vq8Var = (vq8) obj;
        return this.a == vq8Var.a && pt5.a(this.b, vq8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a * 31);
    }

    public final String toString() {
        return "ProcessData(pid=" + this.a + ", uuid=" + this.b + ')';
    }

    public vq8(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }
}
