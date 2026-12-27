// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
            zq4.h("!!!");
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
