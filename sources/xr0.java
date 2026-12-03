// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xr0 extends m95 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr0(nab nabVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = nabVar;
    }

    @Override // v86
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((nab) this.R).M1 != null && pf6.a0;
            default:
                return super.X0();
        }
    }

    @Override // m95, v86, ad9
    public final void a0(dj2 dj2Var, md9 md9Var) {
        switch (this.Q) {
            case 3:
                super.a0(dj2Var, md9Var);
                sw4 sw4Var = (sw4) this.R;
                if (sw4Var.V) {
                    sw4Var.V = false;
                    sw4Var.a();
                    break;
                }
                break;
            default:
                super.a0(dj2Var, md9Var);
                break;
        }
    }

    @Override // v86, ad9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).b1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // m95, v86, ad9
    public final int n0(int i, dj2 dj2Var, md9 md9Var) {
        switch (this.Q) {
            case 0:
                if (((ds0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, dj2Var, md9Var);
            default:
                return super.n0(i, dj2Var, md9Var);
        }
    }

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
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
                super.u0(recyclerView, md9Var, i);
                break;
        }
    }

    @Override // m95, v86, ad9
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
    public /* synthetic */ xr0(FrameLayout frameLayout, byte b) {
        super(3);
        this.Q = b;
        this.R = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xr0(k22 k22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = k22Var;
    }
}
