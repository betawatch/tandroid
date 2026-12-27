// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xd9 implements m28 {
    public static final xd9 c;
    public static final List d;
    public boolean a;
    public e89 b;

    static {
        xd9 xd9Var = new xd9();
        xd9Var.b = new e89(xd9Var, (byte) 9);
        c = xd9Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (pwa.W0) {
            ArrayList arrayList = new ArrayList(pwa.v1);
            Collections.sort(arrayList, new ev7((byte) 17));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                owa owaVar = (owa) obj;
                if (owaVar != pwa.x1 && !owaVar.c && owaVar.d) {
                    SharedPreferences.Editor edit = wp7.g1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    owaVar.a.i(edit);
                    edit.apply();
                    pwa.x1 = owaVar;
                    q28.e().k(q28.J4, new Object[0]);
                    q28.e().k(q28.L4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, pwa.x1.a);
                    return;
                }
            }
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e89 e89Var = this.b;
        if (i == q28.K4) {
            boolean z = pwa.a;
            if (wp7.g1().getBoolean("proxy_enabled", false) && pwa.x1 != null && pwa.W0 && pwa.v1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == q28.J4) {
            an.r(e89Var);
            return;
        }
        if (i == q28.V1 && i2 == aee.w0) {
            boolean z2 = pwa.a;
            if (((!wp7.g1().getBoolean("proxy_enabled", false) || pwa.x1 == null) && !pwa.W0) || pwa.v1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                an.r(e89Var);
            } else {
                if (this.a) {
                    return;
                }
                an.i3(e89Var, ((Integer) d.get(pwa.X0)).intValue() * 1000);
            }
        }
    }
}
