// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class x27 implements j37, k37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p37 b;
    public final /* synthetic */ int c;

    public /* synthetic */ x27(p37 p37Var, int i, byte b) {
        this.a = b;
        this.b = p37Var;
        this.c = i;
    }

    @Override // k37
    public final void c(ul8 ul8Var, u07 u07Var, List list) {
        byte b = this.a;
        int i = this.c;
        p37 p37Var = this.b;
        switch (b) {
            case 1:
                ul8Var.Z(p37Var.f(u07Var, ul8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    ul8Var.r0(list, p37Var.f(u07Var, ul8Var, i), p37Var.f(u07Var, ul8Var, i + 1));
                    break;
                } else {
                    ul8Var.A0(p37Var.f(u07Var, ul8Var, i), (cx6) list.get(0));
                    break;
                }
            default:
                ul8Var.Z(p37Var.f(u07Var, ul8Var, i), list);
                break;
        }
    }

    @Override // j37
    public final void e(ul8 ul8Var, u07 u07Var) {
        byte b = this.a;
        int i = this.c;
        p37 p37Var = this.b;
        switch (b) {
            case 0:
                ul8Var.W(p37Var.f(u07Var, ul8Var, i));
                break;
            default:
                ul8Var.O(p37Var.f(u07Var, ul8Var, i));
                break;
        }
    }
}
