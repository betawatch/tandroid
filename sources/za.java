// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class za extends ogf {
    public final /* synthetic */ byte q3;
    public final /* synthetic */ Object r3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(Context context, int i, uk8 uk8Var, nv8 nv8Var, nv8 nv8Var2, ave aveVar, cfa cfaVar) {
        super(context, i, 0, false, uk8Var, nv8Var, nv8Var2, aveVar, 3, 1);
        this.q3 = (byte) 3;
        this.r3 = cfaVar;
    }

    @Override // a89
    public final boolean L0(float f) {
        switch (this.q3) {
            case 1:
                f12 f12Var = ((p12) this.r3).d;
                return f >= ((float) ((pm.M(30.0f) + f12Var.i3.b[0]) + (!f12Var.o1 ? f12Var.W.c : 0)));
            default:
                return super.L0(f);
        }
    }

    @Override // ogf
    public final void O1() {
        switch (this.q3) {
            case 1:
                p12 p12Var = (p12) this.r3;
                p12Var.d.q1(p12Var, 0);
                break;
        }
    }

    @Override // ogf
    public final void T1() {
        switch (this.q3) {
            case 2:
                pm.e0(((b8b) this.r3).b, new w57(this, (byte) 4));
                break;
        }
    }

    @Override // a89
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

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.q3;
        Object obj = this.r3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                p12 p12Var = (p12) obj;
                p12Var.d.q1(p12Var, 0);
                break;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((cfa) obj).s();
                break;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((zd9) obj).C0();
                break;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((lgf) obj).c = -1;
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
    public za(b8b b8bVar, Activity activity, int i, jk7 jk7Var, l36 l36Var, e53 e53Var) {
        super(activity, i, 0, false, jk7Var, l36Var, null, e53Var, -1, 0);
        this.q3 = (byte) 2;
        this.r3 = b8bVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ib ibVar, Activity activity, int i, d dVar, xa xaVar, fm5 fm5Var) {
        super(activity, i, 0, false, dVar, xaVar, null, fm5Var);
        this.q3 = (byte) 0;
        this.r3 = ibVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(p12 p12Var, Context context, int i, d dVar, j12 j12Var, j12 j12Var2, ave aveVar) {
        super(context, i, 0, false, dVar, j12Var, j12Var2, aveVar);
        this.q3 = (byte) 1;
        this.r3 = p12Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ za(e eVar, e eVar2, qjf qjfVar, vjf vjfVar, wjf wjfVar, byte b) {
        super(eVar2, qjfVar, vjfVar, wjfVar);
        this.q3 = b;
        this.r3 = eVar;
    }
}
