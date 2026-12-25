// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vdb extends nj9 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        String str = swc.a;
        d = "1";
        e = "2";
    }

    public vdb(int i, float f) {
        boolean z = false;
        tjf.e("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        tjf.e("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // nj9
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // nj9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(nj9.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vdb)) {
            return false;
        }
        vdb vdbVar = (vdb) obj;
        return this.b == vdbVar.b && this.c == vdbVar.c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), Float.valueOf(this.c));
    }

    public vdb(int i) {
        tjf.e("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
