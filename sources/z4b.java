// default package

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z4b extends ai9 {
    public int d1;
    public int e1;
    public int f1;
    public Bitmap g1;
    public final RLottieNative[] h1;
    public final int[] i1;
    public final int[] j1;
    public final RLottieNative[] k1;
    public final int[] l1;
    public final int[] m1;
    public boolean n1;

    public z4b(String str, int i, int i2) {
        super(str, i, i2);
        this.h1 = new RLottieNative[5];
        this.i1 = new int[5];
        this.j1 = new int[5];
        this.k1 = new RLottieNative[3];
        this.l1 = new int[3];
        this.m1 = new int[3];
    }

    public static int T(int i) {
        if (i == 0) {
            return 1;
        }
        if (i != 1) {
            return i != 2 ? 4 : 3;
        }
        return 2;
    }

    public final void S(boolean z) {
        int i = 0;
        int i2 = 0;
        while (true) {
            RLottieNative[] rLottieNativeArr = this.h1;
            if (i2 >= rLottieNativeArr.length) {
                break;
            }
            RLottieNative rLottieNative = rLottieNativeArr[i2];
            if (rLottieNative != null) {
                if (z && rLottieNative == this.o0) {
                    this.o0 = null;
                }
                this.h1[i2].d();
                this.h1[i2] = null;
            }
            i2++;
        }
        while (true) {
            RLottieNative[] rLottieNativeArr2 = this.k1;
            if (i >= rLottieNativeArr2.length) {
                return;
            }
            RLottieNative rLottieNative2 = rLottieNativeArr2[i];
            if (rLottieNative2 != null) {
                if (z && rLottieNative2 == this.W0) {
                    this.W0 = null;
                }
                this.k1[i].d();
                this.k1[i] = null;
            }
            i++;
        }
    }

    @Override // ai9, bi9
    public final int e() {
        if (this.n0) {
            return 3;
        }
        return (this.o0 == null || (this.N == 2 && this.W0 == null)) ? 2 : 1;
    }

    @Override // ai9, bi9
    public final void l() {
        if (this.Z) {
            i();
            if (this.T == null) {
                S(false);
            }
        }
        if (this.o0 == null && this.W0 == null) {
            A();
            return;
        }
        this.X = true;
        if (!r()) {
            stop();
        }
        E();
    }

    @Override // ai9, bi9
    public final int x(Bitmap bitmap, boolean z) {
        if (this.g1 == null) {
            try {
                this.g1 = Bitmap.createBitmap(this.b, this.c, Bitmap.Config.ARGB_8888);
            } catch (Throwable th) {
                pj4.g(th, true);
                return 2;
            }
        }
        int i = -1;
        if (this.N == 1) {
            int i2 = 0;
            while (true) {
                RLottieNative[] rLottieNativeArr = this.h1;
                if (i2 >= rLottieNativeArr.length) {
                    break;
                }
                i = rLottieNativeArr[i2].c(this.j1[i2], this.g1, i2 == 0);
                if (i2 != 0) {
                    int[] iArr = this.j1;
                    int i3 = iArr[i2] + 1;
                    if (i3 < this.i1[i2]) {
                        iArr[i2] = i3;
                    } else if (i2 != 4) {
                        iArr[i2] = 0;
                        this.R = false;
                        if (this.W0 != null) {
                            this.N = (byte) 2;
                        }
                    }
                }
                i2++;
            }
        } else {
            if (this.Z0) {
                int i4 = 0;
                while (true) {
                    int[] iArr2 = this.m1;
                    if (i4 >= iArr2.length) {
                        break;
                    }
                    iArr2[i4] = this.l1[i4] - 1;
                    i4++;
                }
            }
            if (this.n1) {
                int[] iArr3 = this.j1;
                int i5 = iArr3[0] + 1;
                if (i5 < this.i1[0]) {
                    iArr3[0] = i5;
                } else {
                    iArr3[0] = -1;
                }
            }
            this.h1[0].c(Math.max(this.j1[0], 0), this.g1, true);
            int i6 = 0;
            while (true) {
                RLottieNative[] rLottieNativeArr2 = this.k1;
                if (i6 >= rLottieNativeArr2.length) {
                    break;
                }
                RLottieNative rLottieNative = rLottieNativeArr2[i6];
                int i7 = this.m1[i6];
                if (i7 < 0) {
                    i7 = this.l1[i6] - 1;
                }
                rLottieNative.c(i7, this.g1, false);
                if (!this.R) {
                    int[] iArr4 = this.m1;
                    int i8 = iArr4[i6] + 1;
                    if (i8 < this.l1[i6]) {
                        iArr4[i6] = i8;
                    } else {
                        iArr4[i6] = -1;
                    }
                }
                i6++;
            }
            int c = this.h1[4].c(this.j1[4], this.g1, false);
            int[] iArr5 = this.j1;
            int i9 = iArr5[4] + 1;
            if (i9 < this.i1[4]) {
                iArr5[4] = i9;
            }
            int[] iArr6 = this.m1;
            if (iArr6[0] == -1 && iArr6[1] == -1 && iArr6[2] == -1) {
                this.R = true;
                this.Q++;
            }
            int i10 = this.d1;
            int i11 = this.f1;
            if (i10 != i11 || i11 != this.e1) {
                this.j1[0] = -1;
            } else if (this.m1[0] == this.l1[0] - 100) {
                this.n1 = true;
                if (i10 == 5) {
                    WeakReference weakReference = this.L;
                    Runnable runnable = weakReference == null ? null : (Runnable) weakReference.get();
                    if (runnable != null) {
                        cm.f3(runnable);
                    }
                }
            }
            i = c;
        }
        if (i < 0) {
            return 2;
        }
        Utilities.copyBitmaps(this.g1, bitmap);
        return 1;
    }

    @Override // ai9, bi9
    public final void y(boolean z) {
        this.m0 = false;
        this.n0 = true;
        i();
        g();
        if (this.a1 || this.X0) {
            this.Y0 = true;
        } else if (this.T != null) {
            this.Z = true;
        } else {
            S(true);
            A();
        }
    }

    @Override // ai9, bi9
    public final void d() {
    }
}
