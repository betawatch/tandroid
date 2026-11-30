// default package

import android.app.NotificationChannel;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.Font;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr7 implements fd, ce3, spa, tpa, xy7, rp5, gt7, nl0, qu7, NativeLifecycleLock.NativeDisposer, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, pv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ xr7(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel e(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* bridge */ /* synthetic */ Font g(Object obj) {
        return (Font) obj;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        return a7d.b;
    }

    @Override // xy7
    public final Typeface a() {
        switch (this.a) {
            case 12:
                return hl.o1("fonts/rmedium.ttf");
            case 13:
                return hl.o1("fonts/rmediumitalic.ttf");
            case 14:
                return Typeface.create("serif", 1);
            case 15:
                return hl.o1("fonts/rcondensedbold.ttf");
            case 16:
                return hl.o1("fonts/rmono.ttf");
            default:
                return hl.o1("fonts/mw_bold.ttf");
        }
    }

    @Override // pv4
    public final void b(Object obj, nv4 nv4Var, int[] iArr) {
        bb8 bb8Var = (bb8) obj;
        ep epVar = bb8Var.e;
        if (epVar.q(nv4Var, new xa8(bb8Var, (byte) 1)) || bb8Var.d == null) {
            byte b = bb8Var.E;
            bb8Var.d = (b == 1 || b == 2 || b == 10 || !bb8Var.F) ? (ArrayList) epVar.e : (ArrayList) epVar.d;
            FrameLayout frameLayout = bb8Var.w;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            ra9 ra9Var = bb8Var.r;
            if (ra9Var != null && ra9Var.getEmptyView() == null) {
                bb8Var.r.setEmptyView(bb8Var.x);
            }
            s20 s20Var = bb8Var.s;
            if (s20Var != null) {
                s20Var.f();
            }
            bb8Var.h = false;
        }
    }

    @Override // gt7
    public final String c(int i) {
        return i == 0 ? xd6.M0(2131753784, null) : i == 1 ? xd6.a0("AutoLockInTime", null, 2131753783, xd6.G(1, "Minutes", new Object[0])) : i == 2 ? xd6.a0("AutoLockInTime", null, 2131753783, xd6.G(5, "Minutes", new Object[0])) : i == 3 ? xd6.a0("AutoLockInTime", null, 2131753783, xd6.G(1, "Hours", new Object[0])) : i == 4 ? xd6.a0("AutoLockInTime", null, 2131753783, xd6.G(5, "Hours", new Object[0])) : "";
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Long lambda$getNativePeerConnectionFactory$13;
        lambda$getNativePeerConnectionFactory$13 = PeerConnectionFactory.lambda$getNativePeerConnectionFactory$13(j);
        return lambda$getNativePeerConnectionFactory$13;
    }

    @Override // tpa
    public final void d(Object obj, float f) {
        nx7 nx7Var = (nx7) obj;
        switch (this.a) {
            case 6:
                nx7Var.f = f;
                if (!nx7Var.E || nx7Var.G) {
                    nx7Var.c.setStrokeWidth(hl.S1(nx7Var.w, nx7Var.x, f));
                    nx7Var.f();
                }
                nx7Var.invalidate();
                break;
            case 7:
            default:
                nx7Var.s = f;
                nx7Var.f();
                break;
            case 8:
                nx7Var.n = f;
                if (!nx7Var.E || nx7Var.G) {
                    nx7Var.f();
                }
                nx7Var.invalidate();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 23:
                PeerConnection.lambda$dispose$48(j);
                break;
            default:
                PeerConnectionFactory.lambda$dispose$12(j);
                break;
        }
    }

    @Override // spa
    public final float get(Object obj) {
        nx7 nx7Var = (nx7) obj;
        switch (this.a) {
            case 5:
                return nx7Var.f;
            case 6:
            default:
                return nx7Var.s;
            case 7:
                return nx7Var.n;
        }
    }

    @Override // nl0
    public final int k(trb trbVar, boolean z) {
        Bitmap bitmap = t29.a;
        return (((int) uv6.d(zld.b[3], 255.0f, 100.0f, 0.5f)) << 24) | 16777215;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        PeerConnectionFactory.lambda$stopAecDump$11(j);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 2:
                idVar.dismiss();
                break;
            case 3:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new zuc());
                    break;
                }
                break;
            case 27:
                idVar.dismiss();
                break;
            default:
                idVar.dismiss();
                break;
        }
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        p59 y;
        if (!z || z2 || (y = imageReceiver.y()) == null) {
            return;
        }
        y.start();
    }

    @Override // ce3
    public final void i(k09 k09Var) {
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
    }
}
