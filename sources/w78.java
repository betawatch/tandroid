// default package

import android.widget.FrameLayout;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class w78 implements OnCompleteListener, te, ry2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ w78(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (!task.isSuccessful()) {
            qe4.e("isReadyToPay failed", task.getException());
            return;
        }
        FrameLayout frameLayout = this.b.S;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 1:
                mVar.W0(mVar.V0[0]);
                break;
            case 2:
            default:
                mVar.R0(true);
                mVar.M0();
                break;
            case 3:
                mVar.O0(true);
                break;
        }
    }

    @Override // ry2
    public final void v(oy2 oy2Var) {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 2:
                mVar.E0 = oy2Var;
                mVar.f[4].setText(oy2Var.a);
                break;
            default:
                mVar.E0 = oy2Var;
                mVar.f[4].setText(oy2Var.a);
                mVar.F0 = oy2Var.d;
                break;
        }
    }
}
