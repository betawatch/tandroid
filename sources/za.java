// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class za extends gic {
    public final /* synthetic */ byte o3;
    public final /* synthetic */ Object p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, mq8 mq8Var, d29 d29Var, d29 d29Var2, iwb iwbVar, goa goaVar) {
        super(context, i, 0, false, mq8Var, d29Var, d29Var2, iwbVar, 3, 1);
        this.o3 = (byte) 3;
        this.p3 = goaVar;
    }

    @Override // hf9
    public final boolean J0(float f) {
        switch (this.o3) {
            case 1:
                f32 f32Var = ((p32) this.p3).d;
                return f >= ((float) ((bm.M(30.0f) + f32Var.f3.b[0]) + (!f32Var.l1 ? f32Var.T.c : 0)));
            default:
                return super.J0(f);
        }
    }

    @Override // gic
    public final void M1() {
        switch (this.o3) {
            case 1:
                p32 p32Var = (p32) this.p3;
                p32Var.d.q1(p32Var, 0);
                break;
        }
    }

    @Override // gic
    public final void R1() {
        switch (this.o3) {
            case 2:
                bm.e0(((cjb) this.p3).b, new io7(this, (byte) 2));
                break;
        }
    }

    @Override // hf9
    public final Integer b1(int i) {
        switch (this.o3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.b1(i);
            case 4:
                return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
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

    @Override // hf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.o3;
        Object obj = this.p3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                p32 p32Var = (p32) obj;
                p32Var.d.q1(p32Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((goa) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((jl9) obj).u0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((dic) obj).c = -1;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(cjb cjbVar, Activity activity, int i, hp7 hp7Var, dp6 dp6Var, g83 g83Var) {
        super(activity, i, 0, false, hp7Var, dp6Var, null, g83Var, -1, 0);
        this.o3 = (byte) 2;
        this.p3 = cjbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, hq5 hq5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, hq5Var);
        this.o3 = (byte) 0;
        this.p3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(p32 p32Var, Context context, int i, c cVar, j32 j32Var, j32 j32Var2, iwb iwbVar) {
        super(context, i, 0, false, cVar, j32Var, j32Var2, iwbVar);
        this.o3 = (byte) 1;
        this.p3 = p32Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, zkc zkcVar, elc elcVar, flc flcVar, byte b) {
        super(eVar2, zkcVar, elcVar, flcVar);
        this.o3 = b;
        this.p3 = eVar;
    }
}
