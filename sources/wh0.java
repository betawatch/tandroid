// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wh0(qj6 qj6Var, String str, byte b) {
        this.a = b;
        this.b = qj6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                qj6 qj6Var = this.b;
                String str = this.c;
                qj6Var.getClass();
                bm.f3(new wh0(qj6Var, str, b));
                break;
            default:
                qj6 qj6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                qj6Var2.r = null;
                int i = qj6Var2.s + 1;
                qj6Var2.s = i;
                Locale locale3 = ii6.D0().y;
                if (qj6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new be7((Object) qj6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new be7((Object) qj6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}
