// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xs1 extends mw1 {
    public final /* synthetic */ gw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(gw1 gw1Var, Context context, nvb nvbVar, rr1 rr1Var, nm0 nm0Var) {
        super(context, nvbVar, rr1Var, nm0Var);
        this.N = gw1Var;
    }

    @Override // mw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Gd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
