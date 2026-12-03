// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class z32 extends mg4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ l22 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z32(d62 d62Var, su suVar) {
        super(0, 0, suVar);
        this.U = (byte) 2;
        this.V = d62Var;
    }

    @Override // ad9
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

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        switch (this.U) {
            case 0:
                y32 y32Var = new y32(this, recyclerView.getContext());
                y32Var.a = i;
                v0(y32Var);
                break;
            case 1:
                s42 s42Var = new s42(this, recyclerView.getContext());
                s42Var.a = i;
                v0(s42Var);
                break;
            case 2:
                y52 y52Var = new y52(this, recyclerView.getContext());
                y52Var.a = i;
                v0(y52Var);
                break;
            case 3:
                g82 g82Var = new g82(this, recyclerView.getContext());
                g82Var.a = i;
                v0(g82Var);
                break;
            default:
                q82 q82Var = new q82(this, recyclerView.getContext());
                q82Var.a = i;
                v0(q82Var);
                break;
        }
    }

    @Override // w86
    public final void y0(md9 md9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(md9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((d62) this.V).g0.getHeight());
                break;
            default:
                super.y0(md9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z32(l22 l22Var, int i, mc9 mc9Var, byte b) {
        super(i, 0, mc9Var);
        this.U = b;
        this.V = l22Var;
    }
}
