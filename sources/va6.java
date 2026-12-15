// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class va6 implements View.OnClickListener {
    public final /* synthetic */ wa6 a;

    public va6(wa6 wa6Var) {
        this.a = wa6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        eb6 eb6Var = this.a.c;
        int i = eb6.N2;
        eb6Var.j1(arrayList);
    }
}
