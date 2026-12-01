// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v89 extends ne0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ w89 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v89(w89 w89Var, Context context, byte b) {
        super(context);
        this.H = b;
        this.I = w89Var;
    }

    @Override // ne0
    public final ImageReceiver c() {
        switch (this.H) {
            case 0:
                return new u89(this, (byte) 0);
            case 1:
                return new u89(this, (byte) 1);
            default:
                return super.c();
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.H) {
            case 0:
                w89 w89Var = this.I;
                v89 v89Var = w89Var.b;
                super.dispatchDraw(canvas);
                if (this.a.y() != null && !w89Var.F) {
                    this.a.y().start();
                }
                if (w89Var.s && !w89Var.w && this.a.y() != null && this.a.y().v() && v89Var.a.y() != null && v89Var.a.y().p()) {
                    w89Var.w = true;
                    v89Var.a.y().I(0, false, true);
                    v89Var.setVisibility(0);
                    Runnable runnable = w89Var.Q.Q0;
                    if (runnable != null) {
                        runnable.run();
                    }
                    gl.d3(new dl8(this, (byte) 28));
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
        w89 w89Var = this.I;
        switch (b) {
            case 0:
                y89 y89Var = w89Var.Q;
                if (!sl5.c(this, y89Var)) {
                    super.invalidate();
                    y89Var.invalidate();
                    break;
                }
                break;
            case 1:
                if (!sl5.c(this)) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                w89Var.Q.invalidate();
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
                if (!sl5.c(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 1:
                if (!sl5.c(this)) {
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
                y89 y89Var = this.I.Q;
                if (!sl5.c(this, y89Var)) {
                    super.invalidate(rect);
                    y89Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }
}
