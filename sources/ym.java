// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ym {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((xm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        xm xmVar = (xm) this.a.remove(i);
        HashMap hashMap = this.b;
        an anVar = (an) hashMap.get(xmVar.c);
        if (anVar == null) {
            cq4.i("!!!");
            return;
        }
        ArrayList arrayList = anVar.b;
        arrayList.remove(xmVar);
        if (arrayList.isEmpty()) {
            hashMap.remove(xmVar.c);
            this.c.remove(anVar);
        }
        rm rmVar = xmVar.f;
        if (rmVar != null) {
            rmVar.n(xmVar);
        }
    }
}
