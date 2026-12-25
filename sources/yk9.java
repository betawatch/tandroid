// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yk9 extends yg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ zk9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yk9(zk9 zk9Var, Context context, byte b) {
        super(context);
        this.K = b;
        this.L = zk9Var;
    }

    @Override // yg0
    public final ImageReceiver d() {
        switch (this.K) {
            case 0:
                return new xk9(this, (byte) 0);
            case 1:
                return new xk9(this, (byte) 1);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.K) {
            case 0:
                zk9 zk9Var = this.L;
                yk9 yk9Var = zk9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.x() != null && !zk9Var.I) {
                    this.a.x().start();
                }
                if (zk9Var.s && !zk9Var.w && this.a.x() != null && this.a.x().w() && yk9Var.a.x() != null && yk9Var.a.x().q()) {
                    zk9Var.w = true;
                    yk9Var.a.x().J(0, false, true);
                    yk9Var.setVisibility(0);
                    Runnable runnable = zk9Var.T.T0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    cn.g3(new s69(this, (byte) 17));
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
        zk9 zk9Var = this.L;
        switch (b) {
            case 0:
                bl9 bl9Var = zk9Var.T;
                if (!yu5.c(this, bl9Var)) {
                    super.invalidate();
                    bl9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!yu5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                zk9Var.T.invalidate();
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
                if (!yu5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!yu5.c(this)) {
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
                bl9 bl9Var = this.L.T;
                if (!yu5.c(this, bl9Var)) {
                    super.invalidate(rect);
                    bl9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
