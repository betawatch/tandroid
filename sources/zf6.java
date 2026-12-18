// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zf6 implements View.OnClickListener {
    public final /* synthetic */ ag6 a;

    public zf6(ag6 ag6Var) {
        this.a = ag6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        ig6 ig6Var = this.a.c;
        int i = ig6.Q2;
        ig6Var.j1(arrayList);
    }
}
