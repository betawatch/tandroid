// default package

import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class wvf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wvf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r1.l != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        c2g c2gVar = (c2g) this.b;
        synchronized (c2gVar.H.a) {
            if (!c2gVar.n && c2gVar.e <= 0) {
                if (c2gVar.H.s() <= 1) {
                    x xVar = c2gVar.H;
                    if (xVar.k) {
                    }
                }
                c2gVar.H.p(c2gVar);
                c2gVar.H.w();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        w1g w1gVar;
        p3e p3eVar;
        byte b = 1;
        switch (this.a) {
            case 0:
                xvf xvfVar = (xvf) this.b;
                if (xvfVar.X && (editTextBoldCursor = xvfVar.h) != null && editTextBoldCursor.isAttachedToWindow() && xvfVar.h.hasWindowFocus()) {
                    xvfVar.h.requestFocus();
                    if (nm.J3(xvfVar.h)) {
                        xvfVar.X = false;
                        break;
                    }
                }
                break;
            case 1:
                ((dwf) this.b).h0();
                break;
            case 2:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                try {
                    File h = a.h();
                    String[] list = h.list();
                    if (list != null) {
                        for (String str : list) {
                            if (qwf.a.matcher(str).matches()) {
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
                    break;
                } catch (Throwable th) {
                    ug4.g(th, true);
                    return;
                }
            case 3:
                ((WallpapersListActivity) this.b).M0(false);
                break;
            case 4:
                h1f h1fVar = (h1f) ((tlb) this.b).b;
                long j = h1fVar.e;
                LinkedHashMap linkedHashMap = nb3.a;
                synchronized (nb3.class) {
                }
                Locale locale = Locale.US;
                cb4 cb4Var = new cb4("Muxer error", new IllegalStateException(nu8.n(j, "Abort: no output sample written in the last ", " milliseconds. DebugTrace: \"Tracing disabled\"")), 7002, 0);
                sd3 sd3Var = h1fVar.o;
                if (sd3Var != null) {
                    l1f l1fVar = sd3Var.q;
                    l1fVar.getClass();
                    l1fVar.c(cb4Var);
                    break;
                } else {
                    h1fVar.m.c2(new db4().a(), cb4Var);
                    break;
                }
            case 5:
                ((qyf) this.b).invalidateSelf();
                break;
            case 6:
                vyf vyfVar = (vyf) this.b;
                File databasePath = a.b.getDatabasePath("webview.db");
                long length = (databasePath == null || !databasePath.exists()) ? 0L : databasePath.length();
                File databasePath2 = a.b.getDatabasePath("webviewCache.db");
                if (databasePath2 != null && databasePath2.exists()) {
                    length += databasePath2.length();
                }
                File file3 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                if (file3.exists()) {
                    length += vyf.m0(file3, Boolean.FALSE);
                }
                File file4 = new File(a.b.getApplicationInfo().dataDir, "cache/WebView");
                if (file4.exists()) {
                    length += vyf.m0(file4, null);
                }
                File file5 = new File(a.b.getApplicationInfo().dataDir, "app_webview");
                nm.h3(new x40(vyfVar, length, file5.exists() ? vyf.m0(file5, Boolean.TRUE) : 0L, (byte) 5));
                break;
            case 7:
                ((vzf) ((zy5) ((hb) this.b).b).b).w.c();
                break;
            case 8:
                ((rzf) this.b).d(false, true);
                break;
            case 9:
                xzf xzfVar = (xzf) this.b;
                nm.i3(new wzf(xzfVar.a, xzfVar.b, b), 500L);
                break;
            case 10:
                z1g.s((w1g) this.b);
                break;
            case 11:
                y1g y1gVar = (y1g) this.b;
                int i = y1gVar.a;
                long j2 = y1gVar.c;
                for (w1g w1gVar2 : z1g.a.values()) {
                    if (w1gVar2.b == i && !w1gVar2.k && w1gVar2.z != 0) {
                        if (j2 != 0) {
                            w1gVar = (w1gVar2.o && w1gVar2.n == j2) ? w1gVar2 : null;
                        } else if (w1gVar2.l == y1gVar.b && w1gVar2.d > 0) {
                        }
                        if (w1gVar != null) {
                            z1g.E();
                            break;
                        } else {
                            int i2 = w1gVar.b;
                            if (j2 != 0) {
                                ksd ksdVar = new ksd();
                                ksdVar.bot = mk7.w1(i2).s1(j2);
                                ksdVar.hash = y1gVar.d;
                                p3eVar = ksdVar;
                            } else {
                                p3e p3eVar2 = new p3e();
                                p3eVar2.peer = mk7.w1(i2).n1(w1gVar.c);
                                p3eVar2.msg_id = w1gVar.d;
                                p3eVar2.hash = y1gVar.d;
                                p3eVar = p3eVar2;
                            }
                            y1gVar.f = ConnectionsManager.getInstance(i).sendRequest(p3eVar, new dra(y1gVar, (byte) 27));
                            break;
                        }
                    }
                }
                if (w1gVar != null) {
                }
                break;
            case 12:
                a();
                break;
            case 13:
                r4g r4gVar = (r4g) this.b;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + r4gVar.a.getAction() + " finishing.");
                r4gVar.b.trySetResult(null);
                break;
            default:
                zzf zzfVar = (zzf) this.b;
                ((a2a) zzfVar.e).i(new nhf(zzfVar, (byte) 15));
                break;
        }
    }
}
