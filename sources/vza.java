// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vza extends by0 {
    public ArrayList R1;
    public LimitPreviewView S1;

    public final void T0(long j) {
        ArrayList arrayList = this.R1;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.S1.k((TL_stars.StarGiftUpgradePrice) arrayList.get(0), j, (TL_stars.StarGiftUpgradePrice) m00.g(1, arrayList));
    }
}
