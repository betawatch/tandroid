// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vt8 extends gq5 {
    public final String b;
    public final byte[] c;

    public vt8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vt8.class != obj.getClass()) {
            return false;
        }
        vt8 vt8Var = (vt8) obj;
        return this.b.equals(vt8Var.b) && Arrays.equals(this.c, vt8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + gu2.i(527, 31, this.b);
    }

    @Override // gq5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
