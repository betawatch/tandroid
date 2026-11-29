// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class wla extends tla {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ zla G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public s8b s;
    public final int w;
    public final ula x;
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
    public wla(zla zlaVar, Context context, int i, boolean z) {
        super(zlaVar, context);
        int i2;
        TLRPC.User Y1;
        this.G = zlaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = zlaVar.y1;
        long j = zlaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        s8b s8bVar = null;
        if (!TextUtils.isEmpty(zlaVar.getStoriesHashtag())) {
            s8b s8bVar2 = zlaVar.X1;
            if (s8bVar2 == null) {
                s8bVar2 = new n8b(currentAccount, TextUtils.isEmpty(zlaVar.getStoriesHashtagUsername()) ? null : zlaVar.getStoriesHashtagUsername(), zlaVar.getStoriesHashtag());
                zlaVar.X1 = s8bVar2;
            }
            s8bVar = s8bVar2;
            this.s = s8bVar;
        } else if (zlaVar.getStoriesArea() != null) {
            s8b s8bVar3 = zlaVar.X1;
            if (s8bVar3 == null) {
                s8bVar3 = new n8b(currentAccount, zlaVar.getStoriesArea());
                zlaVar.X1 = s8bVar3;
            }
            s8bVar = s8bVar3;
            this.s = s8bVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (Y1 = ye7.t1(currentAccount).Y1(Long.valueOf(j))) != null && Y1.bot;
            if (i <= 0) {
                s8bVar = eVar.getMessagesController().P1().z(0, i, zlaVar.m1, true);
                this.s = s8bVar;
            } else {
                z8b P1 = eVar.getMessagesController().P1();
                long j2 = zlaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    s8bVar = P1.z(i2, -1, j2, true);
                    this.s = s8bVar;
                }
                i2 = i3;
                s8bVar = P1.z(i2, -1, j2, true);
                this.s = s8bVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (s8bVar != null) {
            this.w = s8bVar.o();
            this.x = new ula(this, eVar.getMessagesController().P1(), zlaVar.m1, this.s.c);
        }
        N();
    }

    @Override // tla, t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override // tla, c99
    public final String F(int i) {
        s67 s67Var;
        TL_stories.StoryItem storyItem;
        s8b s8bVar = this.s;
        if (s8bVar == null || i < 0 || i >= s8bVar.i.size() || (s67Var = (s67) this.s.i.get(i)) == null || (storyItem = s67Var.l) == null) {
            return null;
        }
        return nd6.e0(storyItem.date, true);
    }

    @Override // tla, c99
    public final void I() {
        this.G.n1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        s8b s8bVar;
        if (this.h || (s8bVar = this.s) == null) {
            return false;
        }
        if (s8bVar instanceof m8b) {
            zla zlaVar = this.G;
            TLRPC.User Y1 = ye7.t1(zlaVar.y1.getCurrentAccount()).Y1(Long.valueOf(zlaVar.m1));
            return Y1 != null && Y1.bot && Y1.bot_has_main_app && Y1.bot_can_edit;
        }
        if (i < 0 || i >= s8bVar.i.size()) {
            return false;
        }
        s67 s67Var = (s67) this.s.i.get(i);
        s8b s8bVar2 = this.s;
        if (s8bVar2.f > 0) {
            return true;
        }
        return s8bVar2.m(s67Var.e1());
    }

    public final void N() {
        uka ukaVar;
        uka ukaVar2;
        uka ukaVar3;
        uka ukaVar4;
        s8b s8bVar = this.s;
        if (s8bVar == null || this.h) {
            return;
        }
        zla zlaVar = this.G;
        boolean z = zlaVar.o1;
        uka[] ukaVarArr = zlaVar.n0;
        int[] iArr = zlaVar.p1;
        if ((!z || (zlaVar.n1 && s8bVar.g() > 1)) && this.s.g() > 0 && !zlaVar.s0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (ukaVarArr != null && (ukaVar3 = ukaVarArr[0]) != null && (ukaVar4 = ukaVarArr[1]) != null && ukaVar3.h != null && ukaVar4.h != null) {
                    zlaVar.z1(false);
                }
                zlaVar.n1 = iArr[1] == 1;
            } else if (zlaVar.n1) {
                zlaVar.n1 = false;
                iArr[1] = Math.max(2, rha.q1);
                if (ukaVarArr != null && (ukaVar = ukaVarArr[0]) != null && (ukaVar2 = ukaVarArr[1]) != null && ukaVar.h != null && ukaVar2.h != null) {
                    zlaVar.z1(false);
                }
            }
            zlaVar.o1 = true;
        }
    }

    public final int O() {
        zla zlaVar = this.G;
        gka gkaVar = zlaVar.K;
        int[] iArr = zlaVar.p1;
        return this == gkaVar ? iArr[0] : zlaVar.x1(this) != -1 ? iArr[1] : zlaVar.t1;
    }

    public final void P() {
        if (this.s == null) {
            return;
        }
        int O = O();
        this.s.p(Math.min(100, Math.max(1, O / 2) * O * O), false);
    }

    @Override // tla, aa9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.d0()) ? 0 : this.s.g());
    }

    @Override // tla, aa9
    public final int d(int i) {
        return 19;
    }

    @Override // tla, aa9
    public final int e() {
        return b();
    }

    @Override // aa9
    public void f() {
        if (this.s != null) {
            zla zlaVar = this.G;
            if (zlaVar.l0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = ye7.t1(this.s.c).P1().E(zlaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // tla, aa9
    public final void t(xa9 xa9Var, int i) {
        if (this.s == null || xa9Var.f != 19) {
            return;
        }
        View view = xa9Var.a;
        if (view instanceof dma) {
            dma dmaVar = (dma) view;
            dmaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    dmaVar.g0 = false;
                    dmaVar.k(O(), null, false);
                    dmaVar.e0 = true;
                    return;
                }
                s67 s67Var = (s67) this.s.i.get(size);
                dmaVar.g0 = s67Var != null && this.s.m(s67Var.e1());
                zla zlaVar = this.G;
                dmaVar.setReorder(zlaVar.l0() || dmaVar.g0);
                dmaVar.h = zlaVar.q0();
                dmaVar.k(O(), s67Var, false);
                if (!zlaVar.F1 || s67Var == null) {
                    dmaVar.i(false, false);
                } else {
                    dmaVar.i(zlaVar.c1[(s67.B0(s67Var.k) > zlaVar.m1 ? 1 : (s67.B0(s67Var.k) == zlaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s67Var.e1()) >= 0, true);
                }
                dmaVar.l(this.y, false);
                return;
            }
            y8b y8bVar = (y8b) arrayList.get(i);
            dmaVar.g0 = false;
            s67 s67Var2 = y8bVar.L;
            if (s67Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = y8bVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = y8bVar.f;
                vla vlaVar = new vla(this.s.c, tL_storyItem);
                y8bVar.L = vlaVar;
                vlaVar.m = y8bVar;
                s67Var2 = vlaVar;
            }
            dmaVar.k(O(), s67Var2, false);
            dmaVar.e0 = true;
            dmaVar.setReorder(false);
            dmaVar.i(false, false);
        }
    }

    @Override // tla, aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        xa9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof dma) {
            ((dma) view).e0 = true;
        }
        return x;
    }

    @Override // tla
    public final int L(int i) {
        return i;
    }

    public wla(zla zlaVar, Context context, boolean z) {
        this(zlaVar, context, 0, z);
    }
}
