// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vi1 extends zn9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ yi1 n;

    public vi1(yi1 yi1Var, Context context) {
        this.n = yi1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        yi1 yi1Var = this.n;
        ArrayList arrayList = yi1Var.t0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (yi1Var.v0) {
            this.e = -1;
        } else {
            int i = this.d;
            this.d = i + 1;
            this.e = i;
        }
        int i2 = this.d;
        this.f = i2;
        int size = arrayList.size() + i2;
        this.d = size;
        this.h = size;
    }

    @Override // zn9
    public final int b() {
        return this.d;
    }

    @Override // zn9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.t0;
        return ((qh7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // zn9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            ee2 ee2Var = ee2.a;
            return 4;
        }
        return ee2.c((qh7) this.n.t0.get((r0.size() - (i - this.f)) - 1)).ordinal();
    }

    @Override // zn9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // zn9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // zn9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // zn9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // zn9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // zn9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
    
        if (r12 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        dg2 dg2Var;
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        long j2;
        int i2;
        int i3;
        long j3;
        long j4;
        int i4;
        int i5;
        View view = vo9Var.a;
        yi1 yi1Var = this.n;
        ArrayList arrayList = yi1Var.t0;
        if (i == this.e) {
            ((gf2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        qh7 qh7Var = (qh7) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof dg2)) {
            if (view instanceof do1) {
                do1 do1Var = (do1) view;
                do1Var.setMessageObject(qh7Var);
                do1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        dg2 dg2Var2 = (dg2) view;
        dg2Var2.l6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(qh7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == vo9Var.f) {
            qh7 qh7Var2 = (qh7) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = qh7Var2.a4() == qh7Var.a4() && qh7Var2.d1() == qh7Var.d1() && Math.abs(qh7Var2.k.date - qh7Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = qh7Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) yi1Var).currentAccount;
                    j3 = qh7.i2(i5, qh7Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = qh7Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) yi1Var).currentAccount;
                    dg2Var = dg2Var2;
                    j4 = qh7.i2(i4, qh7Var2.k, true, false);
                } else {
                    dg2Var = dg2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                dg2Var = dg2Var2;
            }
            if (d2 != vo9Var.f) {
                qh7 qh7Var3 = (qh7) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(qh7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && qh7Var3.a4() == qh7Var.a4() && qh7Var3.d1() == qh7Var.d1() && Math.abs(qh7Var3.k.date - qh7Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = qh7Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) yi1Var).currentAccount;
                        z3 = true;
                        j = qh7.i2(i3, qh7Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = qh7Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) yi1Var).currentAccount;
                        j2 = qh7.i2(i2, qh7Var3.k, z3, false);
                    } else {
                        j2 = tL_forumTopic4.id;
                    }
                    if (j != j2) {
                        z4 = false;
                    }
                }
                z2 = z4;
            } else {
                z2 = false;
            }
            dg2 dg2Var3 = dg2Var;
            dg2Var3.L3(qh7Var, null, z, z2, false);
            dg2Var3.setHighlighted(false);
            dg2Var3.H3(yi1Var.A0);
        }
        dg2Var = dg2Var2;
        z = false;
        if (d2 != vo9Var.f) {
        }
        dg2 dg2Var32 = dg2Var;
        dg2Var32.L3(qh7Var, null, z, z2, false);
        dg2Var32.setHighlighted(false);
        dg2Var32.H3(yi1Var.A0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [do1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [lg2] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        z6c z6cVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup dg2Var;
        yi1 yi1Var = this.n;
        ArrayList arrayList = yi1Var.h;
        ee2 ee2Var = ee2.P[i];
        ee2 ee2Var2 = ee2.a;
        Context context = this.c;
        if (ee2Var == ee2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) yi1Var).currentAccount;
                dg2Var = new dg2(context, i2);
            } else {
                ?? r6 = (View) arrayList.get(0);
                arrayList.remove(0);
                dg2Var = r6;
            }
            dg2 dg2Var2 = (dg2) dg2Var;
            dg2Var2.setDelegate(new ri1(this));
            dg2Var2.setAllowAssistant(true);
            viewGroup2 = dg2Var;
        } else if (ee2Var.b()) {
            ?? z = do1.z(context, ee2Var, false, null);
            z.setAlwaysVisibleToUser(true);
            z.setDelegate(new ti1(this));
            viewGroup2 = z;
        } else if (ee2Var == ee2.c) {
            viewGroup2 = new oj2(context, null);
        } else if (ee2Var == ee2.s) {
            z6cVar = ((e) yi1Var).resourceProvider;
            ?? lg2Var = new lg2(context, z6cVar);
            lg2Var.setDelegate(new wvd((Object) this, (byte) 16));
            viewGroup2 = lg2Var;
        } else {
            viewGroup2 = new gf2(context, null);
        }
        return jz6.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        View view = vo9Var.a;
        byte b = 0;
        if ((view instanceof dg2) || (view instanceof do1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new ui1(this, view, vo9Var, b));
        }
        if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            dg2Var.getMessageObject();
            dg2Var.setBackgroundDrawable(null);
            dg2Var.z3(true, false);
            dg2Var.setHighlighted(false);
        }
    }
}
