// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf8 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasskeysActivity b;

    public /* synthetic */ yf8(PasskeysActivity passkeysActivity, byte b) {
        this.a = b;
        this.b = passkeysActivity;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        PasskeysActivity passkeysActivity = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = passkeysActivity.b;
                passkeysActivity.addPasskeyRow = -1;
                String M0 = qo6.M0(2131747194, null);
                lce lceVar = new lce(2);
                lceVar.m = M0;
                lceVar.k = R.raw.passkey;
                arrayList.add(lceVar);
                for (int i = 0; i < arrayList2.size(); i++) {
                    m6c m6cVar = (m6c) arrayList2.get(i);
                    pw6 pw6Var = new pw6(passkeysActivity, (byte) 13);
                    int i2 = zf8.b;
                    lce M = lce.M(zf8.class);
                    M.H = m6cVar;
                    M.E = pw6Var;
                    arrayList.add(M);
                }
                if (arrayList2.size() + 1 <= passkeysActivity.getMessagesController().r4.M.f()) {
                    passkeysActivity.addPasskeyRow = arrayList.size();
                    lce c = lce.c(-1, R.drawable.menu_passkey_add, qo6.M0(2131747215, null));
                    c.r = true;
                    arrayList.add(c);
                }
                arrayList.add(lce.E(an.I2(an.S2(qo6.M0(2131747200, null), -1, 0, new s28(passkeysActivity, (byte) 13), null), true)));
                break;
            default:
                passkeysActivity.j0((m6c) obj, (String) obj2);
                break;
        }
    }
}
