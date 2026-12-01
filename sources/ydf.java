// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ydf {
    public final vdf a;
    public final Integer b;

    public /* synthetic */ ydf(pob pobVar) {
        this.a = (vdf) pobVar.b;
        this.b = (Integer) pobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ydf)) {
            return false;
        }
        ydf ydfVar = (ydf) obj;
        return r0f.a(this.a, ydfVar.a) && r0f.a(this.b, ydfVar.b) && r0f.a(null, null) && r0f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
