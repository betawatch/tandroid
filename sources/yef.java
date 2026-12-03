// default package

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yef {
    public final vef a;
    public final Integer b;

    public /* synthetic */ yef(qib qibVar) {
        this.a = (vef) qibVar.b;
        this.b = (Integer) qibVar.c;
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
