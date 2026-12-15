// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc9 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd9 b;

    public /* synthetic */ vc9(jd9 jd9Var, byte b) {
        this.a = b;
        this.b = jd9Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        jd9 jd9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = jd9Var.d;
                jd9Var.b.getClass();
                int T = RecyclerView.T(view);
                if (T >= 0 && T < arrayList.size() && (view instanceof hd9)) {
                    ((hd9) view).f(((ad9) arrayList.get(T)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof hd9) {
                    hd9 hd9Var = (hd9) view;
                    gd9 gd9Var = hd9Var.b;
                    hd9Var.O = false;
                    gd9Var.setAlpha(1.0f);
                    if (!jd9Var.O0) {
                        hd9Var.c();
                        break;
                    } else {
                        gd9Var.setScaleX(hd9Var.J * (hd9Var.x ? 0.76f : 1.0f));
                        gd9Var.setScaleY(hd9Var.J * (hd9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
