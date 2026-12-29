// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xv7 extends m2f {
    public final /* synthetic */ yv7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv7(yv7 yv7Var, Activity activity, ule uleVar) {
        super(activity, uleVar);
        this.x = yv7Var;
    }

    @Override // m2f, rle
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(yle.u0(yle.F6, this.x.getResourceProvider()));
    }
}
