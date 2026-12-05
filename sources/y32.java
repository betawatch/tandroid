// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y32 extends wg4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ k22 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(c62 c62Var, su suVar) {
        super(0, 0, suVar);
        this.U = (byte) 2;
        this.V = c62Var;
    }

    @Override // fe9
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

    @Override // fe9
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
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

    @Override // g96
    public final void y0(re9 re9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(re9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((c62) this.V).g0.getHeight());
                break;
            default:
                super.y0(re9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y32(k22 k22Var, int i, td9 td9Var, byte b) {
        super(i, 0, td9Var);
        this.U = b;
        this.V = k22Var;
    }
}
