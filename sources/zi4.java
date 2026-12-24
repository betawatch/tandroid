// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zi4 {
    public final si4 a;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int k;
    public xi4 l;
    public final ArrayList b = new ArrayList();
    public final HashMap c = new HashMap();
    public final j24 d = new j24((Object) this, (byte) 22);
    public int j = 100;

    public zi4(si4 si4Var) {
        this.a = si4Var;
    }

    public final void a(int i, int i2, ArrayList arrayList) {
        if (i == this.k && this.f) {
            this.f = false;
            int size = arrayList.size();
            HashMap hashMap = this.c;
            ArrayList arrayList2 = this.b;
            if (i2 == -1 || i2 == -2) {
                arrayList2.subList(0, size).clear();
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    hashMap.remove(Long.valueOf(((xi4) obj).c));
                }
                d();
                this.j = 100;
                this.i = 0;
                if (arrayList2.isEmpty()) {
                    return;
                }
                e(0L);
                return;
            }
            if (i2 >= 0) {
                e(Math.max(i2 * 1000, 2000L));
                return;
            }
            if (i2 == -3) {
                if (size > 1) {
                    this.j = size / 2;
                    e(0L);
                    return;
                }
                xi4 xi4Var = (xi4) arrayList2.remove(0);
                Integer num = (Integer) hashMap.remove(Long.valueOf(xi4Var.c));
                int intValue = num == null ? 1 : num.intValue() + 1;
                if (intValue < 3) {
                    arrayList2.add(xi4Var);
                    hashMap.put(Long.valueOf(xi4Var.c), Integer.valueOf(intValue));
                }
                d();
                this.j = 100;
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    if (!hashMap.containsKey(Long.valueOf(((xi4) obj2).c))) {
                        e(0L);
                        return;
                    }
                }
            }
            if (i2 != -5) {
                this.i = Math.min(this.i + 1, 8);
            }
            this.h = i2 == -3;
            e(i2 != -5 ? 2000 << (this.i - 1) : 2000L);
        }
    }

    public final void b(xi4 xi4Var) {
        c();
        xi4 xi4Var2 = this.l;
        if (xi4Var2 != null && xi4Var2.c == xi4Var.c) {
            this.l = null;
        }
        this.b.add(xi4Var);
        d();
        if (this.h) {
            ui4.e.cancelRunnable(this.d);
            this.g = false;
            this.h = false;
        }
        e(1000L);
    }

    public final void c() {
        si4 si4Var = this.a;
        if (this.e) {
            return;
        }
        this.e = true;
        ArrayList arrayList = new ArrayList();
        String[] split = a.b.getSharedPreferences("feed_events", 0).getString("outbox" + si4Var.a, "").split("\n");
        int length = split.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                try {
                    boolean startsWith = trim.startsWith("~");
                    if (startsWith) {
                        trim = trim.substring(1);
                    }
                    arrayList.add(xi4.a(trim));
                    z |= startsWith;
                } catch (RuntimeException unused) {
                    z = true;
                }
            }
        }
        this.b.addAll(0, arrayList);
        if (z) {
            d();
        }
    }

    public final void d() {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append(((xi4) obj).b());
            sb.append('\n');
        }
        if (this.l != null) {
            sb.append('~');
            sb.append(this.l.b());
            sb.append('\n');
        }
        si4 si4Var = this.a;
        String sb2 = sb.toString();
        a.b.getSharedPreferences("feed_events", 0).edit().putString("outbox" + si4Var.a, sb2).apply();
    }

    public final void e(long j) {
        if (this.g || this.f) {
            return;
        }
        this.g = true;
        ui4.e.postRunnable(this.d, j);
    }
}
