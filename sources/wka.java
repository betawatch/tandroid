// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wka implements TextWatcher {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qla b;

    public /* synthetic */ wka(qla qlaVar, byte b) {
        this.a = b;
        this.b = qlaVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.a) {
            case 0:
                ul.e3(new lx9(this, (byte) 27));
                break;
            default:
                qla qlaVar = this.b;
                jla jlaVar = qlaVar.B1;
                pab pabVar = qlaVar.H1;
                wt4 wt4Var = qlaVar.p2;
                if (!TextUtils.isEmpty(wt4Var.r.getText())) {
                    qlaVar.y0(false);
                }
                if (qlaVar.r2) {
                    String obj = wt4Var.r.getText().toString();
                    if (obj.length() != 0) {
                        if (pabVar != null) {
                            pabVar.d.setText(fg6.M0(2131747846, null));
                        }
                    } else if (qlaVar.w1.getAdapter() != jlaVar) {
                        int C0 = qlaVar.C0();
                        pabVar.d.setText(fg6.M0(2131747846, null));
                        pabVar.e(false, true);
                        qlaVar.y0(false);
                        jlaVar.f();
                        if (C0 > 0) {
                            qlaVar.y1.g1(0, -C0);
                        }
                    }
                    nla nlaVar = qlaVar.D1;
                    if (nlaVar != null) {
                        nlaVar.E(obj);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
