// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x6c extends p7 {
    public boolean a = false;
    public final /* synthetic */ c7c b;

    public x6c(c7c c7cVar) {
        this.b = c7cVar;
    }

    @Override // p7
    public final void h() {
        c7c c7cVar = this.b;
        byte b = 0;
        if (c7cVar.a.getVisibility() != 0) {
            c7cVar.a.setVisibility(0);
            c7cVar.a.setAlpha(0.0f);
        }
        c7cVar.r.setVisibility(8);
        c7cVar.d.f();
        c7cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        c7cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new w6c(this, b)).start();
        this.a = false;
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        b7c b7cVar = this.b.e;
        if (b7cVar.e != null) {
            Utilities.g.a(b7cVar.e);
            b7cVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            b7cVar.c.clear();
            b7cVar.d.clear();
            b7cVar.f();
            b7cVar.h.r.setVisibility(8);
        } else {
            int i = b7cVar.f + 1;
            b7cVar.f = i;
            qr3 qr3Var = Utilities.g;
            a7c a7cVar = new a7c(b7cVar, obj, i, b);
            b7cVar.e = a7cVar;
            qr3Var.c(a7cVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new w6c(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
