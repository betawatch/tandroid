// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wu3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ wu3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                xu3 xu3Var = (xu3) callback;
                xu3Var.n = z;
                if (xu3Var.h) {
                    xu3Var.c();
                    break;
                }
                break;
            case 1:
                iv3 iv3Var = (iv3) callback;
                iv3Var.s = z;
                if (iv3Var.n) {
                    iv3Var.c();
                }
                iv3Var.a(z);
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
                    l6a l6aVar = (l6a) callback;
                    l6aVar.Z1 = true;
                    b86 b86Var = (b86) l6aVar.j1.getLayoutManager();
                    d86 d86Var = new d86(l6aVar.getContext(), 2);
                    d86Var.a = 1;
                    d86Var.p = (a.getCurrentActionBarHeight() + gl.m) - gl.M(1.0f);
                    b86Var.v0(d86Var);
                    break;
                }
                break;
        }
    }
}
