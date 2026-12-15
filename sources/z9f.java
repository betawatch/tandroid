// default package

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class z9f {
    public static ArrayList a(yyb yybVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new zyb((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, yybVar, i));
        }
        return arrayList;
    }
}
