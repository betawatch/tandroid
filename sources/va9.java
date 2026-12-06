// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class va9 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ib9 b;

    public /* synthetic */ va9(ib9 ib9Var, byte b) {
        this.a = b;
        this.b = ib9Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        ib9 ib9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = ib9Var.d;
                ib9Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof gb9)) {
                    ((gb9) view).f(((za9) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof gb9) {
                    gb9 gb9Var = (gb9) view;
                    fb9 fb9Var = gb9Var.b;
                    gb9Var.O = false;
                    fb9Var.setAlpha(1.0f);
                    if (!ib9Var.O0) {
                        gb9Var.c();
                        break;
                    } else {
                        fb9Var.setScaleX(gb9Var.J * (gb9Var.x ? 0.76f : 1.0f));
                        fb9Var.setScaleY(gb9Var.J * (gb9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
