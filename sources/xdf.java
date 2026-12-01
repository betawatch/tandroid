// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
