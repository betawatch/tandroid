// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k05 b;

    public /* synthetic */ zz4(k05 k05Var, byte b) {
        this.a = b;
        this.b = k05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k05 k05Var = this.b;
        switch (b) {
            case 0:
                String str = k05Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    k05Var.h2 = ConnectionsManager.getInstance(k05Var.a).sendRequest(tL_contacts_search, new py3(k05Var, str, (byte) 8));
                    break;
                }
                break;
            case 1:
                k05Var.dismiss();
                break;
            case 2:
                k05Var.e2.O(false);
                break;
            default:
                e eVar = k05Var.n1;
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
