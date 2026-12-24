// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x32 extends qh4 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ i22 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x32(c62 c62Var, cv cvVar) {
        super(0, 0, cvVar);
        this.U = (byte) 2;
        this.V = c62Var;
    }

    @Override // ni9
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

    @Override // ni9
    public final void u0(RecyclerView recyclerView, zi9 zi9Var, int i) {
        switch (this.U) {
            case 0:
                w32 w32Var = new w32(this, recyclerView.getContext());
                w32Var.a = i;
                v0(w32Var);
                break;
            case 1:
                q42 q42Var = new q42(this, recyclerView.getContext());
                q42Var.a = i;
                v0(q42Var);
                break;
            case 2:
                x52 x52Var = new x52(this, recyclerView.getContext());
                x52Var.a = i;
                v0(x52Var);
                break;
            case 3:
                g82 g82Var = new g82(this, recyclerView.getContext());
                g82Var.a = i;
                v0(g82Var);
                break;
            default:
                r82 r82Var = new r82(this, recyclerView.getContext());
                r82Var.a = i;
                v0(r82Var);
                break;
        }
    }

    @Override // cc6
    public final void y0(zi9 zi9Var, int[] iArr) {
        switch (this.U) {
            case 2:
                super.y0(zi9Var, iArr);
                iArr[1] = Math.max(iArr[1], ((c62) this.V).g0.getHeight());
                break;
            default:
                super.y0(zi9Var, iArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x32(i22 i22Var, int i, bi9 bi9Var, byte b) {
        super(i, 0, bi9Var);
        this.U = b;
        this.V = i22Var;
    }
}
