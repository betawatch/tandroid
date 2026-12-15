// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z5a extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;
    public final /* synthetic */ vl3 c;

    public /* synthetic */ z5a(vl3 vl3Var, om3 om3Var, byte b) {
        this.a = b;
        this.c = vl3Var;
        this.b = om3Var;
    }

    @Override // vg9
    public final void a(RecyclerView recyclerView, int i) {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            default:
                if (i == 1) {
                    bm.w1(om3Var.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xl3 xl3Var;
        int i3;
        eg9 eg9Var;
        byte b = this.a;
        vl3 vl3Var = this.c;
        switch (b) {
            case 0:
                vl3Var.r0.W();
                vl3Var.T();
                break;
            case 1:
                vl3Var.y0.X();
                vl3Var.T();
                break;
            case 2:
                d6a d6aVar = vl3Var.e0;
                ob6 ob6Var = vl3Var.f0;
                int K0 = ob6Var.K0();
                int M0 = ob6Var.M0();
                int abs = Math.abs(ob6Var.M0() - K0) + 1;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && (((d6aVar.V.a() != 0 && !d6aVar.Y) || !d6aVar.X) && (M0 == b2 - 1 || ((xl3Var = d6aVar.V) != null && xl3Var.a() != 0 && (i3 = d6aVar.Z) >= 0 && K0 <= i3 && M0 >= i3)))) {
                    d6aVar.P();
                }
                vl3Var.T();
                break;
            default:
                f6a f6aVar = vl3Var.m0;
                if (f6aVar.b0 && !f6aVar.Z && !TextUtils.isEmpty(f6aVar.e0) && (eg9Var = f6aVar.d) != null) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < eg9Var.getChildCount()) {
                            if (!(eg9Var.getChildAt(i4) instanceof ro4)) {
                                i4++;
                            } else if (f6aVar.b0 && !f6aVar.Z && !TextUtils.isEmpty(f6aVar.e0)) {
                                f6aVar.W(true);
                            }
                        }
                    }
                }
                vl3Var.T();
                break;
        }
    }
}
