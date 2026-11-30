// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xma implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xma(wh7 wh7Var, ir5 ir5Var) {
        this.b = wh7Var;
        this.c = ir5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (zma) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = x6f.a;
                w9f.O3();
                int i2 = s9f.a;
                w9f.O3();
                int i3 = x6f.a;
                return ((wh7) obj2).b.e((ir5) obj);
        }
    }

    public xma(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
