// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class xe9 {
    public final float a;
    public final float b;

    public xe9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(xe9 xe9Var, xe9 xe9Var2) {
        return o3i.a(xe9Var.a, xe9Var.b, xe9Var2.a, xe9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xe9) {
            xe9 xe9Var = (xe9) obj;
            if (this.a == xe9Var.a && this.b == xe9Var.b) {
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
