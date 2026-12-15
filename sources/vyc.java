// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vyc implements xo {
    public final byte a;

    public vyc(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vyc) || !x5f.a(Integer.valueOf(this.a), Integer.valueOf(((vyc) obj).a)) || !x5f.a(1, 1) || !x5f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return x5f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
