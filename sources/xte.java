// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xte implements wp {
    public final byte a;

    public xte(o20 o20Var) {
        this.a = o20Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xte) || !m1h.a(Integer.valueOf(this.a), Integer.valueOf(((xte) obj).a)) || !m1h.a(1, 1) || !m1h.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return m1h.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
