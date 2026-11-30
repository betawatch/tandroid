// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x09 implements hq7 {
    public static final x09 c;
    public static final List d;
    public boolean a;
    public hk8 b;

    static {
        x09 x09Var = new x09();
        x09Var.b = new hk8(x09Var, (byte) 20);
        c = x09Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (qia.W0) {
            ArrayList arrayList = new ArrayList(qia.v1);
            Collections.sort(arrayList, new xo7((byte) 12));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                pia piaVar = (pia) obj;
                if (piaVar != qia.x1 && !piaVar.c && piaVar.d) {
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    piaVar.a.i(edit);
                    edit.apply();
                    qia.x1 = piaVar;
                    lq7.e().k(lq7.D4, new Object[0]);
                    lq7.e().k(lq7.F4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, qia.x1.a);
                    return;
                }
            }
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hk8 hk8Var = this.b;
        if (i == lq7.E4) {
            boolean z = qia.a;
            if (ef7.e1().getBoolean("proxy_enabled", false) && qia.x1 != null && qia.W0 && qia.v1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == lq7.D4) {
            hl.r(hk8Var);
            return;
        }
        if (i == lq7.T1 && i2 == wec.t0) {
            boolean z2 = qia.a;
            if (((!ef7.e1().getBoolean("proxy_enabled", false) || qia.x1 == null) && !qia.W0) || qia.v1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                hl.r(hk8Var);
            } else {
                if (this.a) {
                    return;
                }
                hl.e3(hk8Var, ((Integer) d.get(qia.X0)).intValue() * 1000);
            }
        }
    }
}
