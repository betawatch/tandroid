// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zg6 implements View.OnClickListener {
    public final /* synthetic */ ah6 a;

    public zg6(ah6 ah6Var) {
        this.a = ah6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        ih6 ih6Var = this.a.c;
        int i = ih6.Q2;
        ih6Var.k1(arrayList);
    }
}
