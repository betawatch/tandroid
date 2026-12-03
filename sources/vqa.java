// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vqa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ara b;

    public /* synthetic */ vqa(ara araVar, byte b) {
        this.a = b;
        this.b = araVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ara araVar = this.b;
        switch (b) {
            case 0:
                if (!araVar.O && araVar.N) {
                    araVar.w(true);
                    break;
                } else {
                    d6 d6Var = araVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (araVar.s.length() != 0) {
                    araVar.s.setText("");
                } else if (araVar.L()) {
                    while (araVar.L()) {
                        araVar.W();
                    }
                } else if (araVar.Q()) {
                    araVar.t();
                }
                araVar.s.requestFocus();
                ol.F3(araVar.s);
                break;
            default:
                if (araVar.s.length() == 0) {
                    if (!araVar.Q()) {
                        araVar.w(true);
                        break;
                    } else {
                        araVar.t();
                        break;
                    }
                } else {
                    araVar.s.setText("");
                    break;
                }
        }
    }
}
