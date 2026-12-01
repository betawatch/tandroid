// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class va extends tec {
    public final /* synthetic */ byte n3 = 3;
    public final /* synthetic */ Object o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(Context context, int i, bn8 bn8Var, ny8 ny8Var, ny8 ny8Var2, ysb ysbVar, bla blaVar) {
        super(context, i, 0, false, bn8Var, ny8Var, ny8Var2, ysbVar, 3, 1);
        this.o3 = blaVar;
    }

    @Override // tb9
    public final boolean I0(float f) {
        switch (this.n3) {
            case 1:
                j22 j22Var = ((t22) this.o3).d;
                return f >= ((float) ((gl.M(30.0f) + j22Var.f3.b[0]) + (!j22Var.l1 ? j22Var.T.c : 0)));
            default:
                return super.I0(f);
        }
    }

    @Override // tec
    public final void L1() {
        switch (this.n3) {
            case 1:
                t22 t22Var = (t22) this.o3;
                t22Var.d.q1(t22Var, 0);
                break;
        }
    }

    @Override // tec
    public final void Q1() {
        switch (this.n3) {
            case 2:
                gl.e0(((qfb) this.o3).b, new vl7(this, (byte) 2));
                break;
        }
    }

    @Override // tb9
    public final Integer a1(int i) {
        switch (this.n3) {
            case 2:
                return 0;
            default:
                return super.a1(i);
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

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.n3;
        Object obj = this.o3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                t22 t22Var = (t22) obj;
                t22Var.d.q1(t22Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((bla) obj).p();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((qec) obj).c = -1;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(qfb qfbVar, Activity activity, int i, tm7 tm7Var, hp6 hp6Var, d73 d73Var) {
        super(activity, i, 0, false, tm7Var, hp6Var, null, d73Var, -1, 0);
        this.o3 = qfbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(eb ebVar, Activity activity, int i, c cVar, ta taVar, vn5 vn5Var) {
        super(activity, i, 0, false, cVar, taVar, null, vn5Var);
        this.o3 = ebVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(t22 t22Var, Context context, int i, c cVar, n22 n22Var, n22 n22Var2, ysb ysbVar) {
        super(context, i, 0, false, cVar, n22Var, n22Var2, ysbVar);
        this.o3 = t22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(qec qecVar, qec qecVar2, g9b g9bVar, pec pecVar, pec pecVar2) {
        super(qecVar2, g9bVar, pecVar, pecVar2);
        this.o3 = qecVar;
    }
}
