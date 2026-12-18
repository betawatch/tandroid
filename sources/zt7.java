// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zt7 implements cs7 {
    public final float a;
    public final yt7 b;
    public final yt7 c;

    public zt7(float f, yt7 yt7Var, yt7 yt7Var2) {
        this.a = f;
        this.b = yt7Var;
        this.c = yt7Var2;
    }

    @Override // cs7
    public final ew4 a() {
        return null;
    }

    @Override // cs7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zt7)) {
            return false;
        }
        zt7 zt7Var = (zt7) obj;
        return Float.compare(this.a, zt7Var.a) == 0 && Objects.equals(this.b, zt7Var.b) && Objects.equals(this.c, zt7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        yt7 yt7Var = this.b;
        int hashCode = (floatToIntBits + (yt7Var != null ? yt7Var.hashCode() : 0)) * 31;
        yt7 yt7Var2 = this.c;
        return hashCode + (yt7Var2 != null ? yt7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // cs7
    public final void b(m57 m57Var) {
    }
}
