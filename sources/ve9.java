// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ve9 extends mi9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf9 b;

    public /* synthetic */ ve9(hf9 hf9Var, byte b) {
        this.a = b;
        this.b = hf9Var;
    }

    @Override // mi9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        byte b = this.a;
        hf9 hf9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, zi9Var);
                if (!hf9Var.n()) {
                    int U = RecyclerView.U(view);
                    if (U == 0) {
                        rect.left = bm.M(6.0f);
                    }
                    rect.right = bm.M(4.0f);
                    if (U == hf9Var.b0.b() - 1) {
                        if ((!hf9Var.V.isEmpty() && !pk7.u1(hf9Var.K).P3()) || hf9Var.n()) {
                            rect.right = bm.M(2.0f);
                            break;
                        } else {
                            rect.right = bm.M(6.0f);
                            break;
                        }
                    }
                } else {
                    rect.left = 0;
                    rect.right = 0;
                    break;
                }
                break;
            default:
                int U2 = RecyclerView.U(view);
                if (U2 == 0) {
                    rect.left = bm.M(8.0f);
                }
                if (U2 == hf9Var.b0.b() - 1) {
                    rect.right = bm.M(8.0f);
                    break;
                }
                break;
        }
    }
}
