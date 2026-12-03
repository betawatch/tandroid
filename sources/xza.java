// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xza {
    public final Runnable a;
    public wza b;
    public wza c;
    public wza d;
    public int e;
    public float f;
    public final ArrayList g;
    public final wza h;
    public final wza i;
    public final float j;
    public final byte k;
    public int l;
    public final tm m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public xza(Runnable runnable, ArrayList arrayList, wza wzaVar, wza wzaVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = wzaVar;
        this.i = wzaVar2;
        this.j = f;
        this.k = i;
        tm tmVar = new tm(runnable, 300L, j63.h);
        this.m = tmVar;
        tmVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = wzaVar;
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

    public final wza d(boolean z) {
        ArrayList arrayList;
        if (z) {
            wza wzaVar = this.i;
            if (wzaVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return wzaVar;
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
            if (i2 != this.n && ((wza) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((wza) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = ol.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (wza) arrayList.get(intValue);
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
        wza wzaVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        tm tmVar = this.m;
        tmVar.g = j;
        float S1 = (f * ol.S1(b == 3 ? 0.75f : 2.0f, 7.5f, tmVar.d(i >= b)) * this.j) + this.f;
        this.f = S1;
        wza wzaVar2 = this.i;
        if (S1 >= 0.0f) {
            double d = S1;
            if (Math.floor(d) + 1.0d > this.e && (wzaVar = this.c) != wzaVar2) {
                this.b = wzaVar;
                wza wzaVar3 = this.d;
                this.c = wzaVar3;
                this.d = wzaVar3 == wzaVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == wzaVar2 ? Math.min(S1, this.e + 0.5f) : S1;
    }
}
