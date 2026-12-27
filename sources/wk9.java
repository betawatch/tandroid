// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wk9 extends to9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ krd e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ dl9 h;

    public wk9(dl9 dl9Var, int i, Context context, krd krdVar, boolean z) {
        this.h = dl9Var;
        this.c = i;
        this.d = context;
        this.e = krdVar;
        this.f = z;
    }

    @Override // to9
    public final int b() {
        dl9 dl9Var = this.h;
        return dl9Var.n.size() + ((dl9Var.L.isEmpty() || kq7.w1(this.c).T3()) ? 0 : 1);
    }

    @Override // to9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        if (pp9Var.f == 0) {
            ((tk9) pp9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout tk9Var;
        if (i != 0) {
            dl9 dl9Var = this.h;
            rg7 rg7Var = dl9Var.N;
            if (rg7Var == null) {
                dl9Var.e();
            } else if (rg7Var.getParent() != null) {
                ((ViewGroup) dl9Var.N.getParent()).removeView(dl9Var.N);
            }
            Context context = this.d;
            tk9Var = new FrameLayout(context);
            View view = new View(context);
            qsd.i(view, qsd.K(0.06f, ord.y8), this.e);
            tk9Var.addView(view, tzg.c(8.0f, -1));
            tk9Var.addView(dl9Var.N, tzg.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            tk9Var = new tk9(0, this.c, this.e, this.d, true, this.f);
        }
        return new yn9(tk9Var);
    }
}
