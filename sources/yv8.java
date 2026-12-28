// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv8 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aw8 b;

    public /* synthetic */ yv8(aw8 aw8Var, byte b) {
        this.a = b;
        this.b = aw8Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        gqb gqbVar;
        int i;
        int i2;
        byte b = this.a;
        aw8 aw8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = aw8Var.d;
                privacyControlActivity.Q = ((Integer) obj).intValue();
                nm.Z3(privacyControlActivity.o0, privacyControlActivity.c);
                privacyControlActivity.W0();
                break;
            default:
                gqb gqbVar2 = (gqb) obj;
                ymd ymdVar = new ymd();
                ymdVar.birthday = gqbVar2;
                PrivacyControlActivity privacyControlActivity2 = aw8Var.d;
                rzc c2 = privacyControlActivity2.getMessagesController().c2(privacyControlActivity2.getUserConfig().e());
                if (c2 != null) {
                    gqbVar = c2.birthday;
                    c2.flags2 |= 32;
                    c2.birthday = gqbVar2;
                    privacyControlActivity2.getMessagesStorage().q2(c2, false);
                } else {
                    gqbVar = null;
                }
                privacyControlActivity2.getMessagesController().n2();
                privacyControlActivity2.getConnectionsManager().sendRequest(ymdVar, new zv8(aw8Var, c2, gqbVar, (byte) 0), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                gj7.w1(i).C4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                yv7.f(i2).k(yv7.p5, new Object[0]);
                privacyControlActivity2.Y0(true);
                break;
        }
    }
}
