// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class xsb extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qtb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xsb(qtb qtbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = qtbVar;
                super(null);
                this.currentAccount = qtbVar.c;
                break;
            default:
                this.b = qtbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e, n26
    public final Activity getParentActivity() {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
        }
        return qtbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f6c getResourceProvider() {
        byte b = this.a;
        qtb qtbVar = this.b;
        switch (b) {
            case 0:
                return new mw0(qtbVar.a, (byte) 8);
            default:
                return new mw0(qtbVar.a, (byte) 9);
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
