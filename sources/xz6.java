// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xz6 {
    public final boolean a;
    public final String b;
    public final String c;

    public xz6(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xz6.class != obj.getClass()) {
            return false;
        }
        xz6 xz6Var = (xz6) obj;
        return this.a == xz6Var.a && Objects.equals(this.b, xz6Var.b) && Objects.equals(this.c, xz6Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c);
    }
}
