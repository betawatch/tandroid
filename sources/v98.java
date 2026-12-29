// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class v98 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ v98(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = fj6.M0(2131747161, null);
                v6f v6fVar = new v6f(2);
                v6fVar.m = M0;
                v6fVar.k = R.raw.passkey;
                arrayList.add(v6fVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    mkc mkcVar = (mkc) arrayList2.get(i);
                    cr6 cr6Var = new cr6(passkeysActivity, (byte) 13);
                    int i2 = w98.b;
                    v6f M = v6f.M(w98.class);
                    M.H = mkcVar;
                    M.E = cr6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.M.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    v6f c = v6f.c(-1, R.drawable.menu_passkey_add, fj6.M0(2131747182, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(v6f.E(nm.I2(nm.S2(fj6.M0(2131747167, null), -1, 0, new kv7(passkeysActivity, (byte) 17), null), true)));
                break;
            default:
                passkeysActivity.j0((mkc) obj, (String) obj2);
                break;
        }
    }
}
