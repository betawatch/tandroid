// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yn5 {
    public static final yn5 b;
    public final float a;

    static {
        jl4 jl4Var = new jl4();
        jl4Var.a = 0.5f;
        b = new yn5(jl4Var);
    }

    public yn5(jl4 jl4Var) {
        this.a = jl4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yn5) {
            return yn5.class.equals(yn5.class) && Float.compare(this.a, ((yn5) obj).a) == 0 && y5i.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{yn5.class, Float.valueOf(this.a), null});
    }
}
