// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class vl7 implements yj7 {
    public final float a;
    public final ul7 b;
    public final ul7 c;

    public vl7(float f, ul7 ul7Var, ul7 ul7Var2) {
        this.a = f;
        this.b = ul7Var;
        this.c = ul7Var2;
    }

    @Override // yj7
    public final dr4 a() {
        return null;
    }

    @Override // yj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vl7)) {
            return false;
        }
        vl7 vl7Var = (vl7) obj;
        return Float.compare(this.a, vl7Var.a) == 0 && Objects.equals(this.b, vl7Var.b) && Objects.equals(this.c, vl7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        ul7 ul7Var = this.b;
        int hashCode = (floatToIntBits + (ul7Var != null ? ul7Var.hashCode() : 0)) * 31;
        ul7 ul7Var2 = this.c;
        return hashCode + (ul7Var2 != null ? ul7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // yj7
    public final void b(ix6 ix6Var) {
    }
}
