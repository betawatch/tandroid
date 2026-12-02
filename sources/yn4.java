// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
