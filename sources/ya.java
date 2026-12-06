// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ya extends mhc {
    public final /* synthetic */ byte o3 = 3;
    public final /* synthetic */ Object p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(Context context, int i, hp8 hp8Var, u09 u09Var, u09 u09Var2, nvb nvbVar, mna mnaVar) {
        super(context, i, 0, false, hp8Var, u09Var, u09Var2, nvbVar, 3, 1);
        this.p3 = mnaVar;
    }

    @Override // ce9
    public final boolean J0(float f) {
        switch (this.o3) {
            case 1:
                b32 b32Var = ((l32) this.p3).d;
                return f >= ((float) ((ul.M(30.0f) + b32Var.f3.b[0]) + (!b32Var.l1 ? b32Var.T.c : 0)));
            default:
                return super.J0(f);
        }
    }

    @Override // mhc
    public final void M1() {
        switch (this.o3) {
            case 1:
                l32 l32Var = (l32) this.p3;
                l32Var.d.q1(l32Var, 0);
                break;
        }
    }

    @Override // mhc
    public final void R1() {
        switch (this.o3) {
            case 2:
                ul.e0(((gib) this.p3).b, new cn7(this, (byte) 2));
                break;
        }
    }

    @Override // ce9
    public final Integer b1(int i) {
        switch (this.o3) {
            case 2:
                return 0;
            default:
                return super.b1(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        fb fbVar;
        switch (this.o3) {
            case 0:
                if (!canScrollVertically(1) && (fbVar = ((hb) this.p3).E) != null && fbVar.h) {
                    fbVar.d();
                    break;
                }
                break;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
                ((mna) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((jhc) obj).c = -1;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(gib gibVar, Activity activity, int i, ao7 ao7Var, sq6 sq6Var, b83 b83Var) {
        super(activity, i, 0, false, ao7Var, sq6Var, null, b83Var, -1, 0);
        this.p3 = gibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(hb hbVar, Activity activity, int i, c cVar, wa waVar, dp5 dp5Var) {
        super(activity, i, 0, false, cVar, waVar, null, dp5Var);
        this.p3 = hbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(l32 l32Var, Context context, int i, c cVar, f32 f32Var, f32 f32Var2, nvb nvbVar) {
        super(context, i, 0, false, cVar, f32Var, f32Var2, nvbVar);
        this.p3 = l32Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(jhc jhcVar, jhc jhcVar2, x6b x6bVar, ihc ihcVar, ihc ihcVar2) {
        super(jhcVar2, x6bVar, ihcVar, ihcVar2);
        this.p3 = jhcVar;
    }
}
