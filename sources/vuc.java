// default package

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class vuc implements ko {
    public final byte a;

    public vuc(c10 c10Var) {
        this.a = c10Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vuc) || !p1f.a(Integer.valueOf(this.a), Integer.valueOf(((vuc) obj).a)) || !p1f.a(1, 1) || !p1f.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return p1f.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
