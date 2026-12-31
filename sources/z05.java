// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i15 b;

    public /* synthetic */ z05(i15 i15Var, byte b) {
        this.a = b;
        this.b = i15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                String str = i15Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    o5e o5eVar = new o5e();
                    o5eVar.q = str;
                    o5eVar.limit = 50;
                    i15Var.k2 = ConnectionsManager.getInstance(i15Var.a).sendRequest(o5eVar, new sy3(i15Var, str, (byte) 9));
                    break;
                }
                break;
            case 1:
                e eVar = i15Var.q1;
                if (eVar != null) {
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), uh0Var);
                    break;
                }
                break;
            case 2:
                i15Var.dismiss();
                break;
            default:
                i15Var.h2.O(false);
                break;
        }
    }
}
