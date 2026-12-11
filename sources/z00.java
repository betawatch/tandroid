// default package

import android.os.Build;
import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z00 {
    public static final z00 d;
    public final int a;
    public final int b;
    public final nu5 c;

    static {
        z00 z00Var;
        if (Build.VERSION.SDK_INT >= 33) {
            mu5 mu5Var = new mu5(4);
            for (int i = 1; i <= 10; i++) {
                mu5Var.c(Integer.valueOf(nkc.t(i)));
            }
            z00Var = new z00(2, mu5Var.g());
        } else {
            z00Var = new z00(2, 10);
        }
        d = z00Var;
    }

    public z00(int i, Set set) {
        this.a = i;
        nu5 q = nu5.q(set);
        this.c = q;
        bic it = q.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 = Math.max(i2, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z00)) {
            return false;
        }
        z00 z00Var = (z00) obj;
        return this.a == z00Var.a && this.b == z00Var.b && Objects.equals(this.c, z00Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        nu5 nu5Var = this.c;
        return i + (nu5Var == null ? 0 : nu5Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public z00(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
