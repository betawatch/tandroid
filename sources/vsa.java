// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vsa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ata b;

    public /* synthetic */ vsa(ata ataVar, byte b) {
        this.a = b;
        this.b = ataVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ata ataVar = this.b;
        switch (b) {
            case 0:
                if (!ataVar.O && ataVar.N) {
                    ataVar.x(true);
                    break;
                } else {
                    d6 d6Var = ataVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (ataVar.s.length() != 0) {
                    ataVar.s.setText("");
                } else if (ataVar.K()) {
                    while (ataVar.K()) {
                        ataVar.W();
                    }
                } else if (ataVar.P()) {
                    ataVar.u();
                }
                ataVar.s.requestFocus();
                ul.G3(ataVar.s);
                break;
            default:
                if (ataVar.s.length() == 0) {
                    if (!ataVar.P()) {
                        ataVar.x(true);
                        break;
                    } else {
                        ataVar.u();
                        break;
                    }
                } else {
                    ataVar.s.setText("");
                    break;
                }
        }
    }
}
