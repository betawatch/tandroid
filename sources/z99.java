// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class z99 extends yd9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ hvb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ga9 h;

    public z99(ga9 ga9Var, int i, Context context, hvb hvbVar, boolean z) {
        this.h = ga9Var;
        this.c = i;
        this.d = context;
        this.e = hvbVar;
        this.f = z;
    }

    @Override // yd9
    public final int b() {
        ga9 ga9Var = this.h;
        return ga9Var.n.size() + ((ga9Var.I.isEmpty() || kh7.s1(this.c).N3()) ? 0 : 1);
    }

    @Override // yd9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        if (ue9Var.f == 0) {
            ((w99) ue9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout w99Var;
        if (i != 0) {
            ga9 ga9Var = this.h;
            z77 z77Var = ga9Var.K;
            if (z77Var == null) {
                ga9Var.e();
            } else if (z77Var.getParent() != null) {
                ((ViewGroup) ga9Var.K.getParent()).removeView(ga9Var.K);
            }
            Context context = this.d;
            w99Var = new FrameLayout(context);
            View view = new View(context);
            jwb.i(view, jwb.K(0.06f, lvb.E8), this.e);
            w99Var.addView(view, j0f.c(8.0f, -1));
            w99Var.addView(ga9Var.K, j0f.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            w99Var = new w99(0, this.c, this.e, this.d, true, this.f);
        }
        return new dd9(w99Var);
    }
}
