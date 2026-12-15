// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vf4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ xf4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public vf4(xf4 xf4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = xf4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r6 > r8) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(hf4 hf4Var, long j, long j2) {
        int i;
        et5 et5Var = this.e.F;
        if (et5Var != null) {
            ut5 ut5Var = et5Var.b;
            String str = this.c;
            ut5Var.u.put(str, new long[]{j, j2});
            if (!ut5Var.h.isEmpty() && (i = hf4Var.J) > 0) {
                long j3 = i;
                if (hf4Var.a0 > j3) {
                    ArrayList arrayList = hf4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((ff4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                cg4.g(th, true);
                            }
                        }
                    }
                    ut5Var.s.b(new pj4((Object) et5Var, (Object) str, (Object) hf4Var, (byte) 23));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = hf4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                hf4Var.L = elapsedRealtime;
                bm.f3(new u40(et5Var.a, j, j2, str));
            }
        }
    }

    public final void b(hf4 hf4Var, int i) {
        int i2;
        Object obj = this.a;
        xf4 xf4Var = this.e;
        ConcurrentHashMap concurrentHashMap = xf4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        xf4.K.c(new g33(xf4Var, hf4Var.e1, hf4Var, (byte) 25), 0L);
        et5 et5Var = xf4Var.F;
        if (et5Var != null) {
            et5Var.b.u.remove(str);
            i2 = i;
            bm.f3(new ir1((Object) et5Var, (Object) str, i2, et5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof db7) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            lt3 downloadController = xf4Var.getDownloadController();
            db7 db7Var = (db7) obj;
            downloadController.getClass();
            bm.f3(new sl7((Object) downloadController, (Object) db7Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new gt3(downloadController, db7Var, (byte) 0));
        }
    }

    public final void c(hf4 hf4Var, File file) {
        Object obj = this.a;
        xf4 xf4Var = this.e;
        byte b = 25;
        if (!hf4Var.y && hf4Var.z) {
            xf4.K.c(new g33(xf4Var, hf4Var.e1, hf4Var, b), 0L);
            return;
        }
        ig4 F = xf4.F(obj);
        if (F != null) {
            jg4 jg4Var = xf4Var.getFileLoader().d;
            jg4Var.getClass();
            if (file != null) {
                jg4Var.i(new g33(jg4Var, file, F, (byte) 26));
            }
        }
        if (obj instanceof db7) {
            db7 db7Var = (db7) obj;
            if (this.b != null && db7Var.P) {
                lt3 downloadController = xf4Var.getDownloadController();
                downloadController.getClass();
                if (db7Var.F0() != null) {
                    bm.f3(new it3(downloadController, db7Var.F0(), db7Var, (byte) 1));
                }
            }
        }
        if (!hf4Var.y) {
            xf4Var.x.remove(this.c);
            et5 et5Var = xf4Var.F;
            if (et5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                et5Var.b.u.remove(str);
                bm.f3(new r62(et5Var, file, str, et5Var.a, obj2, b2));
            }
        }
        xf4.K.c(new g33(xf4Var, hf4Var.e1, hf4Var, b), 0L);
    }
}
