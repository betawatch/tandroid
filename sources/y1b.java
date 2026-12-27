// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class y1b implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y1b(st7 st7Var, n26 n26Var) {
        this.b = st7Var;
        this.c = n26Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (a2b) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = n9h.a;
                nch.H1();
                int i2 = jch.a;
                nch.H1();
                int i3 = n9h.a;
                return ((st7) obj2).b.u((n26) obj);
        }
    }

    public y1b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
