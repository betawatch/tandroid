// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z76 implements View.OnClickListener {
    public final /* synthetic */ a86 a;

    public z76(a86 a86Var) {
        this.a = a86Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kb kbVar = (kb) view.getParent();
        ArrayList arrayList = new ArrayList();
        arrayList.add(kbVar.getCurrentChannel());
        i86 i86Var = this.a.c;
        int i = i86.N2;
        i86Var.j1(arrayList);
    }
}
