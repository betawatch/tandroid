// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.SurfaceView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class znb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qob b;

    public /* synthetic */ znb(qob qobVar, byte b) {
        this.a = b;
        this.b = qobVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        vg8 x;
        hd9 hd9Var;
        byte b = this.a;
        qob qobVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nob nobVar = qobVar.t0;
                fob fobVar = qobVar.w;
                if (fobVar != null) {
                    fobVar.a(true);
                }
                qobVar.l();
                qobVar.J0.e();
                lp9 lp9Var = qobVar.u1;
                if (lp9Var != null) {
                    lp9Var.b();
                    bm.F2(qobVar.u1);
                    qobVar.u1 = null;
                }
                ImageReceiver imageReceiver = nobVar.b;
                if (imageReceiver != null) {
                    imageReceiver.t0(true, true);
                    nobVar.b = null;
                }
                ImageReceiver imageReceiver2 = nobVar.c;
                if (imageReceiver2 != null) {
                    imageReceiver2.setAlpha(1.0f);
                    nobVar.c.t0(true, true);
                }
                if (nobVar.d != null && (x = qobVar.x()) != null && (hd9Var = x.P0.d) != null) {
                    hd9 hd9Var2 = nobVar.d;
                    hd9Var2.getClass();
                    hd9Var2.c = hd9Var.c;
                    hd9Var2.f = hd9Var.f;
                    hd9Var2.b = hd9Var.b;
                    hd9Var2.a = System.currentTimeMillis();
                    hd9Var2.c();
                }
                k40 k40Var = qobVar.G0;
                if (k40Var != null) {
                    k40Var.m();
                }
                SurfaceView surfaceView = qobVar.D0;
                if (surfaceView != null) {
                    surfaceView.setVisibility(4);
                }
                qobVar.M();
                try {
                    bm.g3(new mcb((Object) this, (byte) 22));
                } catch (Exception unused) {
                }
                qobVar.n0 = false;
                qobVar.d = false;
                fg8 fg8Var = qobVar.o1;
                if (fg8Var != null) {
                    fg8Var.run();
                    qobVar.o1 = null;
                    break;
                }
                break;
            case 1:
                qobVar.I = null;
                qobVar.a0 = 0.0f;
                qobVar.e0 = 0.0f;
                gob gobVar = qobVar.o0;
                vg8 currentPeerView = gobVar != null ? gobVar.getCurrentPeerView() : null;
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    break;
                }
                break;
            default:
                nob nobVar2 = qobVar.t0;
                qobVar.V = 1.0f;
                qobVar.l();
                qob.x1 = false;
                fob fobVar2 = qobVar.w;
                if (fobVar2 != null) {
                    fobVar2.a(true);
                }
                eob eobVar = qobVar.s;
                if (eobVar != null) {
                    eobVar.invalidate();
                }
                ImageReceiver imageReceiver3 = nobVar2.b;
                if (imageReceiver3 != null && !qobVar.d) {
                    imageReceiver3.t0(true, true);
                    nobVar2.b = null;
                }
                ImageReceiver imageReceiver4 = nobVar2.c;
                if (imageReceiver4 != null && !qobVar.d) {
                    imageReceiver4.setAlpha(1.0f);
                    nobVar2.c.t0(true, true);
                    nobVar2.c = null;
                }
                vg8 x2 = qobVar.x();
                if (x2 != null) {
                    x2.W0(false);
                }
                eh6 eh6Var = qobVar.B0;
                if (eh6Var != null) {
                    eh6Var.F((1.0f - qobVar.W) * qobVar.V);
                }
                if (qobVar.w1) {
                    qobVar.w1 = false;
                    qobVar.m();
                    bm.h3(new fg8(qobVar, b2), 30L);
                } else if (!hqa.S) {
                    if (qobVar.u1 == null && qobVar.w != null) {
                        lp9 lp9Var2 = new lp9(qobVar.w.getContext(), qobVar.s);
                        qobVar.u1 = lp9Var2;
                        lp9Var2.setAlpha(0.0f);
                        qobVar.w.addView(qobVar.u1);
                    }
                    lp9 lp9Var3 = qobVar.u1;
                    if (lp9Var3 != null) {
                        lp9Var3.setOnClickListener(new wsa(this, (byte) 21));
                        qobVar.u1.animate().alpha(1.0f).setDuration(150L).setListener(new job(this, b2)).start();
                    }
                    hqa.H(true);
                }
                qobVar.U();
                qobVar.J0.e();
                break;
        }
    }
}
