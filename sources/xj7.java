// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xj7 implements wh7 {
    public final float a;
    public final wj7 b;
    public final wj7 c;

    public xj7(float f, wj7 wj7Var, wj7 wj7Var2) {
        this.a = f;
        this.b = wj7Var;
        this.c = wj7Var2;
    }

    @Override // wh7
    public final np4 a() {
        return null;
    }

    @Override // wh7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xj7)) {
            return false;
        }
        xj7 xj7Var = (xj7) obj;
        return Float.compare(this.a, xj7Var.a) == 0 && Objects.equals(this.b, xj7Var.b) && Objects.equals(this.c, xj7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        wj7 wj7Var = this.b;
        int hashCode = (floatToIntBits + (wj7Var != null ? wj7Var.hashCode() : 0)) * 31;
        wj7 wj7Var2 = this.c;
        return hashCode + (wj7Var2 != null ? wj7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // wh7
    public final void b(jv6 jv6Var) {
    }
}
