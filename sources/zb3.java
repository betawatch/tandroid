// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zb3 extends FrameLayout {
    public final sva a;
    public long b;

    public zb3(Context context, rxb rxbVar) {
        super(context);
        sva svaVar = new sva(context);
        svaVar.setTextSize(16);
        xyb.W(svaVar, vxb.d5, rxbVar);
        svaVar.setGravity(fi6.a0 ? 5 : 3);
        addView(svaVar);
        sva svaVar2 = new sva(context);
        this.a = svaVar2;
        svaVar2.setTextSize(16);
        xyb.W(svaVar2, vxb.F6, rxbVar);
        svaVar2.setGravity(fi6.a0 ? 3 : 5);
        addView(svaVar2);
        svaVar.l(fi6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = fi6.a0;
        svaVar.setLayoutParams(x2f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = fi6.a0;
        svaVar2.setLayoutParams(x2f.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        xyb.h(vxb.b5, rxbVar, this);
    }

    public long getSelectedTime() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    public void setDate(long j) {
        this.b = j;
        Date date = new Date(j);
        this.a.l(fi6.a0("formatDateAtTime", null, 2131742240, fi6.D0().p0().format(date), fi6.D0().o0().format(date)), false);
    }
}
