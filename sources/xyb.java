// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xyb extends l99 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = wjc.a;
        d = "1";
        e = "2";
    }

    public xyb() {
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
        bundle.putInt(l99.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xyb)) {
            return false;
        }
        xyb xybVar = (xyb) obj;
        return this.c == xybVar.c && this.b == xybVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public xyb(boolean z) {
        this.b = true;
        this.c = z;
    }
}
