// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class voa extends iqa {
    public final /* synthetic */ oqa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public voa(oqa oqaVar, Context context) {
        super(oqaVar, context);
        this.h = oqaVar;
    }

    @Override // ie9
    public final void f() {
        super.f();
        oqa oqaVar = this.h;
        jpa R = oqaVar.R(0);
        if (R == null || R.n.getVisibility() != 0) {
            return;
        }
        oqaVar.L.f();
    }
}
