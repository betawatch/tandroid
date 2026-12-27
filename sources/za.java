// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class za extends qce {
    public final /* synthetic */ byte q3;
    public final /* synthetic */ Object r3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, hy8 hy8Var, ea9 ea9Var, ea9 ea9Var2, bqd bqdVar, vxa vxaVar) {
        super(context, i, 0, false, hy8Var, ea9Var, ea9Var2, bqdVar, 3, 1);
        this.q3 = (byte) 3;
        this.r3 = vxaVar;
    }

    @Override // pn9
    public final boolean L0(float f) {
        switch (this.q3) {
            case 1:
                s42 s42Var = ((c52) this.r3).d;
                return f >= ((float) ((an.M(30.0f) + s42Var.i3.b[0]) + (!s42Var.o1 ? s42Var.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // qce
    public final void O1() {
        switch (this.q3) {
            case 1:
                c52 c52Var = (c52) this.r3;
                c52Var.d.q1(c52Var, 0);
                break;
        }
    }

    @Override // qce
    public final void T1() {
        switch (this.q3) {
            case 2:
                an.e0(((itb) this.r3).b, new sh7(this, (byte) 4));
                break;
        }
    }

    @Override // pn9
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

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.q3;
        Object obj = this.r3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                c52 c52Var = (c52) obj;
                c52Var.d.q1(c52Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((vxa) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((vt9) obj).F0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((mce) obj).c = -1;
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
    public za(itb itbVar, Activity activity, int i, ow7 ow7Var, as6 as6Var, ta3 ta3Var) {
        super(activity, i, 0, false, ow7Var, as6Var, null, ta3Var, -1, 0);
        this.q3 = (byte) 2;
        this.r3 = itbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, d dVar, xa xaVar, uw5 uw5Var) {
        super(activity, i, 0, false, dVar, xaVar, null, uw5Var);
        this.q3 = (byte) 0;
        this.r3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(c52 c52Var, Context context, int i, d dVar, w42 w42Var, w42 w42Var2, bqd bqdVar) {
        super(context, i, 0, false, dVar, w42Var, w42Var2, bqdVar);
        this.q3 = (byte) 1;
        this.r3 = c52Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, xfe xfeVar, cge cgeVar, dge dgeVar, byte b) {
        super(eVar2, xfeVar, cgeVar, dgeVar);
        this.q3 = b;
        this.r3 = eVar;
    }
}
