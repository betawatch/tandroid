// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xs1 extends fw1 {
    public final /* synthetic */ yv1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xs1(yv1 yv1Var, Context context, ule uleVar, ur1 ur1Var, kn0 kn0Var) {
        super(context, uleVar, ur1Var, kn0Var);
        this.Q = yv1Var;
    }

    @Override // fw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.Q.Sd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
