// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xn1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv5 b;

    public /* synthetic */ xn1(uv5 uv5Var, ud udVar) {
        this.a = (byte) 1;
        this.b = uv5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uv5 uv5Var = this.b;
        switch (b) {
            case 0:
                uv5Var.s();
                break;
            case 1:
                if (uv5Var.Q) {
                    uv5Var.v();
                    break;
                }
                break;
            case 2:
                Drawable[] drawableArr = PhotoViewer.m9;
                uv5Var.s();
                break;
            default:
                uv5Var.s();
                break;
        }
    }

    public /* synthetic */ xn1(uv5 uv5Var, byte b) {
        this.a = b;
        this.b = uv5Var;
    }
}
