// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class za extends wjc {
    public final /* synthetic */ byte o3;
    public final /* synthetic */ Object p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, fr8 fr8Var, y29 y29Var, y29 y29Var2, yxb yxbVar, lpa lpaVar) {
        super(context, i, 0, false, fr8Var, y29Var, y29Var2, yxbVar, 3, 1);
        this.o3 = (byte) 3;
        this.p3 = lpaVar;
    }

    @Override // dg9
    public final boolean K0(float f) {
        switch (this.o3) {
            case 1:
                b32 b32Var = ((l32) this.p3).d;
                return f >= ((float) ((bm.M(30.0f) + b32Var.f3.b[0]) + (!b32Var.l1 ? b32Var.T.c : 0)));
            default:
                return super.K0(f);
        }
    }

    @Override // wjc
    public final void M1() {
        switch (this.o3) {
            case 1:
                l32 l32Var = (l32) this.p3;
                l32Var.d.q1(l32Var, 0);
                break;
        }
    }

    @Override // wjc
    public final void R1() {
        switch (this.o3) {
            case 2:
                bm.e0(((qkb) this.p3).b, new lb7(this, (byte) 4));
                break;
        }
    }

    @Override // dg9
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

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
                ((lpa) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((hm9) obj).z0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((tjc) obj).c = -1;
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
    public za(qkb qkbVar, Activity activity, int i, tp7 tp7Var, ts6 ts6Var, s83 s83Var) {
        super(activity, i, 0, false, tp7Var, ts6Var, null, s83Var, -1, 0);
        this.o3 = (byte) 2;
        this.p3 = qkbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, dr5 dr5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, dr5Var);
        this.o3 = (byte) 0;
        this.p3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(l32 l32Var, Context context, int i, c cVar, f32 f32Var, f32 f32Var2, yxb yxbVar) {
        super(context, i, 0, false, cVar, f32Var, f32Var2, yxbVar);
        this.o3 = (byte) 1;
        this.p3 = l32Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, qmc qmcVar, vmc vmcVar, wmc wmcVar, byte b) {
        super(eVar2, qmcVar, vmcVar, wmcVar);
        this.o3 = b;
        this.p3 = eVar;
    }
}
