// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yo7 extends aca {
    public final /* synthetic */ byte L;
    public boolean M;
    public final /* synthetic */ wz0 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yo7(wz0 wz0Var, Context context, ayb aybVar, byte b) {
        super(context, aybVar);
        this.L = b;
        this.N = wz0Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.L;
        wz0 wz0Var = this.N;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                cp7 cp7Var = (cp7) wz0Var;
                cp7Var.c2 = bm.M(64.0f) + getMeasuredHeight();
                cp7Var.b2.G();
                boolean z2 = this.M;
                boolean z3 = cp7Var.d;
                if (z2 != z3) {
                    this.M = z3;
                    if (z3) {
                        eg9 eg9Var = cp7Var.j1;
                        qb6 qb6Var = new qb6(cp7Var.getContext(), 2, 0.6f);
                        qb6Var.a = 1;
                        qb6Var.p = bm.M(36.0f);
                        eg9Var.getLayoutManager().v0(qb6Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                amc amcVar = (amc) wz0Var;
                amcVar.g2 = bm.M(64.0f) + getMeasuredHeight();
                amcVar.f2.G();
                boolean z4 = this.M;
                boolean z5 = amcVar.d;
                if (z4 != z5) {
                    this.M = z5;
                    if (z5) {
                        eg9 eg9Var2 = amcVar.j1;
                        qb6 qb6Var2 = new qb6(amcVar.getContext(), 2, 0.6f);
                        qb6Var2.a = 1;
                        qb6Var2.p = bm.M(36.0f);
                        eg9Var2.getLayoutManager().v0(qb6Var2);
                        break;
                    }
                }
                break;
        }
    }
}
