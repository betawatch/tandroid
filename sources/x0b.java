// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class x0b extends b89 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = gic.a;
        d = "1";
        e = "2";
    }

    public x0b(int i, float f) {
        boolean z = false;
        v2f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        v2f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // b89
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // b89
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(b89.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x0b)) {
            return false;
        }
        x0b x0bVar = (x0b) obj;
        return this.b == x0bVar.b && this.c == x0bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public x0b(int i) {
        v2f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
