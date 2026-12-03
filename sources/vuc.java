// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vuc implements jo {
    public final byte a;

    public vuc(b10 b10Var) {
        this.a = b10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vuc) || !q1f.a(Integer.valueOf(this.a), Integer.valueOf(((vuc) obj).a)) || !q1f.a(1, 1) || !q1f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return q1f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
