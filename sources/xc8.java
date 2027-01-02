// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc8 implements wlf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp6 b;

    public /* synthetic */ xc8(xp6 xp6Var, byte b) {
        this.a = b;
        this.b = xp6Var;
    }

    @Override // wlf
    public final void a(jg4 jg4Var) {
        byte b = this.a;
        xp6 xp6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.m9;
                jg4Var.c(new kg4(xp6Var));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                jg4Var.c(new kg4(xp6Var));
                break;
        }
    }
}
