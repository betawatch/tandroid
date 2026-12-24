// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yjf implements rjf {
    public final ArrayList a;

    public yjf(Context context, mjf mjfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        mjfVar.getClass();
        arrayList.add(new vkf(context, mjfVar));
    }

    @Override // rjf
    public final void a(zob zobVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rjf) obj).a(zobVar);
        }
    }
}
