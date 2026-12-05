// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class w9f implements maf {
    public final ArrayList a;

    public w9f(Context context, e9f e9fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        e9fVar.getClass();
        arrayList.add(new qbf(context, e9fVar));
    }

    @Override // maf
    public final void a(ey eyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((maf) obj).a(eyVar);
        }
    }
}
