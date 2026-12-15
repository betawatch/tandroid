// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z96 extends p96 {
    public vb4 a;
    public o96 b;
    public final WeakReference c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final gab h;

    public z96(x96 x96Var) {
        new AtomicReference(null);
        this.a = new vb4();
        o96 o96Var = o96.b;
        this.b = o96Var;
        this.g = new ArrayList();
        this.c = new WeakReference(x96Var);
        this.h = new gab(o96Var);
    }

    @Override // p96
    public final void a(w96 w96Var) {
        u96 xe3Var;
        Object obj;
        x96 x96Var;
        d("addObserver");
        o96 o96Var = this.b;
        o96 o96Var2 = o96.a;
        if (o96Var != o96Var2) {
            o96Var2 = o96.b;
        }
        y96 y96Var = new y96();
        HashMap hashMap = aa6.a;
        boolean z = w96Var instanceof u96;
        boolean z2 = w96Var instanceof i04;
        Object obj2 = null;
        byte b = 1;
        if (z && z2) {
            xe3Var = new xe3((i04) w96Var, (u96) w96Var, r6);
        } else if (z2) {
            xe3Var = new xe3((i04) w96Var, obj2, r6);
        } else if (z) {
            xe3Var = (u96) w96Var;
        } else {
            Class<?> cls = w96Var.getClass();
            if (aa6.b(cls) == 2) {
                Object obj3 = aa6.b.get(cls);
                obj3.getClass();
                List list = (List) obj3;
                if (list.size() == 1) {
                    aa6.a((Constructor) list.get(0), w96Var);
                    throw null;
                }
                int size = list.size();
                vy4[] vy4VarArr = new vy4[size];
                if (size > 0) {
                    aa6.a((Constructor) list.get(0), w96Var);
                    throw null;
                }
                xe3Var = new ze9(vy4VarArr, b);
            } else {
                xe3Var = new xe3(w96Var);
            }
        }
        y96Var.b = xe3Var;
        y96Var.a = o96Var2;
        vb4 vb4Var = this.a;
        i1a h = vb4Var.h(w96Var);
        if (h != null) {
            obj = h.b;
        } else {
            HashMap hashMap2 = vb4Var.e;
            i1a i1aVar = new i1a(w96Var, y96Var);
            vb4Var.d++;
            i1a i1aVar2 = vb4Var.b;
            if (i1aVar2 == null) {
                vb4Var.a = i1aVar;
                vb4Var.b = i1aVar;
            } else {
                i1aVar2.c = i1aVar;
                i1aVar.d = i1aVar2;
                vb4Var.b = i1aVar;
            }
            hashMap2.put(w96Var, i1aVar);
            obj = null;
        }
        if (((y96) obj) != null || (x96Var = (x96) this.c.get()) == null) {
            return;
        }
        r6 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
        o96 c = c(w96Var);
        this.d++;
        while (y96Var.a.compareTo(c) < 0 && this.a.e.containsKey(w96Var)) {
            o96 o96Var3 = y96Var.a;
            ArrayList arrayList = this.g;
            arrayList.add(o96Var3);
            l96 l96Var = n96.Companion;
            o96 o96Var4 = y96Var.a;
            l96Var.getClass();
            o96Var4.getClass();
            int ordinal = o96Var4.ordinal();
            n96 n96Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : n96.ON_RESUME : n96.ON_START : n96.ON_CREATE;
            if (n96Var == null) {
                g95.q(y96Var.a, "no event up from ");
                return;
            } else {
                y96Var.a(x96Var, n96Var);
                arrayList.remove(arrayList.size() - 1);
                c = c(w96Var);
            }
        }
        if (r6 == 0) {
            g();
        }
        this.d--;
    }

    @Override // p96
    public final void b(w96 w96Var) {
        w96Var.getClass();
        d("removeObserver");
        this.a.i(w96Var);
    }

    public final o96 c(w96 w96Var) {
        HashMap hashMap = this.a.e;
        i1a i1aVar = hashMap.containsKey(w96Var) ? ((i1a) hashMap.get(w96Var)).d : null;
        o96 o96Var = i1aVar != null ? ((y96) i1aVar.b).a : null;
        ArrayList arrayList = this.g;
        o96 o96Var2 = arrayList.isEmpty() ? null : (o96) o40.h(1, arrayList);
        o96 o96Var3 = this.b;
        if (o96Var == null || o96Var.compareTo(o96Var3) >= 0) {
            o96Var = o96Var3;
        }
        return (o96Var2 == null || o96Var2.compareTo(o96Var) >= 0) ? o96Var : o96Var2;
    }

    public final void d(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(io4.x("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(n96 n96Var) {
        n96Var.getClass();
        d("handleLifecycleEvent");
        f(n96Var.a());
    }

    public final void f(o96 o96Var) {
        o96 o96Var2 = this.b;
        if (o96Var2 != o96Var) {
            o96 o96Var3 = o96.b;
            o96 o96Var4 = o96.a;
            if (o96Var2 == o96Var3 && o96Var == o96Var4) {
                StringBuilder sb = new StringBuilder("State must be at least CREATED to move to ");
                sb.append(o96Var);
                sb.append(", but was ");
                sb.append(this.b);
                Object obj = this.c.get();
                sb.append(" in component ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
            this.b = o96Var;
            if (this.e || this.d != 0) {
                this.f = true;
                return;
            }
            this.e = true;
            g();
            this.e = false;
            if (this.b == o96Var4) {
                this.a = new vb4();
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
        x96 x96Var = (x96) this.c.get();
        if (x96Var == null) {
            prb.b("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (true) {
            vb4 vb4Var = this.a;
            if (vb4Var.d == 0) {
                break;
            }
            i1a i1aVar = vb4Var.a;
            i1aVar.getClass();
            o96 o96Var = ((y96) i1aVar.b).a;
            i1a i1aVar2 = this.a.b;
            i1aVar2.getClass();
            o96 o96Var2 = ((y96) i1aVar2.b).a;
            if (o96Var == o96Var2 && this.b == o96Var2) {
                break;
            }
            this.f = false;
            o96 o96Var3 = this.b;
            i1a i1aVar3 = this.a.a;
            i1aVar3.getClass();
            int compareTo = o96Var3.compareTo(((y96) i1aVar3.b).a);
            ArrayList arrayList = this.g;
            if (compareTo < 0) {
                vb4 vb4Var2 = this.a;
                h1a h1aVar = new h1a(vb4Var2.b, vb4Var2.a, (byte) 1);
                vb4Var2.c.put(h1aVar, Boolean.FALSE);
                while (h1aVar.hasNext() && !this.f) {
                    Map.Entry entry = (Map.Entry) h1aVar.next();
                    entry.getClass();
                    w96 w96Var = (w96) entry.getKey();
                    y96 y96Var = (y96) entry.getValue();
                    while (y96Var.a.compareTo(this.b) > 0 && !this.f && this.a.e.containsKey(w96Var)) {
                        l96 l96Var = n96.Companion;
                        o96 o96Var4 = y96Var.a;
                        l96Var.getClass();
                        o96Var4.getClass();
                        int ordinal = o96Var4.ordinal();
                        n96 n96Var = ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? null : n96.ON_PAUSE : n96.ON_STOP : n96.ON_DESTROY;
                        if (n96Var == null) {
                            g95.q(y96Var.a, "no event down from ");
                            return;
                        } else {
                            arrayList.add(n96Var.a());
                            y96Var.a(x96Var, n96Var);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
            i1a i1aVar4 = this.a.b;
            if (!this.f && i1aVar4 != null && this.b.compareTo(((y96) i1aVar4.b).a) > 0) {
                vb4 vb4Var3 = this.a;
                j1a j1aVar = new j1a(vb4Var3);
                vb4Var3.c.put(j1aVar, Boolean.FALSE);
                while (j1aVar.hasNext() && !this.f) {
                    Map.Entry entry2 = (Map.Entry) j1aVar.next();
                    w96 w96Var2 = (w96) entry2.getKey();
                    y96 y96Var2 = (y96) entry2.getValue();
                    while (y96Var2.a.compareTo(this.b) < 0 && !this.f && this.a.e.containsKey(w96Var2)) {
                        arrayList.add(y96Var2.a);
                        l96 l96Var2 = n96.Companion;
                        o96 o96Var5 = y96Var2.a;
                        l96Var2.getClass();
                        o96Var5.getClass();
                        int ordinal2 = o96Var5.ordinal();
                        n96 n96Var2 = ordinal2 != 1 ? ordinal2 != 2 ? ordinal2 != 3 ? null : n96.ON_RESUME : n96.ON_START : n96.ON_CREATE;
                        if (n96Var2 == null) {
                            g95.q(y96Var2.a, "no event up from ");
                            return;
                        } else {
                            y96Var2.a(x96Var, n96Var2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            }
        }
    }
}
