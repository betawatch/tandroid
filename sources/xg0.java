// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cg6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xg0(cg6 cg6Var, String str, byte b) {
        this.a = b;
        this.b = cg6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                cg6 cg6Var = this.b;
                String str = this.c;
                cg6Var.getClass();
                gl.d3(new xg0(cg6Var, str, b));
                break;
            default:
                cg6 cg6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                cg6Var2.r = null;
                int i = cg6Var2.s + 1;
                cg6Var2.s = i;
                Locale locale3 = ue6.D0().y;
                if (cg6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new va7((Object) cg6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.c(new va7((Object) cg6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}
