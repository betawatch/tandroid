// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class vpf implements upf {
    public final ArrayList a;

    public vpf(Context context, opf opfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        opfVar.getClass();
        arrayList.add(new fqf(context, opfVar));
    }

    @Override // upf
    public final void a(dy dyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((upf) obj).a(dyVar);
        }
    }
}
