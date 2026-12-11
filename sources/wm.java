// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wm {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((vm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        vm vmVar = (vm) this.a.remove(i);
        HashMap hashMap = this.b;
        ym ymVar = (ym) hashMap.get(vmVar.c);
        if (ymVar == null) {
            ul4.i("!!!");
            return;
        }
        ArrayList arrayList = ymVar.b;
        arrayList.remove(vmVar);
        ymVar.a();
        if (arrayList.isEmpty()) {
            hashMap.remove(vmVar.c);
            this.c.remove(ymVar);
        }
        pm pmVar = vmVar.f;
        if (pmVar != null) {
            pmVar.n(vmVar);
        }
    }
}
