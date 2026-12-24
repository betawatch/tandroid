// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zjf implements sjf {
    public final ArrayList a;

    public zjf(Context context, njf njfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        njfVar.getClass();
        arrayList.add(new wkf(context, njfVar));
    }

    @Override // sjf
    public final void a(zob zobVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sjf) obj).a(zobVar);
        }
    }
}
