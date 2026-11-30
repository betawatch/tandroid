// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w6b extends xga {
    public final /* synthetic */ i7b U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6b(i7b i7bVar, Context context, String str, String str2, kqb kqbVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.U2 = i7bVar;
    }

    @Override // xga, nx0
    public final void H() {
        super.H();
        e eVar = this.U2.F1;
        if (eVar instanceof cv1) {
            gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((cv1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            gl.e3(new i59(this, ej6Var, i, (byte) 18), 100L);
        }
    }
}
