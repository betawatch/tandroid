// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class yna extends bb9 {
    public final Context c;
    public boolean d;
    public as2 e;
    public final /* synthetic */ eoa f;

    public yna(eoa eoaVar, Context context) {
        this.f = eoaVar;
        this.c = context;
    }

    @Override // sb9
    public boolean D(yc9 yc9Var) {
        return false;
    }

    @Override // bb9
    public final boolean E(tb9 tb9Var) {
        eoa eoaVar = this.f;
        if (!eoaVar.q0()) {
            int ceil = (int) Math.ceil(e() / ((this == eoaVar.K || eoaVar.x1(this) != -1) ? eoaVar.p1[0] : eoaVar.t1));
            if (tb9Var.getChildCount() != 0 && tb9Var.getChildAt(0).getMeasuredHeight() * ceil > tb9Var.getMeasuredHeight()) {
                return true;
            }
        }
        return false;
    }

    @Override // bb9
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

    @Override // bb9
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = tb9Var.getChildAt(0).getMeasuredHeight();
        eoa eoaVar = this.f;
        if (eoaVar.y1(this) != -1 || this == eoaVar.L) {
            i = eoaVar.t1;
        } else {
            int x1 = eoaVar.x1(this);
            int[] iArr2 = eoaVar.p1;
            i = x1 != -1 ? iArr2[1] : iArr2[0];
        }
        int ceil = (int) (Math.ceil(e() / i) * measuredHeight);
        int measuredHeight2 = tb9Var.getMeasuredHeight() - tb9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / measuredHeight)) * i;
            iArr[1] = ((int) f2) % measuredHeight;
        }
    }

    @Override // bb9
    public final float H(tb9 tb9Var) {
        int i;
        eoa eoaVar = this.f;
        if (this == eoaVar.L || eoaVar.y1(this) != -1) {
            i = eoaVar.t1;
        } else {
            int x1 = eoaVar.x1(this);
            int[] iArr = eoaVar.p1;
            i = x1 != -1 ? iArr[1] : iArr[0];
        }
        int ceil = (int) Math.ceil(e() / i);
        if (tb9Var.getChildCount() == 0) {
            return 0.0f;
        }
        int measuredHeight = tb9Var.getChildAt(0).getMeasuredHeight();
        if (RecyclerView.S(tb9Var.getChildAt(0)) < 0) {
            return 0.0f;
        }
        return (((r3 / i) * measuredHeight) - (r2.getTop() - tb9Var.getPaddingTop())) / ((ceil * measuredHeight) - (tb9Var.getMeasuredHeight() - tb9Var.getPaddingTop()));
    }

    @Override // bb9
    public void I() {
        this.f.n1(0, true);
    }

    @Override // bb9
    public final void J(tb9 tb9Var) {
        if (this.d) {
            this.d = false;
            int i = 0;
            for (int i2 = 0; i2 < tb9Var.getChildCount(); i2++) {
                View childAt = tb9Var.getChildAt(i2);
                if (childAt instanceof ioa) {
                    i = ((ioa) childAt).getMessageId();
                }
                if (i != 0) {
                    break;
                }
            }
            if (i == 0) {
                this.f.L(0, tb9Var, true);
            }
        }
    }

    @Override // bb9
    public final void K() {
        this.d = true;
        zma P = this.f.P(0);
        if (P != null) {
            eoa.m1(P, null, false);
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int b() {
        int size;
        eoa eoaVar = this.f;
        boolean B = bh3.B(eoaVar.m1);
        tna[] tnaVarArr = eoaVar.w1;
        if (B) {
            if (tnaVarArr[0].a.size() != 0 || tnaVarArr[0].g) {
                if (tnaVarArr[0].a.size() == 0) {
                    boolean[] zArr = tnaVarArr[0].i;
                    if (zArr[0]) {
                    }
                    return 0;
                }
                size = tnaVarArr[0].c().size() + tnaVarArr[0].d();
                if (size != 0) {
                    boolean[] zArr2 = tnaVarArr[0].i;
                    if (zArr2[0]) {
                    }
                    return size + 1;
                }
                return size;
            }
            return 1;
        }
        tna tnaVar = tnaVarArr[0];
        if (tnaVar.o) {
            return tnaVar.e();
        }
        if (tnaVar.a.size() != 0 || tnaVarArr[0].g) {
            if (tnaVarArr[0].a.size() == 0) {
                tna tnaVar2 = tnaVarArr[0];
                boolean[] zArr3 = tnaVar2.i;
                if (zArr3[0]) {
                }
            }
            if (tnaVarArr[0].e() != 0) {
                return Math.max(tnaVarArr[0].e(), tnaVarArr[0].c().size() + tnaVarArr[0].d());
            }
            size = tnaVarArr[0].c().size() + tnaVarArr[0].d();
            if (size == 0) {
                return size;
            }
            tna tnaVar3 = tnaVarArr[0];
            boolean[] zArr4 = tnaVar3.i;
            if (zArr4[0] && zArr4[1]) {
                return size;
            }
            boolean z = tnaVar3.r;
            if ((z ? tnaVar3.u : tnaVar3.n) != 0) {
                return (z ? tnaVar3.u : tnaVar3.n) + size;
            }
            return size + 1;
        }
        return 1;
    }

    @Override // bc9
    public int d(int i) {
        tna[] tnaVarArr = this.f.w1;
        if (!this.d && tnaVarArr[0].c().size() == 0) {
            tna tnaVar = tnaVarArr[0];
            if (!tnaVar.g && tnaVar.l) {
                return 2;
            }
        }
        tnaVarArr[0].getClass();
        tnaVarArr[0].c().size();
        tnaVarArr[0].getClass();
        return 0;
    }

    @Override // bc9
    public int e() {
        return this.f.w1[0].e();
    }

    @Override // bc9
    public void t(yc9 yc9Var, int i) {
        eoa eoaVar = this.f;
        int[] iArr = eoaVar.p1;
        tna[] tnaVarArr = eoaVar.w1;
        if (yc9Var.f == 0) {
            ArrayList c = tnaVarArr[0].c();
            int d = i - tnaVarArr[0].d();
            View view = yc9Var.a;
            if (view instanceof ioa) {
                ioa ioaVar = (ioa) view;
                int messageId = ioaVar.getMessageId();
                int i2 = this == eoaVar.K ? iArr[0] : eoaVar.x1(this) != -1 ? iArr[1] : eoaVar.t1;
                if (d < 0 || d >= c.size()) {
                    ioaVar.k(i2, null, false);
                    ioaVar.i(false, false);
                    return;
                }
                a87 a87Var = (a87) c.get(d);
                boolean z = a87Var.e1() == messageId;
                if (eoaVar.F1) {
                    ioaVar.i(eoaVar.c1[(a87.B0(a87Var.k) > eoaVar.m1 ? 1 : (a87.B0(a87Var.k) == eoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a87Var.e1()) >= 0, z);
                } else {
                    ioaVar.i(false, z);
                }
                ioaVar.k(i2, a87Var, false);
            }
        }
    }

    @Override // bc9
    public yc9 x(ViewGroup viewGroup, int i) {
        eoa eoaVar = this.f;
        ysb ysbVar = eoaVar.I1;
        Context context = this.c;
        if (i != 0 && i != 19) {
            bi G = eoa.G(0, eoaVar.m1, ysbVar, context);
            G.setLayoutParams(new kc9(-1, -1));
            return new db9(G);
        }
        if (this.e == null) {
            this.e = new as2(viewGroup.getContext(), ysbVar);
        }
        ioa ioaVar = new ioa(context, this.e, eoaVar.y1.getCurrentAccount());
        if (i == 19) {
            ioaVar.x0 = true;
        }
        ioaVar.setGradientView(eoaVar.E);
        if (eoaVar.x1(this) != -1) {
            ioaVar.e0 = true;
        }
        ioaVar.setLayoutParams(new kc9(-1, -2));
        return new db9(ioaVar);
    }
}
