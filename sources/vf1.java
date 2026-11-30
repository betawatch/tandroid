// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vf1 extends xa9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ yf1 n;

    public vf1(yf1 yf1Var, Context context) {
        this.n = yf1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        yf1 yf1Var = this.n;
        ArrayList arrayList = yf1Var.q0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (yf1Var.s0) {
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

    @Override // xa9
    public final int b() {
        return this.d;
    }

    @Override // xa9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((a77) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // xa9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            return 4;
        }
        return ((a77) this.n.q0.get((r0.size() - (i - this.f)) - 1)).U;
    }

    @Override // xa9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // xa9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // xa9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // xa9
    public final void l(int i, int i2) {
        D(false);
        try {
            super.l(i, i2);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // xa9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // xa9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        fc2 fc2Var;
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
        View view = ub9Var.a;
        yf1 yf1Var = this.n;
        ArrayList arrayList = yf1Var.q0;
        if (i == this.e) {
            ((kb2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        a77 a77Var = (a77) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof fc2)) {
            if (view instanceof fl1) {
                fl1 fl1Var = (fl1) view;
                fl1Var.setMessageObject(a77Var);
                fl1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        fc2 fc2Var2 = (fc2) view;
        fc2Var2.f6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(a77Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == ub9Var.f) {
            a77 a77Var2 = (a77) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = a77Var2.O3() == a77Var.O3() && a77Var2.Z0() == a77Var.Z0() && Math.abs(a77Var2.k.date - a77Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = a77Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) yf1Var).currentAccount;
                    j3 = a77.b2(i5, a77Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = a77Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) yf1Var).currentAccount;
                    fc2Var = fc2Var2;
                    j4 = a77.b2(i4, a77Var2.k, true, false);
                } else {
                    fc2Var = fc2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                fc2Var = fc2Var2;
            }
            if (d2 != ub9Var.f) {
                a77 a77Var3 = (a77) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(a77Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && a77Var3.O3() == a77Var.O3() && a77Var3.Z0() == a77Var.Z0() && Math.abs(a77Var3.k.date - a77Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = a77Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) yf1Var).currentAccount;
                        z3 = true;
                        j = a77.b2(i3, a77Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = a77Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) yf1Var).currentAccount;
                        j2 = a77.b2(i2, a77Var3.k, z3, false);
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
            fc2 fc2Var3 = fc2Var;
            fc2Var3.z3(a77Var, null, z, z2, false, false);
            fc2Var3.setHighlighted(false);
            fc2Var3.v3(yf1Var.x0);
        }
        fc2Var = fc2Var2;
        z = false;
        if (d2 != ub9Var.f) {
        }
        fc2 fc2Var32 = fc2Var;
        fc2Var32.z3(a77Var, null, z, z2, false, false);
        fc2Var32.setHighlighted(false);
        fc2Var32.v3(yf1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2, types: [nc2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [fl1] */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        trb trbVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup viewGroup3;
        yf1 yf1Var = this.n;
        ArrayList arrayList = yf1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) yf1Var).currentAccount;
                viewGroup3 = new fc2(context, i2);
            } else {
                ?? r5 = (View) arrayList.get(0);
                arrayList.remove(0);
                viewGroup3 = r5;
            }
            fc2 fc2Var = (fc2) viewGroup3;
            fc2Var.setDelegate(new qf1(this));
            fc2Var.setAllowAssistant(true);
            viewGroup2 = viewGroup3;
        } else if (i == 1) {
            ?? rf1Var = new rf1(context);
            rf1Var.setDelegate(new tf1(this));
            viewGroup2 = rf1Var;
        } else if (i == 2) {
            viewGroup2 = new lf2(context, null);
        } else if (i == 10) {
            trbVar = ((e) yf1Var).resourceProvider;
            ?? nc2Var = new nc2(context, trbVar);
            nc2Var.setDelegate(new pdd((Object) this, (byte) 17));
            viewGroup2 = nc2Var;
        } else {
            viewGroup2 = new kb2(context, null);
        }
        return uv6.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        View view = ub9Var.a;
        if ((view instanceof fc2) || (view instanceof fl1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new uf1(this, view, ub9Var));
        }
        if (view instanceof fc2) {
            fc2 fc2Var = (fc2) view;
            fc2Var.getMessageObject();
            fc2Var.setBackgroundDrawable(null);
            fc2Var.n3(true, false);
            fc2Var.setHighlighted(false);
        }
    }
}
