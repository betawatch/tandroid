// default package

import android.util.Pair;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class y91 {
    public final long a;
    public HashMap b;
    public HashMap c;
    public HashMap d;

    public y91() {
        this(240000);
    }

    public final void a(Pair pair, Object obj) {
        if (j(pair.second)) {
            HashMap hashMap = this.b;
            if (hashMap == null) {
                hashMap = new HashMap();
                this.b = hashMap;
            }
            hashMap.put(pair, obj);
        }
    }

    public boolean b(Object obj) {
        return false;
    }

    public final void c(int i, Object obj, ege egeVar) {
        Pair pair = new Pair(Integer.valueOf(i), obj);
        HashMap hashMap = this.c;
        byte b = 9;
        if (hashMap != null && hashMap.get(pair) != null) {
            an.h3(new fy0(this, pair, egeVar, b));
            return;
        }
        HashMap hashMap2 = this.b;
        Object obj2 = hashMap2 == null ? null : hashMap2.get(pair);
        if (obj2 != null && !i(pair)) {
            egeVar.a(obj2);
        } else {
            an.h3(new fy0(this, pair, egeVar, b));
            e(i, obj, new e((Object) this, (Object) pair, obj, i, (byte) 4));
        }
    }

    public final void d(int i, Integer num) {
        if (this.d != null) {
            Pair pair = new Pair(Integer.valueOf(i), num);
            this.d.remove(pair);
            if (this instanceof vo7) {
                h(pair.hashCode(), 0L);
            }
        }
    }

    public void e(int i, Object obj, xfe xfeVar) {
        ((e) xfeVar).a(0L, null);
    }

    public void f(int i, Object obj, long j, x91 x91Var) {
        g9d g9dVar = new g9d();
        g9dVar.emoticon = (String) obj;
        g9dVar.hash = j;
        ConnectionsManager.getInstance(i).sendRequest(g9dVar, new so7(x91Var, (byte) 3));
    }

    public final boolean i(Pair pair) {
        HashMap hashMap = this.d;
        Long l = hashMap != null ? (Long) hashMap.get(pair) : null;
        if ((this instanceof vo7) && l == null) {
            int hashCode = pair.hashCode();
            l = Long.valueOf(((vo7) this).e.d4.getLong("effects_last_" + hashCode, 0L));
        }
        return l == null || System.currentTimeMillis() - l.longValue() >= this.a;
    }

    public boolean j(Object obj) {
        return true;
    }

    public y91(int i) {
        this.a = i;
    }

    public void h(int i, long j) {
    }

    public void g(int i, Object obj, Object obj2) {
    }
}
