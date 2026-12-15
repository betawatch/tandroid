// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z78 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ z78(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = ki6.M0(2131747271, null);
                kic kicVar = new kic(2);
                kicVar.m = M0;
                kicVar.k = R.raw.passkey;
                arrayList.add(kicVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    gc7 gc7Var = new gc7(passkeysActivity, (byte) 10);
                    int i2 = b88.b;
                    kic M = kic.M(b88.class);
                    M.H = passkey;
                    M.E = gc7Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    kic c = kic.c(-1, R.drawable.menu_passkey_add, ki6.M0(2131747292, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(kic.E(bm.G2(bm.Q2(ki6.M0(2131747277, null), -1, 0, new j28(passkeysActivity, (byte) 6), null), true)));
                break;
            default:
                passkeysActivity.c0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
