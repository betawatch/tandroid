// default package

import android.util.Pair;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class v81 {
    public final long a;
    public HashMap b;
    public HashMap c;
    public HashMap d;

    public v81() {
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

    public final void c(int i, Object obj, ubf ubfVar) {
        Pair pair = new Pair(Integer.valueOf(i), obj);
        HashMap hashMap = this.c;
        byte b = 10;
        if (hashMap != null && hashMap.get(pair) != null) {
            nm.h3(new kw0(this, pair, ubfVar, b));
            return;
        }
        HashMap hashMap2 = this.b;
        Object obj2 = hashMap2 == null ? null : hashMap2.get(pair);
        if (obj2 != null && !i(pair)) {
            ubfVar.a(obj2);
        } else {
            nm.h3(new kw0(this, pair, ubfVar, b));
            e(i, obj, new e((Object) this, (Object) pair, obj, i, (byte) 4));
        }
    }

    public final void d(int i, Integer num) {
        if (this.d != null) {
            Pair pair = new Pair(Integer.valueOf(i), num);
            this.d.remove(pair);
            if (this instanceof lj7) {
                h(pair.hashCode(), 0L);
            }
        }
    }

    public void e(int i, Object obj, nbf nbfVar) {
        ((e) nbfVar).a(0L, null);
    }

    public void f(int i, Object obj, long j, u81 u81Var) {
        l5e l5eVar = new l5e();
        l5eVar.emoticon = (String) obj;
        l5eVar.hash = j;
        ConnectionsManager.getInstance(i).sendRequest(l5eVar, new ij7(u81Var, (byte) 3));
    }

    public final boolean i(Pair pair) {
        HashMap hashMap = this.d;
        Long l = hashMap != null ? (Long) hashMap.get(pair) : null;
        if ((this instanceof lj7) && l == null) {
            int hashCode = pair.hashCode();
            l = Long.valueOf(((lj7) this).e.d4.getLong("effects_last_" + hashCode, 0L));
        }
        return l == null || System.currentTimeMillis() - l.longValue() >= this.a;
    }

    public boolean j(Object obj) {
        return true;
    }

    public v81(int i) {
        this.a = i;
    }

    public void h(int i, long j) {
    }

    public void g(int i, Object obj, Object obj2) {
    }
}
