// default package

import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vv8 extends gs5 {
    public final String b;
    public final byte[] c;

    public vv8(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vv8.class != obj.getClass()) {
            return false;
        }
        vv8 vv8Var = (vv8) obj;
        return this.b.equals(vv8Var.b) && Arrays.equals(this.c, vv8Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + zu2.h(527, 31, this.b);
    }

    @Override // gs5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
