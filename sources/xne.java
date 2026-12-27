// default package

import java.util.Iterator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class xne {
    public final yne a = new yne();

    public final void a() {
        yne yneVar = this.a;
        if (!yneVar.d) {
            yneVar.d = true;
            synchronized (yneVar.a) {
                Iterator it = yneVar.b.values().iterator();
                while (it.hasNext()) {
                    yne.a((AutoCloseable) it.next());
                }
                Iterator it2 = yneVar.c.iterator();
                while (it2.hasNext()) {
                    yne.a((AutoCloseable) it2.next());
                }
                yneVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
