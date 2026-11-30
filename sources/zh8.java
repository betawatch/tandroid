// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zh8 {
    public byte a;
    public Object b;
    public Object c;

    public zh8() {
        this.b = DesugarCollections.synchronizedMap(new ps(0));
        this.a = (byte) 0;
    }

    public final void a(String str, h56 h56Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            wd6.i(uv6.p("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, h56Var);
        if (this.a > 0) {
            new qc9(Looper.getMainLooper(), (byte) 4).post(new xy1((Object) this, (Object) h56Var, (Object) str, (byte) 5));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((h56) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((h56) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zh8(int i) {
        this.a = i;
    }
}
