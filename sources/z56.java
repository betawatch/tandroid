// default package

import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class z56 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = spc.a;
        c = "0";
        d = "1";
    }

    public z56(String str, String str2) {
        this.a = spc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z56.class == obj.getClass()) {
            z56 z56Var = (z56) obj;
            if (Objects.equals(this.a, z56Var.a) && Objects.equals(this.b, z56Var.b)) {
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
        return o40.l(sb, this.b, "' }");
    }
}
