// default package

import android.os.SystemClock;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xh4 {
    public static final Random g = new Random();
    public final String a;
    public final ph4 b;
    public boolean e;
    public final HashMap c = new HashMap();
    public ArrayList d = new ArrayList();
    public long f = SystemClock.uptimeMillis();

    public xh4(au3 au3Var, String str, ph4 ph4Var) {
        this.a = str;
        this.b = ph4Var;
    }

    public final void a(wh4 wh4Var, long j) {
        wh4Var.a(j);
        wh4Var.f = -1L;
        sh4 sh4Var = wh4Var.a;
        this.c.remove(sh4Var.a());
        uh4 uh4Var = null;
        if (!wh4Var.h && wh4Var.d >= 300) {
            ArrayList arrayList = new ArrayList(wh4Var.i);
            arrayList.add(new float[]{wh4Var.l, wh4Var.m});
            float f = wh4Var.j;
            Collections.sort(arrayList, new a43((byte) 16));
            int size = arrayList.size();
            float f2 = 0.0f;
            int i = 0;
            float f3 = 0.0f;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                float[] fArr = (float[]) obj;
                float max = Math.max(fArr[0], f3);
                float min = Math.min(fArr[1], f);
                if (min > max) {
                    f2 = (min - max) + f2;
                }
                f3 = Math.max(f3, min);
            }
            uh4 uh4Var2 = new uh4(sh4Var.c, sh4Var.e, wh4Var.b, (int) Math.min(wh4Var.d, 300000L), (int) Math.min(wh4Var.e, 300000L), Math.round((wh4Var.j / wh4Var.k) * 1000.0f), Math.round((f2 / wh4Var.j) * 1000.0f), sh4Var.j, wh4Var.q.a);
            uh4Var2.a = sh4Var.a;
            uh4Var2.b = sh4Var.b;
            uh4Var = uh4Var2;
        }
        if (uh4Var != null) {
            ph4 ph4Var = this.b;
            uh4Var.l = qh4.g(ph4Var.b);
            ArrayList arrayList2 = ph4Var.d;
            if (arrayList2.isEmpty()) {
                cm.g3(ph4Var.e, 1000L);
            }
            arrayList2.add(uh4Var);
        }
    }

    public final void b(boolean z) {
        if (this.e != z) {
            this.e = z;
            if (z) {
                this.f = SystemClock.uptimeMillis();
                d(this.d);
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            ArrayList arrayList = new ArrayList(this.c.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a((wh4) obj, uptimeMillis);
            }
        }
    }

    public final void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList(hashMap.values());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wh4 wh4Var = (wh4) obj;
            boolean z = !wh4Var.h && wh4Var.f >= 0 && uptimeMillis - wh4Var.c >= 300000;
            if (z || (wh4Var.f < 0 && uptimeMillis - wh4Var.g >= 300)) {
                a(wh4Var, uptimeMillis);
            }
            if (z) {
                ArrayList arrayList2 = this.d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    sh4 sh4Var = (sh4) obj2;
                    if (sh4Var.a().equals(wh4Var.a.a())) {
                        wh4Var.h = uptimeMillis - this.f > 15000;
                        wh4Var.f = uptimeMillis;
                        hashMap.put(sh4Var.a(), wh4Var.h ? wh4Var : new wh4(this, sh4Var, uptimeMillis));
                    }
                }
            }
        }
    }

    public final void d(ArrayList arrayList) {
        this.d = arrayList;
        if (this.e) {
            long uptimeMillis = SystemClock.uptimeMillis();
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                hashSet.add(((sh4) obj).a());
            }
            HashMap hashMap = this.c;
            for (wh4 wh4Var : hashMap.values()) {
                if (wh4Var.f >= 0 && !hashSet.contains(wh4Var.a.a())) {
                    wh4Var.a(uptimeMillis);
                    wh4Var.f = -1L;
                    wh4Var.g = uptimeMillis;
                }
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj2 = arrayList.get(i);
                i++;
                sh4 sh4Var = (sh4) obj2;
                wh4 wh4Var2 = (wh4) hashMap.get(sh4Var.a());
                if (wh4Var2 != null && !Objects.equals(wh4Var2.a.j, sh4Var.j)) {
                    a(wh4Var2, uptimeMillis);
                    wh4Var2 = null;
                }
                if (wh4Var2 == null) {
                    hashMap.put(sh4Var.a(), new wh4(this, sh4Var, uptimeMillis));
                } else {
                    if (wh4Var2.f < 0) {
                        wh4Var2.f = uptimeMillis;
                    }
                    wh4Var2.b(sh4Var, uptimeMillis);
                }
            }
        }
    }

    public final void e() {
        long uptimeMillis = SystemClock.uptimeMillis();
        HashMap hashMap = this.c;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((wh4) it.next()).a(uptimeMillis);
        }
        this.f = uptimeMillis;
        if (this.e) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                sh4 sh4Var = (sh4) obj;
                if (hashMap.get(sh4Var.a()) != null && ((wh4) hashMap.get(sh4Var.a())).h) {
                    hashMap.put(sh4Var.a(), new wh4(this, sh4Var, uptimeMillis));
                }
            }
        }
    }
}
