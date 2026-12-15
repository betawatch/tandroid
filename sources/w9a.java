// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w9a extends ncb {
    public final /* synthetic */ z8a I3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9a(z8a z8aVar, Context context, int i, rxb rxbVar) {
        super(i, rxbVar, context);
        this.I3 = z8aVar;
    }

    @Override // ncb
    public final boolean I1() {
        return we6.e(16388) || this.I3.G.a0 == 4;
    }

    @Override // ncb
    public final void O1(int i) {
        super.O1(i);
        this.I3.d(false);
    }
}
