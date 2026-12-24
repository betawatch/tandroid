// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class zub extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zub(svb svbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = svbVar;
                super(null);
                this.currentAccount = svbVar.c;
                break;
            default:
                this.b = svbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
        }
        return svbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h8c getResourceProvider() {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                return new lx0(svbVar.a, (byte) 8);
            default:
                return new lx0(svbVar.a, (byte) 9);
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
