// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wh0(pj6 pj6Var, String str, byte b) {
        this.a = b;
        this.b = pj6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                pj6 pj6Var = this.b;
                String str = this.c;
                pj6Var.getClass();
                bm.f3(new wh0(pj6Var, str, b));
                break;
            default:
                pj6 pj6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                pj6Var2.r = null;
                int i = pj6Var2.s + 1;
                pj6Var2.s = i;
                Locale locale3 = hi6.D0().y;
                if (pj6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new ae7((Object) pj6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new ae7((Object) pj6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}
