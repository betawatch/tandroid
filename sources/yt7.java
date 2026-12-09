// default package

import android.app.NotificationChannel;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt7 implements vd, ag3, lua, mua, m38, bt5, xx7, vm0, gz7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public /* synthetic */ yt7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel c(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font g(Object obj) {
        return (Font) obj;
    }

    @Override // m38
    public final Typeface a() {
        switch (this.a) {
            case 16:
                return bm.q1("fonts/rmedium.ttf");
            case 17:
                return bm.q1("fonts/rmediumitalic.ttf");
            case 18:
                return Typeface.create("serif", 1);
            case 19:
                return bm.q1("fonts/rcondensedbold.ttf");
            case 20:
                return bm.q1("fonts/rmono.ttf");
            default:
                return bm.q1("fonts/mw_bold.ttf");
        }
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ia9 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // mua
    public final void b(Object obj, float f) {
        c28 c28Var = (c28) obj;
        switch (this.a) {
            case 10:
                c28Var.f = f;
                if (!c28Var.E || c28Var.G) {
                    c28Var.c.setStrokeWidth(bm.U1(c28Var.w, c28Var.x, f));
                    c28Var.f();
                }
                c28Var.invalidate();
                break;
            case 11:
            default:
                c28Var.s = f;
                c28Var.f();
                break;
            case 12:
                c28Var.n = f;
                if (!c28Var.E || c28Var.G) {
                    c28Var.f();
                }
                c28Var.invalidate();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // xx7
    public final String d(int i) {
        return i == 0 ? kh6.M0(2131753784, null) : i == 1 ? kh6.a0("AutoLockInTime", null, 2131753783, kh6.G(1, "Minutes", new Object[0])) : i == 2 ? kh6.a0("AutoLockInTime", null, 2131753783, kh6.G(5, "Minutes", new Object[0])) : i == 3 ? kh6.a0("AutoLockInTime", null, 2131753783, kh6.G(1, "Hours", new Object[0])) : i == 4 ? kh6.a0("AutoLockInTime", null, 2131753783, kh6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 27:
                PeerConnection.lambda$dispose$48(j);
                break;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                break;
        }
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        return sbd.b;
    }

    @Override // lua
    public final float get(Object obj) {
        c28 c28Var = (c28) obj;
        switch (this.a) {
            case 9:
                return c28Var.f;
            case 10:
            default:
                return c28Var.s;
            case 11:
                return c28Var.n;
        }
    }

    @Override // vm0
    public final int l(iwb iwbVar, boolean z) {
        Bitmap bitmap = o79.a;
        return (((int) j07.d(qqd.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 6:
                deVar.dismiss();
                break;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new ozc());
                    break;
                }
                break;
        }
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // ag3
    public final void e(g59 g59Var) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }
}
