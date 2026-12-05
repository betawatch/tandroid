// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yfa implements View.OnClickListener {
    public final /* synthetic */ oha a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ zfa d;

    public yfa(zfa zfaVar, oha ohaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = zfaVar;
        this.a = ohaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = ag6.M0(2131743798, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = M0;
        qdVar.S = ag6.M0(2131754058, null);
        alertDialog$Builder.j(ag6.M0(2131743803, null), new wa8((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        this.c.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, null);
        }
    }
}
