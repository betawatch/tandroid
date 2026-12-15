// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
            lm4.j("!!!");
            return;
        }
        ArrayList arrayList = zmVar.b;
        arrayList.remove(wmVar);
        zmVar.a();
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
