// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class v54 {
    public final z54 a;
    public final byte[] b;

    public v54(z54 z54Var, byte[] bArr) {
        if (z54Var == null) {
            c9d.i("encoding is null");
            throw null;
        }
        if (bArr == null) {
            c9d.i("bytes is null");
            throw null;
        }
        this.a = z54Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v54)) {
            return false;
        }
        v54 v54Var = (v54) obj;
        if (this.a.equals(v54Var.a)) {
            return Arrays.equals(this.b, v54Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
