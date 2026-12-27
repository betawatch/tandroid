// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zb4 implements ws7 {
    public static final bx4 g;
    public static final bx4 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        ax4 ax4Var = new ax4();
        ax4Var.s = ht7.n("application/id3");
        g = new bx4(ax4Var);
        ax4 ax4Var2 = new ax4();
        ax4Var2.s = ht7.n("application/x-scte35");
        h = new bx4(ax4Var2);
    }

    public zb4(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    @Override // ws7
    public final bx4 a() {
        String str = this.a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return g;
            default:
                return null;
        }
    }

    @Override // ws7
    public final byte[] c() {
        if (a() != null) {
            return this.e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zb4.class != obj.getClass()) {
            return false;
        }
        zb4 zb4Var = (zb4) obj;
        return this.c == zb4Var.c && this.d == zb4Var.d && Objects.equals(this.a, zb4Var.a) && this.b.equals(zb4Var.b) && Arrays.equals(this.e, zb4Var.e);
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int k = rw2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
        long j = this.c;
        int i2 = (k + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int hashCode = Arrays.hashCode(this.e) + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        this.f = hashCode;
        return hashCode;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }

    @Override // ws7
    public final void b(d67 d67Var) {
    }
}
