// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Date;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zb3 extends FrameLayout {
    public final wva a;
    public long b;

    public zb3(Context context, ayb aybVar) {
        super(context);
        wva wvaVar = new wva(context);
        wvaVar.setTextSize(16);
        gzb.W(wvaVar, eyb.d5, aybVar);
        wvaVar.setGravity(ii6.a0 ? 5 : 3);
        addView(wvaVar);
        wva wvaVar2 = new wva(context);
        this.a = wvaVar2;
        wvaVar2.setTextSize(16);
        gzb.W(wvaVar2, eyb.F6, aybVar);
        wvaVar2.setGravity(ii6.a0 ? 3 : 5);
        addView(wvaVar2);
        wvaVar.l(ii6.a0("BoostingDateAndTime", null, 2131753526, new Object[0]), false);
        boolean z = ii6.a0;
        wvaVar.setLayoutParams(j3f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 0.0f : 21.0f, 0.0f, z ? 21.0f : 0.0f, 0.0f));
        boolean z2 = ii6.a0;
        wvaVar2.setLayoutParams(j3f.d(-1, -2.0f, (z2 ? 3 : 5) | 16, z2 ? 21.0f : 0.0f, 0.0f, z2 ? 0.0f : 21.0f, 0.0f));
        gzb.h(eyb.b5, aybVar, this);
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
        this.a.l(ii6.a0("formatDateAtTime", null, 2131742240, ii6.D0().p0().format(date), ii6.D0().o0().format(date)), false);
    }
}
