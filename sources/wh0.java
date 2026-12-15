// default package

import java.util.Locale;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wh0(nj6 nj6Var, String str, byte b) {
        this.a = b;
        this.b = nj6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        byte b = 1;
        switch (this.a) {
            case 0:
                nj6 nj6Var = this.b;
                String str = this.c;
                nj6Var.getClass();
                bm.f3(new wh0(nj6Var, str, b));
                break;
            default:
                nj6 nj6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                nj6Var2.r = null;
                int i = nj6Var2.s + 1;
                nj6Var2.s = i;
                Locale locale3 = fi6.D0().y;
                if (nj6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new xd7((Object) nj6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
                        break;
                    } else {
                        locale2 = Locale.US;
                    }
                }
                locale = locale2;
                Utilities.e.b(new xd7((Object) nj6Var2, (Object) locale3, (Object) str2, (Object) locale, i, (byte) 5));
        }
    }
}
