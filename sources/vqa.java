// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vqa extends ksa {
    public final /* synthetic */ nsa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vqa(nsa nsaVar, Context context) {
        super(nsaVar, context, 0, false);
        this.H = nsaVar;
    }

    @Override // ksa, fg9
    public final void f() {
        super.f();
        nsa nsaVar = this.H;
        gra R = nsaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            nsaVar.g0.f();
        }
        if (R != null) {
            cqa cqaVar = R.w;
            rfb rfbVar = this.s;
            cqaVar.e(rfbVar != null && (rfbVar.k() || (nsaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
