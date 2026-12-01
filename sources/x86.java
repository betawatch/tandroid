// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x86 extends iv3 {
    public boolean F;
    public final /* synthetic */ z86 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x86(z86 z86Var, Context context, String str, ysb ysbVar) {
        super(context, str, false, false, -1, ysbVar);
        this.G = z86Var;
    }

    @Override // iv3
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
            z86 z86Var = this.G;
            TextView textView = z86Var.s;
            int i2 = z86Var.getConnectionsManager().isTestBackend() ? 2131745871 : 2131745874;
            ni0 h = ni0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(ve6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * fg7.s1(i).l4.B3.i), "USD")));
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
