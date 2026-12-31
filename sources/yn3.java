// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ io3 c;

    public /* synthetic */ yn3(boolean z, io3 io3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = io3Var;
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
                io3 io3Var = this.c;
                io3[] io3VarArr = DictationAsr.a;
                if (z3 == (io3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(io3Var.o);
                    io3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((jo3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                io3 io3Var2 = this.c;
                DictationAsr.D().mkdirs();
                if (np3.d() && (e = np3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = np3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: co3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        io3[] io3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.G("silero_vad.onnx", np3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int G = DictationAsr.G(io3Var2.b(), np3.f(a, io3Var2.c), io3Var2, z4);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, G};
                boolean z5 = true;
                int i3 = 0;
                boolean z6 = false;
                while (i3 < 2) {
                    int i4 = iArr[i3];
                    boolean z7 = z5;
                    if (i4 < 0) {
                        z7 = false;
                    }
                    if (i4 > 0) {
                        z6 = true;
                    }
                    i3++;
                    z5 = z7;
                    z6 = z6;
                }
                io3Var2.m = false;
                if (z5) {
                    gg7.g1().edit().putLong("tinyasr_checked_" + io3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean N = DictationAsr.N(io3Var2);
                synchronized (io3Var2.p) {
                    if (N) {
                        Iterator it = io3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.f0((String) it.next());
                        }
                    }
                    io3Var2.p.clear();
                }
                if (!N) {
                    pm.h3(new yn3(z2 ? 1 : 0, io3Var2, z ? 1 : 0));
                } else if (z6 || io3Var2.f == 0) {
                    io3Var2.l = true;
                    DictationAsr.e.execute(new do3(io3Var2, (byte) 0));
                }
                DictationAsr.v();
                return;
        }
    }
}
