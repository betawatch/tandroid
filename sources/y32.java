// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y32 extends lg4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ k22 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(c62 c62Var, ru ruVar) {
        super(0, 0, ruVar);
        this.U = (byte) 2;
        this.V = c62Var;
    }

    @Override // zc9
    public final int[] t(View view, Rect rect) {
        switch (this.U) {
            case 3:
                int B = this.n - B();
                int top = (view.getTop() + rect.top) - view.getScrollY();
                int height = rect.height() + top;
                int min = Math.min(0, top);
                int max = Math.max(0, height - B);
                if (min == 0) {
                    min = Math.min(top, max);
                }
                return new int[]{0, min};
            default:
                return super.t(view, rect);
        }
    }

    @Override // zc9
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
        switch (this.U) {
            case 0:
                x32 x32Var = new x32(this, recyclerView.getContext());
                x32Var.a = i;
                v0(x32Var);
                break;
            case 1:
                r42 r42Var = new r42(this, recyclerView.getContext());
                r42Var.a = i;
                v0(r42Var);
                break;
            case 2:
                x52 x52Var = new x52(this, recyclerView.getContext());
                x52Var.a = i;
                v0(x52Var);
                break;
            case 3:
                f82 f82Var = new f82(this, recyclerView.getContext());
                f82Var.a = i;
                v0(f82Var);
                break;
            default:
                p82 p82Var = new p82(this, recyclerView.getContext());
                p82Var.a = i;
                v0(p82Var);
                break;
        }
    }

    @Override // u86
    public final void y0(ld9 ld9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(ld9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((c62) this.V).g0.getHeight());
                break;
            default:
                super.y0(ld9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y32(k22 k22Var, int i, lc9 lc9Var, byte b) {
        super(i, 0, lc9Var);
        this.U = b;
        this.V = k22Var;
    }
}
