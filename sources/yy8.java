// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yy8 implements fq7 {
    public static final yy8 c;
    public static final List d;
    public boolean a;
    public xs8 b;

    static {
        yy8 yy8Var = new yy8();
        yy8Var.b = new xs8(yy8Var, (byte) 10);
        c = yy8Var;
        d = Arrays.asList(5, 10, 15, 30, 60);
    }

    public final void a() {
        this.a = false;
        if (yda.W0) {
            ArrayList arrayList = new ArrayList(yda.v1);
            Collections.sort(arrayList, new pe7((byte) 21));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xda xdaVar = (xda) obj;
                if (xdaVar != yda.x1 && !xdaVar.c && xdaVar.d) {
                    SharedPreferences.Editor edit = rd7.g1().edit();
                    edit.putBoolean("proxy_enabled", true);
                    xdaVar.a.i(edit);
                    edit.apply();
                    yda.x1 = xdaVar;
                    jq7.e().k(jq7.J4, new Object[0]);
                    jq7.e().k(jq7.L4, new Object[0]);
                    ConnectionsManager.setProxySettings(true, yda.x1.a);
                    return;
                }
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xs8 xs8Var = this.b;
        if (i == jq7.K4) {
            boolean z = yda.a;
            if (rd7.g1().getBoolean("proxy_enabled", false) && yda.x1 != null && yda.W0 && yda.v1.size() > 1 && this.a) {
                a();
                return;
            }
            return;
        }
        if (i == jq7.J4) {
            pm.r(xs8Var);
            return;
        }
        if (i == jq7.V1 && i2 == yhf.w0) {
            boolean z2 = yda.a;
            if (((!rd7.g1().getBoolean("proxy_enabled", false) || yda.x1 == null) && !yda.W0) || yda.v1.size() <= 1) {
                return;
            }
            if (ConnectionsManager.getInstance(i2).getConnectionState() != 4) {
                pm.r(xs8Var);
            } else {
                if (this.a) {
                    return;
                }
                pm.i3(xs8Var, ((Integer) d.get(yda.X0)).intValue() * 1000);
            }
        }
    }
}
