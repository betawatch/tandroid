// default package

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class xre {
    public static ww6 a(g93 g93Var, String str, byte[] bArr, Map map) {
        Throwable th;
        Throwable th2;
        Map map2;
        List list;
        byte[] b;
        m93 m93Var;
        h9b h9bVar = new h9b(g93Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        q4f.l(parse, "The uri must be set.");
        m93 m93Var2 = new m93(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        m93 m93Var3 = m93Var2;
        while (true) {
            try {
                k93 k93Var = new k93(h9bVar, m93Var3);
                try {
                    b = i61.b(k93Var);
                    m93Var = m93Var2;
                } catch (qm5 e) {
                    e = e;
                }
                try {
                    te6 te6Var = new te6(-1L, m93Var, SystemClock.elapsedRealtime());
                    te6Var.d = h9bVar.c;
                    te6Var.e = h9bVar.d;
                    te6Var.g = b.length;
                    ue6 ue6Var = new ue6(te6Var);
                    nm4 nm4Var = new nm4(b);
                    nm4Var.c = ue6Var;
                    ww6 ww6Var = new ww6(nm4Var);
                    String str2 = wjc.a;
                    try {
                        k93Var.close();
                    } catch (IOException unused) {
                    }
                    return ww6Var;
                } catch (qm5 e2) {
                    e = e2;
                    m93Var2 = m93Var;
                    try {
                        int i2 = e.c;
                        String str3 = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str3 = (String) list.get(0);
                        }
                        if (str3 == null) {
                            throw e;
                        }
                        i++;
                        l93 a = m93Var3.a();
                        a.a = Uri.parse(str3);
                        m93Var3 = a.a();
                        String str4 = wjc.a;
                        try {
                            k93Var.close();
                        } catch (IOException unused2) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        String str5 = wjc.a;
                        try {
                            k93Var.close();
                            throw th2;
                        } catch (IOException unused3) {
                            throw th2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    String str52 = wjc.a;
                    k93Var.close();
                    throw th2;
                }
            } catch (Exception e3) {
                throw new xw6(m93Var2, h9bVar.c, h9bVar.a.getResponseHeaders(), h9bVar.b, e3);
            }
        }
    }

    public static boolean b(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean c(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
