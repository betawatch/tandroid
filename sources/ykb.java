// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ykb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ykb(rlb rlbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = rlbVar;
                super(null);
                this.currentAccount = rlbVar.c;
                break;
            default:
                this.b = rlbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, zx5
    public final Activity getParentActivity() {
        byte b = this.a;
        rlb rlbVar = this.b;
        switch (b) {
        }
        return rlbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ule getResourceProvider() {
        byte b = this.a;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                return new gw0(rlbVar.a, (byte) 8);
            default:
                return new gw0(rlbVar.a, (byte) 9);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        byte b = this.a;
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(e eVar) {
        switch (this.a) {
            case 0:
                this.b.T();
                return false;
            default:
                return super.presentFragment(eVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Dialog showDialog(Dialog dialog) {
        switch (this.a) {
            case 1:
                dialog.show();
                return dialog;
            default:
                return super.showDialog(dialog);
        }
    }
}
