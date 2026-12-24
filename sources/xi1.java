// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xi1 extends zo9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ aj1 n;

    public xi1(aj1 aj1Var, Context context) {
        this.n = aj1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        aj1 aj1Var = this.n;
        ArrayList arrayList = aj1Var.t0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (aj1Var.v0) {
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

    @Override // zo9
    public final int b() {
        return this.d;
    }

    @Override // zo9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.t0;
        return ((fi7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // zo9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            fe2 fe2Var = fe2.a;
            return 4;
        }
        return fe2.c((fi7) this.n.t0.get((r0.size() - (i - this.f)) - 1)).ordinal();
    }

    @Override // zo9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // zo9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // zo9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // zo9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // zo9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // zo9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bc, code lost:
    
        if (r12 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0139  */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        eg2 eg2Var;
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
        View view = vp9Var.a;
        aj1 aj1Var = this.n;
        ArrayList arrayList = aj1Var.t0;
        if (i == this.e) {
            ((hf2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        fi7 fi7Var = (fi7) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof eg2)) {
            if (view instanceof fo1) {
                fo1 fo1Var = (fo1) view;
                fo1Var.setMessageObject(fi7Var);
                fo1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        eg2 eg2Var2 = (eg2) view;
        eg2Var2.l6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(fi7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == vp9Var.f) {
            fi7 fi7Var2 = (fi7) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = fi7Var2.a4() == fi7Var.a4() && fi7Var2.d1() == fi7Var.d1() && Math.abs(fi7Var2.k.date - fi7Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = fi7Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) aj1Var).currentAccount;
                    j3 = fi7.i2(i5, fi7Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = fi7Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) aj1Var).currentAccount;
                    eg2Var = eg2Var2;
                    j4 = fi7.i2(i4, fi7Var2.k, true, false);
                } else {
                    eg2Var = eg2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                eg2Var = eg2Var2;
            }
            if (d2 != vp9Var.f) {
                fi7 fi7Var3 = (fi7) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(fi7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && fi7Var3.a4() == fi7Var.a4() && fi7Var3.d1() == fi7Var.d1() && Math.abs(fi7Var3.k.date - fi7Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = fi7Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) aj1Var).currentAccount;
                        z3 = true;
                        j = fi7.i2(i3, fi7Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = fi7Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) aj1Var).currentAccount;
                        j2 = fi7.i2(i2, fi7Var3.k, z3, false);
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
            eg2 eg2Var3 = eg2Var;
            eg2Var3.L3(fi7Var, null, z, z2, false);
            eg2Var3.setHighlighted(false);
            eg2Var3.H3(aj1Var.A0);
        }
        eg2Var = eg2Var2;
        z = false;
        if (d2 != vp9Var.f) {
        }
        eg2 eg2Var32 = eg2Var;
        eg2Var32.L3(fi7Var, null, z, z2, false);
        eg2Var32.setHighlighted(false);
        eg2Var32.H3(aj1Var.A0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [fo1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [ng2] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup eg2Var;
        aj1 aj1Var = this.n;
        ArrayList arrayList = aj1Var.h;
        fe2 fe2Var = fe2.P[i];
        fe2 fe2Var2 = fe2.a;
        Context context = this.c;
        if (fe2Var == fe2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) aj1Var).currentAccount;
                eg2Var = new eg2(context, i2);
            } else {
                ?? r6 = (View) arrayList.get(0);
                arrayList.remove(0);
                eg2Var = r6;
            }
            eg2 eg2Var2 = (eg2) eg2Var;
            eg2Var2.setDelegate(new ti1(this));
            eg2Var2.setAllowAssistant(true);
            viewGroup2 = eg2Var;
        } else if (fe2Var.b()) {
            ?? z = fo1.z(context, fe2Var, false, null);
            z.setAlwaysVisibleToUser(true);
            z.setDelegate(new vi1(this));
            viewGroup2 = z;
        } else if (fe2Var == fe2.c) {
            viewGroup2 = new qj2(context, null);
        } else if (fe2Var == fe2.s) {
            h8cVar = ((e) aj1Var).resourceProvider;
            ?? ng2Var = new ng2(context, h8cVar);
            ng2Var.setDelegate(new fxd((Object) this, (byte) 16));
            viewGroup2 = ng2Var;
        } else {
            viewGroup2 = new hf2(context, null);
        }
        return yz6.g(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        byte b = 0;
        if ((view instanceof eg2) || (view instanceof fo1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new wi1(this, view, vp9Var, b));
        }
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            eg2Var.getMessageObject();
            eg2Var.setBackgroundDrawable(null);
            eg2Var.z3(true, false);
            eg2Var.setHighlighted(false);
        }
    }
}
