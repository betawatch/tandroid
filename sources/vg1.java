// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vg1 extends sc9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final /* synthetic */ yg1 n;

    public vg1(yg1 yg1Var, Context context) {
        this.n = yg1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        yg1 yg1Var = this.n;
        ArrayList arrayList = yg1Var.q0;
        if (arrayList.isEmpty()) {
            this.e = -1;
            this.f = -1;
            this.h = -1;
            return;
        }
        if (yg1Var.s0) {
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

    @Override // sc9
    public final int b() {
        return this.d;
    }

    @Override // sc9
    public final long c(int i) {
        if (i < this.f || i >= this.h) {
            return i == this.e ? 2L : 5L;
        }
        ArrayList arrayList = this.n.q0;
        return ((u87) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
    }

    @Override // sc9
    public final int d(int i) {
        if (i < this.f || i >= this.h) {
            return 4;
        }
        return ((u87) this.n.q0.get((r0.size() - (i - this.f)) - 1)).U;
    }

    @Override // sc9
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // sc9
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // sc9
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // sc9
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // sc9
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // sc9
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
    
        if (r13 != r7) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        md2 md2Var;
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
        View view = pd9Var.a;
        yg1 yg1Var = this.n;
        ArrayList arrayList = yg1Var.q0;
        if (i == this.e) {
            ((rc2) view).setProgressVisible(true);
            return;
        }
        if (i < this.f || i >= this.h) {
            return;
        }
        u87 u87Var = (u87) arrayList.get((arrayList.size() - (i - this.f)) - 1);
        if (!(view instanceof md2)) {
            if (view instanceof fm1) {
                fm1 fm1Var = (fm1) view;
                fm1Var.setMessageObject(u87Var);
                fm1Var.setAlpha(1.0f);
                return;
            }
            return;
        }
        md2 md2Var2 = (md2) view;
        md2Var2.i6 = true;
        int i6 = i + 1;
        int d = d(i6);
        int d2 = d(i - 1);
        if (!(u87Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == pd9Var.f) {
            u87 u87Var2 = (u87) arrayList.get((arrayList.size() - (i6 - this.f)) - 1);
            z = u87Var2.P3() == u87Var.P3() && u87Var2.a1() == u87Var.a1() && Math.abs(u87Var2.k.date - u87Var.k.date) <= 300;
            if (z) {
                TLRPC.TL_forumTopic tL_forumTopic = u87Var.j1;
                if (tL_forumTopic == null) {
                    i5 = ((e) yg1Var).currentAccount;
                    j3 = u87.c2(i5, u87Var.k, true, false);
                } else {
                    j3 = tL_forumTopic.id;
                }
                TLRPC.TL_forumTopic tL_forumTopic2 = u87Var2.j1;
                if (tL_forumTopic2 == null) {
                    i4 = ((e) yg1Var).currentAccount;
                    md2Var = md2Var2;
                    j4 = u87.c2(i4, u87Var2.k, true, false);
                } else {
                    md2Var = md2Var2;
                    j4 = tL_forumTopic2.id;
                }
            } else {
                md2Var = md2Var2;
            }
            if (d2 != pd9Var.f) {
                u87 u87Var3 = (u87) arrayList.get(arrayList.size() - (i - this.f));
                boolean z4 = !(u87Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && u87Var3.P3() == u87Var.P3() && u87Var3.a1() == u87Var.a1() && Math.abs(u87Var3.k.date - u87Var.k.date) <= 300;
                if (z4) {
                    TLRPC.TL_forumTopic tL_forumTopic3 = u87Var.j1;
                    if (tL_forumTopic3 == null) {
                        i3 = ((e) yg1Var).currentAccount;
                        z3 = true;
                        j = u87.c2(i3, u87Var.k, true, false);
                    } else {
                        z3 = true;
                        j = tL_forumTopic3.id;
                    }
                    TLRPC.TL_forumTopic tL_forumTopic4 = u87Var3.j1;
                    if (tL_forumTopic4 == null) {
                        i2 = ((e) yg1Var).currentAccount;
                        j2 = u87.c2(i2, u87Var3.k, z3, false);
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
            md2 md2Var3 = md2Var;
            md2Var3.z3(u87Var, null, z, z2, false, false);
            md2Var3.setHighlighted(false);
            md2Var3.v3(yg1Var.x0);
        }
        md2Var = md2Var2;
        z = false;
        if (d2 != pd9Var.f) {
        }
        md2 md2Var32 = md2Var;
        md2Var32.z3(u87Var, null, z, z2, false, false);
        md2Var32.setHighlighted(false);
        md2Var32.v3(yg1Var.x0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2, types: [ud2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [fm1] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        stb stbVar;
        ViewGroup viewGroup2;
        int i2;
        ViewGroup viewGroup3;
        yg1 yg1Var = this.n;
        ArrayList arrayList = yg1Var.h;
        Context context = this.c;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                i2 = ((e) yg1Var).currentAccount;
                viewGroup3 = new md2(context, i2);
            } else {
                ?? r5 = (View) arrayList.get(0);
                arrayList.remove(0);
                viewGroup3 = r5;
            }
            md2 md2Var = (md2) viewGroup3;
            md2Var.setDelegate(new qg1(this));
            md2Var.setAllowAssistant(true);
            viewGroup2 = viewGroup3;
        } else if (i == 1) {
            ?? rg1Var = new rg1(context);
            rg1Var.setDelegate(new tg1(this));
            viewGroup2 = rg1Var;
        } else if (i == 2) {
            viewGroup2 = new sg2(context, null);
        } else if (i == 10) {
            stbVar = ((e) yg1Var).resourceProvider;
            ?? ud2Var = new ud2(context, stbVar);
            ud2Var.setDelegate(new rfd(this));
            viewGroup2 = ud2Var;
        } else {
            viewGroup2 = new rc2(context, null);
        }
        return x07.h(viewGroup2, viewGroup2, -1, -2);
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        View view = pd9Var.a;
        byte b = 0;
        if ((view instanceof md2) || (view instanceof fm1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new ug1(this, view, pd9Var, b));
        }
        if (view instanceof md2) {
            md2 md2Var = (md2) view;
            md2Var.getMessageObject();
            md2Var.setBackgroundDrawable(null);
            md2Var.n3(true, false);
            md2Var.setHighlighted(false);
        }
    }
}
