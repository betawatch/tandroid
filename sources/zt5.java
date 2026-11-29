// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zt5 extends t99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final /* synthetic */ cu5 n;

    public zt5(cu5 cu5Var, Context context) {
        this.n = cu5Var;
        this.c = context;
    }

    @Override // aa9
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof hv5) {
            ((hv5) view).a.getImageReceiver().c();
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f != 2;
    }

    public final void E(String str) {
        byte b = 1;
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
        } else {
            Timer timer2 = new Timer();
            this.f = timer2;
            timer2.schedule(new oz2(this, str, b), 200L, 300L);
        }
    }

    @Override // aa9
    public final int b() {
        return this.h ? this.d.size() : this.n.w.size() + 2;
    }

    @Override // aa9
    public final int d(int i) {
        if (this.h) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        return i == 1 ? 2 : 0;
    }

    @Override // aa9
    public final void f() {
        super.f();
        cu5 cu5Var = this.n;
        zt5 zt5Var = cu5Var.s;
        if (zt5Var == null || cu5Var.y) {
            return;
        }
        cu5Var.r.setVisibility(zt5Var.b() == 2 ? 0 : 4);
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        ow2 ow2Var;
        CharSequence charSequence;
        if (xa9Var.f == 0) {
            hv5 hv5Var = (hv5) xa9Var.a;
            boolean z = this.h;
            cu5 cu5Var = this.n;
            if (z) {
                ow2Var = (ow2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                ow2Var = (ow2) cu5Var.w.get(i - 2);
                charSequence = null;
            }
            hv5Var.a(ow2Var, charSequence);
            boolean containsKey = cu5Var.E.containsKey(ow2Var.b);
            vh2 vh2Var = hv5Var.e;
            if (vh2Var != null) {
                vh2Var.a(containsKey, false);
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.c;
        if (i == 1) {
            tnb tnbVar = new tnb(context);
            int i2 = brb.G6;
            tnbVar.g(i2, i2);
            tnbVar.u(nd6.M0(2131745123, null), "", false, R.drawable.msg_shareout, false);
            view = tnbVar;
        } else {
            view = i == 2 ? new kfa(context, (mk9) null) : new hv5(context, true);
        }
        return new e99(view);
    }
}
