// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xbb {
    public final Runnable a;
    public wbb b;
    public wbb c;
    public wbb d;
    public int e;
    public float f;
    public final ArrayList g;
    public final wbb h;
    public final wbb i;
    public final float j;
    public final byte k;
    public int l;
    public final hn m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public xbb(Runnable runnable, ArrayList arrayList, wbb wbbVar, wbb wbbVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = wbbVar;
        this.i = wbbVar2;
        this.j = f;
        this.k = i;
        hn hnVar = new hn(runnable, 300L, i83.h);
        this.m = hnVar;
        hnVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = wbbVar;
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

    public final wbb d(boolean z) {
        ArrayList arrayList;
        if (z) {
            wbb wbbVar = this.i;
            if (wbbVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return wbbVar;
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
            if (i2 != this.n && ((wbb) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((wbb) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = cm.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (wbb) arrayList.get(intValue);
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
        wbb wbbVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        hn hnVar = this.m;
        hnVar.g = j;
        float U1 = (f * cm.U1(b == 3 ? 0.75f : 2.0f, 7.5f, hnVar.d(i >= b)) * this.j) + this.f;
        this.f = U1;
        wbb wbbVar2 = this.i;
        if (U1 >= 0.0f) {
            double d = U1;
            if (Math.floor(d) + 1.0d > this.e && (wbbVar = this.c) != wbbVar2) {
                this.b = wbbVar;
                wbb wbbVar3 = this.d;
                this.c = wbbVar3;
                this.d = wbbVar3 == wbbVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == wbbVar2 ? Math.min(U1, this.e + 0.5f) : U1;
    }
}
