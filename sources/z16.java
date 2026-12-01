// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class z16 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = mhc.a;
        c = "0";
        d = "1";
    }

    public z16(String str, String str2) {
        this.a = mhc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z16.class == obj.getClass()) {
            z16 z16Var = (z16) obj;
            if (Objects.equals(this.a, z16Var.a) && Objects.equals(this.b, z16Var.b)) {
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
        return m00.k(sb, this.b, "' }");
    }
}
