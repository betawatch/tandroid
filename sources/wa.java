// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wa extends scc {
    public final /* synthetic */ byte n3 = 3;
    public final /* synthetic */ Object o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(Context context, int i, tl8 tl8Var, lw8 lw8Var, lw8 lw8Var2, wqb wqbVar, xia xiaVar) {
        super(context, i, 0, false, tl8Var, lw8Var, lw8Var2, wqbVar, 3, 1);
        this.o3 = xiaVar;
    }

    @Override // u99
    public final boolean G0(float f) {
        switch (this.n3) {
            case 1:
                o22 o22Var = ((y22) this.o3).b;
                return f >= ((float) ((hm.L(30.0f) + o22Var.Y3[0]) + (!o22Var.a2 ? hm.m : 0)));
            default:
                return super.G0(f);
        }
    }

    @Override // scc
    public final void H1() {
        switch (this.n3) {
            case 1:
                y22 y22Var = (y22) this.o3;
                y22Var.b.I1(y22Var, 0);
                break;
        }
    }

    @Override // scc
    public final void M1() {
        switch (this.n3) {
            case 2:
                hm.d0(((odb) this.o3).b, new nk7(this, (byte) 2));
                break;
        }
    }

    @Override // u99
    public final Integer Y0(int i) {
        switch (this.n3) {
            case 2:
                return 0;
            default:
                return super.Y0(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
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

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.n3;
        Object obj = this.o3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                y22 y22Var = (y22) obj;
                y22Var.b.I1(y22Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((xia) obj).p();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((pcc) obj).c = -1;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(odb odbVar, Activity activity, int i, ml7 ml7Var, lh6 lh6Var, f73 f73Var) {
        super(activity, i, 0, false, ml7Var, lh6Var, null, f73Var, -1, 0);
        this.o3 = odbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(fb fbVar, Activity activity, int i, c cVar, ua uaVar, om5 om5Var) {
        super(activity, i, 0, false, cVar, uaVar, null, om5Var);
        this.o3 = fbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(y22 y22Var, Context context, int i, c cVar, s22 s22Var, s22 s22Var2, wqb wqbVar) {
        super(context, i, 0, false, cVar, s22Var, s22Var2, wqbVar);
        this.o3 = y22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(pcc pccVar, pcc pccVar2, jbb jbbVar, occ occVar, occ occVar2) {
        super(pccVar2, jbbVar, occVar, occVar2);
        this.o3 = pccVar;
    }
}
