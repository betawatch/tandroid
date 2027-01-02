// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class wga extends uga {
    public final ArrayList H;
    public boolean I;
    public final /* synthetic */ yga J;
    public final boolean h;
    public final int n;
    public final ArrayList r;
    public g3b s;
    public final int w;
    public final vga x;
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
    public wga(yga ygaVar, Context context, int i, boolean z) {
        super(ygaVar, context);
        int i2;
        w8d b2;
        this.J = ygaVar;
        this.r = new ArrayList();
        this.H = new ArrayList();
        this.h = z;
        this.n = i;
        e eVar = ygaVar.k1;
        long j = ygaVar.c1;
        int currentAccount = eVar.getCurrentAccount();
        g3b g3bVar = null;
        if (!TextUtils.isEmpty(ygaVar.getStoriesHashtag())) {
            g3b g3bVar2 = ygaVar.K1;
            if (g3bVar2 == null) {
                g3bVar2 = new b3b(currentAccount, TextUtils.isEmpty(ygaVar.getStoriesHashtagUsername()) ? null : ygaVar.getStoriesHashtagUsername(), ygaVar.getStoriesHashtag());
                ygaVar.K1 = g3bVar2;
            }
            g3bVar = g3bVar2;
            this.s = g3bVar;
        } else if (ygaVar.getStoriesArea() != null) {
            g3b g3bVar3 = ygaVar.K1;
            if (g3bVar3 == null) {
                g3bVar3 = new b3b(currentAccount, ygaVar.getStoriesArea());
                ygaVar.K1 = g3bVar3;
            }
            g3bVar = g3bVar3;
            this.s = g3bVar;
        } else if (z) {
            int i3 = 1;
            Object[] objArr = j <= 0 && (b2 = rd7.w1(currentAccount).b2(Long.valueOf(j))) != null && b2.bot;
            if (i <= 0) {
                g3bVar = eVar.getMessagesController().S1().z(0, i, ygaVar.c1, true);
                this.s = g3bVar;
            } else {
                o3b S1 = eVar.getMessagesController().S1();
                long j2 = ygaVar.c1;
                if (objArr == true) {
                    i3 = 4;
                } else if (!z) {
                    i2 = 0;
                    g3bVar = S1.z(i2, -1, j2, true);
                    this.s = g3bVar;
                }
                i2 = i3;
                g3bVar = S1.z(i2, -1, j2, true);
                this.s = g3bVar;
            }
        } else {
            int i32 = 1;
            if (j <= 0) {
            }
            if (i <= 0) {
            }
        }
        if (g3bVar != null) {
            this.w = g3bVar.o();
            this.x = new vga(this, eVar.getMessagesController().S1(), ygaVar.c1, this.s.c);
        }
        N();
    }

    @Override // uga, z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    @Override // uga, i79
    public final String F(int i) {
        n57 n57Var;
        i0d i0dVar;
        g3b g3bVar = this.s;
        if (g3bVar == null || i < 0 || i >= g3bVar.i.size() || (n57Var = (n57) this.s.i.get(i)) == null || (i0dVar = n57Var.l) == null) {
            return null;
        }
        return md6.e0(i0dVar.date, true);
    }

    @Override // uga, i79
    public final void I() {
        this.J.u1(this.h ? 9 : 8, true);
    }

    public final boolean M(int i) {
        g3b g3bVar;
        if (this.h || (g3bVar = this.s) == null) {
            return false;
        }
        if (g3bVar instanceof a3b) {
            yga ygaVar = this.J;
            w8d b2 = rd7.w1(ygaVar.k1.getCurrentAccount()).b2(Long.valueOf(ygaVar.c1));
            return b2 != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
        }
        if (i < 0 || i >= g3bVar.i.size()) {
            return false;
        }
        n57 n57Var = (n57) this.s.i.get(i);
        g3b g3bVar2 = this.s;
        if (g3bVar2.f > 0) {
            return true;
        }
        return g3bVar2.m(n57Var.j1());
    }

    public final void N() {
        ega egaVar;
        ega egaVar2;
        ega egaVar3;
        ega egaVar4;
        g3b g3bVar = this.s;
        if (g3bVar == null || this.h) {
            return;
        }
        yga ygaVar = this.J;
        boolean z = ygaVar.e1;
        ega[] egaVarArr = ygaVar.b0;
        int[] iArr = ygaVar.f1;
        if ((!z || (ygaVar.d1 && g3bVar.g() > 1)) && this.s.g() > 0 && !ygaVar.z0()) {
            ygaVar.w();
            if (this.s.g() < 5) {
                iArr[1] = this.s.g();
                if (egaVarArr != null && (egaVar3 = egaVarArr[0]) != null && (egaVar4 = egaVarArr[1]) != null && egaVar3.h != null && egaVar4.h != null) {
                    ygaVar.E1(false);
                }
                ygaVar.d1 = iArr[1] == 1;
            } else if (ygaVar.d1) {
                ygaVar.d1 = false;
                iArr[1] = Math.max(2, yda.q1);
                if (egaVarArr != null && (egaVar = egaVarArr[0]) != null && (egaVar2 = egaVarArr[1]) != null && egaVar.h != null && egaVar2.h != null) {
                    ygaVar.E1(false);
                }
            }
            ygaVar.e1 = true;
        }
    }

    public final int O() {
        yga ygaVar = this.J;
        return this == ygaVar.n ? ygaVar.f1[0] : ygaVar.f1[1];
    }

    public final ArrayList P() {
        ArrayList arrayList = new ArrayList();
        if (this.s != null) {
            for (int i = 0; i < this.s.i.size(); i++) {
                arrayList.add(Integer.valueOf(((n57) this.s.i.get(i)).j1()));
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

    @Override // uga, d89
    public final int b() {
        if (this.s == null) {
            return 0;
        }
        return this.r.size() + ((this.s.l() && this.J.g0()) ? 0 : this.s.g());
    }

    @Override // uga, d89
    public final int d(int i) {
        return 19;
    }

    @Override // uga, d89
    public final int e() {
        return b();
    }

    @Override // d89
    public void f() {
        if (this.s != null) {
            yga ygaVar = this.J;
            if (ygaVar.p0()) {
                ArrayList arrayList = this.r;
                arrayList.clear();
                ArrayList E = rd7.w1(this.s.c).S1().E(ygaVar.c1);
                if (E != null) {
                    arrayList.addAll(E);
                }
            }
        }
        super.f();
        N();
    }

    @Override // uga, d89
    public final void t(z89 z89Var, int i) {
        if (this.s == null || z89Var.f != 19) {
            return;
        }
        View view = z89Var.a;
        if (view instanceof bha) {
            bha bhaVar = (bha) view;
            bhaVar.h0 = true;
            ArrayList arrayList = this.r;
            if (i < 0 || i >= arrayList.size()) {
                int size = i - arrayList.size();
                if (size < 0 || size >= this.s.i.size()) {
                    bhaVar.j0 = false;
                    bhaVar.k(O(), null, false);
                    bhaVar.h0 = true;
                    return;
                }
                n57 n57Var = (n57) this.s.i.get(size);
                bhaVar.j0 = n57Var != null && this.s.m(n57Var.j1());
                yga ygaVar = this.J;
                bhaVar.setReorder(ygaVar.p0() || bhaVar.j0);
                bhaVar.h = ygaVar.x0();
                bhaVar.k(O(), n57Var, false);
                if (!ygaVar.r1 || n57Var == null) {
                    bhaVar.j(false, false);
                } else {
                    bhaVar.j(ygaVar.S0[(n57.E0(n57Var.k) > ygaVar.c1 ? 1 : (n57.E0(n57Var.k) == ygaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(n57Var.j1()) >= 0, true);
                }
                bhaVar.l(this.y, false);
                return;
            }
            n3b n3bVar = (n3b) arrayList.get(i);
            bhaVar.j0 = false;
            n57 n57Var2 = n3bVar.O;
            if (n57Var2 == null) {
                k0d k0dVar = new k0d();
                long j = n3bVar.a;
                int i2 = (int) (j ^ (j >>> 32));
                k0dVar.messageId = i2;
                k0dVar.id = i2;
                k0dVar.attachPath = n3bVar.f;
                ms0 ms0Var = new ms0(this.s.c, k0dVar, (byte) 9);
                n3bVar.O = ms0Var;
                ms0Var.m = n3bVar;
                n57Var2 = ms0Var;
            }
            bhaVar.k(O(), n57Var2, false);
            bhaVar.h0 = true;
            bhaVar.setReorder(false);
            bhaVar.j(false, false);
        }
    }

    @Override // uga, d89
    public final z89 x(ViewGroup viewGroup, int i) {
        z89 x = super.x(viewGroup, i);
        View view = x.a;
        if (view instanceof bha) {
            ((bha) view).h0 = true;
        }
        return x;
    }

    @Override // uga
    public final int L(int i) {
        return i;
    }
}
