// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class za extends qsc {
    public final /* synthetic */ byte r3;
    public final /* synthetic */ Object s3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, zx8 zx8Var, t99 t99Var, t99 t99Var2, f6c f6cVar, mxa mxaVar) {
        super(context, i, 0, false, zx8Var, t99Var, t99Var2, f6cVar, 3, 1);
        this.r3 = (byte) 3;
        this.s3 = mxaVar;
    }

    @Override // bn9
    public final boolean K0(float f) {
        switch (this.r3) {
            case 1:
                d42 d42Var = ((n42) this.s3).d;
                return f >= ((float) ((cm.M(30.0f) + d42Var.i3.b[0]) + (!d42Var.o1 ? d42Var.W.c : 0)));
            default:
                return super.K0(f);
        }
    }

    @Override // qsc
    public final void M1() {
        switch (this.r3) {
            case 1:
                n42 n42Var = (n42) this.s3;
                n42Var.d.q1(n42Var, 0);
                break;
        }
    }

    @Override // qsc
    public final void R1() {
        switch (this.r3) {
            case 2:
                cm.e0(((nsb) this.s3).b, new hi7(this, (byte) 3));
                break;
        }
    }

    @Override // bn9
    public final Integer c1(int i) {
        switch (this.r3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.c1(i);
            case 4:
                return 0;
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.r3;
        Object obj = this.s3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                n42 n42Var = (n42) obj;
                n42Var.d.q1(n42Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((mxa) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((it9) obj).J0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((msc) obj).c = -1;
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        gb gbVar;
        switch (this.r3) {
            case 0:
                if (!canScrollVertically(1) && (gbVar = ((ib) this.s3).H) != null && gbVar.h) {
                    gbVar.d();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(nsb nsbVar, Activity activity, int i, vv7 vv7Var, vw6 vw6Var, y93 y93Var) {
        super(activity, i, 0, false, vv7Var, vw6Var, null, y93Var, -1, 0);
        this.r3 = (byte) 2;
        this.s3 = nsbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, c cVar, xa xaVar, yv5 yv5Var) {
        super(activity, i, 0, false, cVar, xaVar, null, yv5Var);
        this.r3 = (byte) 0;
        this.s3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(n42 n42Var, Context context, int i, c cVar, h42 h42Var, h42 h42Var2, f6c f6cVar) {
        super(context, i, 0, false, cVar, h42Var, h42Var2, f6cVar);
        this.r3 = (byte) 1;
        this.s3 = n42Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, rvc rvcVar, wvc wvcVar, xvc xvcVar, byte b) {
        super(eVar2, rvcVar, wvcVar, xvcVar);
        this.r3 = b;
        this.s3 = eVar;
    }
}
