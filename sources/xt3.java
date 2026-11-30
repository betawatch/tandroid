// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xt3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ xt3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                yt3 yt3Var = (yt3) callback;
                yt3Var.n = z;
                if (yt3Var.h) {
                    yt3Var.c();
                    break;
                }
                break;
            case 1:
                ju3 ju3Var = (ju3) callback;
                ju3Var.s = z;
                if (ju3Var.n) {
                    ju3Var.c();
                }
                ju3Var.a(z);
                break;
            case 2:
                SearchView searchView = (SearchView) callback;
                View.OnFocusChangeListener onFocusChangeListener = searchView.e0;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                    break;
                }
                break;
            default:
                if (z) {
                    c4a c4aVar = (c4a) callback;
                    c4aVar.d2 = true;
                    a66 a66Var = (a66) c4aVar.n1.getLayoutManager();
                    c66 c66Var = new c66(c4aVar.getContext(), 2);
                    c66Var.a = 1;
                    c66Var.p = (a.getCurrentActionBarHeight() + gl.m) - gl.M(1.0f);
                    a66Var.v0(c66Var);
                    break;
                }
                break;
        }
    }
}
