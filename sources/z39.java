// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class z39 extends zx5 {
    public final String b;
    public final byte[] c;

    public z39(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z39.class != obj.getClass()) {
            return false;
        }
        z39 z39Var = (z39) obj;
        return this.b.equals(z39Var.b) && Arrays.equals(this.c, z39Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + sw2.k(527, 31, this.b);
    }

    @Override // zx5
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
