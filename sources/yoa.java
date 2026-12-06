// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yoa extends lqa {
    public final /* synthetic */ oqa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yoa(oqa oqaVar, Context context) {
        super(oqaVar, context, 0, false);
        this.H = oqaVar;
    }

    @Override // lqa, ie9
    public final void f() {
        super.f();
        oqa oqaVar = this.H;
        jpa R = oqaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            oqaVar.g0.f();
        }
        if (R != null) {
            foa foaVar = R.w;
            odb odbVar = this.s;
            foaVar.e(odbVar != null && (odbVar.k() || (oqaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
