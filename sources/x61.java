// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x61 extends q48 implements Serializable {
    public final hx4 a;
    public final q48 b;

    public x61(hx4 hx4Var, q48 q48Var) {
        this.a = hx4Var;
        this.b = q48Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        hx4 hx4Var = this.a;
        return this.b.compare(hx4Var.apply(obj), hx4Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x61)) {
            return false;
        }
        x61 x61Var = (x61) obj;
        return this.a.equals(x61Var.a) && this.b.equals(x61Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
