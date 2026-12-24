// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x9c extends p7 {
    public boolean a = false;
    public final /* synthetic */ cac b;

    public x9c(cac cacVar) {
        this.b = cacVar;
    }

    @Override // p7
    public final void h() {
        cac cacVar = this.b;
        byte b = 0;
        if (cacVar.a.getVisibility() != 0) {
            cacVar.a.setVisibility(0);
            cacVar.a.setAlpha(0.0f);
        }
        cacVar.r.setVisibility(8);
        cacVar.d.f();
        cacVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        cacVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new w9c(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        bac bacVar = this.b.e;
        if (bacVar.e != null) {
            Utilities.g.a(bacVar.e);
            bacVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            bacVar.c.clear();
            bacVar.d.clear();
            bacVar.f();
            bacVar.h.r.setVisibility(8);
        } else {
            int i = bacVar.f + 1;
            bacVar.f = i;
            wr3 wr3Var = Utilities.g;
            aac aacVar = new aac(bacVar, obj, i, b);
            bacVar.e = aacVar;
            wr3Var.c(aacVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new w9c(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
