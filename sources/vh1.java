// default package

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vh1 extends yv1 {
    public final /* synthetic */ byte je = 0;
    public final /* synthetic */ KeyEvent.Callback ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh1(t56 t56Var) {
        super(null);
        this.ke = t56Var;
    }

    @Override // yv1, o02
    public final long a() {
        switch (this.je) {
            case 2:
                return 0L;
            default:
                return super.a();
        }
    }

    @Override // yv1
    public final boolean g8() {
        switch (this.je) {
            case 2:
                return false;
            default:
                return super.g8();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        switch (this.je) {
            case 2:
                return nm.X(((t56) this.ke).getContext());
            default:
                return super.getParentActivity();
        }
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final wie getResourceProvider() {
        switch (this.je) {
            case 2:
                return ((t56) this.ke).v1;
            default:
                return super.getResourceProvider();
        }
    }

    @Override // yv1, o02
    public final qzc i() {
        switch (this.je) {
            case 2:
                return b6f.h(this.currentAccount).f();
            default:
                return super.i();
        }
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        switch (this.je) {
            case 2:
                return false;
            default:
                return super.isLightStatusBar();
        }
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        switch (this.je) {
            case 0:
                super.onFragmentDestroy();
                dz0 dz0Var = (dz0) this.ke;
                dz0Var.U(null);
                dz0Var.show();
                break;
            default:
                super.onFragmentDestroy();
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void setNavigationBarColor(int i) {
        switch (this.je) {
            case 1:
                break;
            default:
                super.setNavigationBarColor(i);
                break;
        }
    }

    @Override // yv1
    public final void va(boolean z) {
        switch (this.je) {
            case 1:
                ((gw1) this.ke).b(z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh1(Bundle bundle, dz0 dz0Var) {
        super(bundle);
        this.ke = dz0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh1(gw1 gw1Var, Bundle bundle) {
        super(bundle);
        this.ke = gw1Var;
    }

    private final void ae(int i) {
    }
}
