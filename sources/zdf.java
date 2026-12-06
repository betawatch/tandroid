// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zdf implements sdf {
    public final ArrayList a;

    public zdf(Context context, ndf ndfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ndfVar.getClass();
        arrayList.add(new wef(context, ndfVar));
    }

    @Override // sdf
    public final void a(bec becVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sdf) obj).a(becVar);
        }
    }
}
