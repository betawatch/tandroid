// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class x89 extends ne0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ y89 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x89(y89 y89Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = y89Var;
    }

    @Override // ne0
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new w89(this, (byte) 0);
            case 1:
                return new w89(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                y89 y89Var = this.I;
                x89 x89Var = y89Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !y89Var.F) {
                    this.a.y().start();
                }
                if (y89Var.s && !y89Var.w && this.a.y() != null && this.a.y().v() && x89Var.a.y() != null && x89Var.a.y().p()) {
                    y89Var.w = true;
                    byte b = 0;
                    x89Var.a.y().I(0, false, true);
                    x89Var.setVisibility(0);
                    Runnable runnable = y89Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    gl.d3(new v89(this, b));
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
        y89 y89Var = this.I;
        switch (b) {
            case 0:
                a99 a99Var = y89Var.Q;
                if (!rl5.c(this, a99Var)) {
                    super.invalidate();
                    a99Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!rl5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                y89Var.Q.invalidate();
                break;
        }
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.H) {
            case 1:
                this.I.a();
                super.onDraw(canvas);
                break;
            case 2:
                vl vlVar = this.e;
                ImageReceiver imageReceiver = vlVar != null ? vlVar.k : this.a;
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
                if (!rl5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!rl5.c(this)) {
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
                a99 a99Var = this.I.Q;
                if (!rl5.c(this, a99Var)) {
                    super.invalidate(rect);
                    a99Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
