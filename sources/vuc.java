// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
