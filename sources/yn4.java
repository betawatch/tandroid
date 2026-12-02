// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io4 b;

    public /* synthetic */ yn4(io4 io4Var, byte b) {
        this.a = b;
        this.b = io4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        io4 io4Var = this.b;
        switch (b) {
            case 0:
                io4Var.f();
                break;
            case 1:
                io4Var.f();
                break;
            default:
                io4Var.f();
                break;
        }
    }
}
