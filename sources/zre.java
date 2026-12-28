// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zre extends n7 {
    public boolean a = false;
    public final /* synthetic */ dse b;

    public zre(dse dseVar) {
        this.b = dseVar;
    }

    @Override // n7
    public final void h() {
        dse dseVar = this.b;
        byte b = 0;
        if (dseVar.a.getVisibility() != 0) {
            dseVar.a.setVisibility(0);
            dseVar.a.setAlpha(0.0f);
        }
        dseVar.r.setVisibility(8);
        dseVar.d.f();
        dseVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        dseVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new yre(this, b)).start();
        this.a = false;
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        aga agaVar = this.b.e;
        if (((cse) agaVar.h) != null) {
            Utilities.g.a((cse) agaVar.h);
            agaVar.h = null;
        }
        byte b = 0;
        byte b2 = 1;
        if (TextUtils.isEmpty(obj)) {
            ((ArrayList) agaVar.e).clear();
            ((ArrayList) agaVar.f).clear();
            agaVar.f();
            ((dse) agaVar.n).r.setVisibility(8);
        } else {
            int i = agaVar.d + 1;
            agaVar.d = i;
            is3 is3Var = Utilities.g;
            cse cseVar = new cse(agaVar, obj, i, b);
            agaVar.h = cseVar;
            is3Var.c(cseVar, 300L);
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
        this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new yre(this, b2)).start();
        ((ArrayList) this.b.e.f).clear();
        ((ArrayList) this.b.e.e).clear();
        this.b.e.f();
        this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
        this.a = true;
    }
}
