// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh8 implements OnCompleteListener, we, f33 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ xh8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // f33
    public final void n0(c33 c33Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.E0 = c33Var;
                pVar.f[4].setText(c33Var.a);
                break;
            default:
                pVar.E0 = c33Var;
                pVar.f[4].setText(c33Var.a);
                pVar.F0 = c33Var.d;
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            rk4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.S;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.W0(pVar.V0[0]);
                break;
            case 2:
            default:
                pVar.R0(true);
                pVar.M0();
                break;
            case 3:
                pVar.O0(true);
                break;
        }
    }
}
