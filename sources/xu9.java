// default package

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class xu9 implements Iterable {
    public uu9 a;
    public uu9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        if (((tu9) r6).hasNext() != false) goto L28;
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
        if (!(obj instanceof xu9)) {
            return false;
        }
        xu9 xu9Var = (xu9) obj;
        if (this.d != xu9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = xu9Var.iterator();
        while (true) {
            tu9 tu9Var = (tu9) it;
            if (!tu9Var.hasNext()) {
                break;
            }
            tu9 tu9Var2 = (tu9) it2;
            if (!tu9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) tu9Var.next();
            Object next = tu9Var2.next();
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

    public uu9 h(Object obj) {
        uu9 uu9Var = this.a;
        while (uu9Var != null && !uu9Var.a.equals(obj)) {
            uu9Var = uu9Var.c;
        }
        return uu9Var;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            tu9 tu9Var = (tu9) it;
            if (!tu9Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) tu9Var.next()).hashCode();
        }
    }

    public Object i(Object obj) {
        uu9 h = h(obj);
        if (h == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((wu9) it.next()).a(h);
            }
        }
        uu9 uu9Var = h.d;
        uu9 uu9Var2 = h.c;
        if (uu9Var != null) {
            uu9Var.c = uu9Var2;
        } else {
            this.a = uu9Var2;
        }
        uu9 uu9Var3 = h.c;
        if (uu9Var3 != null) {
            uu9Var3.d = uu9Var;
        } else {
            this.b = uu9Var;
        }
        h.c = null;
        h.d = null;
        return h.b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        tu9 tu9Var = new tu9(this.a, this.b, (byte) 0);
        this.c.put(tu9Var, Boolean.FALSE);
        return tu9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            tu9 tu9Var = (tu9) it;
            if (!tu9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) tu9Var.next()).toString());
            if (tu9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
