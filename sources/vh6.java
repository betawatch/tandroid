// default package

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh6 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ vh6(bi6 bi6Var, String str, byte b) {
        this.a = b;
        this.b = bi6Var;
        this.c = str;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        bi6 bi6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                bi6Var.c();
                if (passkeys != null) {
                    bi6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        bi6Var.y("addPasskeyRow");
                        break;
                    }
                }
                break;
            default:
                rf5 rf5Var = (rf5) obj;
                String str2 = (String) obj2;
                bi6Var.c();
                if (rf5Var != null) {
                    e S = LaunchActivity.S();
                    if (S != null && S.getContext() != null) {
                        wf5.D(S.getContext(), bi6Var.b, rf5Var, null, S.getResourceProvider(), null, new uh6(bi6Var, str, (byte) 3));
                        break;
                    }
                } else {
                    if (str2 == null) {
                        str2 = on6.M0(2131742424, null);
                    }
                    d51.c0(str2);
                    break;
                }
                break;
        }
    }
}
