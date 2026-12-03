// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xef implements gff {
    public final ArrayList a;

    public xef(Context context, qef qefVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        qefVar.getClass();
        arrayList.add(new zff(context, qefVar));
    }

    @Override // gff
    public final void a(dy dyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gff) obj).a(dyVar);
        }
    }
}
