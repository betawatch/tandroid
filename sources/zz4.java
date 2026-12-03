// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz4 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j05 b;

    public /* synthetic */ zz4(j05 j05Var, byte b) {
        this.a = b;
        this.b = j05Var;
    }

    @Override // pic
    public final void a(Object obj) {
        TL_account.TL_birthday tL_birthday;
        byte b = this.a;
        j05 j05Var = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                j05Var.dismiss();
                break;
            case 1:
                ArrayList arrayList = j05Var.d2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                break;
            default:
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) obj;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday2;
                TLRPC.UserFull Y1 = yg7.s1(j05Var.a).Y1(xgc.h(j05Var.a).e());
                if (Y1 != null) {
                    tL_birthday = Y1.birthday;
                    Y1.flags2 |= 32;
                    Y1.birthday = tL_birthday2;
                } else {
                    tL_birthday = null;
                }
                ConnectionsManager.getInstance(j05Var.a).sendRequest(updatebirthday, new co0((Object) j05Var, (Object) Y1, (Object) tL_birthday, (byte) 27), 1024);
                yg7.s1(j05Var.a).j2();
                yg7.s1(j05Var.a).u4(0L, "BIRTHDAY_SETUP");
                ds7.f(j05Var.a).k(ds7.s1, new Object[0]);
                j05Var.e2.O(true);
                break;
        }
    }
}
