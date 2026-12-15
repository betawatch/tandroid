// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class z9a extends qcb {
    public final /* synthetic */ c9a I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9a(c9a c9aVar, Context context, int i, yxb yxbVar) {
        super(i, yxbVar, context);
        this.I3 = c9aVar;
    }

    @Override // qcb
    public final boolean I1() {
        return ye6.e(16388) || this.I3.G.a0 == 4;
    }

    @Override // qcb
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
