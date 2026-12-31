// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class va0 extends tz2 {
    public final String a;
    public final String b;
    public final List c;
    public final tz2 d;
    public final int e;

    public va0(String str, String str2, List list, tz2 tz2Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = tz2Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tz2) {
            va0 va0Var = (va0) ((tz2) obj);
            if (this.a.equals(va0Var.a)) {
                String str = va0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(va0Var.c)) {
                        tz2 tz2Var = va0Var.d;
                        tz2 tz2Var2 = this.d;
                        if (tz2Var2 != null ? tz2Var2.equals(tz2Var) : tz2Var == null) {
                            if (this.e == va0Var.e) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int hashCode2 = (((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        tz2 tz2Var = this.d;
        return ((hashCode2 ^ (tz2Var != null ? tz2Var.hashCode() : 0)) * 1000003) ^ this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", frames=");
        sb.append(this.c);
        sb.append(", causedBy=");
        sb.append(this.d);
        sb.append(", overflowCount=");
        return loa.l(sb, this.e, "}");
    }
}
