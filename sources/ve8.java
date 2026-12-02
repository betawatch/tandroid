// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve8 implements qjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr6 b;

    public /* synthetic */ ve8(tr6 tr6Var, byte b) {
        this.a = b;
        this.b = tr6Var;
    }

    @Override // qjc
    public final void a(qh4 qh4Var) {
        byte b = this.a;
        tr6 tr6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                qh4Var.c(new sq3(tr6Var));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                qh4Var.c(new sq3(tr6Var));
                break;
        }
    }
}
