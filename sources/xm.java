// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xm {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((wm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        wm wmVar = (wm) this.a.remove(i);
        HashMap hashMap = this.b;
        zm zmVar = (zm) hashMap.get(wmVar.c);
        if (zmVar == null) {
            nm4.j("!!!");
            return;
        }
        ArrayList arrayList = zmVar.b;
        arrayList.remove(wmVar);
        if (arrayList.isEmpty()) {
            hashMap.remove(wmVar.c);
            this.c.remove(zmVar);
        }
        qm qmVar = wmVar.f;
        if (qmVar != null) {
            qmVar.n(wmVar);
        }
    }
}
