// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v52 extends fm4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ h42 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v52(a82 a82Var, cw cwVar) {
        super(0, 0, cwVar);
        this.U = (byte) 2;
        this.V = a82Var;
    }

    @Override // ap9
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

    @Override // ap9
    public final void u0(RecyclerView recyclerView, mp9 mp9Var, int i) {
        switch (this.U) {
            case 0:
                u52 u52Var = new u52(this, recyclerView.getContext());
                u52Var.a = i;
                v0(u52Var);
                break;
            case 1:
                o62 o62Var = new o62(this, recyclerView.getContext());
                o62Var.a = i;
                v0(o62Var);
                break;
            case 2:
                v72 v72Var = new v72(this, recyclerView.getContext());
                v72Var.a = i;
                v0(v72Var);
                break;
            case 3:
                ea2 ea2Var = new ea2(this, recyclerView.getContext());
                ea2Var.a = i;
                v0(ea2Var);
                break;
            default:
                pa2 pa2Var = new pa2(this, recyclerView.getContext());
                pa2Var.a = i;
                v0(pa2Var);
                break;
        }
    }

    @Override // xh6
    public final void y0(mp9 mp9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(mp9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((a82) this.V).j0.getHeight());
                break;
            default:
                super.y0(mp9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v52(h42 h42Var, int i, oo9 oo9Var, byte b) {
        super(i, 0, oo9Var);
        this.U = b;
        this.V = h42Var;
    }
}
