// default package

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym b;

    public /* synthetic */ wm(ym ymVar, byte b) {
        this.a = b;
        this.b = ymVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr;
        boolean z;
        Object[] objArr2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                this.b.i();
                return;
            case 1:
                ym ymVar = this.b;
                if (ymVar.E0 != null) {
                    il0.d();
                    ymVar.E0 = null;
                }
                ymVar.D0 = false;
                ymVar.k();
                ymVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                ym ymVar2 = this.b;
                ymVar2.k();
                ymVar2.e = null;
                if (ymVar2.N >= 0 && ymVar2.M == -1) {
                    ymVar2.N = -1L;
                }
                ymVar2.x(false);
                ymVar2.t();
                return;
            case 5:
                ym ymVar3 = this.b;
                if (ymVar3.d0 || ymVar3.x || ymVar3.D0 || ymVar3.E0 != null) {
                    return;
                }
                ymVar3.h0 = System.currentTimeMillis();
                if (d99.U0 == null) {
                    d99.k();
                }
                ymVar3.D0 = true;
                ymVar3.e = null;
                il0.A++;
                br3 br3Var = d99.U0;
                wm wmVar = new wm(ymVar3, (byte) 9);
                ymVar3.E0 = wmVar;
                br3Var.postRunnable(wmVar);
                return;
            case 6:
                ym ymVar4 = this.b;
                ymVar4.k();
                if (ymVar4.v0 != null && ymVar4.O) {
                    df4.H(ymVar4.K).b0(ymVar4.v0.c, false, false);
                }
                int i = ymVar4.P;
                if (i <= 0) {
                    ymVar4.O = true;
                } else {
                    ymVar4.P = i - 1;
                }
                if (ymVar4.G) {
                    ymVar4.G = false;
                } else {
                    ymVar4.F = true;
                }
                ymVar4.e = null;
                if (ymVar4.N >= 0) {
                    ymVar4.r = ymVar4.w;
                    ymVar4.s = null;
                } else if (!ymVar4.b) {
                    ymVar4.r = ymVar4.w;
                } else if (ymVar4.r == null) {
                    vm vmVar = ymVar4.s;
                    if (vmVar == null) {
                        ymVar4.r = ymVar4.w;
                    } else {
                        ymVar4.r = vmVar;
                        ymVar4.s = ymVar4.w;
                    }
                } else {
                    ymVar4.s = ymVar4.w;
                }
                ymVar4.w = null;
                if (ymVar4.Q) {
                    ymVar4.Q = false;
                    ymVar4.z0++;
                    ymVar4.j();
                }
                if (ymVar4.d[3] < ymVar4.c) {
                    float f = ymVar4.h0;
                    ymVar4.c = f > 0.0f ? (int) (f * 1000.0f) : 0;
                }
                if (ymVar4.N >= 0 && ymVar4.M == -1) {
                    ymVar4.N = -1L;
                }
                ymVar4.c = ymVar4.d[3];
                Iterator it = ymVar4.t0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!ymVar4.c0 && ymVar4.E) || (ymVar4.n == null && ymVar4.r != null)) {
                    ymVar4.t();
                }
                ymVar4.x(false);
                return;
            case 7:
                ym ymVar5 = this.b;
                if (ymVar5.d0) {
                    ul.e3(ymVar5.G0);
                    return;
                }
                if (!ymVar5.y && ymVar5.e0 == null) {
                    ymVar5.e0 = AnimatedFileNative.a(ymVar5.H.getAbsolutePath(), ymVar5.d, ymVar5.K, ymVar5.I, ymVar5.v0, false);
                    ymVar5.f0 = ymVar5.e0 == null && (!ymVar5.o0 || ymVar5.H0 > 15);
                    if (ymVar5.e0 != null) {
                        int[] iArr = ymVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            ymVar5.e0.f();
                            ymVar5.e0 = null;
                        }
                    }
                    ymVar5.d();
                    ymVar5.E();
                    if (ymVar5.o0 && ymVar5.e0 == null) {
                        int i2 = ymVar5.H0;
                        ymVar5.H0 = i2 + 1;
                        if (i2 <= 15) {
                            z = false;
                            ymVar5.y = z;
                            ul.e3(new wm(ymVar5, objArr2 == true ? 1 : 0));
                        }
                    }
                    z = true;
                    ymVar5.y = z;
                    ul.e3(new wm(ymVar5, objArr2 == true ? 1 : 0));
                }
                try {
                } catch (Throwable th) {
                    if4.g(th, true);
                }
                if (ymVar5.A0 != null) {
                    if (ymVar5.w == null) {
                        if (ymVar5.h.isEmpty()) {
                            ymVar5.w = new vm(Bitmap.createBitmap(ymVar5.k0, ymVar5.j0, Bitmap.Config.ARGB_8888));
                        } else {
                            ymVar5.w = (vm) ymVar5.h.remove(0);
                        }
                    }
                    if (ymVar5.B0 == null) {
                        ymVar5.B0 = new j40();
                    }
                    System.currentTimeMillis();
                    j40 j40Var = ymVar5.B0;
                    int i3 = j40Var.a;
                    il0 il0Var = ymVar5.A0;
                    int g = il0Var.g(il0Var.i, ymVar5.w.b);
                    j40Var.a = il0Var.i;
                    if (il0Var.q && !il0Var.e.isEmpty()) {
                        int i4 = il0Var.i + 1;
                        il0Var.i = i4;
                        if (i4 >= il0Var.e.size()) {
                            il0Var.i = 0;
                        }
                    }
                    if (g != -1 && ymVar5.B0.a < i3) {
                        ymVar5.Q = true;
                    }
                    int[] iArr2 = ymVar5.d;
                    vm vmVar2 = ymVar5.w;
                    int max = ymVar5.B0.a * Math.max(16, iArr2[4] / Math.max(1, ymVar5.A0.e.size()));
                    vmVar2.e = max;
                    iArr2[3] = max;
                    ymVar5.w.f = false;
                    if (ymVar5.A0.h()) {
                        ul.e3(ymVar5.F0);
                    }
                    if (g == -1) {
                        ul.e3(ymVar5.C0);
                        return;
                    } else {
                        ul.e3(ymVar5.G0);
                        return;
                    }
                }
                if (ymVar5.e0 == null) {
                    int[] iArr3 = ymVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        ul.e3(ymVar5.C0);
                        return;
                    }
                }
                if (ymVar5.w == null) {
                    int[] iArr4 = ymVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        try {
                            if (ymVar5.h.isEmpty()) {
                                float f2 = ymVar5.d[0];
                                float f3 = ymVar5.n0;
                                ymVar5.w = new vm(Bitmap.createBitmap((int) (f2 * f3), (int) (r0[1] * f3), Bitmap.Config.ARGB_8888));
                            } else {
                                ymVar5.w = (vm) ymVar5.h.remove(0);
                            }
                        } catch (Throwable th2) {
                            if4.g(th2, true);
                        }
                    }
                }
                if (ymVar5.M >= 0) {
                    ymVar5.d[3] = (int) ymVar5.M;
                    long j = ymVar5.M;
                    synchronized (ymVar5.R) {
                        try {
                            ymVar5.M = -1L;
                        } finally {
                        }
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = ymVar5.v0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    ymVar5.e0.g(j, true);
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (ymVar5.w != null) {
                    System.currentTimeMillis();
                    if (ymVar5.e0.c(ymVar5.w.b, false, ymVar5.h0, ymVar5.i0, ymVar5.l0) == 0) {
                        ul.e3(ymVar5.C0);
                        return;
                    }
                    if (!ymVar5.f) {
                        ymVar5.f = ymVar5.e0.a[7] == 1;
                    }
                    int i5 = ymVar5.d[3];
                    if (i5 < ymVar5.c) {
                        ymVar5.Q = true;
                    }
                    if (objArr != false) {
                        ymVar5.c = i5;
                    }
                    vm vmVar3 = ymVar5.w;
                    vmVar3.e = i5;
                    vmVar3.f = ymVar5.e0.a[6] == 1;
                }
                ul.e3(ymVar5.G0);
                return;
            case 8:
                ym ymVar6 = this.b;
                qf9 qf9Var = ymVar6.t0;
                Iterator it2 = qf9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = ymVar6.s0;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if ((qf9Var.isEmpty() || ymVar6.S) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                ym ymVar7 = this.b;
                try {
                    ymVar7.A0.c();
                } catch (Throwable th3) {
                    if4.g(th3, true);
                }
                ul.e3(new wm(ymVar7, b));
                return;
        }
    }

    private final void a() {
    }
}
