// default package

import android.app.NotificationChannel;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class yl7 implements dye, hs5, CallAudioDevice.SamplesCallback, mn0, re, bh3, cua, dua, n48, du5, sy7 {
    public final /* synthetic */ byte a;

    public /* synthetic */ yl7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel f(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font h(Object obj) {
        return (Font) obj;
    }

    public static /* synthetic */ void i(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void j(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        pa9 x;
        if (!z || z2 || (x = imageReceiver.x()) == null) {
            return;
        }
        x.start();
    }

    @Override // n48
    public final Typeface a() {
        switch (this.a) {
            case 22:
                return nm.r1("fonts/rmedium.ttf");
            case 23:
                return nm.r1("fonts/rmediumitalic.ttf");
            case 24:
                return Typeface.create("serif", 1);
            case 25:
                return nm.r1("fonts/rcondensedbold.ttf");
            case 26:
                return nm.r1("fonts/rmono.ttf");
            default:
                return nm.r1("fonts/mw_bold.ttf");
        }
    }

    @Override // dye
    public final Object apply(Object obj) {
        dm7 dm7Var = (dm7) obj;
        dm7Var.getClass();
        j59 j59Var = a59.a;
        j59Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            j59Var.b(dm7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // sy7
    public final String b(int i) {
        return i == 0 ? ki6.M0(2131753753, null) : i == 1 ? ki6.a0("AutoLockInTime", null, 2131753752, ki6.G(1, "Minutes", new Object[0])) : i == 2 ? ki6.a0("AutoLockInTime", null, 2131753752, ki6.G(5, "Minutes", new Object[0])) : i == 3 ? ki6.a0("AutoLockInTime", null, 2131753752, ki6.G(1, "Hours", new Object[0])) : i == 4 ? ki6.a0("AutoLockInTime", null, 2131753752, ki6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // dua
    public final void c(Object obj, float f) {
        f38 f38Var = (f38) obj;
        switch (this.a) {
            case 16:
                f38Var.f = f;
                if (!f38Var.H || f38Var.J) {
                    f38Var.c.setStrokeWidth(nm.V1(f38Var.w, f38Var.x, f));
                    f38Var.f();
                }
                f38Var.invalidate();
                break;
            case 17:
            default:
                f38Var.s = f;
                f38Var.f();
                break;
            case 18:
                f38Var.n = f;
                if (!f38Var.H || f38Var.J) {
                    f38Var.f();
                }
                f38Var.invalidate();
                break;
        }
    }

    @Override // hs5
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // mn0
    public final int e(wie wieVar, boolean z) {
        boolean e = crh.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return ksg.n(f, aje.u0(aje.X5, wieVar), aje.u0(aje.Il, wieVar));
    }

    @Override // cua
    public final float get(Object obj) {
        f38 f38Var = (f38) obj;
        switch (this.a) {
            case 15:
                return f38Var.f;
            case 16:
            default:
                return f38Var.s;
            case 17:
                return f38Var.n;
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 12:
                zeVar.dismiss();
                break;
            default:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new cof());
                    break;
                }
                break;
        }
    }

    @Override // bh3
    public final void g(n59 n59Var) {
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }
}
