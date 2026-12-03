// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
