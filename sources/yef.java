// default package

import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yef {
    public final vef a;
    public final Integer b;

    public /* synthetic */ yef(pib pibVar) {
        this.a = (vef) pibVar.b;
        this.b = (Integer) pibVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yef)) {
            return false;
        }
        yef yefVar = (yef) obj;
        return p1f.a(this.a, yefVar.a) && p1f.a(this.b, yefVar.b) && p1f.a(null, null) && p1f.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
