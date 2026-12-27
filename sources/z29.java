// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z29 extends xx5 {
    public final String b;
    public final byte[] c;

    public z29(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z29.class != obj.getClass()) {
            return false;
        }
        z29 z29Var = (z29) obj;
        return this.b.equals(z29Var.b) && Arrays.equals(this.c, z29Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + rw2.k(527, 31, this.b);
    }

    @Override // xx5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
