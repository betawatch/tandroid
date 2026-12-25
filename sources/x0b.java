// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class x0b extends u0b {
    public final ArrayList H;
    public boolean I;
    public final /* synthetic */ a1b J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public nob s;
    public final int w;
    public final v0b x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
    
        r19.s = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x0b(a1b a1bVar, Context context, int i, boolean z) {
        super(a1bVar, context);
        int i2;
        TLRPC.User b2;
        this.J = a1bVar;
        this.r = new ArrayList();
        this.H = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = a1bVar.k1;
        long j = a1bVar.c1;
        int currentAccount = eVar.getCurrentAccount();
        nob nobVar = null;
        if (!TextUtils.isEmpty(a1bVar.getStoriesHashtag())) {
            nob nobVar2 = a1bVar.K1;
            if (nobVar2 == null) {
                nobVar2 = new iob(currentAccount, TextUtils.isEmpty(a1bVar.getStoriesHashtagUsername()) ? null : a1bVar.getStoriesHashtagUsername(), a1bVar.getStoriesHashtag());
                a1bVar.K1 = nobVar2;
            }
            nobVar = nobVar2;
            this.s = nobVar;
        } else if (a1bVar.getStoriesArea() != null) {
            nob nobVar3 = a1bVar.K1;
            if (nobVar3 == null) {
                nobVar3 = new iob(currentAccount, a1bVar.getStoriesArea());
                a1bVar.K1 = nobVar3;
            }
            nobVar = nobVar3;
            this.s = nobVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (b2 = cq7.w1(currentAccount).b2(Long.valueOf(j))) != null && b2.bot;
            if (i <= 0) {
                nobVar = eVar.getMessagesController().S1().z(0, i, a1bVar.c1, true);
                this.s = nobVar;
            } else {
                uob S1 = eVar.getMessagesController().S1();
                long j2 = a1bVar.c1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    nobVar = S1.z(i2, -1, j2, true);
                    this.s = nobVar;
                }
                i2 = i3;
                nobVar = S1.z(i2, -1, j2, true);
                this.s = nobVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (nobVar != null) {
            this.w = nobVar.o();
            this.x = new v0b(this, eVar.getMessagesController().S1(), a1bVar.c1, this.s.c);
        }
        N();
    }

    @Override // u0b, tn9
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override // u0b, cn9
    public final String F(int i) {
        qh7 qh7Var;
        TL_stories.StoryItem storyItem;
        nob nobVar = this.s;
        if (nobVar == null || i < 0 || i >= nobVar.i.size() || (qh7Var = (qh7) this.s.i.get(i)) == null || (storyItem = qh7Var.l) == null) {
            return null;
        }
        return uo6.e0(storyItem.date, true);
    }

    @Override // u0b, cn9
    public final void I() {
        this.J.t1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        nob nobVar;
        if (this.h || (nobVar = this.s) == null) {
            return false;
        }
        if (nobVar instanceof hob) {
            a1b a1bVar = this.J;
            TLRPC.User b2 = cq7.w1(a1bVar.k1.getCurrentAccount()).b2(Long.valueOf(a1bVar.c1));
            return b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
        }
        if (i < 0 || i >= nobVar.i.size()) {
            return false;
        }
        qh7 qh7Var = (qh7) this.s.i.get(i);
        nob nobVar2 = this.s;
        if (nobVar2.f > 0) {
            return true;
        }
        return nobVar2.m(qh7Var.i1());
    }

    public final void N() {
        wza wzaVar;
        wza wzaVar2;
        wza wzaVar3;
        wza wzaVar4;
        nob nobVar = this.s;
        if (nobVar == null || this.h) {
            return;
        }
        a1b a1bVar = this.J;
        boolean z = a1bVar.e1;
        wza[] wzaVarArr = a1bVar.b0;
        int[] iArr = a1bVar.f1;
        if ((!z || (a1bVar.d1 && nobVar.g() > 1)) && this.s.g() > 0 && !a1bVar.y0()) {
            a1bVar.w();
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (wzaVarArr != null && (wzaVar3 = wzaVarArr[0]) != null && (wzaVar4 = wzaVarArr[1]) != null && wzaVar3.h != null && wzaVar4.h != null) {
                    a1bVar.D1(false);
                }
                a1bVar.d1 = iArr[1] == 1;
            } else if (a1bVar.d1) {
                a1bVar.d1 = false;
                iArr[1] = Math.max(2, xwa.q1);
                if (wzaVarArr != null && (wzaVar = wzaVarArr[0]) != null && (wzaVar2 = wzaVarArr[1]) != null && wzaVar.h != null && wzaVar2.h != null) {
                    a1bVar.D1(false);
                }
            }
            a1bVar.e1 = true;
        }
    }

    public final int O() {
        a1b a1bVar = this.J;
        return this == a1bVar.n ? a1bVar.f1[0] : a1bVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((qh7) this.s.i.get(i)).i1()));
            }
        }
        return arrayList;
    }

    public final void Q() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override // u0b, zn9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.J.f0()) ? 0 : this.s.g());
    }

    @Override // u0b, zn9
    public final int d(int i) {
        return 19;
    }

    @Override // u0b, zn9
    public final int e() {
        return b();
    }

    @Override // zn9
    public void f() {
        if (this.s != null) {
            a1b a1bVar = this.J;
            if (a1bVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = cq7.w1(this.s.c).S1().E(a1bVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // u0b, zn9
    public final void t(vo9 vo9Var, int i) {
        if (this.s == null || vo9Var.f != 19) {
            return;
        }
        View view = vo9Var.a;
        if (view instanceof d1b) {
            d1b d1bVar = (d1b) view;
            d1bVar.h0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    d1bVar.j0 = false;
                    d1bVar.k(O(), null, false);
                    d1bVar.h0 = true;
                    return;
                }
                qh7 qh7Var = (qh7) this.s.i.get(size);
                d1bVar.j0 = qh7Var != null && this.s.m(qh7Var.i1());
                a1b a1bVar = this.J;
                d1bVar.setReorder(a1bVar.o0() || d1bVar.j0);
                d1bVar.h = a1bVar.w0();
                d1bVar.k(O(), qh7Var, false);
                if (!a1bVar.r1 || qh7Var == null) {
                    d1bVar.j(false, false);
                } else {
                    d1bVar.j(a1bVar.S0[(qh7.E0(qh7Var.k) > a1bVar.c1 ? 1 : (qh7.E0(qh7Var.k) == a1bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(qh7Var.i1()) >= 0, true);
                }
                d1bVar.l(this.y, false);
                return;
            }
            tob tobVar = (tob) arrayList.get(i);
            d1bVar.j0 = false;
            qh7 qh7Var2 = tobVar.O;
            if (qh7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = tobVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = tobVar.f;
                w0b w0bVar = new w0b(this.s.c, tL_storyItem);
                tobVar.O = w0bVar;
                w0bVar.m = tobVar;
                qh7Var2 = w0bVar;
            }
            d1bVar.k(O(), qh7Var2, false);
            d1bVar.h0 = true;
            d1bVar.setReorder(false);
            d1bVar.j(false, false);
        }
    }

    @Override // u0b, zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        vo9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof d1b) {
            ((d1b) view).h0 = true;
        }
        return x;
    }

    @Override // u0b
    public final int L(int i) {
        return i;
    }
}
