// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zmf implements pnf {
    public final ArrayList a;

    public zmf(Context context, hmf hmfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        hmfVar.getClass();
        arrayList.add(new tof(context, hmfVar));
    }

    @Override // pnf
    public final void a(ty tyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pnf) obj).a(tyVar);
        }
    }
}
