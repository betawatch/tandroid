// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class w86 extends hv3 {
    public boolean F;
    public final /* synthetic */ y86 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w86(y86 y86Var, Context context, String str, atb atbVar) {
        super(context, str, false, false, -1, atbVar);
        this.G = y86Var;
    }

    @Override // hv3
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
            if (parseLong > this.G.getMessagesController().l4.I2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().l4.I2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            y86 y86Var = this.G;
            TextView textView = y86Var.s;
            int i2 = y86Var.getConnectionsManager().isTestBackend() ? 2131745866 : 2131745869;
            ni0 h = ni0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(ue6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * fg7.s1(i).l4.B3.i), "USD")));
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
