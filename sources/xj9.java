// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xj9 extends un9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ bqd e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ ek9 h;

    public xj9(ek9 ek9Var, int i, Context context, bqd bqdVar, boolean z) {
        this.h = ek9Var;
        this.c = i;
        this.d = context;
        this.e = bqdVar;
        this.f = z;
    }

    @Override // un9
    public final int b() {
        ek9 ek9Var = this.h;
        return ek9Var.n.size() + ((ek9Var.L.isEmpty() || wp7.w1(this.c).T3()) ? 0 : 1);
    }

    @Override // un9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        if (qo9Var.f == 0) {
            ((tj9) qo9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout tj9Var;
        if (i != 0) {
            ek9 ek9Var = this.h;
            dg7 dg7Var = ek9Var.N;
            if (dg7Var == null) {
                ek9Var.e();
            } else if (dg7Var.getParent() != null) {
                ((ViewGroup) ek9Var.N.getParent()).removeView(ek9Var.N);
            }
            Context context = this.d;
            tj9Var = new FrameLayout(context);
            View view = new View(context);
            hrd.i(view, hrd.K(0.06f, fqd.y8), this.e);
            tj9Var.addView(view, hyg.c(8.0f, -1));
            tj9Var.addView(ek9Var.N, hyg.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            tj9Var = new tj9(0, this.c, this.e, this.d, true, this.f);
        }
        return new zm9(tj9Var);
    }
}
