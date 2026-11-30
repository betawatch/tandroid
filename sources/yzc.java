// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class yzc implements hq7 {
    public static final hp3 e = new hp3("wallpaperMaskQueue", true);
    public static final yzc[] f = new yzc[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public yzc(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(xzc xzcVar, nzc nzcVar) {
        sk5 sk5Var = xzcVar.a;
        ArrayList arrayList = xzcVar.d;
        String a = sk5Var.a();
        HashMap hashMap = this.d;
        if (nzcVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ngc) arrayList.get(i)).a(nzcVar);
        }
    }

    public final void c(xzc xzcVar) {
        int i = this.a;
        zc4.H(i);
        File K = zc4.K(xzcVar.e, null, true, true);
        if (K.exists()) {
            e.postRunnable(new kwc(this, xzcVar, K, (byte) 5));
            return;
        }
        String s = zc4.s(null, xzcVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            lq7.f(i).a(this, lq7.Y1);
            lq7.f(i).a(this, lq7.Z1);
        }
        hashMap.put(s, xzcVar);
        zc4 H = zc4.H(i);
        mp5 b = mp5.b(xzcVar.e);
        Object obj = xzcVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.W(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, ngc ngcVar) {
        sk5 c = sk5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            ngcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        xzc xzcVar = (xzc) hashMap.get(a);
        if (xzcVar != null) {
            xzcVar.d.add(ngcVar);
            return;
        }
        xzc xzcVar2 = new xzc(c, str);
        xzcVar2.c = z ? str : null;
        xzcVar2.e = document;
        xzcVar2.f = obj;
        xzcVar2.d.add(ngcVar);
        hashMap.put(a, xzcVar2);
        e.postRunnable(new mtc(this, str, c, xzcVar2, (byte) 6));
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.Z1;
        int i4 = lq7.Y1;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            xzc xzcVar = (xzc) hashMap.remove(str);
            if (xzcVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                lq7.f(i2).n(this, i4);
                lq7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(xzcVar);
                return;
            }
            zc4.H(i2);
            e.postRunnable(new kwc(this, xzcVar, zc4.K(xzcVar.e, null, true, true), (byte) 5));
        }
    }

    public final void e(xzc xzcVar) {
        boolean z = xzcVar.g;
        String str = xzcVar.b;
        if (!z && str.equals(xzcVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                xzcVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new bwa(this, xzcVar, (byte) 27));
                return;
            }
        }
        a(xzcVar, null);
    }
}
