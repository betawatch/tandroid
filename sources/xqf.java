// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xqf implements pqf {
    public final ArrayList a;

    public xqf(Context context, kqf kqfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        kqfVar.getClass();
        arrayList.add(new trf(context, kqfVar));
    }

    @Override // pqf
    public final void a(iga igaVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pqf) obj).a(igaVar);
        }
    }
}
