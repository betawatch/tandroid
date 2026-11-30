// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yoa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cpa b;

    public /* synthetic */ yoa(cpa cpaVar, byte b) {
        this.a = b;
        this.b = cpaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cpa cpaVar = this.b;
        switch (b) {
            case 0:
                if (!cpaVar.M && cpaVar.L) {
                    cpaVar.o(true);
                    break;
                } else {
                    d6 d6Var = cpaVar.f0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (cpaVar.s.length() != 0) {
                    cpaVar.s.setText("");
                } else if (cpaVar.C()) {
                    cpaVar.n();
                }
                cpaVar.s.requestFocus();
                hl.F3(cpaVar.s);
                break;
            default:
                if (cpaVar.s.length() == 0) {
                    if (!cpaVar.C()) {
                        cpaVar.o(true);
                        break;
                    } else {
                        cpaVar.n();
                        break;
                    }
                } else {
                    cpaVar.s.setText("");
                    break;
                }
        }
    }
}
