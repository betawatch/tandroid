// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
