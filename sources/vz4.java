// default package

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vz4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final b27 f = new b27((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static ci9 c(RecyclerView recyclerView, int i, long j) {
        int P = recyclerView.e.P();
        for (int i2 = 0; i2 < P; i2++) {
            ci9 X = RecyclerView.X(recyclerView.e.O(i2));
            if (X.c == i && !X.h()) {
                return null;
            }
        }
        jj2 jj2Var = recyclerView.b;
        try {
            recyclerView.m0();
            ci9 k = jj2Var.k(i, j);
            if (k != null) {
                if (!k.g() || k.h()) {
                    jj2Var.a(k, false);
                } else {
                    jj2Var.h(k.a);
                }
            }
            return k;
        } catch (Exception e2) {
            ug4.g(e2, true);
            nm.h3(new al4(recyclerView, (byte) 22));
            return null;
        } finally {
            recyclerView.n0(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.K && this.b == 0) {
            this.b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        cp cpVar = recyclerView.x0;
        cpVar.c = i;
        cpVar.d = i2;
    }

    public final void b(long j) {
        uz4 uz4Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        uz4 uz4Var2;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            cp cpVar = recyclerView3.x0;
            if (windowVisibility == 0) {
                cpVar.c(recyclerView3, false);
                i += cpVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                cp cpVar2 = recyclerView4.x0;
                int abs = Math.abs(cpVar2.d) + Math.abs(cpVar2.c);
                for (int i5 = 0; i5 < (cpVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        uz4Var2 = new uz4();
                        arrayList.add(uz4Var2);
                    } else {
                        uz4Var2 = (uz4) arrayList.get(i3);
                    }
                    int[] iArr = cpVar2.b;
                    int i6 = iArr[i5 + 1];
                    uz4Var2.a = i6 <= abs;
                    uz4Var2.b = abs;
                    uz4Var2.c = i6;
                    uz4Var2.d = recyclerView4;
                    uz4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (uz4Var = (uz4) arrayList.get(i7)).d) != null; i7++) {
            ci9 c = c(recyclerView, uz4Var.e, uz4Var.a ? Long.MAX_VALUE : j);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.U && recyclerView2.e.P() != 0) {
                    recyclerView2.u0();
                }
                cp cpVar3 = recyclerView2.x0;
                cpVar3.c(recyclerView2, true);
                if (cpVar3.e != 0) {
                    try {
                        int i8 = tze.a;
                        Trace.beginSection("RV Nested Prefetch");
                        zh9 zh9Var = recyclerView2.y0;
                        gh9 gh9Var = recyclerView2.x;
                        zh9Var.d = (byte) 1;
                        zh9Var.e = gh9Var.b();
                        zh9Var.g = false;
                        zh9Var.h = false;
                        zh9Var.i = false;
                        for (int i9 = 0; i9 < (cpVar3.e << 1); i9 += 2) {
                            c(recyclerView2, cpVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = tze.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            uz4Var.a = false;
            uz4Var.b = 0;
            uz4Var.c = 0;
            uz4Var.d = null;
            uz4Var.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = tze.a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(j) + this.c);
                }
            }
            this.b = 0L;
            Trace.endSection();
        } catch (Throwable th) {
            this.b = 0L;
            int i3 = tze.a;
            Trace.endSection();
            throw th;
        }
    }
}
