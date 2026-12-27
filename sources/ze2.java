// default package

import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ze2 extends ClickableSpan {
    public final TLRPC.User a;
    public final /* synthetic */ af2 b;

    public ze2(af2 af2Var, TLRPC.User user) {
        this.b = af2Var;
        this.a = user;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        vf2 vf2Var = this.b.a;
        of2 of2Var = vf2Var.rb;
        if (of2Var != null) {
            of2Var.W(vf2Var, this.a, 0.0f, 0.0f);
        }
    }
}
