// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v6c extends View {
    public final HashMap a;
    public final /* synthetic */ w6c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6c(w6c w6cVar, Activity activity) {
        super(activity);
        this.b = w6cVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        f7c f7cVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = pl.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < f7cVar.b.size(); i5++) {
            if (f7cVar.b.get(i5) != null && ((x6c) f7cVar.b.get(i5)).c != null) {
                String str = ((x6c) f7cVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(lvb.A0[0].measureText(str) <= ((float) (((size - pl.M(ag6.a0 ? 18.0f : (f7cVar.isInPreviewMode() ? 11 : 50) + 4)) - (ag6.a0 ? pl.M((f7cVar.isInPreviewMode() ? 11 : 50) + 13) : pl.M(22.0f))) - ((int) Math.ceil((double) lvb.H0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = pl.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((x6c) f7cVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((x6c) f7cVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((f7cVar.O.getMeasuredHeight() - f7cVar.O.getPaddingTop()) - f7cVar.O.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
