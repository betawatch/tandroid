// default package

import java.util.Arrays;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zlf {
    public final String a;
    public final String b;
    public final boolean c;

    public zlf(String str, String str2, boolean z) {
        raf.f(str);
        this.a = str;
        raf.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zlf)) {
            return false;
        }
        zlf zlfVar = (zlf) obj;
        return o9f.a(this.a, zlfVar.a) && o9f.a(this.b, zlfVar.b) && o9f.a(null, null) && this.c == zlfVar.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        raf.h(null);
        throw null;
    }
}
