// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g85 b;

    public /* synthetic */ w75(g85 g85Var, byte b) {
        this.a = b;
        this.b = g85Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g85 g85Var = this.b;
        switch (b) {
            case 0:
                String str = g85Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.q = str;
                    tLMethod_contacts_search.limit = 50;
                    g85Var.k2 = ConnectionsManager.getInstance(g85Var.a).sendRequest(tLMethod_contacts_search, new q34(g85Var, str, (byte) 9));
                    break;
                }
                break;
            case 1:
                g85Var.dismiss();
                break;
            case 2:
                g85Var.h2.O(false);
                break;
            default:
                e eVar = g85Var.q1;
                if (eVar != null) {
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), wi0Var);
                    break;
                }
                break;
        }
    }
}
