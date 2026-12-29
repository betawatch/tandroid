// default package

import android.os.Bundle;
import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zg8 extends ad9 {
    public static final String c;
    public final float b;

    static {
        String str = lbf.a;
        c = "1";
    }

    public zg8(float f) {
        wyh.e("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }

    @Override // ad9
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // ad9
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(ad9.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zg8) {
            return this.b == ((zg8) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(this.b));
    }

    public zg8() {
        this.b = -1.0f;
    }
}
