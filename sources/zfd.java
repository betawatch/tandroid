// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class zfd implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ltc b;

    public /* synthetic */ zfd(ltc ltcVar, byte b) {
        this.a = b;
        this.b = ltcVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        ltc ltcVar = this.b;
        switch (b) {
            case 0:
                kgd kgdVar = (kgd) ltcVar;
                Runnable runnable = kgdVar.N;
                if (z && kgdVar.M && (editTextBoldCursor = kgdVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    kgdVar.L.post(runnable);
                    break;
                }
                break;
            default:
                ahd ahdVar = (ahd) ltcVar;
                if (z) {
                    z5d z5dVar = ahdVar.Y;
                    if (ahdVar.X && (editTextBoldCursor2 = ahdVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(z5dVar);
                        ahdVar.h.post(z5dVar);
                        break;
                    }
                }
                break;
        }
    }
}
