// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ydb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ydb(seb sebVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = sebVar;
                super(null);
                this.currentAccount = sebVar.c;
                break;
            default:
                this.b = sebVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, ts5
    public final Activity getParentActivity() {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
        }
        return sebVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wqb getResourceProvider() {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                return new pv0(sebVar.a, (byte) 8);
            default:
                return new pv0(sebVar.a, (byte) 9);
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
