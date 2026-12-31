// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vxf implements lp {
    public final byte a;

    public vxf(u10 u10Var) {
        this.a = u10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vxf) || !t5i.a(Integer.valueOf(this.a), Integer.valueOf(((vxf) obj).a)) || !t5i.a(1, 1) || !t5i.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return t5i.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
