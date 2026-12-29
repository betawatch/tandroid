// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v56 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = lbf.a;
        c = "0";
        d = "1";
    }

    public v56(String str, String str2) {
        this.a = lbf.Y(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && v56.class == obj.getClass()) {
            v56 v56Var = (v56) obj;
            if (Objects.equals(this.a, v56Var.a) && Objects.equals(this.b, v56Var.b)) {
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
        return h50.k(sb, this.b, "' }");
    }
}
