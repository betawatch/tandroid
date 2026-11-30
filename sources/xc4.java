// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xc4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ zc4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public xc4(zc4 zc4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = zc4Var;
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
    public final void a(jc4 jc4Var, long j, long j2) {
        int i;
        vo5 vo5Var = this.e.F;
        if (vo5Var != null) {
            lp5 lp5Var = vo5Var.b;
            String str = this.c;
            lp5Var.u.put(str, new long[]{j, j2});
            if (!lp5Var.h.isEmpty() && (i = jc4Var.J) > 0) {
                long j3 = i;
                if (jc4Var.a0 > j3) {
                    ArrayList arrayList = jc4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((hc4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                ed4.g(th, true);
                            }
                        }
                    }
                    lp5Var.s.c(new uf4((Object) vo5Var, (Object) str, (Object) jc4Var, (byte) 26));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = jc4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                jc4Var.L = elapsedRealtime;
                hl.d3(new l30(vo5Var.a, j, j2, str));
            }
        }
    }

    public final void b(jc4 jc4Var, int i) {
        int i2;
        Object obj = this.a;
        zc4 zc4Var = this.e;
        ConcurrentHashMap concurrentHashMap = zc4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        zc4.K.d(new nv2(zc4Var, jc4Var.e1, jc4Var, (byte) 28), 0L);
        vo5 vo5Var = zc4Var.F;
        if (vo5Var != null) {
            vo5Var.b.u.remove(str);
            i2 = i;
            hl.d3(new cq1((Object) vo5Var, (Object) str, i2, vo5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof a77) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.F(2);
            }
        } else {
            yq3 downloadController = zc4Var.getDownloadController();
            a77 a77Var = (a77) obj;
            downloadController.getClass();
            hl.d3(new lh7((Object) downloadController, (Object) a77Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new tq3(downloadController, a77Var, (byte) 0));
        }
    }

    public final void c(jc4 jc4Var, File file) {
        Object obj = this.a;
        zc4 zc4Var = this.e;
        byte b = 28;
        if (!jc4Var.y && jc4Var.z) {
            zc4.K.d(new nv2(zc4Var, jc4Var.e1, jc4Var, b), 0L);
            return;
        }
        jd4 F = zc4.F(obj);
        if (F != null) {
            kd4 kd4Var = zc4Var.getFileLoader().d;
            kd4Var.getClass();
            if (file != null) {
                kd4Var.h(new nv2(kd4Var, file, F, (byte) 29));
            }
        }
        if (obj instanceof a77) {
            a77 a77Var = (a77) obj;
            if (this.b != null && a77Var.P) {
                yq3 downloadController = zc4Var.getDownloadController();
                downloadController.getClass();
                if (a77Var.F0() != null) {
                    hl.d3(new vq3(downloadController, a77Var.F0(), a77Var, (byte) 1));
                }
            }
        }
        if (!jc4Var.y) {
            zc4Var.x.remove(this.c);
            vo5 vo5Var = zc4Var.F;
            if (vo5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                vo5Var.b.u.remove(str);
                hl.d3(new g52(vo5Var, file, str, vo5Var.a, obj2, b2));
            }
        }
        zc4.K.d(new nv2(zc4Var, jc4Var.e1, jc4Var, b), 0L);
    }
}
