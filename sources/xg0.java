// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dg6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xg0(dg6 dg6Var, String str, byte b) {
        this.a = b;
        this.b = dg6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                dg6 dg6Var = this.b;
                String str = this.c;
                dg6Var.getClass();
                gl.d3(new xg0(dg6Var, str, b));
                break;
            default:
                dg6 dg6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                dg6Var2.r = null;
                int i = dg6Var2.s + 1;
                dg6Var2.s = i;
                Locale locale3 = ve6.D0().y;
                if (dg6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new va7((Object) dg6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.c(new va7((Object) dg6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}
