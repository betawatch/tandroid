// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class y90 extends e33 {
    public final Context a;
    public final rk2 b;
    public final rk2 c;
    public final String d;

    public y90(Context context, rk2 rk2Var, rk2 rk2Var2, String str) {
        if (context == null) {
            u5d.j("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (rk2Var == null) {
            u5d.j("Null wallClock");
            throw null;
        }
        this.b = rk2Var;
        if (rk2Var2 == null) {
            u5d.j("Null monotonicClock");
            throw null;
        }
        this.c = rk2Var2;
        if (str != null) {
            this.d = str;
        } else {
            u5d.j("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e33) {
            y90 y90Var = (y90) ((e33) obj);
            if (this.a.equals(y90Var.a) && this.b.equals(y90Var.b) && this.c.equals(y90Var.c) && this.d.equals(y90Var.d)) {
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
        return m00.k(sb, this.d, "}");
    }
}
