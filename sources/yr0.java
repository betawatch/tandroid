// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yr0 extends n95 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ KeyEvent.Callback R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr0(nab nabVar) {
        super(5);
        this.Q = (byte) 4;
        this.R = nabVar;
    }

    @Override // w86
    public final boolean X0() {
        switch (this.Q) {
            case 4:
                return ((nab) this.R).M1 != null && qf6.a0;
            default:
                return super.X0();
        }
    }

    @Override // n95, w86, ad9
    public final void a0(ej2 ej2Var, md9 md9Var) {
        switch (this.Q) {
            case 3:
                super.a0(ej2Var, md9Var);
                tw4 tw4Var = (tw4) this.R;
                if (tw4Var.V) {
                    tw4Var.V = false;
                    tw4Var.a();
                    break;
                }
                break;
            default:
                super.a0(ej2Var, md9Var);
                break;
        }
    }

    @Override // w86, ad9
    public final boolean e() {
        switch (this.Q) {
            case 2:
                return !((ChatAttachAlertPhotoLayout) this.R).b1 && super.e();
            default:
                return super.e();
        }
    }

    @Override // n95, w86, ad9
    public final int n0(int i, ej2 ej2Var, md9 md9Var) {
        switch (this.Q) {
            case 0:
                if (((es0) this.R).b) {
                    i = 0;
                }
                return super.n0(i, ej2Var, md9Var);
            default:
                return super.n0(i, ej2Var, md9Var);
        }
    }

    @Override // ad9
    public final void u0(RecyclerView recyclerView, md9 md9Var, int i) {
        switch (this.Q) {
            case 1:
                t32 t32Var = new t32(this, recyclerView.getContext());
                t32Var.a = i;
                v0(t32Var);
                break;
            case 2:
                a72 a72Var = new a72(this, recyclerView.getContext());
                a72Var.a = i;
                v0(a72Var);
                break;
            default:
                super.u0(recyclerView, md9Var, i);
                break;
        }
    }

    @Override // n95, w86, ad9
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
    public /* synthetic */ yr0(l22 l22Var, int i, byte b) {
        super(i);
        this.Q = b;
        this.R = l22Var;
    }
}
