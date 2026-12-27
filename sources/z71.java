// default package

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z71 extends s98 implements Serializable {
    public final f15 a;
    public final s98 b;

    public z71(f15 f15Var, s98 s98Var) {
        this.a = f15Var;
        this.b = s98Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        f15 f15Var = this.a;
        return this.b.compare(f15Var.apply(obj), f15Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z71)) {
            return false;
        }
        z71 z71Var = (z71) obj;
        return this.a.equals(z71Var.a) && this.b.equals(z71Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
