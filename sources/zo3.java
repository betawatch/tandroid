// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ hp3 c;

    public /* synthetic */ zo3(boolean z, hp3 hp3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = hp3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        CountDownLatch e;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                boolean z3 = this.b;
                hp3 hp3Var = this.c;
                hp3[] hp3VarArr = DictationAsr.a;
                if (z3 == (hp3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(hp3Var.o);
                    hp3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((ip3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                hp3 hp3Var2 = this.c;
                DictationAsr.t().mkdirs();
                if (lq3.d() && (e = lq3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = lq3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: fp3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        hp3[] hp3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.w("silero_vad.onnx", lq3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int w = DictationAsr.w(hp3Var2.b(), lq3.f(a, hp3Var2.c), hp3Var2, z4);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, w};
                int i3 = 0;
                boolean z5 = false;
                boolean z6 = true;
                while (i3 < 2) {
                    int i4 = iArr[i3];
                    boolean z7 = z6;
                    if (i4 < 0) {
                        z7 = false;
                    }
                    if (i4 > 0) {
                        z5 = true;
                    }
                    i3++;
                    z6 = z7;
                    z5 = z5;
                }
                hp3Var2.m = false;
                if (z6) {
                    ij7.e1().edit().putLong("tinyasr_checked_" + hp3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean B = DictationAsr.B(hp3Var2);
                synchronized (hp3Var2.p) {
                    if (B) {
                        Iterator it = hp3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.S((String) it.next());
                        }
                    }
                    hp3Var2.p.clear();
                }
                if (!B) {
                    bm.f3(new zo3(z2 ? 1 : 0, hp3Var2, z ? 1 : 0));
                } else if (z5 || hp3Var2.f == 0) {
                    hp3Var2.l = true;
                    DictationAsr.e.execute(new dp3(hp3Var2, (byte) 1));
                }
                DictationAsr.p();
                return;
        }
    }
}
