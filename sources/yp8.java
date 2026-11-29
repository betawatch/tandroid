// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp8 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp8 b;

    public /* synthetic */ yp8(zp8 zp8Var, byte b) {
        this.a = b;
        this.b = zp8Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        int i;
        int i2;
        byte b = this.a;
        zp8 zp8Var = this.b;
        switch (b) {
            case 0:
                PrivacyControlActivity privacyControlActivity = zp8Var.d;
                privacyControlActivity.N = ((Integer) obj).intValue();
                hm.U3(privacyControlActivity.l0, privacyControlActivity.c);
                privacyControlActivity.O0();
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                PrivacyControlActivity privacyControlActivity2 = zp8Var.d;
                TLRPC.UserFull Z1 = privacyControlActivity2.getMessagesController().Z1(privacyControlActivity2.getUserConfig().e());
                if (Z1 != null) {
                    tL_birthday = Z1.birthday;
                    Z1.flags2 |= 32;
                    Z1.birthday = tL_birthday2;
                    privacyControlActivity2.getMessagesStorage().l2(Z1, false);
                } else {
                    tL_birthday = null;
                }
                privacyControlActivity2.getMessagesController().k2();
                privacyControlActivity2.getConnectionsManager().sendRequest(updatebirthday, new e85(zp8Var, Z1, tL_birthday, (byte) 29), 1024);
                i = ((e) privacyControlActivity2).currentAccount;
                ye7.t1(i).w4(0L, "BIRTHDAY_SETUP");
                i2 = ((e) privacyControlActivity2).currentAccount;
                op7.f(i2).k(op7.j5, new Object[0]);
                privacyControlActivity2.Q0(true);
                break;
        }
    }
}
