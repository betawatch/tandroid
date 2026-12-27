// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y61 extends q04 {
    public final /* synthetic */ byte I;
    public final /* synthetic */ a71 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y61(a71 a71Var, Context context, String str, int i, krd krdVar, byte b) {
        super(context, str, false, false, i, krdVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = a71Var;
                super(context, str, true, false, i, krdVar);
                break;
            default:
                this.J = a71Var;
                break;
        }
    }

    @Override // q04
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.I;
        a71 a71Var = this.J;
        switch (b) {
            case 0:
                if (z && (zaVar = a71Var.a) != null) {
                    zaVar.E0(2);
                    break;
                }
                break;
            default:
                if (z && (zaVar2 = a71Var.a) != null) {
                    zaVar2.E0(3);
                    break;
                }
                break;
        }
    }

    @Override // q04
    public final void b(Editable editable) {
        byte b = this.I;
        a71 a71Var = this.J;
        switch (b) {
            case 0:
                a71Var.n.c(a71Var.s.getText().toString(), a71Var.w.getText().toString());
                a71Var.o0(true);
                break;
            default:
                a71Var.n.c(a71Var.s.getText().toString(), a71Var.w.getText().toString());
                a71Var.o0(true);
                break;
        }
    }
}
