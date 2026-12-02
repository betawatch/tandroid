// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe2 implements md, lg7, jj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf2 b;

    public /* synthetic */ xe2(gf2 gf2Var, byte b) {
        this.a = b;
        this.b = gf2Var;
    }

    @Override // lg7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        gf2 gf2Var = this.b;
        switch (b) {
            case 2:
                gf2Var.q0(false);
                return true;
            case 3:
                gf2Var.q0(false);
                return true;
            default:
                return gf2Var.n0(tL_error);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        gf2 gf2Var = this.b;
        switch (b) {
            case 0:
                gf2Var.o0(true);
                break;
            case 1:
                gf2 gf2Var2 = this.b;
                gf2Var2.q0(true);
                ze2 ze2Var = new ze2(gf2Var2, b2);
                if (!gf2Var2.L && !gf2Var2.M) {
                    gf2Var2.getMessagesController().k(gf2Var2.x.id, gf2Var2.w, gf2Var2.Z0, gf2Var2, true, ze2Var, new xe2(gf2Var2, (byte) 3));
                    break;
                } else {
                    gf2Var2.getMessagesController().c5(gf2Var2.x.id, gf2Var2.w, gf2Var2.L ? gf2Var2.N : gf2.e0(false), gf2Var2.T, false, gf2Var2, gf2Var2.a1, gf2Var2.L, gf2Var2.Z0, ze2Var, new xe2(gf2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                gf2Var.getClass();
                gf2Var.presentFragment(new pdc(6, null));
                break;
            case 4:
                gf2Var.finishFragment();
                break;
            case 5:
                gf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                e92 e92Var = new e92(gf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = e92Var;
                gf2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // jj7
    public final void run(long j) {
        this.b.m0(j);
    }
}
