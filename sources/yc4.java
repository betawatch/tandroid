// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yc4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ ad4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public yc4(ad4 ad4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = ad4Var;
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
    public final void a(kc4 kc4Var, long j, long j2) {
        int i;
        mo5 mo5Var = this.e.F;
        if (mo5Var != null) {
            dp5 dp5Var = mo5Var.b;
            String str = this.c;
            dp5Var.u.put(str, new long[]{j, j2});
            if (!dp5Var.h.isEmpty() && (i = kc4Var.J) > 0) {
                long j3 = i;
                if (kc4Var.a0 > j3) {
                    ArrayList arrayList = kc4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((ic4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                fd4.g(th, true);
                            }
                        }
                    }
                    dp5Var.s.c(new wf4((Object) mo5Var, (Object) str, (Object) kc4Var, (byte) 26));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = kc4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                kc4Var.L = elapsedRealtime;
                hm.c3(new l40(mo5Var.a, j, j2, str));
            }
        }
    }

    public final void b(kc4 kc4Var, int i) {
        int i2;
        Object obj = this.a;
        ad4 ad4Var = this.e;
        ConcurrentHashMap concurrentHashMap = ad4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        ad4.K.d(new iw2(ad4Var, kc4Var.e1, kc4Var, (byte) 28), 0L);
        mo5 mo5Var = ad4Var.F;
        if (mo5Var != null) {
            mo5Var.b.u.remove(str);
            i2 = i;
            hm.c3(new ar1((Object) mo5Var, (Object) str, i2, mo5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof s67) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.F(2);
            }
        } else {
            sr3 downloadController = ad4Var.getDownloadController();
            s67 s67Var = (s67) obj;
            downloadController.getClass();
            hm.c3(new eh7((Object) downloadController, (Object) s67Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new nr3(downloadController, s67Var, (byte) 0));
        }
    }

    public final void c(kc4 kc4Var, File file) {
        Object obj = this.a;
        ad4 ad4Var = this.e;
        byte b = 28;
        if (!kc4Var.y && kc4Var.z) {
            ad4.K.d(new iw2(ad4Var, kc4Var.e1, kc4Var, b), 0L);
            return;
        }
        kd4 E = ad4.E(obj);
        if (E != null) {
            ld4 ld4Var = ad4Var.getFileLoader().d;
            ld4Var.getClass();
            if (file != null) {
                ld4Var.h(new iw2(ld4Var, file, E, (byte) 29));
            }
        }
        if (obj instanceof s67) {
            s67 s67Var = (s67) obj;
            if (this.b != null && s67Var.P) {
                sr3 downloadController = ad4Var.getDownloadController();
                downloadController.getClass();
                if (s67Var.F0() != null) {
                    hm.c3(new pr3(downloadController, s67Var.F0(), s67Var, (byte) 1));
                }
            }
        }
        if (!kc4Var.y) {
            ad4Var.x.remove(this.c);
            mo5 mo5Var = ad4Var.F;
            if (mo5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                mo5Var.b.u.remove(str);
                hm.c3(new c62(mo5Var, file, str, mo5Var.a, obj2, b2));
            }
        }
        ad4.K.d(new iw2(ad4Var, kc4Var.e1, kc4Var, b), 0L);
    }
}
