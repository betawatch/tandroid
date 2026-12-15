// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zb3 extends FrameLayout {
    public final vva a;
    public long b;

    public zb3(Context context, yxb yxbVar) {
        super(context);
        vva vvaVar = new vva(context);
        vvaVar.setTextSize(16);
        ezb.W(vvaVar, cyb.d5, yxbVar);
        vvaVar.setGravity(hi6.a0 ? 5 : 3);
        addView(vvaVar);
        vva vvaVar2 = new vva(context);
        this.a = vvaVar2;
        vvaVar2.setTextSize(16);
        ezb.W(vvaVar2, cyb.F6, yxbVar);
        vvaVar2.setGravity(hi6.a0 ? 3 : 5);
        addView(vvaVar2);
        vvaVar.l(hi6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = hi6.a0;
        vvaVar.setLayoutParams(h3f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = hi6.a0;
        vvaVar2.setLayoutParams(h3f.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        ezb.h(cyb.b5, yxbVar, this);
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
        this.a.l(hi6.a0("formatDateAtTime", null, 2131742240, hi6.D0().p0().format(date), hi6.D0().o0().format(date)), false);
    }
}
