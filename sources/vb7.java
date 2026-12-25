// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class vb7 implements hc7, ic7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vb7(nc7 nc7Var, int i, byte b) {
        this.a = b;
        this.b = nc7Var;
        this.c = i;
    }

    @Override // ic7
    public final void a(pw8 pw8Var, s97 s97Var, List list) {
        byte b = this.a;
        int i = this.c;
        nc7 nc7Var = this.b;
        switch (b) {
            case 1:
                pw8Var.Z(nc7Var.f(s97Var, pw8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    pw8Var.r0(list, nc7Var.f(s97Var, pw8Var, i), nc7Var.f(s97Var, pw8Var, i + 1));
                    break;
                } else {
                    pw8Var.A0(nc7Var.f(s97Var, pw8Var, i), (d67) list.get(0));
                    break;
                }
            default:
                pw8Var.Z(nc7Var.f(s97Var, pw8Var, i), list);
                break;
        }
    }

    @Override // hc7
    public final void f(pw8 pw8Var, s97 s97Var) {
        byte b = this.a;
        int i = this.c;
        nc7 nc7Var = this.b;
        switch (b) {
            case 0:
                pw8Var.W(nc7Var.f(s97Var, pw8Var, i));
                break;
            default:
                pw8Var.O(nc7Var.f(s97Var, pw8Var, i));
                break;
        }
    }
}
