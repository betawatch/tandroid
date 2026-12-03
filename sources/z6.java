// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a8 b;

    public /* synthetic */ z6(a8 a8Var, byte b) {
        this.a = b;
        this.b = a8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a8 a8Var = this.b;
        switch (b) {
            case 0:
                a8Var.b();
                break;
            default:
                a8Var.b();
                break;
        }
    }
}
