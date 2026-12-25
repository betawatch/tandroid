// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xic extends View {
    public final HashMap a;
    public final /* synthetic */ yic b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xic(yic yicVar, Activity activity) {
        super(activity);
        this.b = yicVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        gjc gjcVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = cn.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < gjcVar.b.size(); i5++) {
            if (gjcVar.b.get(i5) != null && ((zic) gjcVar.b.get(i5)).c != null) {
                String str = ((zic) gjcVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(d7c.y0[0].measureText(str) <= ((float) (((size - cn.M(uo6.a0 ? 18.0f : (gjcVar.isInPreviewMode() ? 11 : 50) + 4)) - (uo6.a0 ? cn.M((gjcVar.isInPreviewMode() ? 11 : 50) + 13) : cn.M(22.0f))) - ((int) Math.ceil((double) d7c.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = cn.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((zic) gjcVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((zic) gjcVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((gjcVar.R.getMeasuredHeight() - gjcVar.R.getPaddingTop()) - gjcVar.R.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
