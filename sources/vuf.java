// default package

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class vuf implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i8f b;

    public /* synthetic */ vuf(i8f i8fVar, byte b) {
        this.a = b;
        this.b = i8fVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        i8f i8fVar = this.b;
        switch (b) {
            case 0:
                gvf gvfVar = (gvf) i8fVar;
                Runnable runnable = gvfVar.N;
                if (z && gvfVar.M && (editTextBoldCursor = gvfVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    gvfVar.L.post(runnable);
                    break;
                }
                break;
            default:
                xvf xvfVar = (xvf) i8fVar;
                if (z) {
                    wvf wvfVar = xvfVar.Y;
                    if (xvfVar.X && (editTextBoldCursor2 = xvfVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(wvfVar);
                        xvfVar.h.post(wvfVar);
                        break;
                    }
                }
                break;
        }
    }
}
