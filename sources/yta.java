// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yta implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yta(hn7 hn7Var, vw5 vw5Var) {
        this.b = hn7Var;
        this.c = vw5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (aua) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = dff.a;
                cif.M3();
                int i2 = yhf.a;
                cif.M3();
                int i3 = dff.a;
                return ((hn7) obj2).b.h((vw5) obj);
        }
    }

    public yta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
