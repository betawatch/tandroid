// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ytc implements vn {
    public final byte a;

    public ytc(o00 o00Var) {
        this.a = o00Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ytc) || !r0f.a(Integer.valueOf(this.a), Integer.valueOf(((ytc) obj).a)) || !r0f.a(1, 1) || !r0f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return r0f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
