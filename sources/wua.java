// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class wua implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TwoStepVerificationActivity d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ jxb f;

    public /* synthetic */ wua(zxa zxaVar, jxb jxbVar, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = zxaVar;
        this.f = jxbVar;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jxb jxbVar = this.f;
        boolean z = this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        TLObject tLObject = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                if (jxbVar == null && twoStepVerificationActivity != null) {
                    led ledVar = (led) tLObject;
                    twoStepVerificationActivity.H = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    t0c l0 = twoStepVerificationActivity.l0();
                    bxd bxdVar = new bxd();
                    bxdVar.password = l0;
                    bxdVar.period = 600;
                    ConnectionsManager.getInstance(zxaVar.a).sendRequest(bxdVar, new oua(zxaVar, twoStepVerificationActivity, z, (byte) 1));
                    break;
                } else {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.A0();
                    }
                    j41.d0(jxbVar != null ? jxbVar.text : "NULL_ERROR");
                    break;
                }
            default:
                if (!(tLObject instanceof lfd)) {
                    zxaVar.Q1(jxbVar, twoStepVerificationActivity, z);
                    break;
                } else {
                    lfd lfdVar = (lfd) tLObject;
                    zhf.h(zxaVar.a).y = lfdVar;
                    zhf.h(zxaVar.a).u(false);
                    zxaVar.D1(lfdVar.tmp_password, twoStepVerificationActivity, z, null);
                    break;
                }
        }
    }

    public /* synthetic */ wua(zxa zxaVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, jxb jxbVar) {
        this.b = zxaVar;
        this.c = tLObject;
        this.d = twoStepVerificationActivity;
        this.e = z;
        this.f = jxbVar;
    }
}
