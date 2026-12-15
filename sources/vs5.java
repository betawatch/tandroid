// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vs5 {
    public static final vs5 b;
    public final float a;

    static {
        vo4 vo4Var = new vo4();
        vo4Var.a = 0.5f;
        b = new vs5(vo4Var);
    }

    public vs5(vo4 vo4Var) {
        this.a = vo4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vs5) {
            return vs5.class.equals(vs5.class) && Float.compare(this.a, ((vs5) obj).a) == 0 && j6f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{vs5.class, Float.valueOf(this.a), null});
    }
}
