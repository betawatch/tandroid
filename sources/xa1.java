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
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xa1(cw2 cw2Var, String str, File file, boolean z, boolean z2) {
        this.a = (byte) 1;
        this.d = cw2Var;
        this.e = str;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        le4 le4Var;
        le4 le4Var2;
        NativeInstance nativeInstance;
        switch (this.a) {
            case 0:
                ((CameraController) this.d).lambda$stopVideoRecording$17(this.e, this.b, this.c);
                break;
            case 1:
                cw2 cw2Var = (cw2) this.d;
                String str = (String) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                ew2 ew2Var = cw2Var.b;
                ew2Var.i0 = false;
                ew2Var.j0 = str;
                if (str == null) {
                    ew2Var.j0 = "";
                }
                ew2Var.k0 = z;
                ew2Var.g(z2, true);
                break;
            case 2:
                s24 s24Var = (s24) this.d;
                boolean z3 = this.b;
                String str2 = (String) this.e;
                boolean z4 = this.c;
                sc4 sc4Var = (sc4) s24Var.e;
                if (z3) {
                    sc4Var.n.remove(str2);
                } else {
                    sc4Var.h.remove(str2);
                }
                pe peVar = ((sc4) s24Var.e).I;
                if (peVar != null) {
                    Utilities.d.b(new ms1((Object) peVar, peVar.b, (Object) str2, z3, (byte) 6));
                }
                sc4 sc4Var2 = (sc4) s24Var.e;
                if (!z4) {
                    int i = sc4Var2.r - 1;
                    sc4Var2.r = i;
                    if (i < 1 && (le4Var = (le4) sc4Var2.e.poll()) != null) {
                        ((sc4) s24Var.e).r++;
                        le4Var.c();
                        break;
                    }
                } else {
                    int i2 = sc4Var2.s - 1;
                    sc4Var2.s = i2;
                    if (i2 < 1 && (le4Var2 = (le4) sc4Var2.f.poll()) != null) {
                        ((sc4) s24Var.e).s++;
                        le4Var2.c();
                        break;
                    }
                }
                break;
            case 3:
                c cVar = (c) this.d;
                xjf xjfVar = (xjf) this.e;
                boolean z5 = this.b;
                boolean z6 = this.c;
                fcd fcdVar = (fcd) cVar.e;
                p65 p65Var = cVar.c;
                if (p65Var == null || !TextUtils.equals(p65Var.c, fcdVar.address) || !cVar.c.f(fcdVar.public_key)) {
                    cVar.H(z5, z6, false, new p((Object) cVar, (Object) xjfVar, (Object) fcdVar, (byte) 14));
                    break;
                } else {
                    xjfVar.a(null);
                    break;
                }
            case 4:
                m7g m7gVar = (m7g) this.d;
                boolean z7 = this.b;
                String str3 = (String) this.e;
                boolean z8 = this.c;
                pm.g(z7 ? str3.substring(7) : str3);
                if (!str3.startsWith("@")) {
                    if (!z8) {
                        m7gVar.p().k(false).j();
                        break;
                    } else {
                        m7gVar.p().i(md6.M0(2131749004, null)).j();
                        break;
                    }
                } else {
                    m7gVar.p().i(md6.M0(2131743016, null)).j();
                    break;
                }
            case 5:
                zp9 zp9Var = (zp9) this.d;
                NativeInstance nativeInstance2 = (NativeInstance) this.e;
                boolean z9 = this.b;
                boolean z10 = this.c;
                boolean z11 = zp9Var.w;
                if (!z11 && (nativeInstance = zp9Var.S) == nativeInstance2 && !z9 && !zp9Var.h) {
                    if (!z10) {
                        i11 i11Var = zp9Var.b0;
                        if (i11Var != null) {
                            i11Var.k();
                            zp9Var.b0 = null;
                        }
                        zp9Var.c0 = false;
                        break;
                    } else if (!z11 && nativeInstance != null && zp9Var.b0 == null) {
                        i11 i11Var2 = new i11(zp9Var.e, zp9Var.f, zp9Var.k(), zp9Var.S, new up9(zp9Var, nativeInstance));
                        zp9Var.b0 = i11Var2;
                        i11Var2.b.post(new xhf(i11Var2, a.o(), (byte) 6));
                        zp9Var.N();
                        i11 i11Var3 = zp9Var.b0;
                        Handler handler = i11Var3.b;
                        z01 z01Var = i11Var3.d;
                        Objects.requireNonNull(z01Var);
                        handler.post(new i01(z01Var, (byte) 6));
                        break;
                    }
                }
                break;
            default:
                rxf rxfVar = (rxf) this.d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.e;
                boolean z12 = this.b;
                boolean z13 = this.c;
                atomicBoolean.set(false);
                ((u38) rxfVar.c).t0(z12, z13);
                break;
        }
    }

    public /* synthetic */ xa1(Object obj, Object obj2, boolean z, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ xa1(Object obj, boolean z, String str, boolean z2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.e = str;
        this.c = z2;
    }
}
