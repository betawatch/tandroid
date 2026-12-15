// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class wk5 implements es3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // es3
    public final void dispose() {
        switch (this.a) {
            case 0:
                xk5 xk5Var = (xk5) this.b;
                xk5Var.c.removeCallbacks((z2c) this.c);
                return;
            default:
                String str = (String) this.b;
                rp7 rp7Var = (rp7) this.c;
                synchronized (sp7.b) {
                    LinkedHashMap linkedHashMap = sp7.c;
                    sp7 sp7Var = (sp7) linkedHashMap.get(str);
                    if (sp7Var != null) {
                        sp7Var.a.remove(rp7Var);
                        if (sp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            sp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}
