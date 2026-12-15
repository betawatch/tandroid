// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc9 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md9 b;

    public /* synthetic */ yc9(md9 md9Var, byte b) {
        this.a = b;
        this.b = md9Var;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        md9 md9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = md9Var.d;
                md9Var.b.getClass();
                int T = RecyclerView.T(view);
                if (T >= 0 && T < arrayList.size() && (view instanceof kd9)) {
                    ((kd9) view).f(((dd9) arrayList.get(T)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof kd9) {
                    kd9 kd9Var = (kd9) view;
                    jd9 jd9Var = kd9Var.b;
                    kd9Var.O = false;
                    jd9Var.setAlpha(1.0f);
                    if (!md9Var.O0) {
                        kd9Var.c();
                        break;
                    } else {
                        jd9Var.setScaleX(kd9Var.J * (kd9Var.x ? 0.76f : 1.0f));
                        jd9Var.setScaleY(kd9Var.J * (kd9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
