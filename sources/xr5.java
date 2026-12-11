// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xr5 {
    public static final xr5 b;
    public final float a;

    static {
        eo4 eo4Var = new eo4();
        eo4Var.a = 0.5f;
        b = new xr5(eo4Var);
    }

    public xr5(eo4 eo4Var) {
        this.a = eo4Var.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xr5) {
            return xr5.class.equals(xr5.class) && Float.compare(this.a, ((xr5) obj).a) == 0 && d4f.a(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{xr5.class, Float.valueOf(this.a), null});
    }
}
