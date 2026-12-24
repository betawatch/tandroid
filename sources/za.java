// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class za extends pmc {
    public final /* synthetic */ byte n3;
    public final /* synthetic */ Object o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, ys8 ys8Var, q49 q49Var, q49 q49Var2, k0c k0cVar, mra mraVar) {
        super(context, i, 0, false, ys8Var, q49Var, q49Var2, k0cVar, 3, 1);
        this.n3 = (byte) 3;
        this.o3 = mraVar;
    }

    @Override // bi9
    public final boolean L0(float f) {
        switch (this.n3) {
            case 1:
                u22 u22Var = ((e32) this.o3).d;
                return f >= ((float) ((bm.M(30.0f) + u22Var.f3.b[0]) + (!u22Var.l1 ? u22Var.T.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // pmc
    public final void N1() {
        switch (this.n3) {
            case 1:
                e32 e32Var = (e32) this.o3;
                e32Var.d.q1(e32Var, 0);
                break;
        }
    }

    @Override // pmc
    public final void S1() {
        switch (this.n3) {
            case 2:
                bm.e0(((tmb) this.o3).b, new qc7(this, (byte) 4));
                break;
        }
    }

    @Override // bi9
    public final Integer d1(int i) {
        switch (this.n3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.d1(i);
            case 4:
                return 0;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.n3;
        Object obj = this.o3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                e32 e32Var = (e32) obj;
                e32Var.d.q1(e32Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((mra) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((ho9) obj).C0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((lmc) obj).c = -1;
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        gb gbVar;
        switch (this.n3) {
            case 0:
                if (!canScrollVertically(1) && (gbVar = ((ib) this.o3).E) != null && gbVar.h) {
                    gbVar.d();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(tmb tmbVar, Activity activity, int i, yq7 yq7Var, rq6 rq6Var, n83 n83Var) {
        super(activity, i, 0, false, yq7Var, rq6Var, null, n83Var, -1, 0);
        this.n3 = (byte) 2;
        this.o3 = tmbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, rr5 rr5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, rr5Var);
        this.n3 = (byte) 0;
        this.o3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(e32 e32Var, Context context, int i, c cVar, y22 y22Var, y22 y22Var2, k0c k0cVar) {
        super(context, i, 0, false, cVar, y22Var, y22Var2, k0cVar);
        this.n3 = (byte) 1;
        this.o3 = e32Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, vpc vpcVar, aqc aqcVar, bqc bqcVar, byte b) {
        super(eVar2, vpcVar, aqcVar, bqcVar);
        this.n3 = b;
        this.o3 = eVar;
    }
}
