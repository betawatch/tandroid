// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xh5 extends g69 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = egc.a;
        d = "1";
        e = "2";
    }

    public xh5() {
        this.b = false;
        this.c = false;
    }

    @Override // g69
    public final boolean b() {
        return this.b;
    }

    @Override // g69
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(g69.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xh5)) {
            return false;
        }
        xh5 xh5Var = (xh5) obj;
        return this.c == xh5Var.c && this.b == xh5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public xh5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
