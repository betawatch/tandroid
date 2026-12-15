// default package

import java.util.Iterator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class yrc {
    public final zrc a = new zrc();

    public final void a() {
        zrc zrcVar = this.a;
        if (!zrcVar.d) {
            zrcVar.d = true;
            synchronized (zrcVar.a) {
                Iterator it = zrcVar.b.values().iterator();
                while (it.hasNext()) {
                    zrc.a((AutoCloseable) it.next());
                }
                Iterator it2 = zrcVar.c.iterator();
                while (it2.hasNext()) {
                    zrc.a((AutoCloseable) it2.next());
                }
                zrcVar.c.clear();
            }
        }
        b();
    }

    public void b() {
    }
}
