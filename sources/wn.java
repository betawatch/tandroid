// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wn {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((vn) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        vn vnVar = (vn) this.a.remove(i);
        HashMap hashMap = this.b;
        yn ynVar = (yn) hashMap.get(vnVar.c);
        if (ynVar == null) {
            ar4.i("!!!");
            return;
        }
        ArrayList arrayList = ynVar.b;
        arrayList.remove(vnVar);
        if (arrayList.isEmpty()) {
            hashMap.remove(vnVar.c);
            this.c.remove(ynVar);
        }
        pn pnVar = vnVar.f;
        if (pnVar != null) {
            pnVar.n(vnVar);
        }
    }
}
