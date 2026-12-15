// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wta implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wta(fn7 fn7Var, tw5 tw5Var) {
        this.b = fn7Var;
        this.c = tw5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (yta) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = bff.a;
                aif.M3();
                int i2 = whf.a;
                aif.M3();
                int i3 = bff.a;
                return ((fn7) obj2).b.h((tw5) obj);
        }
    }

    public wta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
