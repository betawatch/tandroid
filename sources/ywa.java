// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ywa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dxa b;

    public /* synthetic */ ywa(dxa dxaVar, byte b) {
        this.a = b;
        this.b = dxaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dxa dxaVar = this.b;
        switch (b) {
            case 0:
                if (!dxaVar.O && dxaVar.N) {
                    dxaVar.w(true);
                    break;
                } else {
                    d6 d6Var = dxaVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (dxaVar.s.length() != 0) {
                    dxaVar.s.setText("");
                } else if (dxaVar.J()) {
                    while (dxaVar.J()) {
                        dxaVar.U();
                    }
                } else if (dxaVar.O()) {
                    dxaVar.t();
                }
                dxaVar.s.requestFocus();
                bm.I3(dxaVar.s);
                break;
            default:
                if (dxaVar.s.length() == 0) {
                    if (!dxaVar.O()) {
                        dxaVar.w(true);
                        break;
                    } else {
                        dxaVar.t();
                        break;
                    }
                } else {
                    dxaVar.s.setText("");
                    break;
                }
        }
    }
}
