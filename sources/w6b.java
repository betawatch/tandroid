// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class w6b extends td9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = spc.a;
        d = "1";
        e = "2";
    }

    public w6b(int i, float f) {
        boolean z = false;
        vaf.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        vaf.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // td9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // td9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(td9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w6b)) {
            return false;
        }
        w6b w6bVar = (w6b) obj;
        return this.b == w6bVar.b && this.c == w6bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public w6b(int i) {
        vaf.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
