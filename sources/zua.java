// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eva b;

    public /* synthetic */ zua(eva evaVar, byte b) {
        this.a = b;
        this.b = evaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        eva evaVar = this.b;
        switch (b) {
            case 0:
                if (!evaVar.O && evaVar.N) {
                    evaVar.x(true);
                    break;
                } else {
                    d6 d6Var = evaVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (evaVar.s.length() != 0) {
                    evaVar.s.setText("");
                } else if (evaVar.K()) {
                    while (evaVar.K()) {
                        evaVar.V();
                    }
                } else if (evaVar.P()) {
                    evaVar.t();
                }
                evaVar.s.requestFocus();
                bm.H3(evaVar.s);
                break;
            default:
                if (evaVar.s.length() == 0) {
                    if (!evaVar.P()) {
                        evaVar.x(true);
                        break;
                    } else {
                        evaVar.t();
                        break;
                    }
                } else {
                    evaVar.s.setText("");
                    break;
                }
        }
    }
}
