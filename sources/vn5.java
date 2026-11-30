// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vn5 implements di7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public vn5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // di7
    public final np4 a() {
        return null;
    }

    @Override // di7
    public final void b(rv6 rv6Var) {
        String str = this.b;
        if (str != null) {
            rv6Var.a = str;
        }
    }

    @Override // di7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vn5.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((vn5) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return jl9.k(irb.m("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
