// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
