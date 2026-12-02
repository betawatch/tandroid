// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
