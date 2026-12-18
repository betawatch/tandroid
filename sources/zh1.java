// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zh1 extends gn9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ ci1 n;

    public zh1(ci1 ci1Var, Context context) {
        this.n = ci1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        ci1 ci1Var = this.n;
        ArrayList arrayList = ci1Var.t0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (ci1Var.v0) {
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

    @Override // gn9
    public final int b() {
        return this.d;
    }

    @Override // gn9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.t0;
        return ((ug7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // gn9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            ed2 ed2Var = ed2.a;
            return 4;
        }
        return ed2.c((ug7) this.n.t0.get((r0.size() - (i - this.f)) - 1)).ordinal();
    }

    @Override // gn9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // gn9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // gn9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // gn9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // gn9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // gn9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        bf2 bf2Var;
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
        View view = co9Var.a;
        ci1 ci1Var = this.n;
        ArrayList arrayList = ci1Var.t0;
        if (i == this.e) {
            ((ge2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        ug7 ug7Var = (ug7) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof bf2)) {
            if (view instanceof hn1) {
                hn1 hn1Var = (hn1) view;
                hn1Var.setMessageObject(ug7Var);
                hn1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        bf2 bf2Var2 = (bf2) view;
        bf2Var2.l6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(ug7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == co9Var.f) {
            ug7 ug7Var2 = (ug7) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = ug7Var2.T3() == ug7Var.T3() && ug7Var2.a1() == ug7Var.a1() && Math.abs(ug7Var2.k.date - ug7Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = ug7Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) ci1Var).currentAccount;
                    j3 = ug7.e2(i5, ug7Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = ug7Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) ci1Var).currentAccount;
                    bf2Var = bf2Var2;
                    j4 = ug7.e2(i4, ug7Var2.k, true, false);
                } else {
                    bf2Var = bf2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                bf2Var = bf2Var2;
            }
            if (d2 != co9Var.f) {
                ug7 ug7Var3 = (ug7) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(ug7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && ug7Var3.T3() == ug7Var.T3() && ug7Var3.a1() == ug7Var.a1() && Math.abs(ug7Var3.k.date - ug7Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = ug7Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) ci1Var).currentAccount;
                        z3 = true;
                        j = ug7.e2(i3, ug7Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = ug7Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) ci1Var).currentAccount;
                        j2 = ug7.e2(i2, ug7Var3.k, z3, false);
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
            bf2 bf2Var3 = bf2Var;
            bf2Var3.D3(ug7Var, null, z, z2, false, false);
            bf2Var3.setHighlighted(false);
            bf2Var3.z3(ci1Var.A0);
        }
        bf2Var = bf2Var2;
        z = false;
        if (d2 != co9Var.f) {
        }
        bf2 bf2Var32 = bf2Var;
        bf2Var32.D3(ug7Var, null, z, z2, false, false);
        bf2Var32.setHighlighted(false);
        bf2Var32.z3(ci1Var.A0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v7, types: [hn1] */
    /* JADX WARN: Type inference failed for: r7v2, types: [jf2] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        f6c f6cVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup bf2Var;
        ci1 ci1Var = this.n;
        ArrayList arrayList = ci1Var.h;
        ed2 ed2Var = ed2.P[i];
        ed2 ed2Var2 = ed2.a;
        Context context = this.c;
        if (ed2Var == ed2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) ci1Var).currentAccount;
                bf2Var = new bf2(context, i2);
            } else {
                ?? r6 = (View) arrayList.get(0);
                arrayList.remove(0);
                bf2Var = r6;
            }
            bf2 bf2Var2 = (bf2) bf2Var;
            bf2Var2.setDelegate(new vh1(this));
            bf2Var2.setAllowAssistant(true);
            viewGroup2 = bf2Var;
        } else if (ed2Var.b()) {
            ?? A = hn1.A(context, ed2Var, false, null);
            A.setAlwaysVisibleToUser(true);
            A.setDelegate(new xh1(this));
            viewGroup2 = A;
        } else if (ed2Var == ed2.c) {
            viewGroup2 = new mi2(context, null);
        } else if (ed2Var == ed2.s) {
            f6cVar = ((e) ci1Var).resourceProvider;
            ?? jf2Var = new jf2(context, f6cVar);
            jf2Var.setDelegate(new sud((Object) this, (byte) 16));
            viewGroup2 = jf2Var;
        } else {
            viewGroup2 = new ge2(context, null);
        }
        return ny6.g(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        byte b = 0;
        if ((view instanceof bf2) || (view instanceof hn1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new yh1(this, view, co9Var, b));
        }
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            bf2Var.getMessageObject();
            bf2Var.setBackgroundDrawable(null);
            bf2Var.r3(true, false);
            bf2Var.setHighlighted(false);
        }
    }
}
