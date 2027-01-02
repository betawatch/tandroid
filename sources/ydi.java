// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ydi implements qdi {
    public final ArrayList a;

    public ydi(Context context, mdi mdiVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        mdiVar.getClass();
        arrayList.add(new vei(context, mdiVar));
    }

    @Override // qdi
    public final void a(slg slgVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qdi) obj).a(slgVar);
        }
    }
}
