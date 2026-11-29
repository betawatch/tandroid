// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xia extends uw8 {
    public final /* synthetic */ zla W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xia(zla zlaVar, e eVar, Context context, int i, long j, wqb wqbVar, lm0 lm0Var) {
        super(eVar, context, i, j, wqbVar, lm0Var);
        this.W = zlaVar;
    }

    @Override // uw8
    public final void q(boolean z) {
        zla zlaVar = this.W;
        TextView textView = zlaVar.t0;
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new z58((byte) 13, (Object) this, z)).start();
        zlaVar.G1(true);
        zlaVar.Q0();
    }
}
