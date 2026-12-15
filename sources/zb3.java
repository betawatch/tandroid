// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zb3 extends FrameLayout {
    public final yva a;
    public long b;

    public zb3(Context context, cyb cybVar) {
        super(context);
        yva yvaVar = new yva(context);
        yvaVar.setTextSize(16);
        izb.W(yvaVar, gyb.d5, cybVar);
        yvaVar.setGravity(ki6.a0 ? 5 : 3);
        addView(yvaVar);
        yva yvaVar2 = new yva(context);
        this.a = yvaVar2;
        yvaVar2.setTextSize(16);
        izb.W(yvaVar2, gyb.F6, cybVar);
        yvaVar2.setGravity(ki6.a0 ? 3 : 5);
        addView(yvaVar2);
        yvaVar.l(ki6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = ki6.a0;
        yvaVar.setLayoutParams(l3f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = ki6.a0;
        yvaVar2.setLayoutParams(l3f.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        izb.h(gyb.b5, cybVar, this);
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
        this.a.l(ki6.a0("formatDateAtTime", null, 2131742240, ki6.D0().p0().format(date), ki6.D0().o0().format(date)), false);
    }
}
