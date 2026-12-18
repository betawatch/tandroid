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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class vgd implements r18 {
    public static final ju3 e = new ju3("wallpaperMaskQueue", true);
    public static final vgd[] f = new vgd[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public vgd(int i) {
        this.a = i;
    }

    public static String b(TLRPC.WallPaper wallPaper) {
        if (!TextUtils.isEmpty(wallPaper.slug)) {
            return wallPaper.slug;
        }
        return "id" + wallPaper.id;
    }

    public final void a(ugd ugdVar, jgd jgdVar) {
        tt5 tt5Var = ugdVar.a;
        ArrayList arrayList = ugdVar.d;
        String a = tt5Var.a();
        HashMap hashMap = this.d;
        if (jgdVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((yvc) arrayList.get(i)).a(jgdVar);
        }
    }

    public final void c(ugd ugdVar) {
        int i = this.a;
        kj4.H(i);
        File L = kj4.L(ugdVar.e, null, true, true);
        if (L.exists()) {
            e.postRunnable(new i4d(this, ugdVar, L, (byte) 15));
            return;
        }
        String s = kj4.s(null, ugdVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            v18.f(i).a(this, v18.a2);
            v18.f(i).a(this, v18.b2);
        }
        hashMap.put(s, ugdVar);
        kj4 H = kj4.H(i);
        qy5 b = qy5.b(ugdVar.e);
        Object obj = ugdVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        H.X(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, yvc yvcVar) {
        tt5 c = tt5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            yvcVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        ugd ugdVar = (ugd) hashMap.get(a);
        if (ugdVar != null) {
            ugdVar.d.add(yvcVar);
            return;
        }
        ugd ugdVar2 = new ugd(c, str);
        ugdVar2.c = z ? str : null;
        ugdVar2.e = document;
        ugdVar2.f = obj;
        ugdVar2.d.add(yvcVar);
        hashMap.put(a, ugdVar2);
        e.postRunnable(new u6d(this, str, c, ugdVar2, (byte) 7));
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.b2;
        int i4 = v18.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            ugd ugdVar = (ugd) hashMap.remove(str);
            if (ugdVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                v18.f(i2).n(this, i4);
                v18.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(ugdVar);
                return;
            }
            kj4.H(i2);
            e.postRunnable(new i4d(this, ugdVar, kj4.L(ugdVar.e, null, true, true), (byte) 15));
        }
    }

    public final void e(ugd ugdVar) {
        boolean z = ugdVar.g;
        String str = ugdVar.b;
        if (!z && str.equals(ugdVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                ugdVar.g = true;
                TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
                TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
                tL_inputWallPaperSlug.slug = str;
                getwallpaper.wallpaper = tL_inputWallPaperSlug;
                ConnectionsManager.getInstance(this.a).sendRequest(getwallpaper, new x9b(this, ugdVar, (byte) 27));
                return;
            }
        }
        a(ugdVar, null);
    }
}
