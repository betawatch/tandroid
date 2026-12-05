// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yr0 extends v95 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr0(zbb zbbVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = zbbVar;
    }

    @Override // g96
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((zbb) this.R).M1 != null && ag6.a0;
            default:
                return super.X0();
        }
    }

    @Override // v95, g96, fe9
    public final void a0(dj2 dj2Var, re9 re9Var) {
        switch (this.Q) {
            case 3:
                super.a0(dj2Var, re9Var);
                cx4 cx4Var = (cx4) this.R;
                if (cx4Var.V) {
                    cx4Var.V = false;
                    cx4Var.a();
                    break;
                }
                break;
            default:
                super.a0(dj2Var, re9Var);
                break;
        }
    }

    @Override // g96, fe9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).b1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // v95, g96, fe9
    public final int n0(int i, dj2 dj2Var, re9 re9Var) {
        switch (this.Q) {
            case 0:
                if (((es0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, dj2Var, re9Var);
            default:
                return super.n0(i, dj2Var, re9Var);
        }
    }

    @Override // fe9
    public final void u0(RecyclerView recyclerView, re9 re9Var, int i) {
        switch (this.Q) {
            case 1:
                s32 s32Var = new s32(this, recyclerView.getContext());
                s32Var.a = i;
                v0(s32Var);
                break;
            case 2:
                z62 z62Var = new z62(this, recyclerView.getContext());
                z62Var.a = i;
                v0(z62Var);
                break;
            default:
                super.u0(recyclerView, re9Var, i);
                break;
        }
    }

    @Override // v95, g96, fe9
    public final boolean x0() {
        switch (this.Q) {
            case 0:
            case 1:
            case 2:
                return false;
            default:
                return super.x0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yr0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yr0(k22 k22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = k22Var;
    }
}
