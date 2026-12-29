// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w51 extends qx3 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ y51 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w51(y51 y51Var, Context context, String str, int i, ule uleVar, byte b) {
        super(context, str, false, false, i, uleVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = y51Var;
                super(context, str, true, false, i, uleVar);
                break;
            default:
                this.J = y51Var;
                break;
        }
    }

    @Override // qx3
    public final void a(boolean z) {
        xa xaVar;
        xa xaVar2;
        byte b = this.I;
        y51 y51Var = this.J;
        switch (b) {
            case 0:
                if (z && (xaVar = y51Var.a) != null) {
                    xaVar.E0(2);
                    break;
                }
                break;
            default:
                if (z && (xaVar2 = y51Var.a) != null) {
                    xaVar2.E0(3);
                    break;
                }
                break;
        }
    }

    @Override // qx3
    public final void b(Editable editable) {
        byte b = this.I;
        y51 y51Var = this.J;
        switch (b) {
            case 0:
                y51Var.n.c(y51Var.s.getText().toString(), y51Var.w.getText().toString());
                y51Var.o0(true);
                break;
            default:
                y51Var.n.c(y51Var.s.getText().toString(), y51Var.w.getText().toString());
                y51Var.o0(true);
                break;
        }
    }
}
