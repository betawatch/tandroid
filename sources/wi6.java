// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi6 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wi6(cj6 cj6Var, String str, byte b) {
        this.a = b;
        this.b = cj6Var;
        this.c = str;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        cj6 cj6Var = this.b;
        switch (b) {
            case 0:
                yfc yfcVar = (yfc) obj;
                cj6Var.c();
                if (yfcVar != null) {
                    cj6Var.v(new PasskeysActivity(yfcVar.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        cj6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                qg5 qg5Var = (qg5) obj;
                String str2 = (String) obj2;
                cj6Var.c();
                if (qg5Var != null) {
                    e T = LaunchActivity.T();
                    if (T != null && T.getContext() != null) {
                        ug5.D(T.getContext(), cj6Var.b, qg5Var, null, T.getResourceProvider(), null, new vi6(cj6Var, str, (byte) 2));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = oo6.M0(2131742351, null);
                    }
                    w51.c0(str2);
                    break;
                }
                break;
        }
    }
}
