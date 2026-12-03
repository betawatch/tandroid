// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zv5 extends kc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ cw5 n;

    public zv5(cw5 cw5Var, Context context) {
        this.n = cw5Var;
        this.c = context;
    }

    @Override // rc9
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof hx5) {
            ((hx5) view).a.getImageReceiver().c();
        }
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new f03(this, str, b), 200L, 300L);
        }
    }

    @Override // rc9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // rc9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // rc9
    public final void f() {
        super.f();
        cw5 cw5Var = this.n;
        zv5 zv5Var = cw5Var.s;
        if (zv5Var == null || cw5Var.y) {
            return;
        }
        cw5Var.r.setVisibility(zv5Var.b() == 2 ? 0 : 4);
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        fx2 fx2Var;
        CharSequence charSequence;
        if (od9Var.f == 0) {
            hx5 hx5Var = (hx5) od9Var.a;
            boolean z = this.h;
            cw5 cw5Var = this.n;
            if (z) {
                fx2Var = (fx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                fx2Var = (fx2) cw5Var.w.get(i - 2);
                charSequence = null;
            }
            hx5Var.a(fx2Var, charSequence);
            boolean containsKey = cw5Var.E.containsKey(fx2Var.b);
            di2 di2Var = hx5Var.e;
            if (di2Var != null) {
                di2Var.a(containsKey, false);
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            pqb pqbVar = new pqb(context);
            int i2 = wtb.G6;
            pqbVar.g(i2, i2);
            pqbVar.u(of6.M0(2131745142, null), "", false, R.drawable.msg_shareout, false);
            view = pqbVar;
        } else {
            view = i == 2 ? new eia(context, (cn9) null) : new hx5(context, true);
        }
        return new vb9(view);
    }
}
