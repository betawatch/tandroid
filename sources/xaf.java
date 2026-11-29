// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xaf {
    public final String a;
    public final String b;
    public final boolean c;

    public xaf(String str, String str2, boolean z) {
        hze.f(str);
        this.a = str;
        hze.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xaf)) {
            return false;
        }
        xaf xafVar = (xaf) obj;
        return fye.a(this.a, xafVar.a) && fye.a(this.b, xafVar.b) && fye.a(null, null) && this.c == xafVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        hze.h(null);
        throw null;
    }
}
