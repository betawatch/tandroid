// default package

import android.app.Activity;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y1e extends View {
    public final HashMap a;
    public final /* synthetic */ z1e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1e(z1e z1eVar, Activity activity) {
        super(activity);
        this.b = z1eVar;
        this.a = new HashMap();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        h2e h2eVar = this.b.d;
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(64.0f);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < h2eVar.b.size(); i5++) {
            if (h2eVar.b.get(i5) != null && ((a2e) h2eVar.b.get(i5)).c != null) {
                String str = ((a2e) h2eVar.b.get(i5)).c.title;
                HashMap hashMap = this.a;
                Boolean bool = (Boolean) hashMap.get(str);
                if (bool == null) {
                    bool = Boolean.valueOf(fqd.y0[0].measureText(str) <= ((float) (((size - an.M(oo6.a0 ? 18.0f : (h2eVar.isInPreviewMode() ? 11 : 50) + 4)) - (oo6.a0 ? an.M((h2eVar.isInPreviewMode() ? 11 : 50) + 13) : an.M(22.0f))) - ((int) Math.ceil((double) fqd.F0.measureText("00:00"))))));
                    hashMap.put(str, bool);
                }
                int M2 = an.M((!bool.booleanValue() ? 20 : 0) + 64);
                if (((a2e) h2eVar.b.get(i5)).c.id == 1) {
                    M = M2;
                }
                if (((a2e) h2eVar.b.get(i5)).c.hidden) {
                    i3++;
                }
                i4 += M2;
            }
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 > 0 ? (((h2eVar.R.getMeasuredHeight() - h2eVar.R.getPaddingTop()) - h2eVar.R.getPaddingBottom()) - i4) + M : 0), TLObject.FLAG_30));
    }
}
