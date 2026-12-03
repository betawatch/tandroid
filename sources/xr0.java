// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xr0 extends l95 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr0(mab mabVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = mabVar;
    }

    @Override // u86
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((mab) this.R).M1 != null && of6.a0;
            default:
                return super.X0();
        }
    }

    @Override // l95, u86, zc9
    public final void a0(dj2 dj2Var, ld9 ld9Var) {
        switch (this.Q) {
            case 3:
                super.a0(dj2Var, ld9Var);
                rw4 rw4Var = (rw4) this.R;
                if (rw4Var.V) {
                    rw4Var.V = false;
                    rw4Var.a();
                    break;
                }
                break;
            default:
                super.a0(dj2Var, ld9Var);
                break;
        }
    }

    @Override // u86, zc9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).b1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // l95, u86, zc9
    public final int n0(int i, dj2 dj2Var, ld9 ld9Var) {
        switch (this.Q) {
            case 0:
                if (((ds0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, dj2Var, ld9Var);
            default:
                return super.n0(i, dj2Var, ld9Var);
        }
    }

    @Override // zc9
    public final void u0(RecyclerView recyclerView, ld9 ld9Var, int i) {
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
                super.u0(recyclerView, ld9Var, i);
                break;
        }
    }

    @Override // l95, u86, zc9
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
