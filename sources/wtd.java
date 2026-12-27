// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wtd extends ij9 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        String str = ufe.a;
        d = "1";
        e = "2";
    }

    public wtd() {
        this.b = false;
        this.c = false;
    }

    @Override // ij9
    public final boolean b() {
        return this.b;
    }

    @Override // ij9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ij9.a, 3);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wtd)) {
            return false;
        }
        wtd wtdVar = (wtd) obj;
        return this.c == wtdVar.c && this.b == wtdVar.b;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
    }

    public wtd(boolean z) {
        this.b = true;
        this.c = z;
    }
}
