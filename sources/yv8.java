// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yv8 {
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final Object a;
    public final int b;
    public final x57 c;
    public final Object d;
    public final int e;
    public final long f;
    public final long g;
    public final int h;
    public final int i;

    static {
        String str = ufe.a;
        j = "0";
        k = "1";
        l = "2";
        m = "3";
        n = "4";
        o = "5";
        p = "6";
    }

    public yv8(Object obj, int i, x57 x57Var, Object obj2, int i2, long j2, long j3, int i3, int i4) {
        v2h.f(i >= 0);
        v2h.f(i2 >= 0);
        this.a = obj;
        this.b = i;
        this.c = x57Var;
        this.d = obj2;
        this.e = i2;
        this.f = j2;
        this.g = j3;
        this.h = i3;
        this.i = i4;
    }

    public final boolean a(yv8 yv8Var) {
        return this.b == yv8Var.b && this.e == yv8Var.e && this.f == yv8Var.f && this.g == yv8Var.g && this.h == yv8Var.h && this.i == yv8Var.i && Objects.equals(this.c, yv8Var.c);
    }

    public final yv8 b(boolean z, boolean z2) {
        long j2;
        long j3;
        int i;
        int i2;
        if (z && z2) {
            return this;
        }
        int i3 = z2 ? this.b : 0;
        x57 x57Var = z ? this.c : null;
        int i4 = z2 ? this.e : 0;
        if (z) {
            long j4 = this.f;
            long j5 = this.g;
            i = this.h;
            i2 = this.i;
            j3 = j5;
            j2 = j4;
        } else {
            j2 = 0;
            j3 = 0;
            i = -1;
            i2 = -1;
        }
        return new yv8(this.a, i3, x57Var, this.d, i4, j2, j3, i, i2);
    }

    public final Bundle c(int i) {
        Bundle bundle = new Bundle();
        int i2 = this.b;
        if (i < 3 || i2 != 0) {
            bundle.putInt(j, i2);
        }
        x57 x57Var = this.c;
        if (x57Var != null) {
            bundle.putBundle(k, x57Var.b(i, false));
        }
        int i3 = this.e;
        if (i < 3 || i3 != 0) {
            bundle.putInt(l, i3);
        }
        long j2 = this.f;
        if (i < 3 || j2 != 0) {
            bundle.putLong(m, j2);
        }
        long j3 = this.g;
        if (i < 3 || j3 != 0) {
            bundle.putLong(n, j3);
        }
        int i4 = this.h;
        if (i4 != -1) {
            bundle.putInt(o, i4);
        }
        int i5 = this.i;
        if (i5 != -1) {
            bundle.putInt(p, i5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yv8.class == obj.getClass()) {
            yv8 yv8Var = (yv8) obj;
            if (a(yv8Var) && Objects.equals(this.a, yv8Var.a) && Objects.equals(this.d, yv8Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.c, this.d, Integer.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(this.i));
    }

    public final String toString() {
        String str = "mediaItem=" + this.b + ", period=" + this.e + ", pos=" + this.f;
        int i = this.h;
        if (i == -1) {
            return str;
        }
        StringBuilder l2 = w50.l(str, ", contentPos=");
        l2.append(this.g);
        l2.append(", adGroup=");
        l2.append(i);
        l2.append(", ad=");
        l2.append(this.i);
        return l2.toString();
    }
}
