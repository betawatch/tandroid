// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vdf {
    public final gq a;
    public final ig4 b;

    public /* synthetic */ vdf(gq gqVar, ig4 ig4Var) {
        this.a = gqVar;
        this.b = ig4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vdf)) {
            return false;
        }
        vdf vdfVar = (vdf) obj;
        return a3h.a(this.a, vdfVar.a) && a3h.a(this.b, vdfVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        us4 us4Var = new us4(this);
        us4Var.d(this.a, "key");
        us4Var.d(this.b, "feature");
        return us4Var.toString();
    }
}
