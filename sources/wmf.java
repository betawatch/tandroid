// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wmf {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ wmf(dn2 dn2Var) {
        this.a = (Boolean) dn2Var.b;
        this.b = (Boolean) dn2Var.c;
        this.c = (Boolean) dn2Var.d;
        this.d = (Boolean) dn2Var.e;
        this.e = (Boolean) dn2Var.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wmf)) {
            return false;
        }
        wmf wmfVar = (wmf) obj;
        return s0f.a(this.a, wmfVar.a) && s0f.a(this.b, wmfVar.b) && s0f.a(this.c, wmfVar.c) && s0f.a(this.d, wmfVar.d) && s0f.a(this.e, wmfVar.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
