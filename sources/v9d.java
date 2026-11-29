// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v9d {
    public final hp a;
    public final da4 b;

    public /* synthetic */ v9d(hp hpVar, da4 da4Var) {
        this.a = hpVar;
        this.b = da4Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v9d)) {
            return false;
        }
        v9d v9dVar = (v9d) obj;
        return fye.a(this.a, v9dVar.a) && fye.a(this.b, v9dVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        do4 do4Var = new do4(this);
        do4Var.a(this.a, "key");
        do4Var.a(this.b, "feature");
        return do4Var.toString();
    }
}
