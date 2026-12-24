// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class w5b {
    public final Runnable a;
    public v5b b;
    public v5b c;
    public v5b d;
    public int e;
    public float f;
    public final ArrayList g;
    public final v5b h;
    public final v5b i;
    public final float j;
    public final byte k;
    public int l;
    public final gn m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public w5b(Runnable runnable, ArrayList arrayList, v5b v5bVar, v5b v5bVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = v5bVar;
        this.i = v5bVar2;
        this.j = f;
        this.k = i;
        gn gnVar = new gn(runnable, 300L, a73.h);
        this.m = gnVar;
        gnVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = v5bVar;
        this.c = d(false);
        this.d = d(false);
    }

    public final void a() {
        this.h.a();
        this.i.a();
    }

    public final boolean b(float f) {
        return this.c == this.i && this.f + f >= ((float) this.e) + 0.5f;
    }

    public final boolean c() {
        return this.c == this.i && this.f >= ((float) this.e) + 0.5f;
    }

    public final v5b d(boolean z) {
        ArrayList arrayList;
        if (z) {
            v5b v5bVar = this.i;
            if (v5bVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return v5bVar;
                }
                this.l = i - 1;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList = this.g;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (i2 != this.n && ((v5b) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((v5b) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = bm.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (v5b) arrayList.get(intValue);
    }

    public final void e() {
        this.b = this.c;
        this.c = this.i;
        this.d = null;
        int i = this.e + 1;
        this.e = i;
        this.f = i + 0.5f;
    }

    public final float f(boolean z, float f) {
        long j;
        v5b v5bVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        gn gnVar = this.m;
        gnVar.g = j;
        float V1 = (f * bm.V1(b == 3 ? 0.75f : 2.0f, 7.5f, gnVar.e(i >= b)) * this.j) + this.f;
        this.f = V1;
        v5b v5bVar2 = this.i;
        if (V1 >= 0.0f) {
            double d = V1;
            if (Math.floor(d) + 1.0d > this.e && (v5bVar = this.c) != v5bVar2) {
                this.b = v5bVar;
                v5b v5bVar3 = this.d;
                this.c = v5bVar3;
                this.d = v5bVar3 == v5bVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == v5bVar2 ? Math.min(V1, this.e + 0.5f) : V1;
    }
}
