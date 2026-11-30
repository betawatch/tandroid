// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w66 extends ju3 {
    public boolean F;
    public final /* synthetic */ y66 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w66(y66 y66Var, Context context, String str, kqb kqbVar) {
        super(context, str, false, false, -1, kqbVar);
        this.G = y66Var;
    }

    @Override // ju3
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
            if (parseLong > this.G.getMessagesController().l4.H2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().l4.H2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            y66 y66Var = this.G;
            TextView textView = y66Var.s;
            int i2 = y66Var.getConnectionsManager().isTestBackend() ? 2131745871 : 2131745874;
            di0 h = di0.h();
            i = ((e) this.G).currentAccount;
            textView.setText(sc6.a0(null, null, i2, h.e((long) ((parseLong / 1000.0d) * ce7.s1(i).l4.A3.i), "USD")));
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
