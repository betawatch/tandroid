// default package

import android.content.DialogInterface;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z51 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ z51(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                e61.f = null;
                if (view != null) {
                    view.requestFocus();
                    break;
                }
                break;
            case 1:
                ic4.i = null;
                view.requestFocus();
                break;
            case 2:
                m99.f = null;
                if (view != null) {
                    view.requestFocus();
                    break;
                }
                break;
            default:
                r4a.L = null;
                view.requestFocus();
                break;
        }
    }
}
