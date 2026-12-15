// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class za extends pjc {
    public final /* synthetic */ byte o3;
    public final /* synthetic */ Object p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, cr8 cr8Var, v29 v29Var, v29 v29Var2, rxb rxbVar, ipa ipaVar) {
        super(context, i, 0, false, cr8Var, v29Var, v29Var2, rxbVar, 3, 1);
        this.o3 = (byte) 3;
        this.p3 = ipaVar;
    }

    @Override // ag9
    public final boolean K0(float f) {
        switch (this.o3) {
            case 1:
                b32 b32Var = ((l32) this.p3).d;
                return f >= ((float) ((bm.M(30.0f) + b32Var.f3.b[0]) + (!b32Var.l1 ? b32Var.T.c : 0)));
            default:
                return super.K0(f);
        }
    }

    @Override // pjc
    public final void M1() {
        switch (this.o3) {
            case 1:
                l32 l32Var = (l32) this.p3;
                l32Var.d.q1(l32Var, 0);
                break;
        }
    }

    @Override // pjc
    public final void R1() {
        switch (this.o3) {
            case 2:
                bm.e0(((jkb) this.p3).b, new lc7(this, (byte) 3));
                break;
        }
    }

    @Override // ag9
    public final Integer c1(int i) {
        switch (this.o3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.c1(i);
            case 4:
                return 0;
        }
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.o3;
        Object obj = this.p3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                l32 l32Var = (l32) obj;
                l32Var.d.q1(l32Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((ipa) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((em9) obj).z0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((mjc) obj).c = -1;
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        gb gbVar;
        switch (this.o3) {
            case 0:
                if (!canScrollVertically(1) && (gbVar = ((ib) this.p3).E) != null && gbVar.h) {
                    gbVar.d();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(jkb jkbVar, Activity activity, int i, qp7 qp7Var, rs6 rs6Var, s83 s83Var) {
        super(activity, i, 0, false, qp7Var, rs6Var, null, s83Var, -1, 0);
        this.o3 = (byte) 2;
        this.p3 = jkbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, br5 br5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, br5Var);
        this.o3 = (byte) 0;
        this.p3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(l32 l32Var, Context context, int i, c cVar, f32 f32Var, f32 f32Var2, rxb rxbVar) {
        super(context, i, 0, false, cVar, f32Var, f32Var2, rxbVar);
        this.o3 = (byte) 1;
        this.p3 = l32Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, jmc jmcVar, omc omcVar, pmc pmcVar, byte b) {
        super(eVar2, jmcVar, omcVar, pmcVar);
        this.o3 = b;
        this.p3 = eVar;
    }
}
