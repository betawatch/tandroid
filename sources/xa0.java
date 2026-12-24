// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xa0 extends p43 {
    public final Context a;
    public final zl2 b;
    public final zl2 c;
    public final String d;

    public xa0(Context context, zl2 zl2Var, zl2 zl2Var2, String str) {
        if (context == null) {
            hed.e("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (zl2Var == null) {
            hed.e("Null wallClock");
            throw null;
        }
        this.b = zl2Var;
        if (zl2Var2 == null) {
            hed.e("Null monotonicClock");
            throw null;
        }
        this.c = zl2Var2;
        if (str != null) {
            this.d = str;
        } else {
            hed.e("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p43) {
            xa0 xa0Var = (xa0) ((p43) obj);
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
