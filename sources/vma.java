// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class vma extends sma {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ yma G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public s9b s;
    public final int w;
    public final tma x;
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
    public vma(yma ymaVar, Context context, int i, boolean z) {
        super(ymaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = ymaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = ymaVar.y1;
        long j = ymaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        s9b s9bVar = null;
        if (!TextUtils.isEmpty(ymaVar.getStoriesHashtag())) {
            s9b s9bVar2 = ymaVar.X1;
            if (s9bVar2 == null) {
                s9bVar2 = new n9b(currentAccount, TextUtils.isEmpty(ymaVar.getStoriesHashtagUsername()) ? null : ymaVar.getStoriesHashtagUsername(), ymaVar.getStoriesHashtag());
                ymaVar.X1 = s9bVar2;
            }
            s9bVar = s9bVar2;
            this.s = s9bVar;
        } else if (ymaVar.getStoriesArea() != null) {
            s9b s9bVar3 = ymaVar.X1;
            if (s9bVar3 == null) {
                s9bVar3 = new n9b(currentAccount, ymaVar.getStoriesArea());
                ymaVar.X1 = s9bVar3;
            }
            s9bVar = s9bVar3;
            this.s = s9bVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = ef7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                s9bVar = eVar.getMessagesController().O1().z(0, i, ymaVar.m1, true);
                this.s = s9bVar;
            } else {
                z9b O1 = eVar.getMessagesController().O1();
                long j2 = ymaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    s9bVar = O1.z(i2, -1, j2, true);
                    this.s = s9bVar;
                }
                i2 = i3;
                s9bVar = O1.z(i2, -1, j2, true);
                this.s = s9bVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (s9bVar != null) {
            this.w = s9bVar.o();
            this.x = new tma(this, eVar.getMessagesController().O1(), ymaVar.m1, this.s.c);
        }
        N();
    }

    @Override // sma, qa9
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override // sma, z99
    public final String F(int i) {
        a77 a77Var;
        TL_stories.StoryItem storyItem;
        s9b s9bVar = this.s;
        if (s9bVar == null || i < 0 || i >= s9bVar.i.size() || (a77Var = (a77) this.s.i.get(i)) == null || (storyItem = a77Var.l) == null) {
            return null;
        }
        return xd6.e0(storyItem.date, true);
    }

    @Override // sma, z99
    public final void I() {
        this.G.n1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        s9b s9bVar;
        if (this.h || (s9bVar = this.s) == null) {
            return false;
        }
        if (s9bVar instanceof m9b) {
            yma ymaVar = this.G;
            TLRPC.User X1 = ef7.s1(ymaVar.y1.getCurrentAccount()).X1(Long.valueOf(ymaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= s9bVar.i.size()) {
            return false;
        }
        a77 a77Var = (a77) this.s.i.get(i);
        s9b s9bVar2 = this.s;
        if (s9bVar2.f > 0) {
            return true;
        }
        return s9bVar2.m(a77Var.e1());
    }

    public final void N() {
        tla tlaVar;
        tla tlaVar2;
        tla tlaVar3;
        tla tlaVar4;
        s9b s9bVar = this.s;
        if (s9bVar == null || this.h) {
            return;
        }
        yma ymaVar = this.G;
        boolean z = ymaVar.o1;
        tla[] tlaVarArr = ymaVar.n0;
        int[] iArr = ymaVar.p1;
        if ((!z || (ymaVar.n1 && s9bVar.g() > 1)) && this.s.g() > 0 && !ymaVar.s0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (tlaVarArr != null && (tlaVar3 = tlaVarArr[0]) != null && (tlaVar4 = tlaVarArr[1]) != null && tlaVar3.h != null && tlaVar4.h != null) {
                    ymaVar.z1(false);
                }
                ymaVar.n1 = iArr[1] == 1;
            } else if (ymaVar.n1) {
                ymaVar.n1 = false;
                iArr[1] = Math.max(2, qia.q1);
                if (tlaVarArr != null && (tlaVar = tlaVarArr[0]) != null && (tlaVar2 = tlaVarArr[1]) != null && tlaVar.h != null && tlaVar2.h != null) {
                    ymaVar.z1(false);
                }
            }
            ymaVar.o1 = true;
        }
    }

    public final int O() {
        yma ymaVar = this.G;
        fla flaVar = ymaVar.K;
        int[] iArr = ymaVar.p1;
        return this == flaVar ? iArr[0] : ymaVar.x1(this) != -1 ? iArr[1] : ymaVar.t1;
    }

    public final void P() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override // sma, xa9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.d0()) ? 0 : this.s.g());
    }

    @Override // sma, xa9
    public final int d(int i) {
        return 19;
    }

    @Override // sma, xa9
    public final int e() {
        return b();
    }

    @Override // xa9
    public void f() {
        if (this.s != null) {
            yma ymaVar = this.G;
            if (ymaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ef7.s1(this.s.c).O1().E(ymaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // sma, xa9
    public final void t(ub9 ub9Var, int i) {
        if (this.s == null || ub9Var.f != 19) {
            return;
        }
        View view = ub9Var.a;
        if (view instanceof cna) {
            cna cnaVar = (cna) view;
            cnaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    cnaVar.g0 = false;
                    cnaVar.k(O(), null, false);
                    cnaVar.e0 = true;
                    return;
                }
                a77 a77Var = (a77) this.s.i.get(size);
                cnaVar.g0 = a77Var != null && this.s.m(a77Var.e1());
                yma ymaVar = this.G;
                cnaVar.setReorder(ymaVar.l0() || cnaVar.g0);
                cnaVar.h = ymaVar.q0();
                cnaVar.k(O(), a77Var, false);
                if (!ymaVar.F1 || a77Var == null) {
                    cnaVar.i(false, false);
                } else {
                    cnaVar.i(ymaVar.c1[(a77.B0(a77Var.k) > ymaVar.m1 ? 1 : (a77.B0(a77Var.k) == ymaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a77Var.e1()) >= 0, true);
                }
                cnaVar.l(this.y, false);
                return;
            }
            y9b y9bVar = (y9b) arrayList.get(i);
            cnaVar.g0 = false;
            a77 a77Var2 = y9bVar.L;
            if (a77Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = y9bVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = y9bVar.f;
                uma umaVar = new uma(this.s.c, tL_storyItem);
                y9bVar.L = umaVar;
                umaVar.m = y9bVar;
                a77Var2 = umaVar;
            }
            cnaVar.k(O(), a77Var2, false);
            cnaVar.e0 = true;
            cnaVar.setReorder(false);
            cnaVar.i(false, false);
        }
    }

    @Override // sma, xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        ub9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof cna) {
            ((cna) view).e0 = true;
        }
        return x;
    }

    @Override // sma
    public final int L(int i) {
        return i;
    }

    public vma(yma ymaVar, Context context, boolean z) {
        this(ymaVar, context, 0, z);
    }
}
