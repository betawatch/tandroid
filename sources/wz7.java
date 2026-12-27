// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;

    public /* synthetic */ wz7(y08 y08Var, byte b) {
        this.a = b;
        this.b = y08Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.k1();
                break;
            default:
                y08Var.finishPreviewFragment();
                break;
        }
    }
}
