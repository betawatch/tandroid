// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yv8 extends js5 {
    public final String b;
    public final byte[] c;

    public yv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yv8.class != obj.getClass()) {
            return false;
        }
        yv8 yv8Var = (yv8) obj;
        return this.b.equals(yv8Var.b) && Arrays.equals(this.c, yv8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + zu2.h(527, 31, this.b);
    }

    @Override // js5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
