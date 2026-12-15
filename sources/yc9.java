// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yc9 extends pg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd9 b;

    public /* synthetic */ yc9(kd9 kd9Var, byte b) {
        this.a = b;
        this.b = kd9Var;
    }

    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        byte b = this.a;
        kd9 kd9Var = this.b;
        switch (b) {
            case 0:
                super.d(rect, view, recyclerView, ch9Var);
                if (!kd9Var.n()) {
                    int T = RecyclerView.T(view);
                    if (T == 0) {
                        rect.left = bm.M(6.0f);
                    }
                    rect.right = bm.M(4.0f);
                    if (T == kd9Var.b0.b() - 1) {
                        if ((!kd9Var.V.isEmpty() && !mj7.s1(kd9Var.K).N3()) || kd9Var.n()) {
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
                int T2 = RecyclerView.T(view);
                if (T2 == 0) {
                    rect.left = bm.M(8.0f);
                }
                if (T2 == kd9Var.b0.b() - 1) {
                    rect.right = bm.M(8.0f);
                    break;
                }
                break;
        }
    }
}
