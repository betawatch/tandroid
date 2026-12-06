// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xc9 implements w0a {
    public final LinkedHashSet a = new LinkedHashSet();

    public xc9(gp gpVar) {
        gpVar.f("androidx.savedstate.Restarter", this);
    }

    @Override // w0a
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}
