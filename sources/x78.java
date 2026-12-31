// default package

import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;
    public final /* synthetic */ jxb c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ x78(m mVar, jxb jxbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mVar;
        this.c = jxbVar;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        jxb jxbVar = this.c;
        m mVar = this.b;
        switch (b) {
            case 0:
                mVar.i0 = false;
                if (jxbVar == null) {
                    led ledVar = (led) tLObject;
                    mVar.e0 = ledVar;
                    byte b2 = 1;
                    if (!TwoStepVerificationActivity.i0(ledVar, false)) {
                        sk.u0(mVar.getParentActivity(), rf6.M0(2131743233, null), true);
                        break;
                    } else {
                        hqd hqdVar = mVar.G0;
                        if (hqdVar != null && mVar.e0.has_password) {
                            hqdVar.password_missing = false;
                            hqdVar.can_save_credentials = true;
                            mVar.Y0();
                        }
                        TwoStepVerificationActivity.m0(mVar.e0);
                        m mVar2 = mVar.j0;
                        if (mVar2 != null) {
                            mVar2.Q0(mVar.e0);
                        }
                        if (!mVar.e0.has_password && mVar.h0 == null) {
                            r78 r78Var = new r78(mVar, b2);
                            mVar.h0 = r78Var;
                            pm.i3(r78Var, 5000L);
                            break;
                        }
                    }
                }
                break;
            default:
                mVar.D0(jxbVar, tLObject);
                break;
        }
    }
}
