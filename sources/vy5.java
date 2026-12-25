// default package

import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vy5 {
    public static final vy5 b;
    public final float a;

    static {
        rt4 rt4Var = new rt4();
        rt4Var.a = 0.5f;
        b = new vy5(rt4Var);
    }

    public vy5(rt4 rt4Var) {
        this.a = rt4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vy5) {
            return vy5.class.equals(vy5.class) && Float.compare(this.a, ((vy5) obj).a) == 0 && lif.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{vy5.class, Float.valueOf(this.a), null});
    }
}
