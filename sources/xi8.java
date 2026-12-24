// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi8 implements OnCompleteListener, we, h33 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ xi8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // h33
    public final void n0(e33 e33Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.E0 = e33Var;
                pVar.f[4].setText(e33Var.a);
                break;
            default:
                pVar.E0 = e33Var;
                pVar.f[4].setText(e33Var.a);
                pVar.F0 = e33Var.d;
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            tk4.e("isReadyToPay failed", task.getException());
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
