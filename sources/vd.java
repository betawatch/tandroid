// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ vd(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof ypb) {
                    ypb ypbVar = (ypb) view;
                    if (!ypbVar.a) {
                        ypbVar.a = true;
                        ypbVar.invalidate();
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
                hm.t1(view);
                break;
            case 6:
                view.invalidate();
                break;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 8:
                rha.H(0);
                ((rpb) view).c.c(nd6.M0(2131744022, null), true, true);
                break;
            case 9:
                rha.H(1);
                ((rpb) view).c.c(nd6.M0(2131744021, null), true, true);
                break;
            default:
                rha.H(2);
                ((rpb) view).c.c(nd6.M0(2131744020, null), true, true);
                break;
        }
    }
}
