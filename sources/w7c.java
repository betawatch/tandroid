// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class w7c extends View {
    public final HashMap a;
    public final /* synthetic */ x7c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7c(x7c x7cVar, Activity activity) {
        super(activity);
        this.b = x7cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        f8c f8cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < f8cVar.b.size(); i5++) {
            if (f8cVar.b.get(i5) != null && ((y7c) f8cVar.b.get(i5)).c != null) {
                String str = ((y7c) f8cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(nwb.A0[0].measureText(str) <= ((float) (((size - bm.M(kh6.a0 ? 18.0f : (f8cVar.isInPreviewMode() ? 11 : 50) + 4)) - (kh6.a0 ? bm.M((f8cVar.isInPreviewMode() ? 11 : 50) + 13) : bm.M(22.0f))) - ((int) Math.ceil((double) nwb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = bm.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((y7c) f8cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((y7c) f8cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((f8cVar.O.getMeasuredHeight() - f8cVar.O.getPaddingTop()) - f8cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
