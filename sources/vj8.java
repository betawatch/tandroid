// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vj8 {
    public byte a;
    public Object b;
    public Object c;

    public vj8() {
        this.b = DesugarCollections.synchronizedMap(new ct(0));
        this.a = (byte) 0;
    }

    public final void a(String str, a76 a76Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            pf6.i(x07.o("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, a76Var);
        if (this.a > 0) {
            new le9(Looper.getMainLooper(), (byte) 4).post(new xz1(this, a76Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((a76) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((a76) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vj8(int i) {
        this.a = i;
    }
}
