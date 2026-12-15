// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bva b;

    public /* synthetic */ wua(bva bvaVar, byte b) {
        this.a = b;
        this.b = bvaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bva bvaVar = this.b;
        switch (b) {
            case 0:
                if (!bvaVar.O && bvaVar.N) {
                    bvaVar.x(true);
                    break;
                } else {
                    d6 d6Var = bvaVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (bvaVar.s.length() != 0) {
                    bvaVar.s.setText("");
                } else if (bvaVar.K()) {
                    while (bvaVar.K()) {
                        bvaVar.V();
                    }
                } else if (bvaVar.P()) {
                    bvaVar.t();
                }
                bvaVar.s.requestFocus();
                bm.H3(bvaVar.s);
                break;
            default:
                if (bvaVar.s.length() == 0) {
                    if (!bvaVar.P()) {
                        bvaVar.x(true);
                        break;
                    } else {
                        bvaVar.t();
                        break;
                    }
                } else {
                    bvaVar.s.setText("");
                    break;
                }
        }
    }
}
