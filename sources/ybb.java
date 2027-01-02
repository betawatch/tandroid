// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ybb {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ ybb(f20 f20Var) {
        this.a = f20Var.a;
        this.b = f20Var.b;
        this.c = f20Var.c;
    }

    public final mpi a() {
        ll2 ll2Var = new ll2((byte) 27, false);
        Boolean bool = Boolean.FALSE;
        ll2Var.b = bool;
        ll2Var.c = Boolean.valueOf(this.a);
        ll2Var.d = Boolean.valueOf(this.b);
        ll2Var.e = bool;
        ll2Var.f = Boolean.valueOf(this.c);
        return new mpi(ll2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ybb)) {
            return false;
        }
        ybb ybbVar = (ybb) obj;
        return this.a == ybbVar.a && this.b == ybbVar.b && this.c == ybbVar.c && y5i.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
