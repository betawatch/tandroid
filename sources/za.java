// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class za extends pgf {
    public final /* synthetic */ byte q3;
    public final /* synthetic */ Object r3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, un8 un8Var, vy8 vy8Var, vy8 vy8Var2, wue wueVar, sja sjaVar) {
        super(context, i, 0, false, un8Var, vy8Var, vy8Var2, wueVar, 3, 1);
        this.q3 = (byte) 3;
        this.r3 = sjaVar;
    }

    @Override // rb9
    public final boolean L0(float f) {
        switch (this.q3) {
            case 1:
                s12 s12Var = ((c22) this.r3).d;
                return f >= ((float) ((pm.M(30.0f) + s12Var.i3.b[0]) + (!s12Var.o1 ? s12Var.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // pgf
    public final void O1() {
        switch (this.q3) {
            case 1:
                c22 c22Var = (c22) this.r3;
                c22Var.d.q1(c22Var, 0);
                break;
        }
    }

    @Override // pgf
    public final void T1() {
        switch (this.q3) {
            case 2:
                pm.e0(((kdb) this.r3).b, new i87(this, (byte) 4));
                break;
        }
    }

    @Override // rb9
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

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.q3;
        Object obj = this.r3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                c22 c22Var = (c22) obj;
                c22Var.d.q1(c22Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((sja) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((uh9) obj).B0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((mgf) obj).c = -1;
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
    public za(kdb kdbVar, Activity activity, int i, ym7 ym7Var, q56 q56Var, j63 j63Var) {
        super(activity, i, 0, false, ym7Var, q56Var, null, j63Var, -1, 0);
        this.q3 = (byte) 2;
        this.r3 = kdbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, d dVar, xa xaVar, do5 do5Var) {
        super(activity, i, 0, false, dVar, xaVar, null, do5Var);
        this.q3 = (byte) 0;
        this.r3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(c22 c22Var, Context context, int i, d dVar, w12 w12Var, w12 w12Var2, wue wueVar) {
        super(context, i, 0, false, dVar, w12Var, w12Var2, wueVar);
        this.q3 = (byte) 1;
        this.r3 = c22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, rjf rjfVar, wjf wjfVar, xjf xjfVar, byte b) {
        super(eVar2, rjfVar, wjfVar, xjfVar);
        this.q3 = b;
        this.r3 = eVar;
    }
}
