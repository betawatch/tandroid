// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class x1b extends u1b {
    public final ArrayList H;
    public boolean I;
    public final /* synthetic */ a2b J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public mpb s;
    public final int w;
    public final v1b x;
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
    public x1b(a2b a2bVar, Context context, int i, boolean z) {
        super(a2bVar, context);
        int i2;
        TLRPC.User a2;
        this.J = a2bVar;
        this.r = new ArrayList();
        this.H = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = a2bVar.k1;
        long j = a2bVar.c1;
        int currentAccount = eVar.getCurrentAccount();
        mpb mpbVar = null;
        if (!TextUtils.isEmpty(a2bVar.getStoriesHashtag())) {
            mpb mpbVar2 = a2bVar.K1;
            if (mpbVar2 == null) {
                mpbVar2 = new hpb(currentAccount, TextUtils.isEmpty(a2bVar.getStoriesHashtagUsername()) ? null : a2bVar.getStoriesHashtagUsername(), a2bVar.getStoriesHashtag());
                a2bVar.K1 = mpbVar2;
            }
            mpbVar = mpbVar2;
            this.s = mpbVar;
        } else if (a2bVar.getStoriesArea() != null) {
            mpb mpbVar3 = a2bVar.K1;
            if (mpbVar3 == null) {
                mpbVar3 = new hpb(currentAccount, a2bVar.getStoriesArea());
                a2bVar.K1 = mpbVar3;
            }
            mpbVar = mpbVar3;
            this.s = mpbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (a2 = pq7.v1(currentAccount).a2(Long.valueOf(j))) != null && a2.bot;
            if (i <= 0) {
                mpbVar = eVar.getMessagesController().R1().z(0, i, a2bVar.c1, true);
                this.s = mpbVar;
            } else {
                upb R1 = eVar.getMessagesController().R1();
                long j2 = a2bVar.c1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    mpbVar = R1.z(i2, -1, j2, true);
                    this.s = mpbVar;
                }
                i2 = i3;
                mpbVar = R1.z(i2, -1, j2, true);
                this.s = mpbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (mpbVar != null) {
            this.w = mpbVar.o();
            this.x = new v1b(this, eVar.getMessagesController().R1(), a2bVar.c1, this.s.c);
        }
        N();
    }

    @Override // u1b, to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // u1b, co9
    public final String F(int i) {
        fi7 fi7Var;
        TL_stories.StoryItem storyItem;
        mpb mpbVar = this.s;
        if (mpbVar == null || i < 0 || i >= mpbVar.i.size() || (fi7Var = (fi7) this.s.i.get(i)) == null || (storyItem = fi7Var.l) == null) {
            return null;
        }
        return xo6.e0(storyItem.date, true);
    }

    @Override // u1b, co9
    public final void I() {
        this.J.t1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        mpb mpbVar;
        if (this.h || (mpbVar = this.s) == null) {
            return false;
        }
        if (mpbVar instanceof gpb) {
            a2b a2bVar = this.J;
            TLRPC.User a2 = pq7.v1(a2bVar.k1.getCurrentAccount()).a2(Long.valueOf(a2bVar.c1));
            return a2 != null && a2.bot && a2.bot_has_main_app && a2.bot_can_edit;
        }
        if (i < 0 || i >= mpbVar.i.size()) {
            return false;
        }
        fi7 fi7Var = (fi7) this.s.i.get(i);
        mpb mpbVar2 = this.s;
        if (mpbVar2.f > 0) {
            return true;
        }
        return mpbVar2.m(fi7Var.i1());
    }

    public final void N() {
        w0b w0bVar;
        w0b w0bVar2;
        w0b w0bVar3;
        w0b w0bVar4;
        mpb mpbVar = this.s;
        if (mpbVar == null || this.h) {
            return;
        }
        a2b a2bVar = this.J;
        boolean z = a2bVar.e1;
        w0b[] w0bVarArr = a2bVar.b0;
        int[] iArr = a2bVar.f1;
        if ((!z || (a2bVar.d1 && mpbVar.g() > 1)) && this.s.g() > 0 && !a2bVar.y0()) {
            a2bVar.w();
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (w0bVarArr != null && (w0bVar3 = w0bVarArr[0]) != null && (w0bVar4 = w0bVarArr[1]) != null && w0bVar3.h != null && w0bVar4.h != null) {
                    a2bVar.D1(false);
                }
                a2bVar.d1 = iArr[1] == 1;
            } else if (a2bVar.d1) {
                a2bVar.d1 = false;
                iArr[1] = Math.max(2, yxa.q1);
                if (w0bVarArr != null && (w0bVar = w0bVarArr[0]) != null && (w0bVar2 = w0bVarArr[1]) != null && w0bVar.h != null && w0bVar2.h != null) {
                    a2bVar.D1(false);
                }
            }
            a2bVar.e1 = true;
        }
    }

    public final int O() {
        a2b a2bVar = this.J;
        return this == a2bVar.n ? a2bVar.f1[0] : a2bVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((fi7) this.s.i.get(i)).i1()));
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

    @Override // u1b, zo9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.J.f0()) ? 0 : this.s.g());
    }

    @Override // u1b, zo9
    public final int d(int i) {
        return 19;
    }

    @Override // u1b, zo9
    public final int e() {
        return b();
    }

    @Override // zo9
    public void f() {
        if (this.s != null) {
            a2b a2bVar = this.J;
            if (a2bVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = pq7.v1(this.s.c).R1().E(a2bVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // u1b, zo9
    public final void t(vp9 vp9Var, int i) {
        if (this.s == null || vp9Var.f != 19) {
            return;
        }
        View view = vp9Var.a;
        if (view instanceof d2b) {
            d2b d2bVar = (d2b) view;
            d2bVar.h0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    d2bVar.j0 = false;
                    d2bVar.k(O(), null, false);
                    d2bVar.h0 = true;
                    return;
                }
                fi7 fi7Var = (fi7) this.s.i.get(size);
                d2bVar.j0 = fi7Var != null && this.s.m(fi7Var.i1());
                a2b a2bVar = this.J;
                d2bVar.setReorder(a2bVar.o0() || d2bVar.j0);
                d2bVar.h = a2bVar.w0();
                d2bVar.k(O(), fi7Var, false);
                if (!a2bVar.r1 || fi7Var == null) {
                    d2bVar.j(false, false);
                } else {
                    d2bVar.j(a2bVar.S0[(fi7.E0(fi7Var.k) > a2bVar.c1 ? 1 : (fi7.E0(fi7Var.k) == a2bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fi7Var.i1()) >= 0, true);
                }
                d2bVar.l(this.y, false);
                return;
            }
            tpb tpbVar = (tpb) arrayList.get(i);
            d2bVar.j0 = false;
            fi7 fi7Var2 = tpbVar.O;
            if (fi7Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = tpbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = tpbVar.f;
                w1b w1bVar = new w1b(this.s.c, tL_storyItem);
                tpbVar.O = w1bVar;
                w1bVar.m = tpbVar;
                fi7Var2 = w1bVar;
            }
            d2bVar.k(O(), fi7Var2, false);
            d2bVar.h0 = true;
            d2bVar.setReorder(false);
            d2bVar.j(false, false);
        }
    }

    @Override // u1b, zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        vp9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof d2b) {
            ((d2b) view).h0 = true;
        }
        return x;
    }

    @Override // u1b
    public final int L(int i) {
        return i;
    }
}
