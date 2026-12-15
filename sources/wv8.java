// default package

import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wv8 extends hs5 {
    public final String b;
    public final byte[] c;

    public wv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wv8.class != obj.getClass()) {
            return false;
        }
        wv8 wv8Var = (wv8) obj;
        return this.b.equals(wv8Var.b) && Arrays.equals(this.c, wv8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + zu2.h(527, 31, this.b);
    }

    @Override // hs5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
