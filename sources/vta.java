// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class vta implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vta(en7 en7Var, sw5 sw5Var) {
        this.b = en7Var;
        this.c = sw5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (xta) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = zef.a;
                yhf.M3();
                int i2 = uhf.a;
                yhf.M3();
                int i3 = zef.a;
                return ((en7) obj2).b.h((sw5) obj);
        }
    }

    public vta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
