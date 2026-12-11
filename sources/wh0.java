// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wh0(ri6 ri6Var, String str, byte b) {
        this.a = b;
        this.b = ri6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                ri6 ri6Var = this.b;
                String str = this.c;
                ri6Var.getClass();
                am.f3(new wh0(ri6Var, str, b));
                break;
            default:
                ri6 ri6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ri6Var2.r = null;
                int i = ri6Var2.s + 1;
                ri6Var2.s = i;
                Locale locale3 = jh6.D0().y;
                if (ri6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new ad7((Object) ri6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new ad7((Object) ri6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}
