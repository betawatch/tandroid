// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w9c {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final l9c b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = dkc.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public w9c(l9c l9cVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = l9cVar.a;
        this.a = i2;
        boolean z2 = false;
        u4f.f(i2 == iArr.length && i2 == zArr.length);
        this.b = l9cVar;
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
        if (obj == null || w9c.class != obj.getClass()) {
            return false;
        }
        w9c w9cVar = (w9c) obj;
        return this.c == w9cVar.c && this.b.equals(w9cVar.b) && Arrays.equals(this.d, w9cVar.d) && Arrays.equals(this.e, w9cVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
