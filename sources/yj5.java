// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yj5 extends l99 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = wjc.a;
        d = "1";
        e = "2";
    }

    public yj5() {
        this.b = false;
        this.c = false;
    }

    @Override // l99
    public final boolean b() {
        return this.b;
    }

    @Override // l99
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(l99.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yj5)) {
            return false;
        }
        yj5 yj5Var = (yj5) obj;
        return this.c == yj5Var.c && this.b == yj5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public yj5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
