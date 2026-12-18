// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zlb extends tva {
    public final /* synthetic */ lmb T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlb(lmb lmbVar, Context context, String str, String str2, f6c f6cVar) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = lmbVar;
    }

    @Override // tva, jz0
    public final void C() {
        super.C();
        e eVar = this.T2.E1;
        if (eVar instanceof zw1) {
            cm.Y2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((zw1) eVar).d0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            cm.g3(new e59(this, cu6Var, i, (byte) 22), 100L);
        }
    }
}
