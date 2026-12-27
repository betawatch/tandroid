// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zwb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ zwb(a30 a30Var) {
        this.a = a30Var.a;
        this.b = a30Var.b;
        this.c = a30Var.c;
    }

    public final rmh a() {
        iq2 iq2Var = new iq2((byte) 24, false);
        Boolean bool = Boolean.FALSE;
        iq2Var.b = bool;
        iq2Var.c = Boolean.valueOf(this.a);
        iq2Var.d = Boolean.valueOf(this.b);
        iq2Var.e = bool;
        iq2Var.f = Boolean.valueOf(this.c);
        return new rmh(iq2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zwb)) {
            return false;
        }
        zwb zwbVar = (zwb) obj;
        return this.a == zwbVar.a && this.b == zwbVar.b && this.c == zwbVar.c && m1h.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
