// default package

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vo extends rp5 {
    public final String b;
    public final String c;
    public final short d;
    public final byte[] e;

    /* JADX WARN: Multi-variable type inference failed */
    public vo(int i, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override // rp5, yj7
    public final void b(ix6 ix6Var) {
        ix6Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vo.class != obj.getClass()) {
            return false;
        }
        vo voVar = (vo) obj;
        return this.d == voVar.d && this.b.equals(voVar.b) && Objects.equals(this.c, voVar.c) && Arrays.equals(this.e, voVar.e);
    }

    public final int hashCode() {
        int j = wt2.j((527 + this.d) * 31, 31, this.b);
        String str = this.c;
        return Arrays.hashCode(this.e) + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // rp5
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
