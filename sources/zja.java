// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zja extends mla {
    public final /* synthetic */ sla h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zja(sla slaVar, Context context) {
        super(slaVar, context);
        this.h = slaVar;
    }

    @Override // r99
    public final void f() {
        super.f();
        sla slaVar = this.h;
        nka P = slaVar.P(0);
        if (P == null || P.n.getVisibility() != 0) {
            return;
        }
        slaVar.L.f();
    }
}
