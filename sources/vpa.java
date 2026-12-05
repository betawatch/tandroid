// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class vpa extends bd9 {
    public final Context c;
    public boolean d;
    public os2 e;
    public final /* synthetic */ bqa f;

    public vpa(bqa bqaVar, Context context) {
        this.f = bqaVar;
        this.c = context;
    }

    @Override // sd9
    public boolean D(ue9 ue9Var) {
        return false;
    }

    @Override // bd9
    public final boolean E(td9 td9Var) {
        bqa bqaVar = this.f;
        if (!bqaVar.u0()) {
            int ceil = (int) Math.ceil(e() / ((this == bqaVar.K || bqaVar.C1(this) != -1) ? bqaVar.p1[0] : bqaVar.t1));
            if (td9Var.getChildCount() != 0 && td9Var.getChildAt(0).getMeasuredHeight() * ceil > td9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // bd9
    public String F(int i) {
        ArrayList arrayList = this.f.w1[0].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((bpa) arrayList.get(i2)).b) {
                return ((bpa) arrayList.get(i2)).a;
            }
        }
        return ((bpa) a10.g(1, arrayList)).a;
    }

    @Override // bd9
    public final void G(td9 td9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = td9Var.getChildAt(0).getMeasuredHeight();
        bqa bqaVar = this.f;
        if (bqaVar.D1(this) != -1 || this == bqaVar.L) {
            i = bqaVar.t1;
        } else {
            int C1 = bqaVar.C1(this);
            int[] iArr2 = bqaVar.p1;
            i = C1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = td9Var.getMeasuredHeight() - td9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // bd9
    public final float H(td9 td9Var) {
        int i;
        bqa bqaVar = this.f;
        if (this == bqaVar.L || bqaVar.D1(this) != -1) {
            i = bqaVar.t1;
        } else {
            int C1 = bqaVar.C1(this);
            int[] iArr = bqaVar.p1;
            i = C1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (td9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = td9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(td9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - td9Var.getPaddingTop())) / ((ceil * measuredHeight) - (td9Var.getMeasuredHeight() - td9Var.getPaddingTop()));
    }

    @Override // bd9
    public void I() {
        this.f.r1(0, true);
    }

    @Override // bd9
    public final void J(td9 td9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < td9Var.getChildCount(); i2++) {
                View childAt = td9Var.getChildAt(i2);
                if (childAt instanceof fqa) {
                    i = ((fqa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.N(0, td9Var, true);
            }
        }
    }

    @Override // bd9
    public final void K() {
        this.d = true;
        xoa R = this.f.R(0);
        if (R != null) {
            bqa.q1(R, null, false);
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
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        bqa bqaVar = this.f;
        boolean B = uh3.B(bqaVar.m1);
        qpa[] qpaVarArr = bqaVar.w1;
        if (B) {
            if (qpaVarArr[0].a.size() != 0 || qpaVarArr[0].g) {
                if (qpaVarArr[0].a.size() == 0) {
                    boolean[] zArr = qpaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = qpaVarArr[0].c().size() + qpaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = qpaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        qpa qpaVar = qpaVarArr[0];
        if (qpaVar.o) {
            return qpaVar.e();
        }
        if (qpaVar.a.size() != 0 || qpaVarArr[0].g) {
            if (qpaVarArr[0].a.size() == 0) {
                qpa qpaVar2 = qpaVarArr[0];
                boolean[] zArr3 = qpaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (qpaVarArr[0].e() != 0) {
                return Math.max(qpaVarArr[0].e(), qpaVarArr[0].c().size() + qpaVarArr[0].d());
            }
            size = qpaVarArr[0].c().size() + qpaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            qpa qpaVar3 = qpaVarArr[0];
            boolean[] zArr4 = qpaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = qpaVar3.r;
            if ((z ? qpaVar3.u : qpaVar3.n) != 0) {
                return (z ? qpaVar3.u : qpaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // yd9
    public int d(int i) {
        qpa[] qpaVarArr = this.f.w1;
        if (!this.d && qpaVarArr[0].c().size() == 0) {
            qpa qpaVar = qpaVarArr[0];
            if (!qpaVar.g && qpaVar.l) {
                return 2;
            }
        }
        qpaVarArr[0].getClass();
        qpaVarArr[0].c().size();
        qpaVarArr[0].getClass();
        return 0;
    }

    @Override // yd9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // yd9
    public void t(ue9 ue9Var, int i) {
        bqa bqaVar = this.f;
        int[] iArr = bqaVar.p1;
        qpa[] qpaVarArr = bqaVar.w1;
        if (ue9Var.f == 0) {
            ArrayList c = qpaVarArr[0].c();
            int d = i - qpaVarArr[0].d();
            View view = ue9Var.a;
            if (view instanceof fqa) {
                fqa fqaVar = (fqa) view;
                int messageId = fqaVar.getMessageId();
                int i2 = this == bqaVar.K ? iArr[0] : bqaVar.C1(this) != -1 ? iArr[1] : bqaVar.t1;
                if (d < 0 || d >= c.size()) {
                    fqaVar.k(i2, null, false);
                    fqaVar.i(false, false);
                    return;
                }
                e97 e97Var = (e97) c.get(d);
                boolean z = e97Var.f1() == messageId;
                if (bqaVar.F1) {
                    fqaVar.i(bqaVar.c1[(e97.B0(e97Var.k) > bqaVar.m1 ? 1 : (e97.B0(e97Var.k) == bqaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(e97Var.f1()) >= 0, z);
                } else {
                    fqaVar.i(false, z);
                }
                fqaVar.k(i2, e97Var, false);
            }
        }
    }

    @Override // yd9
    public ue9 x(ViewGroup viewGroup, int i) {
        bqa bqaVar = this.f;
        hvb hvbVar = bqaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            ki H = bqa.H(0, bqaVar.m1, hvbVar, context);
            H.setLayoutParams(new ge9(-1, -1));
            return new dd9(H);
        }
        if (this.e == null) {
            this.e = new os2(viewGroup.getContext(), hvbVar);
        }
        fqa fqaVar = new fqa(context, this.e, bqaVar.y1.getCurrentAccount());
        if (i == 19) {
            fqaVar.x0 = true;
        }
        fqaVar.setGradientView(bqaVar.E);
        if (bqaVar.C1(this) != -1) {
            fqaVar.e0 = true;
        }
        fqaVar.setLayoutParams(new ge9(-1, -2));
        return new dd9(fqaVar);
    }
}
