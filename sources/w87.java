// default package

import android.content.ComponentName;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class w87 {
    public final q87 a;
    public final ArrayList b = new ArrayList();
    public final boolean c;
    public final jc5 d;
    public ww4 e;

    public w87(q87 q87Var, boolean z) {
        this.a = q87Var;
        this.d = (jc5) q87Var.d;
        this.c = z;
    }

    public final x87 a(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x87 x87Var = (x87) obj;
            if (x87Var.b.equals(str)) {
                return x87Var;
            }
        }
        return null;
    }

    public final String toString() {
        return "MediaRouter.RouteProviderInfo{ packageName=" + ((ComponentName) this.d.b).getPackageName() + " }";
    }
}
