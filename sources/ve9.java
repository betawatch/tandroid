// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ve9 implements o2a {
    public final LinkedHashSet a = new LinkedHashSet();

    public ve9(op opVar) {
        opVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // o2a
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
