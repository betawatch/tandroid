// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xe9 implements a38 {
    public static final xe9 c;
    public static final List d;
    public boolean a;
    public d99 b;

    static {
        xe9 xe9Var = new xe9();
        xe9Var.b = new d99(xe9Var, (byte) 9);
        c = xe9Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (pxa.W0) {
            ArrayList arrayList = new ArrayList(pxa.v1);
            Collections.sort(arrayList, new sv7((byte) 17));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oxa oxaVar = (oxa) obj;
                if (oxaVar != pxa.x1 && !oxaVar.c && oxaVar.d) {
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    oxaVar.a.i(edit);
                    edit.apply();
                    pxa.x1 = oxaVar;
                    e38.e().k(e38.J4, new Object[0]);
                    e38.e().k(e38.L4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, pxa.x1.a);
                    return;
                }
            }
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d99 d99Var = this.b;
        if (i == e38.K4) {
            boolean z = pxa.a;
            if (kq7.g1().getBoolean("proxy_enabled", false) && pxa.x1 != null && pxa.W0 && pxa.v1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == e38.J4) {
            an.r(d99Var);
            return;
        }
        if (i == e38.V1 && i2 == mfe.w0) {
            boolean z2 = pxa.a;
            if (((!kq7.g1().getBoolean("proxy_enabled", false) || pxa.x1 == null) && !pxa.W0) || pxa.v1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                an.r(d99Var);
            } else {
                if (this.a) {
                    return;
                }
                an.i3(d99Var, ((Integer) d.get(pxa.X0)).intValue() * 1000);
            }
        }
    }
}
