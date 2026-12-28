// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v51 extends px3 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ x51 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v51(x51 x51Var, Context context, String str, int i, wie wieVar, byte b) {
        super(context, str, false, false, i, wieVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = x51Var;
                super(context, str, true, false, i, wieVar);
                break;
            default:
                this.J = x51Var;
                break;
        }
    }

    @Override // px3
    public final void a(boolean z) {
        xa xaVar;
        xa xaVar2;
        byte b = this.I;
        x51 x51Var = this.J;
        switch (b) {
            case 0:
                if (z && (xaVar = x51Var.a) != null) {
                    xaVar.E0(2);
                    break;
                }
                break;
            default:
                if (z && (xaVar2 = x51Var.a) != null) {
                    xaVar2.E0(3);
                    break;
                }
                break;
        }
    }

    @Override // px3
    public final void b(Editable editable) {
        byte b = this.I;
        x51 x51Var = this.J;
        switch (b) {
            case 0:
                x51Var.n.c(x51Var.s.getText().toString(), x51Var.w.getText().toString());
                x51Var.o0(true);
                break;
            default:
                x51Var.n.c(x51Var.s.getText().toString(), x51Var.w.getText().toString());
                x51Var.o0(true);
                break;
        }
    }
}
