// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vra implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vra(ll7 ll7Var, su5 su5Var) {
        this.b = ll7Var;
        this.c = su5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (xra) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = mcf.a;
                lff.L3();
                int i2 = hff.a;
                lff.L3();
                int i3 = mcf.a;
                return ((ll7) obj2).b.h((su5) obj);
        }
    }

    public vra(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
