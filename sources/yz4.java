// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j05 b;

    public /* synthetic */ yz4(j05 j05Var, byte b) {
        this.a = b;
        this.b = j05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j05 j05Var = this.b;
        switch (b) {
            case 0:
                String str = j05Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    j05Var.h2 = ConnectionsManager.getInstance(j05Var.a).sendRequest(tL_contacts_search, new py3(j05Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                j05Var.dismiss();
                break;
            case 2:
                j05Var.e2.O(false);
                break;
            default:
                e eVar = j05Var.n1;
                if (eVar != null) {
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), yg0Var);
                    break;
                }
                break;
        }
    }
}
