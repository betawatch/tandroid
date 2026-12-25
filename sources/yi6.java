// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yi6 extends t04 {
    public boolean I;
    public final /* synthetic */ aj6 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi6(aj6 aj6Var, Context context, String str, z6c z6cVar) {
        super(context, str, false, false, -1, z6cVar);
        this.J = aj6Var;
    }

    @Override // t04
    public final void b(Editable editable) {
        int i;
        if (this.I) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            this.J.s.setText("");
            return;
        }
        try {
            long parseLong = Long.parseLong(editable.toString());
            if (parseLong > this.J.getMessagesController().r4.O2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().r4.O2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            aj6 aj6Var = this.J;
            TextView textView = aj6Var.s;
            int i2 = aj6Var.getConnectionsManager().isTestBackend() ? 2131745714 : 2131745717;
            yk0 h = yk0.h();
            i = ((e) this.J).currentAccount;
            textView.setText(uo6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * cq7.w1(i).r4.H3.i), "USD")));
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
