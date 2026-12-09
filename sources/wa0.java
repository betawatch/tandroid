// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wa0 extends i43 {
    public final Context a;
    public final nl2 b;
    public final nl2 c;
    public final String d;

    public wa0(Context context, nl2 nl2Var, nl2 nl2Var2, String str) {
        if (context == null) {
            c9d.i("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (nl2Var == null) {
            c9d.i("Null wallClock");
            throw null;
        }
        this.b = nl2Var;
        if (nl2Var2 == null) {
            c9d.i("Null monotonicClock");
            throw null;
        }
        this.c = nl2Var2;
        if (str != null) {
            this.d = str;
        } else {
            c9d.i("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i43) {
            wa0 wa0Var = (wa0) ((i43) obj);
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
        return k10.k(sb, this.d, "}");
    }
}
