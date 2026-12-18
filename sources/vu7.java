// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vu7 extends vja {
    public final /* synthetic */ byte O;
    public boolean P;
    public final /* synthetic */ k01 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vu7(k01 k01Var, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.O = b;
        this.Q = k01Var;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.O;
        k01 k01Var = this.Q;
        switch (b) {
            case 0:
                super.onLayout(z, i, i2, i3, i4);
                zu7 zu7Var = (zu7) k01Var;
                zu7Var.f2 = cm.M(64.0f) + getMeasuredHeight();
                zu7Var.e2.G();
                boolean z2 = this.P;
                boolean z3 = zu7Var.d;
                if (z2 != z3) {
                    this.P = z3;
                    if (z3) {
                        bn9 bn9Var = zu7Var.m1;
                        wg6 wg6Var = new wg6(zu7Var.getContext(), 2, 0.6f);
                        wg6Var.a = 1;
                        wg6Var.p = cm.M(36.0f);
                        bn9Var.getLayoutManager().v0(wg6Var);
                        break;
                    }
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                tuc tucVar = (tuc) k01Var;
                tucVar.j2 = cm.M(64.0f) + getMeasuredHeight();
                tucVar.i2.G();
                boolean z4 = this.P;
                boolean z5 = tucVar.d;
                if (z4 != z5) {
                    this.P = z5;
                    if (z5) {
                        bn9 bn9Var2 = tucVar.m1;
                        wg6 wg6Var2 = new wg6(tucVar.getContext(), 2, 0.6f);
                        wg6Var2.a = 1;
                        wg6Var2.p = cm.M(36.0f);
                        bn9Var2.getLayoutManager().v0(wg6Var2);
                        break;
                    }
                }
                break;
        }
    }
}
