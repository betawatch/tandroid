// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zz5 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = xec.a;
        c = "0";
        d = "1";
    }

    public zz5(String str, String str2) {
        this.a = xec.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zz5.class == obj.getClass()) {
            zz5 zz5Var = (zz5) obj;
            if (Objects.equals(this.a, zz5Var.a) && Objects.equals(this.b, zz5Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode() * 31;
        String str = this.a;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ lang=");
        sb.append(this.a);
        sb.append(", '");
        return b00.k(sb, this.b, "' }");
    }
}
