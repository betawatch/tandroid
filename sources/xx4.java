// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xx4 extends rp5 {
    public final String b;
    public final String c;
    public final String d;
    public final byte[] e;

    public xx4(String str, byte[] bArr, String str2, String str3) {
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
        if (obj == null || xx4.class != obj.getClass()) {
            return false;
        }
        xx4 xx4Var = (xx4) obj;
        return Objects.equals(this.b, xx4Var.b) && this.c.equals(xx4Var.c) && this.d.equals(xx4Var.d) && Arrays.equals(this.e, xx4Var.e);
    }

    public final int hashCode() {
        String str = this.b;
        return Arrays.hashCode(this.e) + wt2.j(wt2.j((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.c), 31, this.d);
    }

    @Override // rp5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", filename=" + this.c + ", description=" + this.d;
    }
}
