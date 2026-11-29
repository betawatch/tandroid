// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v76 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c86 b;
    public final /* synthetic */ String c;

    public /* synthetic */ v76(c86 c86Var, String str, byte b) {
        this.a = b;
        this.b = c86Var;
        this.c = str;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        c86 c86Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                c86Var.c();
                if (passkeys != null) {
                    c86Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        c86Var.x("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                n65 n65Var = (n65) obj;
                String str2 = (String) obj2;
                c86Var.c();
                if (n65Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        s65.D(S.getContext(), c86Var.b, n65Var, null, S.getResourceProvider(), null, new u76(c86Var, str, (byte) 1));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = nd6.M0(2131742590, null);
                    }
                    d41.c0(str2);
                    break;
                }
                break;
        }
    }
}
