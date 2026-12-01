// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vi5 extends i79 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = jhc.a;
        d = "1";
        e = "2";
    }

    public vi5() {
        this.b = false;
        this.c = false;
    }

    @Override // i79
    public final boolean b() {
        return this.b;
    }

    @Override // i79
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(i79.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vi5)) {
            return false;
        }
        vi5 vi5Var = (vi5) obj;
        return this.c == vi5Var.c && this.b == vi5Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public vi5(boolean z) {
        this.b = true;
        this.c = z;
    }
}
