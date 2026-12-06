// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wbb extends qla {
    public final /* synthetic */ icb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wbb(icb icbVar, Context context, String str, String str2, nvb nvbVar) {
        super(context, null, str, false, str2, false, nvbVar);
        this.Q2 = icbVar;
    }

    @Override // qla, qy0
    public final void E() {
        super.E();
        e eVar = this.Q2.B1;
        if (eVar instanceof gw1) {
            ul.X2(eVar.getParentActivity(), eVar.getClassGuid());
            if (((gw1) eVar).a0.getVisibility() == 0) {
                eVar.getFragmentView().requestLayout();
            }
        }
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            ul.f3(new j69(this, qm6Var, i, (byte) 19), 100L);
        }
    }
}
