// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xa0 extends t43 {
    public final Context a;
    public final zl2 b;
    public final zl2 c;
    public final String d;

    public xa0(Context context, zl2 zl2Var, zl2 zl2Var2, String str) {
        if (context == null) {
            zad.f("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (zl2Var == null) {
            zad.f("Null wallClock");
            throw null;
        }
        this.b = zl2Var;
        if (zl2Var2 == null) {
            zad.f("Null monotonicClock");
            throw null;
        }
        this.c = zl2Var2;
        if (str != null) {
            this.d = str;
        } else {
            zad.f("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t43) {
            xa0 xa0Var = (xa0) ((t43) obj);
            if (this.a.equals(xa0Var.a) && this.b.equals(xa0Var.b) && this.c.equals(xa0Var.c) && this.d.equals(xa0Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return o40.l(sb, this.d, "}");
    }
}
