// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vc0 {
    public final String a;
    public final byte[] b;
    public final ww8 c;

    public vc0(String str, byte[] bArr, ww8 ww8Var) {
        this.a = str;
        this.b = bArr;
        this.c = ww8Var;
    }

    public static d57 a() {
        d57 d57Var = new d57((byte) 8);
        d57Var.d = ww8.a;
        return d57Var;
    }

    public final vc0 b(ww8 ww8Var) {
        d57 a = a();
        a.g0(this.a);
        if (ww8Var == null) {
            i3g.j("Null priority");
            return null;
        }
        a.d = ww8Var;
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
