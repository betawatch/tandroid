// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xca implements View.OnClickListener {
    public final /* synthetic */ nea a;
    public final /* synthetic */ TLRPC.TL_authorization b;
    public final /* synthetic */ SessionsActivity c;
    public final /* synthetic */ yca d;

    public xca(yca ycaVar, nea neaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = ycaVar;
        this.a = neaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.m1.getParentActivity());
        String M0 = xd6.M0(2131743849, null);
        id idVar = alertDialog$Builder.a;
        idVar.U = M0;
        idVar.S = xd6.M0(2131754058, null);
        alertDialog$Builder.j(xd6.M0(2131743854, null), new u78((Object) this, (Object) this.a, (Object) this.b, (byte) 12));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        this.c.showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, null);
        }
    }
}
