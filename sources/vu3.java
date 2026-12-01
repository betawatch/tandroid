// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vu3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ vu3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                wu3 wu3Var = (wu3) callback;
                wu3Var.n = z;
                if (wu3Var.h) {
                    wu3Var.c();
                    break;
                }
                break;
            case 1:
                hv3 hv3Var = (hv3) callback;
                hv3Var.s = z;
                if (hv3Var.n) {
                    hv3Var.c();
                }
                hv3Var.a(z);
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
                    m6a m6aVar = (m6a) callback;
                    m6aVar.Z1 = true;
                    a86 a86Var = (a86) m6aVar.j1.getLayoutManager();
                    c86 c86Var = new c86(m6aVar.getContext(), 2);
                    c86Var.a = 1;
                    c86Var.p = (a.getCurrentActionBarHeight() + gl.m) - gl.M(1.0f);
                    a86Var.v0(c86Var);
                    break;
                }
                break;
        }
    }
}
