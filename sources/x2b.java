// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class x2b implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x2b(gu7 gu7Var, p26 p26Var) {
        this.b = gu7Var;
        this.c = p26Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (z2b) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = cbh.a;
                ceh.I1();
                int i2 = ydh.a;
                ceh.I1();
                int i3 = cbh.a;
                return ((gu7) obj2).b.u((p26) obj);
        }
    }

    public x2b(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
