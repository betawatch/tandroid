// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xv4 extends hn5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public xv4(String str, byte[] bArr, String str2, String str3) {
        super("GEOB");
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xv4.class != obj.getClass()) {
            return false;
        }
        xv4 xv4Var = (xv4) obj;
        return Objects.equals(this.b, xv4Var.b) && this.c.equals(xv4Var.c) && this.d.equals(xv4Var.d) && Arrays.equals(this.e, xv4Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + sr2.k(sr2.k((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // hn5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
