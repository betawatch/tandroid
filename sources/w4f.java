// default package

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class w4f {
    public static ArrayList a(dub dubVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new eub((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, dubVar, i));
        }
        return arrayList;
    }
}
