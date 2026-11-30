// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z38 implements OnCompleteListener, ed, sy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p b;

    public /* synthetic */ z38(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override // sy2
    public final void B(py2 py2Var) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 2:
                pVar.B0 = py2Var;
                pVar.f[4].setText(py2Var.a);
                break;
            default:
                pVar.B0 = py2Var;
                pVar.f[4].setText(py2Var.a);
                pVar.C0 = py2Var.d;
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            yc4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.P;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 1:
                pVar.N0(pVar.S0[0]);
                break;
            case 2:
            default:
                pVar.I0(true);
                pVar.D0();
                break;
            case 3:
                pVar.F0(true);
                break;
        }
    }
}
