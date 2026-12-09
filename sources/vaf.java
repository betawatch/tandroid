// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vaf implements lbf {
    public final ArrayList a;

    public vaf(Context context, daf dafVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        dafVar.getClass();
        arrayList.add(new pcf(context, dafVar));
    }

    @Override // lbf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lbf) obj).a(oyVar);
        }
    }
}
