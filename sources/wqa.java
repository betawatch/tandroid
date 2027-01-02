// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ ku1 c;
    public final /* synthetic */ long d;

    public /* synthetic */ wqa(bta btaVar, ku1 ku1Var, long j, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = ku1Var;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ku1 ku1Var = this.c;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                w31 I = d41.b0(ku1Var).I(R.raw.forward, md6.M0(2131749763, null), pm.X2(md6.a0(null, null, 2131749764, btaVar.s1(), pth.s(j))));
                I.u = true;
                I.j();
                break;
            default:
                w31 I2 = d41.b0(ku1Var).I(R.raw.forward, md6.M0(2131749763, null), pm.X2(md6.a0(null, null, 2131749764, btaVar.s1(), pth.s(j))));
                I2.u = true;
                I2.j();
                break;
        }
    }
}
