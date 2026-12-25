// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xu7 implements at7 {
    public final float a;
    public final wu7 b;
    public final wu7 c;

    public xu7(float f, wu7 wu7Var, wu7 wu7Var2) {
        this.a = f;
        this.b = wu7Var;
        this.c = wu7Var2;
    }

    @Override // at7
    public final gx4 a() {
        return null;
    }

    @Override // at7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xu7)) {
            return false;
        }
        xu7 xu7Var = (xu7) obj;
        return Float.compare(this.a, xu7Var.a) == 0 && Objects.equals(this.b, xu7Var.b) && Objects.equals(this.c, xu7Var.c);
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(this.a) * 31;
        wu7 wu7Var = this.b;
        int hashCode = (floatToIntBits + (wu7Var != null ? wu7Var.hashCode() : 0)) * 31;
        wu7 wu7Var2 = this.c;
        return hashCode + (wu7Var2 != null ? wu7Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }

    @Override // at7
    public final void b(j67 j67Var) {
    }
}
