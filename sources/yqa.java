// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class yqa extends ge9 {
    public final Context c;
    public boolean d;
    public ws2 e;
    public final /* synthetic */ era f;

    public yqa(era eraVar, Context context) {
        this.f = eraVar;
        this.c = context;
    }

    @Override // xe9
    public boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // ge9
    public final boolean E(ye9 ye9Var) {
        era eraVar = this.f;
        if (!eraVar.u0()) {
            int ceil = (int) Math.ceil(e() / ((this == eraVar.K || eraVar.C1(this) != -1) ? eraVar.p1[0] : eraVar.t1));
            if (ye9Var.getChildCount() != 0 && ye9Var.getChildAt(0).getMeasuredHeight() * ceil > ye9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // ge9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((eqa) arrayList.get(i2)).b) {
                return ((eqa) arrayList.get(i2)).a;
            }
        }
        return ((eqa) j10.g(1, arrayList)).a;
    }

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
        era eraVar = this.f;
        if (eraVar.D1(this) != -1 || this == eraVar.L) {
            i = eraVar.t1;
        } else {
            int C1 = eraVar.C1(this);
            int[] iArr2 = eraVar.p1;
            i = C1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = ye9Var.getMeasuredHeight() - ye9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // ge9
    public final float H(ye9 ye9Var) {
        int i;
        era eraVar = this.f;
        if (this == eraVar.L || eraVar.D1(this) != -1) {
            i = eraVar.t1;
        } else {
            int C1 = eraVar.C1(this);
            int[] iArr = eraVar.p1;
            i = C1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (ye9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(ye9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - ye9Var.getPaddingTop())) / ((ceil * measuredHeight) - (ye9Var.getMeasuredHeight() - ye9Var.getPaddingTop()));
    }

    @Override // ge9
    public void I() {
        this.f.r1(0, true);
    }

    @Override // ge9
    public final void J(ye9 ye9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < ye9Var.getChildCount(); i2++) {
                View childAt = ye9Var.getChildAt(i2);
                if (childAt instanceof hra) {
                    i = ((hra) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, ye9Var, true);
            }
        }
    }

    @Override // ge9
    public final void K() {
        this.d = true;
        ypa R = this.f.R(0);
        if (R != null) {
            era.q1(R, null, false);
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        era eraVar = this.f;
        boolean B = fi3.B(eraVar.m1);
        tqa[] tqaVarArr = eraVar.w1;
        if (B) {
            if (tqaVarArr[0].a.size() != 0 || tqaVarArr[0].g) {
                if (tqaVarArr[0].a.size() == 0) {
                    boolean[] zArr = tqaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = tqaVarArr[0].c().size() + tqaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = tqaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        tqa tqaVar = tqaVarArr[0];
        if (tqaVar.o) {
            return tqaVar.e();
        }
        if (tqaVar.a.size() != 0 || tqaVarArr[0].g) {
            if (tqaVarArr[0].a.size() == 0) {
                tqa tqaVar2 = tqaVarArr[0];
                boolean[] zArr3 = tqaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (tqaVarArr[0].e() != 0) {
                return Math.max(tqaVarArr[0].e(), tqaVarArr[0].c().size() + tqaVarArr[0].d());
            }
            size = tqaVarArr[0].c().size() + tqaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            tqa tqaVar3 = tqaVarArr[0];
            boolean[] zArr4 = tqaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = tqaVar3.r;
            if ((z ? tqaVar3.u : tqaVar3.n) != 0) {
                return (z ? tqaVar3.u : tqaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // df9
    public int d(int i) {
        tqa[] tqaVarArr = this.f.w1;
        if (!this.d && tqaVarArr[0].c().size() == 0) {
            tqa tqaVar = tqaVarArr[0];
            if (!tqaVar.g && tqaVar.l) {
                return 2;
            }
        }
        tqaVarArr[0].getClass();
        tqaVarArr[0].c().size();
        tqaVarArr[0].getClass();
        return 0;
    }

    @Override // df9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // df9
    public void t(zf9 zf9Var, int i) {
        era eraVar = this.f;
        int[] iArr = eraVar.p1;
        tqa[] tqaVarArr = eraVar.w1;
        if (zf9Var.f == 0) {
            ArrayList c = tqaVarArr[0].c();
            int d = i - tqaVarArr[0].d();
            View view = zf9Var.a;
            if (view instanceof hra) {
                hra hraVar = (hra) view;
                int messageId = hraVar.getMessageId();
                int i2 = this == eraVar.K ? iArr[0] : eraVar.C1(this) != -1 ? iArr[1] : eraVar.t1;
                if (d < 0 || d >= c.size()) {
                    hraVar.k(i2, null, false);
                    hraVar.i(false, false);
                    return;
                }
                ca7 ca7Var = (ca7) c.get(d);
                boolean z = ca7Var.f1() == messageId;
                if (eraVar.F1) {
                    hraVar.i(eraVar.c1[(ca7.B0(ca7Var.k) > eraVar.m1 ? 1 : (ca7.B0(ca7Var.k) == eraVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ca7Var.f1()) >= 0, z);
                } else {
                    hraVar.i(false, z);
                }
                hraVar.k(i2, ca7Var, false);
            }
        }
    }

    @Override // df9
    public zf9 x(ViewGroup viewGroup, int i) {
        era eraVar = this.f;
        ewb ewbVar = eraVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            vi H = era.H(0, eraVar.m1, ewbVar, context);
            H.setLayoutParams(new lf9(-1, -1));
            return new ie9(H);
        }
        if (this.e == null) {
            this.e = new ws2(viewGroup.getContext(), ewbVar);
        }
        hra hraVar = new hra(context, this.e, eraVar.y1.getCurrentAccount());
        if (i == 19) {
            hraVar.x0 = true;
        }
        hraVar.setGradientView(eraVar.E);
        if (eraVar.C1(this) != -1) {
            hraVar.e0 = true;
        }
        hraVar.setLayoutParams(new lf9(-1, -2));
        return new ie9(hraVar);
    }
}
