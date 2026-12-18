// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wl9 implements jaa {
    public final LinkedHashSet a = new LinkedHashSet();

    public wl9(pp ppVar) {
        ppVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // jaa
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
