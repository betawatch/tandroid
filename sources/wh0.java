// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wh0(ek6 ek6Var, String str, byte b) {
        this.a = b;
        this.b = ek6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                ek6 ek6Var = this.b;
                String str = this.c;
                ek6Var.getClass();
                bm.g3(new wh0(ek6Var, str, b));
                break;
            default:
                ek6 ek6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ek6Var2.r = null;
                int i = ek6Var2.s + 1;
                ek6Var2.s = i;
                Locale locale3 = wi6.D0().y;
                if (ek6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new ef7((Object) ek6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new ef7((Object) ek6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}
