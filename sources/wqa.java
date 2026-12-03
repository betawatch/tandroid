// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wqa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bra b;

    public /* synthetic */ wqa(bra braVar, byte b) {
        this.a = b;
        this.b = braVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bra braVar = this.b;
        switch (b) {
            case 0:
                if (!braVar.O && braVar.N) {
                    braVar.w(true);
                    break;
                } else {
                    d6 d6Var = braVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (braVar.s.length() != 0) {
                    braVar.s.setText("");
                } else if (braVar.L()) {
                    while (braVar.L()) {
                        braVar.W();
                    }
                } else if (braVar.Q()) {
                    braVar.t();
                }
                braVar.s.requestFocus();
                ol.F3(braVar.s);
                break;
            default:
                if (braVar.s.length() == 0) {
                    if (!braVar.Q()) {
                        braVar.w(true);
                        break;
                    } else {
                        braVar.t();
                        break;
                    }
                } else {
                    braVar.s.setText("");
                    break;
                }
        }
    }
}
