// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
    public final void a(ey eyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fff) obj).a(eyVar);
        }
    }
}
