// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vc0 {
    public final String a;
    public final byte[] b;
    public final dv8 c;

    public vc0(String str, byte[] bArr, dv8 dv8Var) {
        this.a = str;
        this.b = bArr;
        this.c = dv8Var;
    }

    public static w37 a() {
        w37 w37Var = new w37((byte) 8);
        w37Var.d = dv8.a;
        return w37Var;
    }

    public final vc0 b(dv8 dv8Var) {
        w37 a = a();
        a.g0(this.a);
        if (dv8Var == null) {
            i1g.h("Null priority");
            return null;
        }
        a.d = dv8Var;
        a.c = this.b;
        return a.u();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vc0) {
            vc0 vc0Var = (vc0) obj;
            if (this.a.equals(vc0Var.a) && Arrays.equals(this.b, vc0Var.b) && this.c.equals(vc0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.b;
        String encodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return h50.k(sb, encodeToString, ")");
    }
}
