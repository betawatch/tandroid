// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wh0(sj6 sj6Var, String str, byte b) {
        this.a = b;
        this.b = sj6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                sj6 sj6Var = this.b;
                String str = this.c;
                sj6Var.getClass();
                bm.f3(new wh0(sj6Var, str, b));
                break;
            default:
                sj6 sj6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                sj6Var2.r = null;
                int i = sj6Var2.s + 1;
                sj6Var2.s = i;
                Locale locale3 = ki6.D0().y;
                if (sj6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new de7((Object) sj6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new de7((Object) sj6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}
