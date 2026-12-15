// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xs5 {
    public static final xs5 b;
    public final float a;

    static {
        vo4 vo4Var = new vo4();
        vo4Var.a = 0.5f;
        b = new xs5(vo4Var);
    }

    public xs5(vo4 vo4Var) {
        this.a = vo4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xs5) {
            return xs5.class.equals(xs5.class) && Float.compare(this.a, ((xs5) obj).a) == 0 && l6f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{xs5.class, Float.valueOf(this.a), null});
    }
}
