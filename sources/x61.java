// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x61 extends p04 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ z61 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(z61 z61Var, Context context, String str, int i, bqd bqdVar, byte b) {
        super(context, str, false, false, i, bqdVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = z61Var;
                super(context, str, true, false, i, bqdVar);
                break;
            default:
                this.J = z61Var;
                break;
        }
    }

    @Override // p04
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.I;
        z61 z61Var = this.J;
        switch (b) {
            case 0:
                if (z && (zaVar = z61Var.a) != null) {
                    zaVar.E0(2);
                    break;
                }
                break;
            default:
                if (z && (zaVar2 = z61Var.a) != null) {
                    zaVar2.E0(3);
                    break;
                }
                break;
        }
    }

    @Override // p04
    public final void b(Editable editable) {
        byte b = this.I;
        z61 z61Var = this.J;
        switch (b) {
            case 0:
                z61Var.n.c(z61Var.s.getText().toString(), z61Var.w.getText().toString());
                z61Var.o0(true);
                break;
            default:
                z61Var.n.c(z61Var.s.getText().toString(), z61Var.w.getText().toString());
                z61Var.o0(true);
                break;
        }
    }
}
