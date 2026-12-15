// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w78 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ w78(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // qmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = hi6.M0(2131747271, null);
                gic gicVar = new gic(2);
                gicVar.m = M0;
                gicVar.k = R.raw.passkey;
                arrayList.add(gicVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    dc7 dc7Var = new dc7(passkeysActivity, (byte) 10);
                    int i2 = y78.b;
                    gic M = gic.M(y78.class);
                    M.H = passkey;
                    M.E = dc7Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    gic c = gic.c(-1, R.drawable.menu_passkey_add, hi6.M0(2131747292, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(gic.E(bm.G2(bm.Q2(hi6.M0(2131747277, null), -1, 0, new i38(passkeysActivity, (byte) 5), null), true)));
                break;
            default:
                passkeysActivity.c0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
