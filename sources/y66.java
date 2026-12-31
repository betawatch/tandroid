// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class y66 extends o66 {
    public qa4 a;
    public n66 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final k3b h;

    public y66(w66 w66Var) {
        new AtomicReference(null);
        this.a = new qa4();
        n66 n66Var = n66.b;
        this.b = n66Var;
        this.g = new ArrayList();
        this.c = new WeakReference(w66Var);
        this.h = new k3b(n66Var);
    }

    @Override // o66
    public final void a(v66 v66Var) {
        t66 cd3Var;
        Object obj;
        w66 w66Var;
        d("addObserver");
        n66 n66Var = this.b;
        n66 n66Var2 = n66.a;
        if (n66Var != n66Var2) {
            n66Var2 = n66.b;
        }
        x66 x66Var = new x66();
        HashMap hashMap = z66.a;
        boolean z = v66Var instanceof t66;
        boolean z2 = v66Var instanceof nz3;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            cd3Var = new cd3((nz3) v66Var, (t66) v66Var, r6);
        } else if (z2) {
            cd3Var = new cd3((nz3) v66Var, obj2, r6);
        } else if (z) {
            cd3Var = (t66) v66Var;
        } else {
            Class<?> cls = v66Var.getClass();
            if (z66.b(cls) == 2) {
                Object obj3 = z66.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    z66.a((Constructor) list.get(0), v66Var);
                    throw null;
                }
                int size = list.size();
                ix4[] ix4VarArr = new ix4[size];
                if (size > 0) {
                    z66.a((Constructor) list.get(0), v66Var);
                    throw null;
                }
                cd3Var = new oa9(ix4VarArr, b);
            } else {
                cd3Var = new cd3(v66Var);
            }
        }
        x66Var.b = cd3Var;
        x66Var.a = n66Var2;
        qa4 qa4Var = this.a;
        jw9 c = qa4Var.c(v66Var);
        if (c != null) {
            obj = c.b;
        } else {
            HashMap hashMap2 = qa4Var.e;
            jw9 jw9Var = new jw9(v66Var, x66Var);
            qa4Var.d++;
            jw9 jw9Var2 = qa4Var.b;
            if (jw9Var2 == null) {
                qa4Var.a = jw9Var;
                qa4Var.b = jw9Var;
            } else {
                jw9Var2.c = jw9Var;
                jw9Var.d = jw9Var2;
                qa4Var.b = jw9Var;
            }
            hashMap2.put(v66Var, jw9Var);
            obj = null;
        }
        if (((x66) obj) != null || (w66Var = (w66) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        n66 c2 = c(v66Var);
        this.d++;
        while (x66Var.a.compareTo(c2) < 0 && this.a.e.containsKey(v66Var)) {
            n66 n66Var3 = x66Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(n66Var3);
            k66 k66Var = m66.Companion;
            n66 n66Var4 = x66Var.a;
            k66Var.getClass();
            n66Var4.getClass();
            int ordinal = n66Var4.ordinal();
            m66 m66Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : m66.ON_RESUME : m66.ON_START : m66.ON_CREATE;
            if (m66Var == null) {
                c85.p(x66Var.a, "no event up from ");
                return;
            } else {
                x66Var.a(w66Var, m66Var);
                arrayList.remove(arrayList.size() - 1);
                c2 = c(v66Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // o66
    public final void b(v66 v66Var) {
        v66Var.getClass();
        d("removeObserver");
        this.a.g(v66Var);
    }

    public final n66 c(v66 v66Var) {
        HashMap hashMap = this.a.e;
        jw9 jw9Var = hashMap.containsKey(v66Var) ? ((jw9) hashMap.get(v66Var)).d : null;
        n66 n66Var = jw9Var != null ? ((x66) jw9Var.b).a : null;
        ArrayList arrayList = this.g;
        n66 n66Var2 = arrayList.isEmpty() ? null : (n66) c50.g(1, arrayList);
        n66 n66Var3 = this.b;
        if (n66Var == null || n66Var.compareTo(n66Var3) >= 0) {
            n66Var = n66Var3;
        }
        return (n66Var2 == null || n66Var2.compareTo(n66Var) >= 0) ? n66Var : n66Var2;
    }

    public final void d(String str) {
        lt.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(zo6.o("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(m66 m66Var) {
        m66Var.getClass();
        d("handleLifecycleEvent");
        f(m66Var.a());
    }

    public final void f(n66 n66Var) {
        n66 n66Var2 = this.b;
        if (n66Var2 != n66Var) {
            n66 n66Var3 = n66.b;
            n66 n66Var4 = n66.a;
            if (n66Var2 == n66Var3 && n66Var == n66Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(n66Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = n66Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == n66Var4) {
                this.a = new qa4();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r11.f = false;
        r11.h.d(null, r11.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        w66 w66Var = (w66) this.c.get();
        if (w66Var == null) {
            une.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            qa4 qa4Var = this.a;
            if (qa4Var.d == 0) {
                break;
            }
            jw9 jw9Var = qa4Var.a;
            jw9Var.getClass();
            n66 n66Var = ((x66) jw9Var.b).a;
            jw9 jw9Var2 = this.a.b;
            jw9Var2.getClass();
            n66 n66Var2 = ((x66) jw9Var2.b).a;
            if (n66Var == n66Var2 && this.b == n66Var2) {
                break;
            }
            this.f = false;
            n66 n66Var3 = this.b;
            jw9 jw9Var3 = this.a.a;
            jw9Var3.getClass();
            int compareTo = n66Var3.compareTo(((x66) jw9Var3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                qa4 qa4Var2 = this.a;
                iw9 iw9Var = new iw9(qa4Var2.b, qa4Var2.a, (byte) 1);
                qa4Var2.c.put(iw9Var, Boolean.FALSE);
                while (iw9Var.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) iw9Var.next();
                    entry.getClass();
                    v66 v66Var = (v66) entry.getKey();
                    x66 x66Var = (x66) entry.getValue();
                    while (x66Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(v66Var)) {
                        k66 k66Var = m66.Companion;
                        n66 n66Var4 = x66Var.a;
                        k66Var.getClass();
                        n66Var4.getClass();
                        int ordinal = n66Var4.ordinal();
                        m66 m66Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : m66.ON_PAUSE : m66.ON_STOP : m66.ON_DESTROY;
                        if (m66Var == null) {
                            c85.p(x66Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(m66Var.a());
                            x66Var.a(w66Var, m66Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            jw9 jw9Var4 = this.a.b;
            if (!this.f && jw9Var4 != null && this.b.compareTo(((x66) jw9Var4.b).a) > 0) {
                qa4 qa4Var3 = this.a;
                kw9 kw9Var = new kw9(qa4Var3);
                qa4Var3.c.put(kw9Var, Boolean.FALSE);
                while (kw9Var.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) kw9Var.next();
                    v66 v66Var2 = (v66) entry2.getKey();
                    x66 x66Var2 = (x66) entry2.getValue();
                    while (x66Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(v66Var2)) {
                        arrayList.add(x66Var2.a);
                        k66 k66Var2 = m66.Companion;
                        n66 n66Var5 = x66Var2.a;
                        k66Var2.getClass();
                        n66Var5.getClass();
                        int ordinal2 = n66Var5.ordinal();
                        m66 m66Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : m66.ON_RESUME : m66.ON_START : m66.ON_CREATE;
                        if (m66Var2 == null) {
                            c85.p(x66Var2.a, "no event up from ");
                            return;
                        } else {
                            x66Var2.a(w66Var, m66Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
