// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x59 extends aa9 {
    public final /* synthetic */ int c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ wqb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ e69 h;

    public x59(e69 e69Var, int i, Context context, wqb wqbVar, boolean z) {
        this.h = e69Var;
        this.c = i;
        this.d = context;
        this.e = wqbVar;
        this.f = z;
    }

    @Override // aa9
    public final int b() {
        e69 e69Var = this.h;
        return e69Var.n.size() + ((e69Var.I.isEmpty() || ye7.t1(this.c).N3()) ? 0 : 1);
    }

    @Override // aa9
    public final int d(int i) {
        return i < this.h.n.size() ? 0 : 1;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        if (xa9Var.f == 0) {
            ((t59) xa9Var.a).setUserReaction((TLRPC.MessagePeerReaction) this.h.n.get(i));
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout t59Var;
        if (i != 0) {
            e69 e69Var = this.h;
            o57 o57Var = e69Var.K;
            if (o57Var == null) {
                e69Var.e();
            } else if (o57Var.getParent() != null) {
                ((ViewGroup) e69Var.K.getParent()).removeView(e69Var.K);
            }
            Context context = this.d;
            t59Var = new FrameLayout(context);
            View view = new View(context);
            asb.i(view, asb.K(0.06f, brb.E8), this.e);
            t59Var.addView(view, dve.c(8.0f, -1));
            t59Var.addView(e69Var.K, dve.d(-1, -1.0f, 0, 0.0f, 8.0f, 0.0f, 0.0f));
        } else {
            t59Var = new t59(0, this.c, this.e, this.d, true, this.f);
        }
        return new e99(t59Var);
    }
}
