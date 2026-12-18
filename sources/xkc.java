// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xkc {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final nkc b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ovc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public xkc(nkc nkcVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = nkcVar.a;
        this.a = i2;
        boolean z2 = false;
        nif.f(i2 == iArr.length && i2 == zArr.length);
        this.b = nkcVar;
        if (z && i2 > 1) {
            z2 = true;
        }
        this.c = z2;
        this.d = (int[]) iArr.clone();
        this.e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xkc.class != obj.getClass()) {
            return false;
        }
        xkc xkcVar = (xkc) obj;
        return this.c == xkcVar.c && this.b.equals(xkcVar.b) && Arrays.equals(this.d, xkcVar.d) && Arrays.equals(this.e, xkcVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
