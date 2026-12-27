// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y0h {
    public final o0h a;
    public final Integer b;

    public /* synthetic */ y0h(y4b y4bVar) {
        this.a = (o0h) y4bVar.b;
        this.b = (Integer) y4bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y0h)) {
            return false;
        }
        y0h y0hVar = (y0h) obj;
        return m1h.a(this.a, y0hVar.a) && m1h.a(this.b, y0hVar.b) && m1h.a(null, null) && m1h.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
