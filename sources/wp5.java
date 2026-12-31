// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wp5 {
    public static final wp5 b;
    public final float a;

    static {
        dn4 dn4Var = new dn4();
        dn4Var.a = 0.5f;
        b = new wp5(dn4Var);
    }

    public wp5(dn4 dn4Var) {
        this.a = dn4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wp5) {
            return wp5.class.equals(wp5.class) && Float.compare(this.a, ((wp5) obj).a) == 0 && t5i.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{wp5.class, Float.valueOf(this.a), null});
    }
}
