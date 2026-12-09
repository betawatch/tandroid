// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ vh0(si6 si6Var, String str, byte b) {
        this.a = b;
        this.b = si6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                si6 si6Var = this.b;
                String str = this.c;
                si6Var.getClass();
                bm.f3(new vh0(si6Var, str, b));
                break;
            default:
                si6 si6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                si6Var2.r = null;
                int i = si6Var2.s + 1;
                si6Var2.s = i;
                Locale locale3 = kh6.D0().y;
                if (si6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new md7((Object) si6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new md7((Object) si6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}
