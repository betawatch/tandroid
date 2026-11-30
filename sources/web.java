// default package

import android.app.Activity;
import android.app.Dialog;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class web extends e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public web(qfb qfbVar, byte b) {
        super(null);
        this.a = b;
        switch (b) {
            case 1:
                this.b = qfbVar;
                super(null);
                this.currentAccount = qfbVar.c;
                break;
            default:
                this.b = qfbVar;
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
        }
        return qfbVar.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final trb getResourceProvider() {
        byte b = this.a;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                return new pu0(qfbVar.a, (byte) 8);
            default:
                return new pu0(qfbVar.a, (byte) 9);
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
