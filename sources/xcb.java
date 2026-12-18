// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xcb extends ti9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = ovc.a;
        d = "1";
        e = "2";
    }

    public xcb(int i, float f) {
        boolean z = false;
        nif.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        nif.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // ti9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // ti9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ti9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xcb)) {
            return false;
        }
        xcb xcbVar = (xcb) obj;
        return this.b == xcbVar.b && this.c == xcbVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public xcb(int i) {
        nif.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
