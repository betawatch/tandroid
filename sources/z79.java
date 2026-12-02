// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class z79 extends cc9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ atb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ g89 h;

    public z79(g89 g89Var, int i, Context context, atb atbVar, boolean z) {
        this.h = g89Var;
        this.c = i;
        this.d = context;
        this.e = atbVar;
        this.f = z;
    }

    @Override // cc9
    public final int b() {
        g89 g89Var = this.h;
        return g89Var.n.size() + ((g89Var.I.isEmpty() || fg7.s1(this.c).M3()) ? 0 : 1);
    }

    @Override // cc9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        if (zc9Var.f == 0) {
            ((v79) zc9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout v79Var;
        if (i != 0) {
            g89 g89Var = this.h;
            u67 u67Var = g89Var.K;
            if (u67Var == null) {
                g89Var.e();
            } else if (u67Var.getParent() != null) {
                ((ViewGroup) g89Var.K.getParent()).removeView(g89Var.K);
            }
            Context context = this.d;
            v79Var = new FrameLayout(context);
            View view = new View(context);
            cub.i(view, cub.K(0.06f, etb.E8), this.e);
            v79Var.addView(view, vxe.c(8.0f, -1));
            v79Var.addView(g89Var.K, vxe.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            v79Var = new v79(0, this.c, this.e, this.d, true, this.f);
        }
        return new eb9(v79Var);
    }
}
