// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z1c extends View {
    public final HashMap a;
    public final /* synthetic */ a2c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1c(a2c a2cVar, Activity activity) {
        super(activity);
        this.b = a2cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        k2c k2cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = gl.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < k2cVar.b.size(); i5++) {
            if (k2cVar.b.get(i5) != null && ((b2c) k2cVar.b.get(i5)).c != null) {
                String str = ((b2c) k2cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(pqb.A0[0].measureText(str) <= ((float) (((size - gl.M(sc6.a0 ? 18.0f : (k2cVar.isInPreviewMode() ? 11 : 50) + 4)) - (sc6.a0 ? gl.M((k2cVar.isInPreviewMode() ? 11 : 50) + 13) : gl.M(22.0f))) - ((int) Math.ceil((double) pqb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = gl.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((b2c) k2cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((b2c) k2cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((k2cVar.O.getMeasuredHeight() - k2cVar.O.getPaddingTop()) - k2cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
