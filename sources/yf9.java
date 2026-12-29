// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yf9 implements u3a {
    public final LinkedHashSet a = new LinkedHashSet();

    public yf9(aq aqVar) {
        aqVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // u3a
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
