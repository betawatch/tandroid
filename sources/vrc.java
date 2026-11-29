// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vrc implements xo {
    public final byte a;

    public vrc(d10 d10Var) {
        this.a = d10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vrc) || !fye.a(Integer.valueOf(this.a), Integer.valueOf(((vrc) obj).a)) || !fye.a(1, 1) || !fye.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return fye.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
