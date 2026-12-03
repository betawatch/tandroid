// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class xx9 implements Iterable {
    public ux9 a;
    public ux9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((tx9) r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0051, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0052, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xx9)) {
            return false;
        }
        xx9 xx9Var = (xx9) obj;
        if (this.d != xx9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = xx9Var.iterator();
        while (true) {
            tx9 tx9Var = (tx9) it;
            if (!tx9Var.hasNext()) {
                break;
            }
            tx9 tx9Var2 = (tx9) it2;
            if (!tx9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) tx9Var.next();
            Object next = tx9Var2.next();
            if (entry == null) {
                if (next != null) {
                    break;
                }
            } else if (!entry.equals(next)) {
                break;
            }
        }
        return false;
    }

    public ux9 h(Object obj) {
        ux9 ux9Var = this.a;
        while (ux9Var != null && !ux9Var.a.equals(obj)) {
            ux9Var = ux9Var.c;
        }
        return ux9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            tx9 tx9Var = (tx9) it;
            if (!tx9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) tx9Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        ux9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((wx9) it.next()).a(h);
            }
        }
        ux9 ux9Var = h.d;
        ux9 ux9Var2 = h.c;
        if (ux9Var != null) {
            ux9Var.c = ux9Var2;
        } else {
            this.a = ux9Var2;
        }
        ux9 ux9Var3 = h.c;
        if (ux9Var3 != null) {
            ux9Var3.d = ux9Var;
        } else {
            this.b = ux9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        tx9 tx9Var = new tx9(this.a, this.b, (byte) 0);
        this.c.put(tx9Var, Boolean.FALSE);
        return tx9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            tx9 tx9Var = (tx9) it;
            if (!tx9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) tx9Var.next()).toString());
            if (tx9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
