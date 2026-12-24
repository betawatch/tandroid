// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zc6 extends bx3 {
    public boolean F;
    public final /* synthetic */ bd6 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc6(bd6 bd6Var, Context context, String str, k0c k0cVar) {
        super(context, str, false, false, -1, k0cVar);
        this.G = bd6Var;
    }

    @Override // bx3
    public final void b(Editable editable) {
        int i;
        if (this.F) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            this.G.s.setText("");
            return;
        }
        try {
            long parseLong = Long.parseLong(editable.toString());
            if (parseLong > this.G.getMessagesController().n4.O2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().n4.O2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            bd6 bd6Var = this.G;
            TextView textView = bd6Var.s;
            int i2 = bd6Var.getConnectionsManager().isTestBackend() ? 2131745742 : 2131745745;
            mj0 h = mj0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(wi6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * pk7.u1(i).n4.H3.i), "USD")));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
