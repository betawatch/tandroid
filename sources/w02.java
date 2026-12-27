// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w02 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s65 b;

    public /* synthetic */ w02(s65 s65Var, byte b) {
        this.a = b;
        this.b = s65Var;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        byte b = this.a;
        s65 s65Var = this.b;
        switch (b) {
            case 0:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !s65Var.d()) {
                        s65Var.c(null);
                    }
                    break;
                }
                break;
            case 1:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !s65Var.d()) {
                        s65Var.c(null);
                    }
                    break;
                }
                break;
            case 2:
                if (i == 4) {
                    if (keyEvent.getAction() == 1 && !s65Var.d()) {
                        s65Var.c(null);
                    }
                    break;
                }
                break;
            case 3:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        s65Var.c(null);
                    }
                    break;
                }
                break;
            default:
                if (i == 4) {
                    if (keyEvent.getAction() == 1) {
                        s65Var.c(null);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
