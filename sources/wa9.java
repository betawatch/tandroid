// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wa9 extends bf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ xa9 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wa9(xa9 xa9Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = xa9Var;
    }

    @Override // bf0
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new va9(this, (byte) 0);
            case 1:
                return new va9(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                xa9 xa9Var = this.I;
                wa9 wa9Var = xa9Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !xa9Var.F) {
                    this.a.y().start();
                }
                if (xa9Var.s && !xa9Var.w && this.a.y() != null && this.a.y().w() && wa9Var.a.y() != null && wa9Var.a.y().q()) {
                    xa9Var.w = true;
                    wa9Var.a.y().J(0, false, true);
                    wa9Var.setVisibility(0);
                    Runnable runnable = xa9Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pl.e3(new l79(this, (byte) 4));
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
        byte b = this.H;
        xa9 xa9Var = this.I;
        switch (b) {
            case 0:
                za9 za9Var = xa9Var.Q;
                if (!um5.c(this, za9Var)) {
                    super.invalidate();
                    za9Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!um5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                xa9Var.Q.invalidate();
                break;
        }
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                break;
            case 2:
                em emVar = this.e;
                ImageReceiver imageReceiver = emVar != null ? emVar.k : this.a;
                if (imageReceiver != null && imageReceiver.y() != null) {
                    imageReceiver.y().start();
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
        switch (this.H) {
            case 0:
                if (!um5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!um5.c(this)) {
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
        switch (this.H) {
            case 0:
                za9 za9Var = this.I.Q;
                if (!um5.c(this, za9Var)) {
                    super.invalidate(rect);
                    za9Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
