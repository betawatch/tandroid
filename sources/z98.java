// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class z98 extends g69 {
    public static final String c;
    public final float b;

    static {
        String str = egc.a;
        c = "1";
    }

    public z98(float f) {
        u0f.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // g69
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // g69
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(g69.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z98) {
            return this.b == ((z98) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public z98() {
        this.b = -1.0f;
    }
}
