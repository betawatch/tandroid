// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class wef {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pfd pfdVar = (pfd) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", pfdVar.a);
            bundle.putLong("event_timestamp", pfdVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
