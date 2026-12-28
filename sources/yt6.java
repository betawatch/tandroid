// default package

import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class yt6 implements Runnable {
    public final /* synthetic */ byte a;

    @Override // java.lang.Runnable
    public final void run() {
        u41 b0;
        e R;
        e k0;
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                rz4.a().b(0);
                return;
            case 1:
                try {
                    asa.o(a.b);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 2:
                yv7.e().k(yv7.s5, new Object[0]);
                return;
            case 3:
                aje.B(false);
                return;
            case 4:
                u41.Y().N(ki6.M0(2131745423, null), ki6.M0(2131751028, null)).j();
                return;
            case 5:
                u41.Y().N(ki6.M0(2131745423, null), ki6.M0(2131751028, null)).j();
                return;
            case 6:
                yv7.e().k(yv7.m4, new Object[0]);
                return;
            case 7:
                n41 t = l18.h().t(ki6.M0(2131749422, null), null);
                t.u = true;
                t.j();
                return;
            case 8:
                OpusDred.downloadEnded();
                return;
            case 9:
                p48.c();
                return;
            case 10:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 11:
                return;
            case 12:
                Drawable[] drawableArr = PhotoViewer.i9;
                return;
            case 13:
                throw null;
            case 14:
                throw null;
            case 15:
                u41.Y().N(ki6.M0(2131745423, null), ki6.M0(2131751028, null)).j();
                return;
            case 16:
                z35.c1(false, null);
                return;
            case 17:
                e T = LaunchActivity.T();
                if (T == null || (b0 = u41.b0(T)) == null) {
                    return;
                }
                n41 I = b0.I(R.raw.msg_antispam, ki6.M0(2131745784, null), ki6.M0(2131745747, null));
                I.j = 5000;
                I.j();
                return;
            case 18:
                return;
            case 19:
                oz9.m();
                return;
            case 20:
                yv7.e().k(yv7.G2, new Object[0]);
                return;
            case 21:
                return;
            case 22:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    R2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), ai0Var);
                    return;
                }
                return;
            case 23:
                fna.z();
                return;
            case 24:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (y21.b) {
                        if (file2.isDirectory()) {
                            nm.H(new File(file2, ".nomedia"));
                        }
                        if (file3.isDirectory()) {
                            nm.H(new File(file3, ".nomedia"));
                            return;
                        }
                        return;
                    }
                    if (file2.isDirectory()) {
                        new File(file2, ".nomedia").delete();
                    }
                    if (file3.isDirectory()) {
                        new File(file3, ".nomedia").delete();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    tg4.g(th, true);
                    return;
                }
            case 25:
                if (fna.a || (R = LaunchActivity.R()) == null || R.getParentActivity() == null) {
                    return;
                }
                fna.c0 = null;
                fna.z();
                xt5.z().e(new sd((byte) 10));
                fna.a = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(R.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131745400, null);
                alertDialog$Builder.a.W = ki6.M0(2131745399, null);
                alertDialog$Builder.j(ki6.M0(2131751278, null), new t6a((byte) 8));
                ze zeVar = alertDialog$Builder.a;
                zeVar.setCanceledOnTouchOutside(false);
                zeVar.show();
                return;
            case 26:
                eta.t();
                return;
            case 27:
                for (int i = 0; i < 4; i++) {
                    eta etaVar = eta.a0[i];
                    if (etaVar != null && etaVar.getUserConfig().o()) {
                        etaVar.v("sim event: " + u4.q(a.b));
                        if (etaVar.R.f()) {
                            if (etaVar.W != null) {
                                Utilities.d.a(etaVar.W);
                            }
                            etaVar.W = new zsa(etaVar, (byte) 6);
                            Utilities.d.c(etaVar.W, 5000L);
                        }
                        if (etaVar.r()) {
                            etaVar.E(5000L, "subscription_changed", false);
                        } else if (!etaVar.s()) {
                            Utilities.d.c(new zsa(etaVar, (byte) 7), 5000L);
                        }
                    }
                }
                return;
            case 28:
                return;
            default:
                e T2 = LaunchActivity.T();
                if ((T2 instanceof gff) && (k0 = ((gff) T2).k0()) != null) {
                    T2 = k0;
                }
                n41 Q = (T2 != null ? u41.b0(T2) : u41.Y()).Q(R.raw.ic_delete, 36, ki6.M0(2131750094, null));
                Q.u = true;
                Q.j();
                return;
        }
    }

    public /* synthetic */ yt6(byte b) {
        this.a = b;
    }

    public /* synthetic */ yt6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
