// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class zna extends cb9 {
    public final Context c;
    public boolean d;
    public as2 e;
    public final /* synthetic */ foa f;

    public zna(foa foaVar, Context context) {
        this.f = foaVar;
        this.c = context;
    }

    @Override // tb9
    public boolean D(zc9 zc9Var) {
        return false;
    }

    @Override // cb9
    public final boolean E(ub9 ub9Var) {
        foa foaVar = this.f;
        if (!foaVar.q0()) {
            int ceil = (int) Math.ceil(e() / ((this == foaVar.K || foaVar.x1(this) != -1) ? foaVar.p1[0] : foaVar.t1));
            if (ub9Var.getChildCount() != 0 && ub9Var.getChildAt(0).getMeasuredHeight() * ceil > ub9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // cb9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((ena) arrayList.get(i2)).b) {
                return ((ena) arrayList.get(i2)).a;
            }
        }
        return ((ena) m00.g(1, arrayList)).a;
    }

    @Override // cb9
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ub9Var.getChildAt(0).getMeasuredHeight();
        foa foaVar = this.f;
        if (foaVar.y1(this) != -1 || this == foaVar.L) {
            i = foaVar.t1;
        } else {
            int x1 = foaVar.x1(this);
            int[] iArr2 = foaVar.p1;
            i = x1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = ub9Var.getMeasuredHeight() - ub9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // cb9
    public final float H(ub9 ub9Var) {
        int i;
        foa foaVar = this.f;
        if (this == foaVar.L || foaVar.y1(this) != -1) {
            i = foaVar.t1;
        } else {
            int x1 = foaVar.x1(this);
            int[] iArr = foaVar.p1;
            i = x1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ub9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = ub9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(ub9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - ub9Var.getPaddingTop())) / ((ceil * measuredHeight) - (ub9Var.getMeasuredHeight() - ub9Var.getPaddingTop()));
    }

    @Override // cb9
    public void I() {
        this.f.n1(0, true);
    }

    @Override // cb9
    public final void J(ub9 ub9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ub9Var.getChildCount(); i2++) {
                View childAt = ub9Var.getChildAt(i2);
                if (childAt instanceof joa) {
                    i = ((joa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, ub9Var, true);
            }
        }
    }

    @Override // cb9
    public final void K() {
        this.d = true;
        zma P = this.f.P(0);
        if (P != null) {
            foa.m1(P, null, false);
        }
    }

    public int L(int i) {
        return this.f.w1[0].m + i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r0[1] != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (r5[1] != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0082, code lost:
    
        if (r3[1] != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0086, code lost:
    
        if (r0.l == false) goto L39;
     */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        foa foaVar = this.f;
        boolean B = bh3.B(foaVar.m1);
        una[] unaVarArr = foaVar.w1;
        if (B) {
            if (unaVarArr[0].a.size() != 0 || unaVarArr[0].g) {
                if (unaVarArr[0].a.size() == 0) {
                    boolean[] zArr = unaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = unaVarArr[0].c().size() + unaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = unaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        una unaVar = unaVarArr[0];
        if (unaVar.o) {
            return unaVar.e();
        }
        if (unaVar.a.size() != 0 || unaVarArr[0].g) {
            if (unaVarArr[0].a.size() == 0) {
                una unaVar2 = unaVarArr[0];
                boolean[] zArr3 = unaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (unaVarArr[0].e() != 0) {
                return Math.max(unaVarArr[0].e(), unaVarArr[0].c().size() + unaVarArr[0].d());
            }
            size = unaVarArr[0].c().size() + unaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            una unaVar3 = unaVarArr[0];
            boolean[] zArr4 = unaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = unaVar3.r;
            if ((z ? unaVar3.u : unaVar3.n) != 0) {
                return (z ? unaVar3.u : unaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // cc9
    public int d(int i) {
        una[] unaVarArr = this.f.w1;
        if (!this.d && unaVarArr[0].c().size() == 0) {
            una unaVar = unaVarArr[0];
            if (!unaVar.g && unaVar.l) {
                return 2;
            }
        }
        unaVarArr[0].getClass();
        unaVarArr[0].c().size();
        unaVarArr[0].getClass();
        return 0;
    }

    @Override // cc9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // cc9
    public void t(zc9 zc9Var, int i) {
        foa foaVar = this.f;
        int[] iArr = foaVar.p1;
        una[] unaVarArr = foaVar.w1;
        if (zc9Var.f == 0) {
            ArrayList c = unaVarArr[0].c();
            int d = i - unaVarArr[0].d();
            View view = zc9Var.a;
            if (view instanceof joa) {
                joa joaVar = (joa) view;
                int messageId = joaVar.getMessageId();
                int i2 = this == foaVar.K ? iArr[0] : foaVar.x1(this) != -1 ? iArr[1] : foaVar.t1;
                if (d < 0 || d >= c.size()) {
                    joaVar.k(i2, null, false);
                    joaVar.i(false, false);
                    return;
                }
                z77 z77Var = (z77) c.get(d);
                boolean z = z77Var.e1() == messageId;
                if (foaVar.F1) {
                    joaVar.i(foaVar.c1[(z77.B0(z77Var.k) > foaVar.m1 ? 1 : (z77.B0(z77Var.k) == foaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var.e1()) >= 0, z);
                } else {
                    joaVar.i(false, z);
                }
                joaVar.k(i2, z77Var, false);
            }
        }
    }

    @Override // cc9
    public zc9 x(ViewGroup viewGroup, int i) {
        foa foaVar = this.f;
        atb atbVar = foaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            bi G = foa.G(0, foaVar.m1, atbVar, context);
            G.setLayoutParams(new lc9(-1, -1));
            return new eb9(G);
        }
        if (this.e == null) {
            this.e = new as2(viewGroup.getContext(), atbVar);
        }
        joa joaVar = new joa(context, this.e, foaVar.y1.getCurrentAccount());
        if (i == 19) {
            joaVar.x0 = true;
        }
        joaVar.setGradientView(foaVar.E);
        if (foaVar.x1(this) != -1) {
            joaVar.e0 = true;
        }
        joaVar.setLayoutParams(new lc9(-1, -2));
        return new eb9(joaVar);
    }
}
