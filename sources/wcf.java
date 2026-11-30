// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wcf {
    public final tcf a;
    public final Integer b;

    public /* synthetic */ wcf(ylc ylcVar) {
        this.a = (tcf) ylcVar.b;
        this.b = (Integer) ylcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wcf)) {
            return false;
        }
        wcf wcfVar = (wcf) obj;
        return nze.a(this.a, wcfVar.a) && nze.a(this.b, wcfVar.b) && nze.a(null, null) && nze.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
