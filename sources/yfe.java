// default package

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yfe {
    public final int a;
    public final LruCache b = new LruCache(100);
    public final HashMap c = new HashMap();

    public yfe(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final uud a(String str, String str2, qhe qheVar) {
        n1d n1dVar;
        if (TextUtils.isEmpty(str2)) {
            LruCache lruCache = this.b;
            xfe xfeVar = (xfe) lruCache.get(str);
            if (xfeVar != null) {
                long j = xfeVar.a;
                if (System.currentTimeMillis() - xfeVar.b < 3600000) {
                    qheVar.a(Long.valueOf(j));
                    mk4.b("resolve username from cache " + str + " " + j);
                    return null;
                }
                lruCache.remove(str);
            }
        }
        HashMap hashMap = this.c;
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(qheVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(qheVar);
        hashMap.put(str, arrayList2);
        Typeface typeface = an.a;
        try {
            Double.parseDouble(str);
            m1d m1dVar = new m1d();
            m1dVar.phone = str;
            n1dVar = m1dVar;
        } catch (NumberFormatException unused) {
            n1d n1dVar2 = new n1d();
            n1dVar2.username = str;
            if (!TextUtils.isEmpty(str2)) {
                n1dVar2.referer = str2;
            }
            n1dVar = n1dVar2;
        }
        return new uud((Object) this, (Object) str, ConnectionsManager.getInstance(this.a).sendRequest(n1dVar, new x3b(this, str, (byte) 26)), (byte) 4);
    }

    public final void b(TLRPC.User user, TLRPC.User user2) {
        String str;
        if (user == null || user2 == null || (str = user.username) == null || TextUtils.equals(str, user2.username)) {
            return;
        }
        String str2 = user.username;
        LruCache lruCache = this.b;
        lruCache.remove(str2);
        String str3 = user2.username;
        if (str3 != null) {
            lruCache.put(str3, new xfe(user2.id));
        }
    }
}
