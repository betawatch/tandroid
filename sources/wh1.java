// default package

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wh1 extends yv1 {
    public final /* synthetic */ byte je = 0;
    public final /* synthetic */ KeyEvent.Callback ke;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh1(u56 u56Var) {
        super(null);
        this.ke = u56Var;
    }

    @Override // yv1, p02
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

    @Override // org.telegram.ui.ActionBar.e, zx5
    public final Activity getParentActivity() {
        switch (this.je) {
            case 2:
                return nm.X(((u56) this.ke).getContext());
            default:
                return super.getParentActivity();
        }
    }

    @Override // yv1, org.telegram.ui.ActionBar.e
    public final ule getResourceProvider() {
        switch (this.je) {
            case 2:
                return ((u56) this.ke).v1;
            default:
                return super.getResourceProvider();
        }
    }

    @Override // yv1, p02
    public final k2d i() {
        switch (this.je) {
            case 2:
                return t9f.h(this.currentAccount).f();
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
    public wh1(Bundle bundle, dz0 dz0Var) {
        super(bundle);
        this.ke = dz0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh1(gw1 gw1Var, Bundle bundle) {
        super(bundle);
        this.ke = gw1Var;
    }

    private final void ce(int i) {
    }
}
