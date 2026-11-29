// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class x07 implements j17, k17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p17 b;
    public final /* synthetic */ int c;

    public /* synthetic */ x07(p17 p17Var, int i, byte b) {
        this.a = b;
        this.b = p17Var;
        this.c = i;
    }

    @Override // k17
    public final void b(zi8 zi8Var, uy6 uy6Var, List list) {
        byte b = this.a;
        int i = this.c;
        p17 p17Var = this.b;
        switch (b) {
            case 1:
                zi8Var.Z(p17Var.f(uy6Var, zi8Var, i), list);
                break;
            case 2:
                if (list.size() != 1) {
                    zi8Var.r0(list, p17Var.f(uy6Var, zi8Var, i), p17Var.f(uy6Var, zi8Var, i + 1));
                    break;
                } else {
                    zi8Var.A0(p17Var.f(uy6Var, zi8Var, i), (dv6) list.get(0));
                    break;
                }
            default:
                zi8Var.Z(p17Var.f(uy6Var, zi8Var, i), list);
                break;
        }
    }

    @Override // j17
    public final void f(zi8 zi8Var, uy6 uy6Var) {
        byte b = this.a;
        int i = this.c;
        p17 p17Var = this.b;
        switch (b) {
            case 0:
                zi8Var.W(p17Var.f(uy6Var, zi8Var, i));
                break;
            default:
                zi8Var.O(p17Var.f(uy6Var, zi8Var, i));
                break;
        }
    }
}
