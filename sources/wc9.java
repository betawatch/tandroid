// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc9 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd9 b;

    public /* synthetic */ wc9(kd9 kd9Var, byte b) {
        this.a = b;
        this.b = kd9Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        kd9 kd9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = kd9Var.d;
                kd9Var.b.getClass();
                int T = RecyclerView.T(view);
                if (T >= 0 && T < arrayList.size() && (view instanceof id9)) {
                    ((id9) view).f(((bd9) arrayList.get(T)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof id9) {
                    id9 id9Var = (id9) view;
                    hd9 hd9Var = id9Var.b;
                    id9Var.O = false;
                    hd9Var.setAlpha(1.0f);
                    if (!kd9Var.O0) {
                        id9Var.c();
                        break;
                    } else {
                        hd9Var.setScaleX(id9Var.J * (id9Var.x ? 0.76f : 1.0f));
                        hd9Var.setScaleY(id9Var.J * (id9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
