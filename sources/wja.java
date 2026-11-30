// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wja extends tx8 {
    public final /* synthetic */ yma W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wja(yma ymaVar, e eVar, Context context, int i, long j, trb trbVar, ll0 ll0Var) {
        super(eVar, context, i, j, trbVar, ll0Var);
        this.W = ymaVar;
    }

    @Override // tx8
    public final void q(boolean z) {
        yma ymaVar = this.W;
        TextView textView = ymaVar.t0;
        textView.setVisibility(0);
        textView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.4f).scaleY(z ? 1.0f : 0.4f).withEndAction(new x68((byte) 13, (Object) this, z)).start();
        ymaVar.G1(true);
        ymaVar.Q0();
    }
}
