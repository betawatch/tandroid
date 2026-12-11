// default package

import java.util.Iterator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class vpc {
    public final wpc a = new wpc();

    public final void a() {
        wpc wpcVar = this.a;
        if (!wpcVar.d) {
            wpcVar.d = true;
            synchronized (wpcVar.a) {
                Iterator it = wpcVar.b.values().iterator();
                while (it.hasNext()) {
                    wpc.a((AutoCloseable) it.next());
                }
                Iterator it2 = wpcVar.c.iterator();
                while (it2.hasNext()) {
                    wpc.a((AutoCloseable) it2.next());
                }
                wpcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
