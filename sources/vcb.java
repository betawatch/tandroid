// default package

import android.graphics.Typeface;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class vcb {
    public final Runnable a;
    public ucb b;
    public ucb c;
    public ucb d;
    public int e;
    public float f;
    public final ArrayList g;
    public final ucb h;
    public final ucb i;
    public final float j;
    public final byte k;
    public int l;
    public final io m;
    public int n = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public vcb(Runnable runnable, ArrayList arrayList, ucb ucbVar, ucb ucbVar2, float f, int i) {
        this.f = 0.0f;
        this.a = runnable;
        this.g = arrayList;
        this.h = ucbVar;
        this.i = ucbVar2;
        this.j = f;
        this.k = i;
        io ioVar = new io(runnable, 300L, k93.h);
        this.m = ioVar;
        ioVar.a(true);
        this.f = -0.5f;
        this.e = 1;
        this.l = i;
        this.b = ucbVar;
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

    public final ucb d(boolean z) {
        ArrayList arrayList;
        if (z) {
            ucb ucbVar = this.i;
            if (ucbVar.b()) {
                int i = this.l;
                if (i <= 0) {
                    return ucbVar;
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
            if (i2 != this.n && ((ucb) arrayList.get(i2)).b()) {
                arrayList2.add(Integer.valueOf(i2));
            }
            i2++;
        }
        if (arrayList2.isEmpty()) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((ucb) arrayList.get(i3)).b()) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            if (arrayList2.isEmpty()) {
                return this.h;
            }
        }
        Typeface typeface = cn.a;
        int intValue = ((Integer) (arrayList2.isEmpty() ? null : arrayList2.get(Math.abs(((int) Utilities.c.nextLong()) % arrayList2.size())))).intValue();
        this.n = intValue;
        return (ucb) arrayList.get(intValue);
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
        ucb ucbVar;
        int i = this.l;
        byte b = this.k;
        if (i >= b) {
            j = 450;
        } else {
            j = b == 3 ? 4500 : 2500;
        }
        io ioVar = this.m;
        ioVar.g = j;
        float V1 = (f * cn.V1(b == 3 ? 0.75f : 2.0f, 7.5f, ioVar.e(i >= b)) * this.j) + this.f;
        this.f = V1;
        ucb ucbVar2 = this.i;
        if (V1 >= 0.0f) {
            double d = V1;
            if (Math.floor(d) + 1.0d > this.e && (ucbVar = this.c) != ucbVar2) {
                this.b = ucbVar;
                ucb ucbVar3 = this.d;
                this.c = ucbVar3;
                this.d = ucbVar3 == ucbVar2 ? null : d(z);
                this.e = ((int) Math.floor(d)) + 1;
            }
        }
        return this.c == ucbVar2 ? Math.min(V1, this.e + 0.5f) : V1;
    }
}
