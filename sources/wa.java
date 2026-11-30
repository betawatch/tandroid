// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wa extends odc {
    public final /* synthetic */ byte n3 = 3;
    public final /* synthetic */ Object o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(Context context, int i, wl8 wl8Var, kx8 kx8Var, kx8 kx8Var2, trb trbVar, wja wjaVar) {
        super(context, i, 0, false, wl8Var, kx8Var, kx8Var2, trbVar, 3, 1);
        this.o3 = wjaVar;
    }

    @Override // ra9
    public final boolean H0(float f) {
        switch (this.n3) {
            case 1:
                s12 s12Var = ((c22) this.o3).b;
                return f >= ((float) ((hl.M(30.0f) + s12Var.Y3[0]) + (!s12Var.a2 ? hl.m : 0)));
            default:
                return super.H0(f);
        }
    }

    @Override // odc
    public final void I1() {
        switch (this.n3) {
            case 1:
                c22 c22Var = (c22) this.o3;
                c22Var.b.I1(c22Var, 0);
                break;
        }
    }

    @Override // odc
    public final void N1() {
        switch (this.n3) {
            case 2:
                hl.e0(((meb) this.o3).b, new uk7(this, (byte) 2));
                break;
        }
    }

    @Override // ra9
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
        db dbVar;
        switch (this.n3) {
            case 0:
                if (!canScrollVertically(1) && (dbVar = ((fb) this.o3).E) != null && dbVar.h) {
                    dbVar.d();
                    break;
                }
                break;
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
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
                ((wja) obj).p();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((ldc) obj).c = -1;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(meb mebVar, Activity activity, int i, tl7 tl7Var, fp6 fp6Var, j63 j63Var) {
        super(activity, i, 0, false, tl7Var, fp6Var, null, j63Var, -1, 0);
        this.o3 = mebVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(fb fbVar, Activity activity, int i, c cVar, ua uaVar, xm5 xm5Var) {
        super(activity, i, 0, false, cVar, uaVar, null, xm5Var);
        this.o3 = fbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(c22 c22Var, Context context, int i, c cVar, w12 w12Var, w12 w12Var2, trb trbVar) {
        super(context, i, 0, false, cVar, w12Var, w12Var2, trbVar);
        this.o3 = c22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(ldc ldcVar, ldc ldcVar2, b8b b8bVar, kdc kdcVar, kdc kdcVar2) {
        super(ldcVar2, b8bVar, kdcVar, kdcVar2);
        this.o3 = ldcVar;
    }
}
