// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xmb extends glb {
    public final /* synthetic */ ymb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xmb(ymb ymbVar, Context context, bqd bqdVar) {
        super(bqdVar, context, false);
        this.S = ymbVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cnb cnbVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cnbVar.H1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cnbVar.H1, TLObject.FLAG_30));
    }
}
