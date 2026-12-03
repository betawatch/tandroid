// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy5 b;

    public /* synthetic */ yo1(dy5 dy5Var, sc scVar) {
        this.a = (byte) 1;
        this.b = dy5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dy5 dy5Var = this.b;
        switch (b) {
            case 0:
                dy5Var.s();
                break;
            case 1:
                if (dy5Var.O) {
                    dy5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                dy5Var.s();
                break;
            default:
                dy5Var.s();
                break;
        }
    }

    public /* synthetic */ yo1(dy5 dy5Var, byte b) {
        this.a = b;
        this.b = dy5Var;
    }
}
