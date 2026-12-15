// default package

import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r0.l != false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c1  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        kbd kbdVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WalletEngine2) obj).lambda$close$56();
                return;
            case 1:
                z3d z3dVar = (z3d) obj;
                boolean z = z3dVar.h != -1;
                if (!z && !z3dVar.s) {
                    z3dVar.c = z3dVar.c();
                    z3dVar.d = 0.0f;
                }
                boolean z2 = z || z3dVar.s || z3dVar.e > 1.001f;
                lzc lzcVar = z3dVar.b;
                float f = z3dVar.c;
                float f2 = z3dVar.d;
                lzcVar.r = f;
                lzcVar.s = f2;
                lzcVar.w = z2;
                lzcVar.x = z2;
                return;
            case 2:
                e4d e4dVar = (e4d) obj;
                e4dVar.removeSelfFromStack();
                Runnable runnable = e4dVar.f;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                ((mj) obj).requestLayout();
                return;
            case 4:
                ((p5d) obj).a0();
                return;
            case 5:
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (d6d.a.matcher(str).matches()) {
                                new File(h, str).delete();
                            }
                        }
                    }
                    File file = new File(h, "rasterized/wallpaper");
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        for (File file2 : listFiles) {
                            file2.delete();
                        }
                    }
                    file.delete();
                    sharedPreferences.edit().putInt("wallpaperFilesCleanup", 1).apply();
                    return;
                } catch (Throwable th) {
                    bg4.g(th, true);
                    return;
                }
            case 6:
                ((WallpapersListActivity) obj).F0(false);
                return;
            case 7:
                ((d8d) obj).invalidateSelf();
                return;
            case 8:
                j8d j8dVar = (j8d) obj;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length += j8d.f0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length += j8d.f0(file4, null);
                }
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                bm.f3(new e40(j8dVar, length, file5.exists() ? j8d.f0(file5, Boolean.TRUE) : 0L, (byte) 5));
                return;
            case 9:
                ((k9d) ((gy5) ((jb) obj).b).b).w.c();
                return;
            case 10:
                ((g9d) obj).d(false, true);
                return;
            case 11:
                m9d m9dVar = (m9d) obj;
                bm.g3(new l9d(m9dVar.a, m9dVar.b, b2), 500L);
                return;
            case 12:
                nbd.s((kbd) obj);
                return;
            case 13:
                mbd mbdVar = (mbd) obj;
                int i = mbdVar.a;
                long j = mbdVar.c;
                for (kbd kbdVar2 : nbd.a.values()) {
                    if (kbdVar2.b == i && !kbdVar2.k && kbdVar2.z != 0) {
                        if (j != 0) {
                            kbdVar = (kbdVar2.o && kbdVar2.n == j) ? kbdVar2 : null;
                        } else if (kbdVar2.l == mbdVar.b && kbdVar2.d > 0) {
                        }
                        if (kbdVar != null) {
                            nbd.F();
                            return;
                        }
                        int i2 = kbdVar.b;
                        if (j != 0) {
                            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
                            getprofilewidgetpublicdata.bot = lj7.s1(i2).o1(j);
                            getprofilewidgetpublicdata.hash = mbdVar.d;
                            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
                        } else {
                            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
                            tL_messages_getWidgetPublicData2.peer = lj7.s1(i2).j1(kbdVar.c);
                            tL_messages_getWidgetPublicData2.msg_id = kbdVar.d;
                            tL_messages_getWidgetPublicData2.hash = mbdVar.d;
                            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
                        }
                        mbdVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new uv9(mbdVar, (byte) 29));
                        return;
                    }
                }
                if (kbdVar != null) {
                }
                break;
            case 14:
                qbd qbdVar = (qbd) obj;
                synchronized (qbdVar.E.a) {
                    if (!qbdVar.n && qbdVar.e <= 0) {
                        if (qbdVar.E.s() <= 1) {
                            x xVar = qbdVar.E;
                            if (xVar.k) {
                                break;
                            }
                        }
                        qbdVar.E.p(qbdVar);
                        qbdVar.E.w();
                        return;
                    }
                    return;
                }
            case 15:
                ded dedVar = (ded) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + dedVar.a.getAction() + " finishing.");
                dedVar.b.trySetResult(null);
                return;
            default:
                o9d o9dVar = (o9d) obj;
                ((a1a) o9dVar.d).f(new d3c(o9dVar, (byte) 28));
                return;
        }
    }
}
