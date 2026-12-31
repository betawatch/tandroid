// default package

import android.os.Bundle;
import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yj8 {
    public byte a;
    public Object b;
    public Object c;

    public yj8() {
        this.b = DesugarCollections.synchronizedMap(new cu(0));
        this.a = (byte) 0;
    }

    public final void a(String str, q66 q66Var) {
        Map map = (Map) this.b;
        if (map.containsKey(str)) {
            qf6.j(zo6.q("LifecycleCallback with tag ", str, " already added to this fragment.", new StringBuilder(str.length() + 59)));
            return;
        }
        map.put(str, q66Var);
        if (this.a > 0) {
            new od9(Looper.getMainLooper(), (byte) 4).post(new ty1(this, q66Var, str, (byte) 4));
        }
    }

    public final void b(Bundle bundle) {
        this.a = (byte) 1;
        this.c = bundle;
        for (Map.Entry entry : ((Map) this.b).entrySet()) {
            ((q66) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public final void c(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.b).entrySet()) {
                Bundle bundle2 = new Bundle();
                ((q66) entry.getValue()).onSaveInstanceState(bundle2);
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yj8(int i) {
        this.a = i;
    }
}
