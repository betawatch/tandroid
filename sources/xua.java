// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cva b;

    public /* synthetic */ xua(cva cvaVar, byte b) {
        this.a = b;
        this.b = cvaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cva cvaVar = this.b;
        switch (b) {
            case 0:
                if (!cvaVar.O && cvaVar.N) {
                    cvaVar.x(true);
                    break;
                } else {
                    d6 d6Var = cvaVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (cvaVar.s.length() != 0) {
                    cvaVar.s.setText("");
                } else if (cvaVar.K()) {
                    while (cvaVar.K()) {
                        cvaVar.V();
                    }
                } else if (cvaVar.P()) {
                    cvaVar.t();
                }
                cvaVar.s.requestFocus();
                bm.H3(cvaVar.s);
                break;
            default:
                if (cvaVar.s.length() == 0) {
                    if (!cvaVar.P()) {
                        cvaVar.x(true);
                        break;
                    } else {
                        cvaVar.t();
                        break;
                    }
                } else {
                    cvaVar.s.setText("");
                    break;
                }
        }
    }
}
