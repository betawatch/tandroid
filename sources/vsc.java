// default package

import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vsc implements wn {
    public final byte a;

    public vsc(d00 d00Var) {
        this.a = d00Var.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vsc) || !nze.a(Integer.valueOf(this.a), Integer.valueOf(((vsc) obj).a)) || !nze.a(1, 1) || !nze.a(null, null)) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        return nze.a(bool, bool);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
