// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zy5 {
    public static final zy5 b;
    public final float a;

    static {
        tt4 tt4Var = new tt4();
        tt4Var.a = 0.5f;
        b = new zy5(tt4Var);
    }

    public zy5(tt4 tt4Var) {
        this.a = tt4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zy5) {
            return zy5.class.equals(zy5.class) && Float.compare(this.a, ((zy5) obj).a) == 0 && tjf.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zy5.class, Float.valueOf(this.a), null});
    }
}
