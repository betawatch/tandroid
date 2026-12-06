// default package

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wb0 {
    public final String a;
    public final byte[] b;
    public final mt8 c;

    public wb0(String str, byte[] bArr, mt8 mt8Var) {
        this.a = str;
        this.b = bArr;
        this.c = mt8Var;
    }

    public static f27 a() {
        f27 f27Var = new f27((byte) 8);
        f27Var.d = mt8.a;
        return f27Var;
    }

    public final wb0 b(mt8 mt8Var) {
        f27 a = a();
        a.n0(this.a);
        if (mt8Var == null) {
            i8d.i("Null priority");
            return null;
        }
        a.d = mt8Var;
        a.c = this.b;
        return a.m();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wb0) {
            wb0 wb0Var = (wb0) obj;
            if (this.a.equals(wb0Var.a) && Arrays.equals(this.b, wb0Var.b) && this.c.equals(wb0Var.c)) {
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
        return f10.k(sb, encodeToString, ")");
    }
}
