// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y91 extends a91 {
    public final /* synthetic */ z91 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y91(z91 z91Var, Context context) {
        super(context, 11, a91.d0, 0, a91.e0);
        this.i0 = z91Var;
    }

    @Override // a91
    public final void c(int i, boolean z) {
        ba1 ba1Var = (ba1) this.i0.f;
        if (!z) {
            ba1Var.b.u1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < ba1Var.j0.size()) {
                w91 w91Var = (w91) ba1Var.j0.get(i3);
                if (w91Var != null && w91Var.a == 11 && w91Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            ba1Var.b.l1(new vf(i2, (byte) 3), 0, true);
        } else {
            ba1Var.b.u1();
        }
    }
}
