// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z89 extends wf0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ a99 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z89(a99 a99Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = a99Var;
    }

    @Override // wf0
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new y89(this, (byte) 0);
            case 1:
                return new y89(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                a99 a99Var = this.L;
                z89 z89Var = a99Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !a99Var.I) {
                    this.a.x().start();
                }
                if (a99Var.s && !a99Var.w && this.a.x() != null && this.a.x().w() && z89Var.a.x() != null && z89Var.a.x().q()) {
                    a99Var.w = true;
                    z89Var.a.x().J(0, false, true);
                    z89Var.setVisibility(0);
                    Runnable runnable = a99Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pm.h3(new nv8(this, (byte) 17));
                }
                invalidate();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.K;
        a99 a99Var = this.L;
        switch (b) {
            case 0:
                c99 c99Var = a99Var.T;
                if (!cm5.c(this, c99Var)) {
                    super.invalidate();
                    c99Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!cm5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                a99Var.T.invalidate();
                break;
        }
    }

    @Override // wf0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.K) {
            case 1:
                this.L.a();
                super.onDraw(canvas);
                break;
            case 2:
                en enVar = this.e;
                ImageReceiver imageReceiver = enVar != null ? enVar.k : this.a;
                if (imageReceiver != null && imageReceiver.x() != null) {
                    imageReceiver.x().start();
                }
                super.onDraw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        switch (this.K) {
            case 0:
                if (!cm5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!cm5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            default:
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                c99 c99Var = this.L.T;
                if (!cm5.c(this, c99Var)) {
                    super.invalidate(rect);
                    c99Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
