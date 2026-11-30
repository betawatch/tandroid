// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v69 extends xa9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ trb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ c79 h;

    public v69(c79 c79Var, int i, Context context, trb trbVar, boolean z) {
        this.h = c79Var;
        this.c = i;
        this.d = context;
        this.e = trbVar;
        this.f = z;
    }

    @Override // xa9
    public final int b() {
        c79 c79Var = this.h;
        return c79Var.n.size() + ((c79Var.I.isEmpty() || ef7.s1(this.c).M3()) ? 0 : 1);
    }

    @Override // xa9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        if (ub9Var.f == 0) {
            ((s69) ub9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout s69Var;
        if (i != 0) {
            c79 c79Var = this.h;
            w57 w57Var = c79Var.K;
            if (w57Var == null) {
                c79Var.e();
            } else if (w57Var.getParent() != null) {
                ((ViewGroup) c79Var.K.getParent()).removeView(c79Var.K);
            }
            Context context = this.d;
            s69Var = new FrameLayout(context);
            View view = new View(context);
            vsb.i(view, vsb.K(0.06f, xrb.E8), this.e);
            s69Var.addView(view, rwe.c(8.0f, -1));
            s69Var.addView(c79Var.K, rwe.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            s69Var = new s69(0, this.c, this.e, this.d, true, this.f);
        }
        return new ba9(s69Var);
    }
}
