// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class vj9 {
    public final float a;
    public final float b;

    public vj9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(vj9 vj9Var, vj9 vj9Var2) {
        return xze.a(vj9Var.a, vj9Var.b, vj9Var2.a, vj9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vj9) {
            vj9 vj9Var = (vj9) obj;
            if (this.a == vj9Var.a && this.b == vj9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) + (Float.floatToIntBits(this.a) * 31);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
