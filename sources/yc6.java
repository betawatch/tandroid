// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc6 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ yc6(dd6 dd6Var, String str, byte b) {
        this.a = b;
        this.b = dd6Var;
        this.c = str;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        dd6 dd6Var = this.b;
        switch (b) {
            case 0:
                i6d i6dVar = (i6d) obj;
                dd6Var.c();
                if (i6dVar != null) {
                    dd6Var.v(new PasskeysActivity(i6dVar.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        dd6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                qc5 qc5Var = (qc5) obj;
                String str2 = (String) obj2;
                dd6Var.c();
                if (qc5Var != null) {
                    e T = LaunchActivity.T();
                    if (T != null && T.getContext() != null) {
                        uc5.D(T.getContext(), dd6Var.b, qc5Var, null, T.getResourceProvider(), null, new xc6(dd6Var, str, (byte) 2));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = fj6.M0(2131742316, null);
                    }
                    v41.c0(str2);
                    break;
                }
                break;
        }
    }
}
