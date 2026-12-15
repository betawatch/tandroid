// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class za extends akc {
    public final /* synthetic */ byte o3;
    public final /* synthetic */ Object p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, ir8 ir8Var, b39 b39Var, b39 b39Var2, cyb cybVar, opa opaVar) {
        super(context, i, 0, false, ir8Var, b39Var, b39Var2, cybVar, 3, 1);
        this.o3 = (byte) 3;
        this.p3 = opaVar;
    }

    @Override // gg9
    public final boolean K0(float f) {
        switch (this.o3) {
            case 1:
                b32 b32Var = ((l32) this.p3).d;
                return f >= ((float) ((bm.M(30.0f) + b32Var.f3.b[0]) + (!b32Var.l1 ? b32Var.T.c : 0)));
            default:
                return super.K0(f);
        }
    }

    @Override // akc
    public final void M1() {
        switch (this.o3) {
            case 1:
                l32 l32Var = (l32) this.p3;
                l32Var.d.q1(l32Var, 0);
                break;
        }
    }

    @Override // akc
    public final void R1() {
        switch (this.o3) {
            case 2:
                bm.e0(((vkb) this.p3).b, new ob7(this, (byte) 4));
                break;
        }
    }

    @Override // gg9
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

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
                ((opa) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((km9) obj).z0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((xjc) obj).c = -1;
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
    public za(vkb vkbVar, Activity activity, int i, wp7 wp7Var, ws6 ws6Var, s83 s83Var) {
        super(activity, i, 0, false, wp7Var, ws6Var, null, s83Var, -1, 0);
        this.o3 = (byte) 2;
        this.p3 = vkbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, gr5 gr5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, gr5Var);
        this.o3 = (byte) 0;
        this.p3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(l32 l32Var, Context context, int i, c cVar, f32 f32Var, f32 f32Var2, cyb cybVar) {
        super(context, i, 0, false, cVar, f32Var, f32Var2, cybVar);
        this.o3 = (byte) 1;
        this.p3 = l32Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, vmc vmcVar, anc ancVar, bnc bncVar, byte b) {
        super(eVar2, vmcVar, ancVar, bncVar);
        this.o3 = b;
        this.p3 = eVar;
    }
}
