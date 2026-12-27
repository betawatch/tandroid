// default package

import android.os.Handler;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yc1(i13 i13Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = i13Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zl4 zl4Var;
        zl4 zl4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                i13 i13Var = (i13) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                k13 k13Var = i13Var.b;
                k13Var.i0 = false;
                k13Var.j0 = str;
                if (str == null) {
                    k13Var.j0 = "";
                }
                k13Var.k0 = z;
                k13Var.f(z2, true);
                break;
            case 2:
                dk4 dk4Var = (dk4) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                gk4 gk4Var = dk4Var.d;
                if (z3) {
                    gk4Var.n.remove(str2);
                } else {
                    gk4Var.h.remove(str2);
                }
                vy5 vy5Var = dk4Var.d.I;
                if (vy5Var != null) {
                    Utilities.d.b(new ev1((Object) vy5Var, vy5Var.a, (Object) str2, z3, (byte) 6));
                }
                gk4 gk4Var2 = dk4Var.d;
                if (!z4) {
                    int i = gk4Var2.r - 1;
                    gk4Var2.r = i;
                    if (i < 1 && (zl4Var = (zl4) gk4Var2.e.poll()) != null) {
                        dk4Var.d.r++;
                        zl4Var.c();
                        break;
                    }
                } else {
                    int i2 = gk4Var2.s - 1;
                    gk4Var2.s = i2;
                    if (i2 < 1 && (zl4Var2 = (zl4) gk4Var2.f.poll()) != null) {
                        dk4Var.d.s++;
                        zl4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                ege egeVar = (ege) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                ff5 ff5Var = cVar.c;
                if (ff5Var == null || !TextUtils.equals(ff5Var.c, tL_walletState.address) || !cVar.c.f(tL_walletState.public_key)) {
                    cVar.H(z5, z6, false, new o((Object) cVar, (Object) egeVar, (Object) tL_walletState, (byte) 14));
                    break;
                } else {
                    egeVar.a(null);
                    break;
                }
                break;
            case 4:
                y08 y08Var = (y08) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                k08 k08Var = y08Var.a;
                an.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        w51.b0(k08Var).k(false).j();
                        break;
                    } else {
                        w51.b0(k08Var).i(oo6.M0(2131749004, null)).j();
                        break;
                    }
                } else {
                    w51.b0(k08Var).i(oo6.M0(2131743114, null)).j();
                    break;
                }
            case 5:
                y6a y6aVar = (y6a) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = y6aVar.w;
                if (!z11 && (nativeInstance = y6aVar.S) == nativeInstance2 && !z9 && !y6aVar.h) {
                    if (!z10) {
                        y21 y21Var = y6aVar.b0;
                        if (y21Var != null) {
                            y21Var.k();
                            y6aVar.b0 = null;
                        }
                        y6aVar.c0 = false;
                        break;
                    } else if (!z11 && nativeInstance != null && y6aVar.b0 == null) {
                        y21 y21Var2 = new y21(y6aVar.e, y6aVar.f, y6aVar.k(), y6aVar.S, new s6a(y6aVar, nativeInstance));
                        y6aVar.b0 = y21Var2;
                        y21Var2.b.post(new zde((byte) 6, y21Var2, a.o()));
                        y6aVar.N();
                        y21 y21Var3 = y6aVar.b0;
                        Handler handler = y21Var3.b;
                        p21 p21Var = y21Var3.d;
                        Objects.requireNonNull(p21Var);
                        handler.post(new y11(p21Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                vte vteVar = (vte) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((y4b) vteVar.c).f(z12, z13);
                break;
        }
    }

    public /* synthetic */ yc1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ yc1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
