// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ylf implements jp {
    public final byte a;

    public ylf(z10 z10Var) {
        this.a = z10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ylf) || !tth.a(Integer.valueOf(this.a), Integer.valueOf(((ylf) obj).a)) || !tth.a(1, 1) || !tth.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return tth.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
