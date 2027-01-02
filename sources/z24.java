// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z24 {
    public final g34 a;
    public final byte[] b;

    public z24(g34 g34Var, byte[] bArr) {
        if (g34Var == null) {
            tag.j("encoding is null");
            throw null;
        }
        if (bArr == null) {
            tag.j("bytes is null");
            throw null;
        }
        this.a = g34Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z24)) {
            return false;
        }
        z24 z24Var = (z24) obj;
        if (this.a.equals(z24Var.a)) {
            return Arrays.equals(this.b, z24Var.b);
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
