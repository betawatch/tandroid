// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wa0 extends g43 {
    public final Context a;
    public final nl2 b;
    public final nl2 c;
    public final String d;

    public wa0(Context context, nl2 nl2Var, nl2 nl2Var2, String str) {
        if (context == null) {
            t8d.i("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (nl2Var == null) {
            t8d.i("Null wallClock");
            throw null;
        }
        this.b = nl2Var;
        if (nl2Var2 == null) {
            t8d.i("Null monotonicClock");
            throw null;
        }
        this.c = nl2Var2;
        if (str != null) {
            this.d = str;
        } else {
            t8d.i("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g43) {
            wa0 wa0Var = (wa0) ((g43) obj);
            if (this.a.equals(wa0Var.a) && this.b.equals(wa0Var.b) && this.c.equals(wa0Var.c) && this.d.equals(wa0Var.d)) {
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
        return j10.k(sb, this.d, "}");
    }
}
