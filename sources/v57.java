// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v57 {
    public final boolean a;
    public final String b;
    public final String c;

    public v57(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v57.class != obj.getClass()) {
            return false;
        }
        v57 v57Var = (v57) obj;
        return this.a == v57Var.a && Objects.equals(this.b, v57Var.b) && Objects.equals(this.c, v57Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
