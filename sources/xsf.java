// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xsf {
    public final String a;
    public final String b;
    public final boolean c;

    public xsf(String str, String str2, boolean z) {
        mif.f(str);
        this.a = str;
        mif.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xsf)) {
            return false;
        }
        xsf xsfVar = (xsf) obj;
        return ghf.a(this.a, xsfVar.a) && ghf.a(this.b, xsfVar.b) && ghf.a(null, null) && this.c == xsfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        mif.h(null);
        throw null;
    }
}
