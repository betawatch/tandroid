// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class w96 implements View.OnClickListener {
    public final /* synthetic */ x96 a;

    public w96(x96 x96Var) {
        this.a = x96Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        nb nbVar = (nb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(nbVar.getCurrentChannel());
        fa6 fa6Var = this.a.c;
        int i = fa6.N2;
        fa6Var.j1(arrayList);
    }
}
