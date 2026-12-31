// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vgi implements fhi {
    public final ArrayList a;

    public vgi(Context context, pgi pgiVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        pgiVar.getClass();
        arrayList.add(new yhi(context, pgiVar));
    }

    @Override // fhi
    public final void a(yy yyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((fhi) obj).a(yyVar);
        }
    }
}
