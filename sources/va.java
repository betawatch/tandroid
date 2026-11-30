// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class va extends hcc {
    public final /* synthetic */ byte n3 = 3;
    public final /* synthetic */ Object o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(Context context, int i, jl8 jl8Var, bw8 bw8Var, bw8 bw8Var2, kqb kqbVar, pia piaVar) {
        super(context, i, 0, false, jl8Var, bw8Var, bw8Var2, kqbVar, 3, 1);
        this.o3 = piaVar;
    }

    @Override // l99
    public final boolean H0(float f) {
        switch (this.n3) {
            case 1:
                s12 s12Var = ((c22) this.o3).b;
                return f >= ((float) ((gl.M(30.0f) + s12Var.Y3[0]) + (!s12Var.a2 ? gl.m : 0)));
            default:
                return super.H0(f);
        }
    }

    @Override // hcc
    public final void I1() {
        switch (this.n3) {
            case 1:
                c22 c22Var = (c22) this.o3;
                c22Var.b.I1(c22Var, 0);
                break;
        }
    }

    @Override // hcc
    public final void N1() {
        switch (this.n3) {
            case 2:
                gl.e0(((fdb) this.o3).b, new sj7(this, (byte) 2));
                break;
        }
    }

    @Override // l99
    public final Integer Z0(int i) {
        switch (this.n3) {
            case 2:
                return 0;
            default:
                return super.Z0(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        cb cbVar;
        switch (this.n3) {
            case 0:
                if (!canScrollVertically(1) && (cbVar = ((eb) this.o3).E) != null && cbVar.h) {
                    cbVar.d();
                    break;
                }
                break;
        }
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.n3;
        Object obj = this.o3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                c22 c22Var = (c22) obj;
                c22Var.b.I1(c22Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((pia) obj).p();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((ecc) obj).c = -1;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(fdb fdbVar, Activity activity, int i, rk7 rk7Var, gn6 gn6Var, g63 g63Var) {
        super(activity, i, 0, false, rk7Var, gn6Var, null, g63Var, -1, 0);
        this.o3 = fdbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(eb ebVar, Activity activity, int i, c cVar, ta taVar, tl5 tl5Var) {
        super(activity, i, 0, false, cVar, taVar, null, tl5Var);
        this.o3 = ebVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(c22 c22Var, Context context, int i, c cVar, w12 w12Var, w12 w12Var2, kqb kqbVar) {
        super(context, i, 0, false, cVar, w12Var, w12Var2, kqbVar);
        this.o3 = c22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(ecc eccVar, ecc eccVar2, bbb bbbVar, dcc dccVar, dcc dccVar2) {
        super(eccVar2, bbbVar, dccVar, dccVar2);
        this.o3 = eccVar;
    }
}
