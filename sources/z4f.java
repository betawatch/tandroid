// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class z4f implements p5f {
    public final ArrayList a;

    public z4f(Context context, h4f h4fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        h4fVar.getClass();
        arrayList.add(new t6f(context, h4fVar));
    }

    @Override // p5f
    public final void a(ry ryVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((p5f) obj).a(ryVar);
        }
    }
}
