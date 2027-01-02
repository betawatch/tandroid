// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v8f {
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public final int a;
    public final l8f b;
    public final boolean c;
    public final int[] d;
    public final boolean[] e;

    static {
        String str = ojf.a;
        f = "0";
        g = "1";
        h = "3";
        i = "4";
    }

    public v8f(l8f l8fVar, boolean z, int[] iArr, boolean[] zArr) {
        int i2 = l8fVar.a;
        this.a = i2;
        boolean z2 = false;
        d7i.f(i2 == iArr.length && i2 == zArr.length);
        this.b = l8fVar;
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
        if (obj == null || v8f.class != obj.getClass()) {
            return false;
        }
        v8f v8fVar = (v8f) obj;
        return this.c == v8fVar.c && this.b.equals(v8fVar.b) && Arrays.equals(this.d, v8fVar.d) && Arrays.equals(this.e, v8fVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.b.hashCode() * 31) + (this.c ? 1 : 0)) * 31)) * 31);
    }
}
