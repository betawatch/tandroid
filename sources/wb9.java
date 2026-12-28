// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wb9 extends of9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ wie e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ dc9 h;

    public wb9(dc9 dc9Var, int i, Context context, wie wieVar, boolean z) {
        this.h = dc9Var;
        this.c = i;
        this.d = context;
        this.e = wieVar;
        this.f = z;
    }

    @Override // of9
    public final int b() {
        dc9 dc9Var = this.h;
        return dc9Var.n.size() + ((dc9Var.L.isEmpty() || gj7.w1(this.c).T3()) ? 0 : 1);
    }

    @Override // of9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        if (kg9Var.f == 0) {
            ((sb9) kg9Var.a).setUserReaction((kfc) this.h.n.get(i));
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout sb9Var;
        if (i != 0) {
            dc9 dc9Var = this.h;
            t97 t97Var = dc9Var.N;
            if (t97Var == null) {
                dc9Var.e();
            } else if (t97Var.getParent() != null) {
                ((ViewGroup) dc9Var.N.getParent()).removeView(dc9Var.N);
            }
            Context context = this.d;
            sb9Var = new FrameLayout(context);
            View view = new View(context);
            cke.i(view, cke.K(0.06f, aje.y8), this.e);
            sb9Var.addView(view, nqh.c(8.0f, -1));
            sb9Var.addView(dc9Var.N, nqh.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            sb9Var = new sb9(0, this.c, this.e, this.d, true, this.f);
        }
        return new ue9(sb9Var);
    }
}
