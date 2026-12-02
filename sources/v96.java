// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v96 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ v96(ca6 ca6Var, String str, byte b) {
        this.a = b;
        this.b = ca6Var;
        this.c = str;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        ca6 ca6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                ca6Var.c();
                if (passkeys != null) {
                    ca6Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        ca6Var.x("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                n85 n85Var = (n85) obj;
                String str2 = (String) obj2;
                ca6Var.c();
                if (n85Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        s85.D(S.getContext(), ca6Var.b, n85Var, null, S.getResourceProvider(), null, new u96(ca6Var, str, (byte) 1));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = pf6.M0(2131742549, null);
                    }
                    b41.c0(str2);
                    break;
                }
                break;
        }
    }
}
