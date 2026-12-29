// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class vo1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h16 b;

    public /* synthetic */ vo1(h16 h16Var, sd sdVar) {
        this.a = (byte) 1;
        this.b = h16Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                h16Var.s();
                break;
            case 1:
                if (h16Var.Q) {
                    h16Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.m9;
                h16Var.s();
                break;
            default:
                h16Var.s();
                break;
        }
    }

    public /* synthetic */ vo1(h16 h16Var, byte b) {
        this.a = b;
        this.b = h16Var;
    }
}
