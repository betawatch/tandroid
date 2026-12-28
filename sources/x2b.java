// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x2b extends AnimatorListenerAdapter {
    public final /* synthetic */ y2b a;

    public x2b(y2b y2bVar) {
        this.a = y2bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        y2b y2bVar = this.a;
        zya zyaVar = y2bVar.t0;
        y2bVar.D0 = y2bVar.C0;
        y2bVar.d(y2bVar.f0);
        tpc[] tpcVarArr = y2bVar.e;
        int i = 2 - y2bVar.C0;
        tpcVarArr[i] = (tpc) y2bVar.h0.f;
        s7b.m1(y2bVar.d[i].getImageReceiver(), tpcVarArr[2 - y2bVar.C0].document, yv7.p2);
        xpc xpcVar = (xpc) y2bVar.i0.f;
        if (xpcVar != null) {
            cn l = cn.l(b6f.w0, 7, xpcVar.document);
            l.m = true;
            l.t();
        }
        nm.r(zyaVar);
        nm.i3(zyaVar, 2500L);
    }
}
