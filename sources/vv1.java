// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vv1 extends ir0 {
    public final /* synthetic */ zv1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv1(zv1 zv1Var, Context context, int i, krd krdVar) {
        super(i, krdVar, context);
        this.f = zv1Var;
    }

    @Override // ir0
    public final int getSideMenuWidth() {
        rx1 rx1Var = this.f.U;
        int i = rx1.Yd;
        return rx1Var.x7();
    }
}
