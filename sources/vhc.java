// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vhc extends p7 {
    public boolean a = false;
    public final /* synthetic */ aic b;

    public vhc(aic aicVar) {
        this.b = aicVar;
    }

    @Override // p7
    public final void h() {
        aic aicVar = this.b;
        byte b = 0;
        if (aicVar.a.getVisibility() != 0) {
            aicVar.a.setVisibility(0);
            aicVar.a.setAlpha(0.0f);
        }
        aicVar.r.setVisibility(8);
        aicVar.d.f();
        aicVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        aicVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new uhc(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        zhc zhcVar = this.b.e;
        if (zhcVar.e != null) {
            Utilities.g.a(zhcVar.e);
            zhcVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            zhcVar.c.clear();
            zhcVar.d.clear();
            zhcVar.f();
            zhcVar.h.r.setVisibility(8);
        } else {
            int i = zhcVar.f + 1;
            zhcVar.f = i;
            pv3 pv3Var = Utilities.g;
            yhc yhcVar = new yhc(zhcVar, obj, i, b);
            zhcVar.e = yhcVar;
            pv3Var.c(yhcVar, 300L);
        }
        if (this.a || TextUtils.isEmpty(obj)) {
            if (this.a && TextUtils.isEmpty(obj)) {
                h();
                return;
            }
            return;
        }
        if (this.b.s.getVisibility() != 0) {
            this.b.s.setVisibility(0);
            this.b.s.setAlpha(0.0f);
        }
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new uhc(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
