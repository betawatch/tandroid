// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ vc(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof vqb) {
                    vqb vqbVar = (vqb) view;
                    if (!vqbVar.a) {
                        vqbVar.a = true;
                        vqbVar.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                view.setBackgroundDrawable(null);
                break;
            case 2:
            case 4:
                view.callOnClick();
                break;
            case 3:
                view.performClick();
                break;
            case 5:
                hl.u1(view);
                break;
            case 6:
                view.invalidate();
                break;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 8:
                qia.H(0);
                ((oqb) view).c.c(xd6.M0(2131744046, null), true, true);
                break;
            case 9:
                qia.H(1);
                ((oqb) view).c.c(xd6.M0(2131744045, null), true, true);
                break;
            default:
                qia.H(2);
                ((oqb) view).c.c(xd6.M0(2131744044, null), true, true);
                break;
        }
    }
}
