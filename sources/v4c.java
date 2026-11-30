// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class v4c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final k4c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = xec.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public v4c(k4c k4cVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = k4cVar.a;
        this.a = i2;
        boolean z2 = false;
        yye.f(i2 == iArr.length && i2 == zArr.length);
        this.b = k4cVar;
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
        if (obj == null || v4c.class != obj.getClass()) {
            return false;
        }
        v4c v4cVar = (v4c) obj;
        return this.c == v4cVar.c && this.b.equals(v4cVar.b) && Arrays.equals(this.d, v4cVar.d) && Arrays.equals(this.e, v4cVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
