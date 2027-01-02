// default package

import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc2 implements te, dd7, bg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd2 b;

    public /* synthetic */ yc2(hd2 hd2Var, byte b) {
        this.a = b;
        this.b = hd2Var;
    }

    @Override // dd7
    public final boolean c(bvb bvbVar) {
        byte b = this.a;
        hd2 hd2Var = this.b;
        switch (b) {
            case 2:
                hd2Var.y0(false);
                return true;
            case 3:
                hd2Var.y0(false);
                return true;
            default:
                return hd2Var.v0(bvbVar);
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        hd2 hd2Var = this.b;
        switch (b) {
            case 0:
                hd2Var.w0(true);
                break;
            case 1:
                hd2 hd2Var2 = this.b;
                hd2Var2.y0(true);
                ad2 ad2Var = new ad2(hd2Var2, b2);
                if (!hd2Var2.O && !hd2Var2.P) {
                    hd2Var2.getMessagesController().k(hd2Var2.x.id, hd2Var2.w, hd2Var2.c1, hd2Var2, true, ad2Var, new yc2(hd2Var2, (byte) 3));
                    break;
                } else {
                    hd2Var2.getMessagesController().i5(hd2Var2.x.id, hd2Var2.w, hd2Var2.O ? hd2Var2.Q : hd2.k0(false), hd2Var2.W, false, hd2Var2, hd2Var2.d1, hd2Var2.O, hd2Var2.c1, ad2Var, new yc2(hd2Var2, (byte) 2));
                    break;
                }
            case 2:
            case 3:
            default:
                hd2Var.getClass();
                hd2Var.presentFragment(new mef(6, null));
                break;
            case 4:
                hd2Var.finishFragment();
                break;
            case 5:
                hd2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                i72 i72Var = new i72(hd2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.c0 = (byte) 0;
                twoStepVerificationActivity.e0 = i72Var;
                hd2Var.presentFragment(twoStepVerificationActivity);
                break;
        }
    }

    @Override // bg7
    public final void run(long j) {
        this.b.u0(j);
    }
}
