// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yi6 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ yi6(ej6 ej6Var, String str, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = str;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ghc ghcVar = (ghc) obj;
                ej6Var.c();
                if (ghcVar != null) {
                    ej6Var.v(new PasskeysActivity(ghcVar.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        ej6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                sg5 sg5Var = (sg5) obj;
                String str2 = (String) obj2;
                ej6Var.c();
                if (sg5Var != null) {
                    e T = LaunchActivity.T();
                    if (T != null && T.getContext() != null) {
                        wg5.D(T.getContext(), ej6Var.b, sg5Var, null, T.getResourceProvider(), null, new xi6(ej6Var, str, (byte) 2));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = qo6.M0(2131742351, null);
                    }
                    x51.c0(str2);
                    break;
                }
                break;
        }
    }
}
