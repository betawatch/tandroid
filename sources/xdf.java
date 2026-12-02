// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xdf implements gef {
    public final ArrayList a;

    public xdf(Context context, qdf qdfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        qdfVar.getClass();
        arrayList.add(new zef(context, qdfVar));
    }

    @Override // gef
    public final void a(px pxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gef) obj).a(pxVar);
        }
    }
}
