// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xv5 extends qb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ bw5 n;

    public xv5(bw5 bw5Var, Context context) {
        this.n = bw5Var;
        this.c = context;
    }

    @Override // vb9
    public final void A(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof ax5) {
            ((ax5) view).a.getImageReceiver().c();
        }
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return rc9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new qy2(this, str, b), 200L, 300L);
        }
    }

    @Override // vb9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // vb9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // vb9
    public final void f() {
        super.f();
        bw5 bw5Var = this.n;
        xv5 xv5Var = bw5Var.s;
        if (xv5Var == null || bw5Var.y) {
            return;
        }
        bw5Var.r.setVisibility(xv5Var.b() == 2 ? 0 : 4);
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        rv2 rv2Var;
        CharSequence charSequence;
        if (rc9Var.f == 0) {
            ax5 ax5Var = (ax5) rc9Var.a;
            boolean z = this.h;
            bw5 bw5Var = this.n;
            if (z) {
                rv2Var = (rv2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                rv2Var = (rv2) bw5Var.w.get(i - 2);
                charSequence = null;
            }
            ax5Var.a(rv2Var, charSequence);
            boolean containsKey = bw5Var.H.containsKey(rv2Var.b);
            xg2 xg2Var = ax5Var.e;
            if (xg2Var != null) {
                xg2Var.a(containsKey, false);
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            rre rreVar = new rre(context);
            int i2 = ave.A6;
            rreVar.g(i2, i2);
            rreVar.u(rf6.M0(2131744950, null), "", false, R.drawable.msg_shareout, false);
            view = rreVar;
        } else {
            view = i == 2 ? new iga(context, (dd8) null) : new ax5(context, true);
        }
        return new bb9(view);
    }
}
