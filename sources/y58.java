// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class y58 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ y58(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = fg6.M0(2131747304, null);
                yfc yfcVar = new yfc(2);
                yfcVar.m = M0;
                yfcVar.k = R.raw.passkey;
                arrayList.add(yfcVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    TL_account.Passkey passkey = (TL_account.Passkey) arrayList2.get(i);
                    os7 os7Var = new os7(passkeysActivity, (byte) 7);
                    int i2 = a68.b;
                    yfc L = yfc.L(a68.class);
                    L.H = passkey;
                    L.E = os7Var;
                    arrayList.add(L);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().n4.H.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    yfc c = yfc.c(-1, R.drawable.menu_passkey_add, fg6.M0(2131747325, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(yfc.D(ul.F2(ul.P2(fg6.M0(2131747310, null), -1, 0, new k58(passkeysActivity, (byte) 1), null), true)));
                break;
            default:
                passkeysActivity.b0((TL_account.Passkey) obj, (String) obj2);
                break;
        }
    }
}
