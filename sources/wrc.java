// default package

import java.util.Iterator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class wrc {
    public final xrc a = new xrc();

    public final void a() {
        xrc xrcVar = this.a;
        if (!xrcVar.d) {
            xrcVar.d = true;
            synchronized (xrcVar.a) {
                Iterator it = xrcVar.b.values().iterator();
                while (it.hasNext()) {
                    xrc.a((AutoCloseable) it.next());
                }
                Iterator it2 = xrcVar.c.iterator();
                while (it2.hasNext()) {
                    xrc.a((AutoCloseable) it2.next());
                }
                xrcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
