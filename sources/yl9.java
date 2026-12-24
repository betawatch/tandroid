// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yl9 extends yg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ zl9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yl9(zl9 zl9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = zl9Var;
    }

    @Override // yg0
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new xl9(this, (byte) 0);
            case 1:
                return new xl9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                zl9 zl9Var = this.L;
                yl9 yl9Var = zl9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !zl9Var.I) {
                    this.a.x().start();
                }
                if (zl9Var.s && !zl9Var.w && this.a.x() != null && this.a.x().w() && yl9Var.a.x() != null && yl9Var.a.x().q()) {
                    zl9Var.w = true;
                    yl9Var.a.x().J(0, false, true);
                    yl9Var.setVisibility(0);
                    Runnable runnable = zl9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    cn.g3(new h99(this, (byte) 15));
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
        zl9 zl9Var = this.L;
        switch (b) {
            case 0:
                bm9 bm9Var = zl9Var.T;
                if (!cv5.c(this, bm9Var)) {
                    super.invalidate();
                    bm9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!cv5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                zl9Var.T.invalidate();
                break;
        }
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.K) {
            case 1:
                this.L.a();
                super.onDraw(canvas);
                break;
            case 2:
                rn rnVar = this.e;
                ImageReceiver imageReceiver = rnVar != null ? rnVar.k : this.a;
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
                if (!cv5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!cv5.c(this)) {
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
                bm9 bm9Var = this.L.T;
                if (!cv5.c(this, bm9Var)) {
                    super.invalidate(rect);
                    bm9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
