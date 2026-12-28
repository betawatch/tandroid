// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z80 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr8 b;

    public /* synthetic */ z80(tr8 tr8Var, byte b) {
        this.a = b;
        this.b = tr8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tr8 tr8Var = this.b;
        switch (b) {
            case 0:
                tr8Var.b(true);
                break;
            case 1:
                tr8Var.b(true);
                break;
            case 2:
                tr8Var.b(true);
                break;
            default:
                tr8Var.b(true);
                break;
        }
    }
}
