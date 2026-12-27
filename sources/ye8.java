// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye8 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ ye8(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = oo6.M0(2131747194, null);
                zae zaeVar = new zae(2);
                zaeVar.m = M0;
                zaeVar.k = R.raw.passkey;
                arrayList.add(zaeVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    e5c e5cVar = (e5c) arrayList2.get(i);
                    nw6 nw6Var = new nw6(passkeysActivity, (byte) 13);
                    int i2 = ze8.b;
                    zae M = zae.M(ze8.class);
                    M.H = e5cVar;
                    M.E = nw6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.L.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    zae c = zae.c(-1, R.drawable.menu_passkey_add, oo6.M0(2131747215, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(zae.E(an.I2(an.S2(oo6.M0(2131747200, null), -1, 0, new e28(passkeysActivity, (byte) 13), null), true)));
                break;
            default:
                passkeysActivity.j0((e5c) obj, (String) obj2);
                break;
        }
    }
}
