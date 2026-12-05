// default package

import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xe4 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ String c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ ze4 e;

    /* JADX WARN: Multi-variable type inference failed */
    public xe4(ze4 ze4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = ze4Var;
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
    public final void a(je4 je4Var, long j, long j2) {
        int i;
        uq5 uq5Var = this.e.F;
        if (uq5Var != null) {
            kr5 kr5Var = uq5Var.b;
            String str = this.c;
            kr5Var.u.put(str, new long[]{j, j2});
            if (!kr5Var.h.isEmpty() && (i = je4Var.J) > 0) {
                long j3 = i;
                if (je4Var.a0 > j3) {
                    ArrayList arrayList = je4Var.M;
                    if (arrayList != null) {
                        long j4 = Long.MAX_VALUE;
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            try {
                                j4 = Math.min(j4, ((he4) arrayList.get(i2)).a);
                            } catch (Throwable th) {
                                ef4.g(th, true);
                            }
                        }
                    }
                    kr5Var.s.b(new ai4((Object) uq5Var, (Object) str, (Object) je4Var, (byte) 25));
                }
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j5 = je4Var.L;
            if (j5 == 0 || j5 < elapsedRealtime - 500 || j == 0) {
                je4Var.L = elapsedRealtime;
                pl.e3(new j40(uq5Var.a, j, j2, str));
            }
        }
    }

    public final void b(je4 je4Var, int i) {
        int i2;
        Object obj = this.a;
        ze4 ze4Var = this.e;
        ConcurrentHashMap concurrentHashMap = ze4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        ze4.K.c(new dx2(ze4Var, je4Var.e1, je4Var, (byte) 27), 0L);
        uq5 uq5Var = ze4Var.F;
        if (uq5Var != null) {
            uq5Var.b.u.remove(str);
            i2 = i;
            pl.e3(new br1((Object) uq5Var, (Object) str, i2, uq5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b == null || !(obj instanceof e97) || i2 != 0) {
            if (i2 == -1) {
                LaunchActivity.E(2);
            }
        } else {
            os3 downloadController = ze4Var.getDownloadController();
            e97 e97Var = (e97) obj;
            downloadController.getClass();
            pl.e3(new qj7((Object) downloadController, (Object) e97Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new js3(downloadController, e97Var, (byte) 0));
        }
    }

    public final void c(je4 je4Var, File file) {
        Object obj = this.a;
        ze4 ze4Var = this.e;
        byte b = 27;
        if (!je4Var.y && je4Var.z) {
            ze4.K.c(new dx2(ze4Var, je4Var.e1, je4Var, b), 0L);
            return;
        }
        kf4 F = ze4.F(obj);
        if (F != null) {
            lf4 lf4Var = ze4Var.getFileLoader().d;
            lf4Var.getClass();
            if (file != null) {
                lf4Var.i(new dx2(lf4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof e97) {
            e97 e97Var = (e97) obj;
            if (this.b != null && e97Var.P) {
                os3 downloadController = ze4Var.getDownloadController();
                downloadController.getClass();
                if (e97Var.F0() != null) {
                    pl.e3(new ls3(downloadController, e97Var.F0(), e97Var, (byte) 1));
                }
            }
        }
        if (!je4Var.y) {
            ze4Var.x.remove(this.c);
            uq5 uq5Var = ze4Var.F;
            if (uq5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b2 = this.d;
                uq5Var.b.u.remove(str);
                pl.e3(new l62(uq5Var, file, str, uq5Var.a, obj2, b2));
            }
        }
        ze4.K.c(new dx2(ze4Var, je4Var.e1, je4Var, b), 0L);
    }
}
