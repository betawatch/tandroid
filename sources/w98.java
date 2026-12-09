// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w98 implements OnCompleteListener, vd, q03 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ w98(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // q03
    public final void G(n03 n03Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = n03Var;
                pVar.f[4].setText(n03Var.a);
                break;
            default:
                pVar.B0 = n03Var;
                pVar.f[4].setText(n03Var.a);
                pVar.C0 = n03Var.d;
                break;
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.O0(pVar.S0[0]);
                break;
            case 2:
            default:
                pVar.J0(true);
                pVar.E0();
                break;
            case 3:
                pVar.G0(true);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            mf4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.P;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }
}
