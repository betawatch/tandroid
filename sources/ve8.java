// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
