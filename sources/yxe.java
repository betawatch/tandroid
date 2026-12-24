// default package

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class yxe {
    public static yz6 a(x93 x93Var, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        byte[] b;
        da3 da3Var;
        udb udbVar = new udb(x93Var);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        uaf.l(parse, "The uri must be set.");
        da3 da3Var2 = new da3(parse, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        da3 da3Var3 = da3Var2;
        while (true) {
            try {
                ba3 ba3Var = new ba3(udbVar, da3Var3);
                try {
                    try {
                        b = s61.b(ba3Var);
                        da3Var = da3Var2;
                    } catch (kp5 e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    ph6 ph6Var = new ph6(-1L, da3Var, SystemClock.elapsedRealtime());
                    ph6Var.d = udbVar.c;
                    ph6Var.e = udbVar.d;
                    ph6Var.g = b.length;
                    qh6 qh6Var = new qh6(ph6Var);
                    fn4 fn4Var = new fn4(b);
                    fn4Var.c = qh6Var;
                    yz6 yz6Var = new yz6(fn4Var);
                    String str2 = spc.a;
                    try {
                        ba3Var.close();
                    } catch (IOException unused) {
                    }
                    return yz6Var;
                } catch (kp5 e2) {
                    e = e2;
                    da3Var2 = da3Var;
                    int i2 = e.c;
                    String str3 = null;
                    if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.d) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                        str3 = (String) list.get(0);
                    }
                    if (str3 == null) {
                        throw e;
                    }
                    i++;
                    ca3 a = da3Var3.a();
                    a.a = Uri.parse(str3);
                    da3Var3 = a.a();
                    String str4 = spc.a;
                    try {
                        ba3Var.close();
                    } catch (IOException unused2) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    String str5 = spc.a;
                    try {
                        ba3Var.close();
                        throw th3;
                    } catch (IOException unused3) {
                        throw th3;
                    }
                }
            } catch (Exception e3) {
                throw new zz6(da3Var2, udbVar.c, udbVar.a.getResponseHeaders(), udbVar.b, e3);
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
