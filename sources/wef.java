// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wef implements fff {
    public final ArrayList a;

    public wef(Context context, pef pefVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        pefVar.getClass();
        arrayList.add(new yff(context, pefVar));
    }

    @Override // fff
    public final void a(dy dyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fff) obj).a(dyVar);
        }
    }
}
