// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class x4b extends rb9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = gmc.a;
        d = "1";
        e = "2";
    }

    public x4b(int i, float f) {
        boolean z = false;
        a7f.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        a7f.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // rb9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // rb9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(rb9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x4b)) {
            return false;
        }
        x4b x4bVar = (x4b) obj;
        return this.b == x4bVar.b && this.c == x4bVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public x4b(int i) {
        a7f.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
