// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class za extends yjc {
    public final /* synthetic */ byte o3;
    public final /* synthetic */ Object p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, gr8 gr8Var, z29 z29Var, z29 z29Var2, ayb aybVar, mpa mpaVar) {
        super(context, i, 0, false, gr8Var, z29Var, z29Var2, aybVar, 3, 1);
        this.o3 = (byte) 3;
        this.p3 = mpaVar;
    }

    @Override // eg9
    public final boolean K0(float f) {
        switch (this.o3) {
            case 1:
                b32 b32Var = ((l32) this.p3).d;
                return f >= ((float) ((bm.M(30.0f) + b32Var.f3.b[0]) + (!b32Var.l1 ? b32Var.T.c : 0)));
            default:
                return super.K0(f);
        }
    }

    @Override // yjc
    public final void M1() {
        switch (this.o3) {
            case 1:
                l32 l32Var = (l32) this.p3;
                l32Var.d.q1(l32Var, 0);
                break;
        }
    }

    @Override // yjc
    public final void R1() {
        switch (this.o3) {
            case 2:
                bm.e0(((tkb) this.p3).b, new mb7(this, (byte) 4));
                break;
        }
    }

    @Override // eg9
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

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
                ((mpa) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((im9) obj).z0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((vjc) obj).c = -1;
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
    public za(tkb tkbVar, Activity activity, int i, up7 up7Var, us6 us6Var, s83 s83Var) {
        super(activity, i, 0, false, up7Var, us6Var, null, s83Var, -1, 0);
        this.o3 = (byte) 2;
        this.p3 = tkbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, er5 er5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, er5Var);
        this.o3 = (byte) 0;
        this.p3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(l32 l32Var, Context context, int i, c cVar, f32 f32Var, f32 f32Var2, ayb aybVar) {
        super(context, i, 0, false, cVar, f32Var, f32Var2, aybVar);
        this.o3 = (byte) 1;
        this.p3 = l32Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, smc smcVar, xmc xmcVar, ymc ymcVar, byte b) {
        super(eVar2, smcVar, xmcVar, ymcVar);
        this.o3 = b;
        this.p3 = eVar;
    }
}
