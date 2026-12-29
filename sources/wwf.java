// default package

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class wwf implements ax7 {
    public static final ks3 e = new ks3("wallpaperMaskQueue", true);
    public static final wwf[] f = new wwf[32];
    public final int a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public wwf(int i) {
        this.a = i;
    }

    public static String b(m4d m4dVar) {
        if (!TextUtils.isEmpty(m4dVar.slug)) {
            return m4dVar.slug;
        }
        return "id" + m4dVar.id;
    }

    public final void a(vwf vwfVar, kwf kwfVar) {
        ep5 ep5Var = vwfVar.a;
        ArrayList arrayList = vwfVar.d;
        String a = ep5Var.a();
        HashMap hashMap = this.d;
        if (kwfVar == null) {
            hashMap.put(a, Long.valueOf(SystemClock.elapsedRealtime()));
        } else {
            hashMap.remove(a);
        }
        this.b.remove(a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ubf) arrayList.get(i)).a(kwfVar);
        }
    }

    public final void c(vwf vwfVar) {
        int i = this.a;
        pg4.I(i);
        File M = pg4.M(vwfVar.e, null, true, true);
        if (M.exists()) {
            e.postRunnable(new def(this, vwfVar, M, (byte) 22));
            return;
        }
        String t = pg4.t(null, vwfVar.e);
        HashMap hashMap = this.c;
        if (hashMap.isEmpty()) {
            ex7.f(i).a(this, ex7.a2);
            ex7.f(i).a(this, ex7.b2);
        }
        hashMap.put(t, vwfVar);
        pg4 I = pg4.I(i);
        au5 b = au5.b(vwfVar.e);
        Object obj = vwfVar.f;
        if (obj == null) {
            obj = "wallpaper";
        }
        I.Y(b, obj, null, 1, 1);
    }

    public final void d(String str, boolean z, TLRPC.Document document, Object obj, ubf ubfVar) {
        ep5 c = ep5.c(str);
        String a = c.a();
        Long l = (Long) this.d.get(a);
        if (l != null && SystemClock.elapsedRealtime() - l.longValue() < 60000) {
            ubfVar.a(null);
            return;
        }
        HashMap hashMap = this.b;
        vwf vwfVar = (vwf) hashMap.get(a);
        if (vwfVar != null) {
            vwfVar.d.add(ubfVar);
            return;
        }
        vwf vwfVar2 = new vwf(c, str);
        vwfVar2.c = z ? str : null;
        vwfVar2.e = document;
        vwfVar2.f = obj;
        vwfVar2.d.add(ubfVar);
        hashMap.put(a, vwfVar2);
        e.postRunnable(new tmf((Object) this, (Object) str, (Object) c, (Object) vwfVar2, (byte) 10));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.b2;
        int i4 = ex7.a2;
        if (i == i4 || i == i3) {
            String str = (String) objArr[0];
            HashMap hashMap = this.c;
            vwf vwfVar = (vwf) hashMap.remove(str);
            if (vwfVar == null) {
                return;
            }
            if (hashMap.isEmpty()) {
                ex7.f(i2).n(this, i4);
                ex7.f(i2).n(this, i3);
            }
            if (i != i4) {
                e(vwfVar);
                return;
            }
            pg4.I(i2);
            e.postRunnable(new def(this, vwfVar, pg4.M(vwfVar.e, null, true, true), (byte) 22));
        }
    }

    public final void e(vwf vwfVar) {
        boolean z = vwfVar.g;
        String str = vwfVar.b;
        if (!z && str.equals(vwfVar.c)) {
            long j = a.b.getSharedPreferences(ConnectionsManager.getInstance(this.a).isTestBackend() ? "wallpaper_patterns_test" : "wallpaper_patterns", 0).getLong("rejected_".concat(str), 0L);
            if (j == 0 || Math.abs(System.currentTimeMillis() - j) >= 86400000) {
                vwfVar.g = true;
                bod bodVar = new bod();
                ccc cccVar = new ccc();
                cccVar.slug = str;
                bodVar.wallpaper = cccVar;
                ConnectionsManager.getInstance(this.a).sendRequest(bodVar, new jmf(this, vwfVar, (byte) 3));
                return;
            }
        }
        a(vwfVar, null);
    }
}
