// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class y0g {
    public final s4h a;
    public final Boolean b;
    public final d9h c;

    public /* synthetic */ y0g(nof nofVar) {
        this.a = (s4h) nofVar.b;
        this.b = (Boolean) nofVar.c;
        this.c = (d9h) nofVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y0g)) {
            return false;
        }
        y0g y0gVar = (y0g) obj;
        return a3h.a(this.a, y0gVar.a) && a3h.a(this.b, y0gVar.b) && a3h.a(null, null) && a3h.a(this.c, y0gVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
