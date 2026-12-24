// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBirthday;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x75 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g85 b;

    public /* synthetic */ x75(g85 g85Var, byte b) {
        this.a = b;
        this.b = g85Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        g85 g85Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                g85Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = g85Var.g2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday2;
                TLRPC.UserFull b2 = pq7.v1(g85Var.a).b2(hwc.h(g85Var.a).e());
                if (b2 != null) {
                    tL_birthday = b2.birthday;
                    b2.flags2 |= 32;
                    b2.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(g85Var.a).sendRequest(tLMethod_account_updateBirthday, new eq0((Object) g85Var, (Object) b2, (Object) tL_birthday, (byte) 27), 1024);
                pq7.v1(g85Var.a).m2();
                pq7.v1(g85Var.a).A4(0L, "BIRTHDAY_SETUP");
                j38.f(g85Var.a).k(j38.u1, new Object[0]);
                g85Var.h2.O(true);
                break;
        }
    }
}
