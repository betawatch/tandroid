// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wzb extends n7 {
    public boolean a = false;
    public final /* synthetic */ b0c b;

    public wzb(b0c b0cVar) {
        this.b = b0cVar;
    }

    @Override // n7
    public final void h() {
        b0c b0cVar = this.b;
        byte b = 0;
        if (b0cVar.a.getVisibility() != 0) {
            b0cVar.a.setVisibility(0);
            b0cVar.a.setAlpha(0.0f);
        }
        b0cVar.r.setVisibility(8);
        b0cVar.d.f();
        b0cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        b0cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new vzb(this, b)).start();
        this.a = false;
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        a0c a0cVar = this.b.e;
        if (a0cVar.e != null) {
            Utilities.g.a(a0cVar.e);
            a0cVar.e = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            a0cVar.c.clear();
            a0cVar.d.clear();
            a0cVar.f();
            a0cVar.h.r.setVisibility(8);
        } else {
            int i = a0cVar.f + 1;
            a0cVar.f = i;
            aq3 aq3Var = Utilities.g;
            zzb zzbVar = new zzb(a0cVar, obj, i, b);
            a0cVar.e = zzbVar;
            aq3Var.d(zzbVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new vzb(this, b2)).start();
        this.b.e.d.clear();
        this.b.e.c.clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
