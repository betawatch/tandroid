// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wnb extends fmb {
    public final /* synthetic */ xnb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wnb(xnb xnbVar, Context context, krd krdVar) {
        super(krdVar, context, false);
        this.S = xnbVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        bob bobVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bobVar.H1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bobVar.H1, TLObject.FLAG_30));
    }
}
