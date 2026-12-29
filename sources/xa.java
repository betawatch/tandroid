// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xa extends l8f {
    public final /* synthetic */ byte q3;
    public final /* synthetic */ Object r3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(Context context, int i, ps8 ps8Var, b49 b49Var, b49 b49Var2, ule uleVar, eqa eqaVar) {
        super(context, i, 0, false, ps8Var, b49Var, b49Var2, uleVar, 3, 1);
        this.q3 = (byte) 3;
        this.r3 = eqaVar;
    }

    @Override // ch9
    public final boolean L0(float f) {
        switch (this.q3) {
            case 1:
                w22 w22Var = ((g32) this.r3).d;
                return f >= ((float) ((nm.M(30.0f) + w22Var.i3.b[0]) + (!w22Var.o1 ? w22Var.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // l8f
    public final void O1() {
        switch (this.q3) {
            case 1:
                g32 g32Var = (g32) this.r3;
                g32Var.d.q1(g32Var, 0);
                break;
        }
    }

    @Override // l8f
    public final void T1() {
        switch (this.q3) {
            case 2:
                nm.e0(((okb) this.r3).b, new mc7(this, (byte) 4));
                break;
        }
    }

    @Override // ch9
    public final Integer d1(int i) {
        switch (this.q3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.d1(i);
            case 4:
                return 0;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.q3;
        Object obj = this.r3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                g32 g32Var = (g32) obj;
                g32Var.d.q1(g32Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((eqa) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((hn9) obj).C0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((i8f) obj).c = -1;
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        eb ebVar;
        switch (this.q3) {
            case 0:
                if (!canScrollVertically(1) && (ebVar = ((gb) this.r3).H) != null && ebVar.h) {
                    ebVar.d();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(okb okbVar, Activity activity, int i, dr7 dr7Var, b96 b96Var, y73 y73Var) {
        super(activity, i, 0, false, dr7Var, b96Var, null, y73Var, -1, 0);
        this.q3 = (byte) 2;
        this.r3 = okbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(gb gbVar, Activity activity, int i, d dVar, va vaVar, jr5 jr5Var) {
        super(activity, i, 0, false, dVar, vaVar, null, jr5Var);
        this.q3 = (byte) 0;
        this.r3 = gbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(g32 g32Var, Context context, int i, d dVar, a32 a32Var, a32 a32Var2, ule uleVar) {
        super(context, i, 0, false, dVar, a32Var, a32Var2, uleVar);
        this.q3 = (byte) 1;
        this.r3 = g32Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xa(e eVar, e eVar2, nbf nbfVar, sbf sbfVar, tbf tbfVar, byte b) {
        super(eVar2, nbfVar, sbfVar, tbfVar);
        this.q3 = b;
        this.r3 = eVar;
    }
}
