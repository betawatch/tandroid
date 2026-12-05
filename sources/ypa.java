// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ypa extends vpa {
    public final ArrayList E;
    public boolean F;
    public final /* synthetic */ bqa G;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public fdb s;
    public final int w;
    public final wpa x;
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
    public ypa(bqa bqaVar, Context context, int i, boolean z) {
        super(bqaVar, context);
        int i2;
        TLRPC.User X1;
        this.G = bqaVar;
        this.r = new ArrayList();
        this.E = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = bqaVar.y1;
        long j = bqaVar.m1;
        int currentAccount = eVar.getCurrentAccount();
        fdb fdbVar = null;
        if (!TextUtils.isEmpty(bqaVar.getStoriesHashtag())) {
            fdb fdbVar2 = bqaVar.Z1;
            if (fdbVar2 == null) {
                fdbVar2 = new adb(currentAccount, TextUtils.isEmpty(bqaVar.getStoriesHashtagUsername()) ? null : bqaVar.getStoriesHashtagUsername(), bqaVar.getStoriesHashtag());
                bqaVar.Z1 = fdbVar2;
            }
            fdbVar = fdbVar2;
            this.s = fdbVar;
        } else if (bqaVar.getStoriesArea() != null) {
            fdb fdbVar3 = bqaVar.Z1;
            if (fdbVar3 == null) {
                fdbVar3 = new adb(currentAccount, bqaVar.getStoriesArea());
                bqaVar.Z1 = fdbVar3;
            }
            fdbVar = fdbVar3;
            this.s = fdbVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (X1 = kh7.s1(currentAccount).X1(Long.valueOf(j))) != null && X1.bot;
            if (i <= 0) {
                fdbVar = eVar.getMessagesController().O1().z(0, i, bqaVar.m1, true);
                this.s = fdbVar;
            } else {
                mdb O1 = eVar.getMessagesController().O1();
                long j2 = bqaVar.m1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    fdbVar = O1.z(i2, -1, j2, true);
                    this.s = fdbVar;
                }
                i2 = i3;
                fdbVar = O1.z(i2, -1, j2, true);
                this.s = fdbVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (fdbVar != null) {
            this.w = fdbVar.o();
            this.x = new wpa(this, eVar.getMessagesController().O1(), bqaVar.m1, this.s.c);
        }
        N();
    }

    @Override // vpa, sd9
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override // vpa, bd9
    public final String F(int i) {
        e97 e97Var;
        TL_stories.StoryItem storyItem;
        fdb fdbVar = this.s;
        if (fdbVar == null || i < 0 || i >= fdbVar.i.size() || (e97Var = (e97) this.s.i.get(i)) == null || (storyItem = e97Var.l) == null) {
            return null;
        }
        return ag6.e0(storyItem.date, true);
    }

    @Override // vpa, bd9
    public final void I() {
        this.G.r1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        fdb fdbVar;
        if (this.h || (fdbVar = this.s) == null) {
            return false;
        }
        if (fdbVar instanceof zcb) {
            bqa bqaVar = this.G;
            TLRPC.User X1 = kh7.s1(bqaVar.y1.getCurrentAccount()).X1(Long.valueOf(bqaVar.m1));
            return X1 != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit;
        }
        if (i < 0 || i >= fdbVar.i.size()) {
            return false;
        }
        e97 e97Var = (e97) this.s.i.get(i);
        fdb fdbVar2 = this.s;
        if (fdbVar2.f > 0) {
            return true;
        }
        return fdbVar2.m(e97Var.f1());
    }

    public final void N() {
        xoa xoaVar;
        xoa xoaVar2;
        xoa xoaVar3;
        xoa xoaVar4;
        fdb fdbVar = this.s;
        if (fdbVar == null || this.h) {
            return;
        }
        bqa bqaVar = this.G;
        boolean z = bqaVar.o1;
        xoa[] xoaVarArr = bqaVar.n0;
        int[] iArr = bqaVar.p1;
        if ((!z || (bqaVar.n1 && fdbVar.g() > 1)) && this.s.g() > 0 && !bqaVar.w0()) {
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (xoaVarArr != null && (xoaVar3 = xoaVarArr[0]) != null && (xoaVar4 = xoaVarArr[1]) != null && xoaVar3.h != null && xoaVar4.h != null) {
                    bqaVar.E1(false);
                }
                bqaVar.n1 = iArr[1] == 1;
            } else if (bqaVar.n1) {
                bqaVar.n1 = false;
                iArr[1] = Math.max(2, tla.p1);
                if (xoaVarArr != null && (xoaVar = xoaVarArr[0]) != null && (xoaVar2 = xoaVarArr[1]) != null && xoaVar.h != null && xoaVar2.h != null) {
                    bqaVar.E1(false);
                }
            }
            bqaVar.o1 = true;
        }
    }

    public final int O() {
        bqa bqaVar = this.G;
        joa joaVar = bqaVar.K;
        int[] iArr = bqaVar.p1;
        return this == joaVar ? iArr[0] : bqaVar.C1(this) != -1 ? iArr[1] : bqaVar.t1;
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((e97) this.s.i.get(i)).f1()));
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

    @Override // vpa, yd9
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.G.f0()) ? 0 : this.s.g());
    }

    @Override // vpa, yd9
    public final int d(int i) {
        return 19;
    }

    @Override // vpa, yd9
    public final int e() {
        return b();
    }

    @Override // yd9
    public void f() {
        if (this.s != null) {
            bqa bqaVar = this.G;
            if (bqaVar.o0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = kh7.s1(this.s.c).O1().E(bqaVar.m1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // vpa, yd9
    public final void t(ue9 ue9Var, int i) {
        if (this.s == null || ue9Var.f != 19) {
            return;
        }
        View view = ue9Var.a;
        if (view instanceof fqa) {
            fqa fqaVar = (fqa) view;
            fqaVar.e0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    fqaVar.g0 = false;
                    fqaVar.k(O(), null, false);
                    fqaVar.e0 = true;
                    return;
                }
                e97 e97Var = (e97) this.s.i.get(size);
                fqaVar.g0 = e97Var != null && this.s.m(e97Var.f1());
                bqa bqaVar = this.G;
                fqaVar.setReorder(bqaVar.o0() || fqaVar.g0);
                fqaVar.h = bqaVar.u0();
                fqaVar.k(O(), e97Var, false);
                if (!bqaVar.F1 || e97Var == null) {
                    fqaVar.i(false, false);
                } else {
                    fqaVar.i(bqaVar.c1[(e97.B0(e97Var.k) > bqaVar.m1 ? 1 : (e97.B0(e97Var.k) == bqaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(e97Var.f1()) >= 0, true);
                }
                fqaVar.l(this.y, false);
                return;
            }
            ldb ldbVar = (ldb) arrayList.get(i);
            fqaVar.g0 = false;
            e97 e97Var2 = ldbVar.L;
            if (e97Var2 == null) {
                TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                long j = ldbVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                tL_storyItem.messageId = i2;
                tL_storyItem.id = i2;
                tL_storyItem.attachPath = ldbVar.f;
                xpa xpaVar = new xpa(this.s.c, tL_storyItem);
                ldbVar.L = xpaVar;
                xpaVar.m = ldbVar;
                e97Var2 = xpaVar;
            }
            fqaVar.k(O(), e97Var2, false);
            fqaVar.e0 = true;
            fqaVar.setReorder(false);
            fqaVar.i(false, false);
        }
    }

    @Override // vpa, yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        ue9 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof fqa) {
            ((fqa) view).e0 = true;
        }
        return x;
    }

    @Override // vpa
    public final int L(int i) {
        return i;
    }

    public ypa(bqa bqaVar, Context context, boolean z) {
        this(bqaVar, context, 0, z);
    }
}
