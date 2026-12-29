// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y32 extends ni4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ k22 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(b62 b62Var, ov ovVar) {
        super(0, 0, ovVar);
        this.U = (byte) 2;
        this.V = b62Var;
    }

    @Override // nh9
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

    @Override // nh9
    public final void u0(RecyclerView recyclerView, zh9 zh9Var, int i) {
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
                w52 w52Var = new w52(this, recyclerView.getContext());
                w52Var.a = i;
                v0(w52Var);
                break;
            case 3:
                f82 f82Var = new f82(this, recyclerView.getContext());
                f82Var.a = i;
                v0(f82Var);
                break;
            default:
                q82 q82Var = new q82(this, recyclerView.getContext());
                q82Var.a = i;
                v0(q82Var);
                break;
        }
    }

    @Override // xb6
    public final void y0(zh9 zh9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(zh9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((b62) this.V).j0.getHeight());
                break;
            default:
                super.y0(zh9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y32(k22 k22Var, int i, ch9 ch9Var, byte b) {
        super(i, 0, ch9Var);
        this.U = b;
        this.V = k22Var;
    }
}
