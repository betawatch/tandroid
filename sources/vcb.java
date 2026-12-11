// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vcb extends ebb {
    public final /* synthetic */ wcb P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vcb(wcb wcbVar, Context context, ewb ewbVar) {
        super(ewbVar, context, false);
        this.P = wcbVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        adb adbVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(adbVar.E1, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(adbVar.E1, TLObject.FLAG_30));
    }
}
