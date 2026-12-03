// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yza {
    public final Runnable a;
    public xza b;
    public xza c;
    public xza d;
    public int e;
    public float f;
    public final ArrayList g;
    public final xza h;
    public final xza i;
    public final float j;
    public final byte k;
    public int l;
    public final um m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public yza(Runnable runnable, ArrayList arrayList, xza xzaVar, xza xzaVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = xzaVar;
        this.i = xzaVar2;
        this.j = f;
        this.k = i;
        um umVar = new um(runnable, 300L, k63.h);
        this.m = umVar;
        umVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = xzaVar;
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

    public final xza d(boolean z) {
        ArrayList arrayList;
        if (z) {
            xza xzaVar = this.i;
            if (xzaVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return xzaVar;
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
            if (i2 != this.n && ((xza) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((xza) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = pl.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (xza) arrayList.get(intValue);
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
        xza xzaVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        um umVar = this.m;
        umVar.g = j;
        float T1 = (f * pl.T1(b == 3 ? 0.75f : 2.0f, 7.5f, umVar.d(i >= b)) * this.j) + this.f;
        this.f = T1;
        xza xzaVar2 = this.i;
        if (T1 >= 0.0f) {
            double d = T1;
            if (Math.floor(d) + 1.0d > this.e && (xzaVar = this.c) != xzaVar2) {
                this.b = xzaVar;
                xza xzaVar3 = this.d;
                this.c = xzaVar3;
                this.d = xzaVar3 == xzaVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == xzaVar2 ? Math.min(T1, this.e + 0.5f) : T1;
    }
}
