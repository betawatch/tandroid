// default package

import android.os.Bundle;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class y6f {
    public static final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z7d z7dVar = (z7d) obj;
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", z7dVar.a);
            bundle.putLong("event_timestamp", z7dVar.b);
            arrayList2.add(bundle);
        }
        return arrayList2;
    }
}
