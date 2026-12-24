// default package

import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class w9f {
    public final m9f a;
    public final Integer b;

    public /* synthetic */ w9f(awb awbVar) {
        this.a = (m9f) awbVar.b;
        this.b = (Integer) awbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w9f)) {
            return false;
        }
        w9f w9fVar = (w9f) obj;
        return p9f.a(this.a, w9fVar.a) && p9f.a(this.b, w9fVar.b) && p9f.a(null, null) && p9f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
