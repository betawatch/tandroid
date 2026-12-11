// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zc2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ ad2 b;

    public zc2(ad2 ad2Var, TLRPC.User user) {
        this.b = ad2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        td2 td2Var = this.b.a;
        nd2 nd2Var = td2Var.hb;
        if (nd2Var != null) {
            nd2Var.V(td2Var, this.a, 0.0f, 0.0f);
        }
    }
}
