// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class w75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mp7 b;

    public /* synthetic */ w75(mp7 mp7Var, byte b) {
        this.a = b;
        this.b = mp7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mp7 mp7Var = this.b;
        switch (b) {
            case 0:
                mp7Var.dismiss();
                break;
            default:
                mp7Var.dismiss();
                break;
        }
    }
}
