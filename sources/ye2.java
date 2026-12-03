// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye2 implements nd, mg7, jj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf2 b;

    public /* synthetic */ ye2(hf2 hf2Var, byte b) {
        this.a = b;
        this.b = hf2Var;
    }

    @Override // mg7
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        hf2 hf2Var = this.b;
        switch (b) {
            case 2:
                hf2Var.q0(false);
                return true;
            case 3:
                hf2Var.q0(false);
                return true;
            default:
                return hf2Var.n0(tL_error);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        hf2 hf2Var = this.b;
        switch (b) {
            case 0:
                hf2Var.o0(true);
                break;
            case 1:
                hf2 hf2Var2 = this.b;
                hf2Var2.q0(true);
                af2 af2Var = new af2(hf2Var2, b2);
                if (!hf2Var2.L && !hf2Var2.M) {
                    hf2Var2.getMessagesController().k(hf2Var2.x.id, hf2Var2.w, hf2Var2.Z0, hf2Var2, true, af2Var, new ye2(hf2Var2, (byte) 3));
                    break;
                } else {
                    hf2Var2.getMessagesController().e5(hf2Var2.x.id, hf2Var2.w, hf2Var2.L ? hf2Var2.N : hf2.e0(false), hf2Var2.T, false, hf2Var2, hf2Var2.a1, hf2Var2.L, hf2Var2.Z0, af2Var, new ye2(hf2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                hf2Var.getClass();
                hf2Var.presentFragment(new pdc(6, null));
                break;
            case 4:
                hf2Var.finishFragment();
                break;
            case 5:
                hf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                f92 f92Var = new f92(hf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = f92Var;
                hf2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // jj7
    public final void run(long j) {
        this.b.m0(j);
    }
}
