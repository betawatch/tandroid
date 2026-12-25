// default package

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yn {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((xn) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        xn xnVar = (xn) this.a.remove(i);
        HashMap hashMap = this.b;
        ao aoVar = (ao) hashMap.get(xnVar.c);
        if (aoVar == null) {
            hr4.g("!!!");
            return;
        }
        ArrayList arrayList = aoVar.b;
        arrayList.remove(xnVar);
        if (arrayList.isEmpty()) {
            hashMap.remove(xnVar.c);
            this.c.remove(aoVar);
        }
        rn rnVar = xnVar.f;
        if (rnVar != null) {
            rnVar.n(xnVar);
        }
    }
}
