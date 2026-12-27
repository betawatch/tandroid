// default package

import android.os.Bundle;
import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vra {
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public final int a;
    public final Bundle b;
    public final long c;
    public final ira d;

    static {
        String str = ufe.a;
        e = "0";
        f = "1";
        g = "2";
        h = "3";
    }

    public vra(int i, Bundle bundle, long j, ira iraVar) {
        boolean z = true;
        if (iraVar != null && i >= 0 && i != 1) {
            z = false;
        }
        v2h.f(z);
        this.a = i;
        this.b = new Bundle(bundle);
        this.c = j;
        if (iraVar == null && i < 0) {
            iraVar = new ira(i);
        }
        this.d = iraVar;
    }

    public static vra a(Bundle bundle) {
        ira iraVar;
        int i = bundle.getInt(e, -1);
        Bundle p = ufe.p(bundle.getBundle(f));
        long j = bundle.getLong(g, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(h);
        if (bundle2 != null) {
            int i2 = bundle2.getInt(ira.d, 1000);
            String string = bundle2.getString(ira.e, "");
            Bundle p2 = ufe.p(bundle2.getBundle(ira.f));
            if (p2 == null) {
                p2 = Bundle.EMPTY;
            }
            iraVar = new ira(string, i2, p2);
        } else {
            iraVar = i != 0 ? new ira(i) : null;
        }
        ira iraVar2 = iraVar;
        if (p == null) {
            p = Bundle.EMPTY;
        }
        return new vra(i, p, j, iraVar2);
    }

    public vra(int i) {
        this(i, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }
}
