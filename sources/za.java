// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class za extends cee {
    public final /* synthetic */ byte q3;
    public final /* synthetic */ Object r3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, hz8 hz8Var, db9 db9Var, db9 db9Var2, krd krdVar, uya uyaVar) {
        super(context, i, 0, false, hz8Var, db9Var, db9Var2, krdVar, 3, 1);
        this.q3 = (byte) 3;
        this.r3 = uyaVar;
    }

    @Override // oo9
    public final boolean L0(float f) {
        switch (this.q3) {
            case 1:
                t42 t42Var = ((d52) this.r3).d;
                return f >= ((float) ((an.M(30.0f) + t42Var.i3.b[0]) + (!t42Var.o1 ? t42Var.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // cee
    public final void O1() {
        switch (this.q3) {
            case 1:
                d52 d52Var = (d52) this.r3;
                d52Var.d.q1(d52Var, 0);
                break;
        }
    }

    @Override // cee
    public final void T1() {
        switch (this.q3) {
            case 2:
                an.e0(((hub) this.r3).b, new gi7(this, (byte) 4));
                break;
        }
    }

    @Override // oo9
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

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.q3;
        Object obj = this.r3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                d52 d52Var = (d52) obj;
                d52Var.d.q1(d52Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((uya) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((uu9) obj).F0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((yde) obj).c = -1;
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        gb gbVar;
        switch (this.q3) {
            case 0:
                if (!canScrollVertically(1) && (gbVar = ((ib) this.r3).H) != null && gbVar.h) {
                    gbVar.d();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(hub hubVar, Activity activity, int i, cx7 cx7Var, cs6 cs6Var, ua3 ua3Var) {
        super(activity, i, 0, false, cx7Var, cs6Var, null, ua3Var, -1, 0);
        this.q3 = (byte) 2;
        this.r3 = hubVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, d dVar, xa xaVar, ww5 ww5Var) {
        super(activity, i, 0, false, dVar, xaVar, null, ww5Var);
        this.q3 = (byte) 0;
        this.r3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(d52 d52Var, Context context, int i, d dVar, x42 x42Var, x42 x42Var2, krd krdVar) {
        super(context, i, 0, false, dVar, x42Var, x42Var2, krdVar);
        this.q3 = (byte) 1;
        this.r3 = d52Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, jhe jheVar, ohe oheVar, phe pheVar, byte b) {
        super(eVar2, jheVar, oheVar, pheVar);
        this.q3 = b;
        this.r3 = eVar;
    }
}
