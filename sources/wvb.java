// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wvb extends yc2 {
    public final GestureDetector Md;
    public final kl Nd;
    public final kl Od;
    public final /* synthetic */ int Pd;
    public final /* synthetic */ xvb Qd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wvb(xvb xvbVar, Context context, int i, atb atbVar, Context context2, int i2) {
        super(context, i, false, null, atbVar);
        this.Qd = xvbVar;
        this.Pd = i2;
        this.Md = new GestureDetector(context2, new cn3(this, (byte) 2));
        q53 q53Var = q53.g;
        this.Nd = new kl(this, 180L, q53Var, 0);
        this.Od = new kl(this, 180L, q53Var, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        int v02;
        z77 messageObject = getMessageObject();
        kl klVar = this.Od;
        kl klVar2 = this.Nd;
        bc0 bc0Var = this.B7;
        if (messageObject == null || getMessageObject().e1 < 0) {
            klVar2.a(bc0Var.b(), false);
            boolean z = bc0Var.g;
            int i = bc0Var.e;
            if (z) {
                ctb i2 = etb.I.i(false);
                i = etb.B(etb.I, i2 != null ? i2.c : 0, i);
            }
            klVar.a(i, false);
        } else {
            int i3 = getMessageObject().e1;
            if (i3 >= 14) {
                wf7 wf7Var = fg7.s1(dgc.t0).F3;
                vf7 d = wf7Var != null ? wf7Var.d(i3) : null;
                if (d != null) {
                    int f = d.f();
                    v0 = etb.v0(etb.p8[bc0.e(f)], this.dc);
                    v02 = etb.v0(etb.q8[bc0.e(f)], this.dc);
                } else {
                    long j = i3;
                    v0 = etb.v0(etb.p8[bc0.d(j)], this.dc);
                    v02 = etb.v0(etb.q8[bc0.d(j)], this.dc);
                }
            } else {
                long j2 = i3;
                v0 = etb.v0(etb.p8[bc0.d(j2)], this.dc);
                v02 = etb.v0(etb.q8[bc0.d(j2)], this.dc);
            }
            bc0Var.h(klVar2.a(v0, false), klVar.a(v02, false));
        }
        if (getAvatarImage() != null && getAvatarImage().O0 != 0.0f) {
            getAvatarImage().i0(getAvatarImage().L0, (getMeasuredHeight() - getAvatarImage().O0) - gl.M(4.0f), getAvatarImage().N0, getAvatarImage().O0);
            getAvatarImage().q0((int) (getAvatarImage().O0 / 2.0f));
            getAvatarImage().h(canvas, null);
        } else if (this.Pd == 2) {
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    @Override // yc2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.Qd.a()) {
            return super.onTouchEvent(motionEvent);
        }
        this.Md.onTouchEvent(motionEvent);
        return true;
    }
}
