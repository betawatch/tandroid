// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yu8 extends View {
    public final /* synthetic */ zu8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu8(zu8 zu8Var, Context context) {
        super(context);
        this.a = zu8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0051  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        ImageReceiver imageReceiver;
        boolean z;
        boolean z2;
        super.draw(canvas);
        zu8 zu8Var = this.a;
        mt8 mt8Var = zu8Var.w;
        ImageReceiver imageReceiver2 = zu8Var.c;
        ImageReceiver imageReceiver3 = zu8Var.d;
        if (zu8Var.s) {
            imageReceiver2.d0(tt5.b(zu8Var.r), null, ls3.f(zu8Var.r, eyb.U6, 0.5f, null), "webp", null, 1);
            if (bb7.Y3(zu8Var.r)) {
                imageReceiver = imageReceiver3;
                imageReceiver.b0(tt5.d(bb7.G1(zu8Var.r), zu8Var.r), "140_140", null, null, "tgs", null, 1);
                if (!zu8Var.e) {
                    if (zu8Var.h == 0.0f) {
                        zu8Var.h = 1.0f;
                        if (imageReceiver.y() != null) {
                            imageReceiver.y().J(0, false, false);
                        }
                    }
                    if (imageReceiver.y() != null) {
                        imageReceiver.y().start();
                    }
                    if (imageReceiver.y() != null && imageReceiver.y().w() && mt8Var.w3) {
                        bm.r(mt8Var.n3);
                        bm.g3(mt8Var.n3, 0L);
                    }
                } else if (imageReceiver.y() != null) {
                    imageReceiver.y().stop();
                }
                if (zu8Var.f) {
                    if (imageReceiver2.y() != null) {
                        imageReceiver2.y().stop();
                    }
                } else if (imageReceiver2.y() != null) {
                    imageReceiver2.y().start();
                }
                z = zu8Var.f;
                float f = zu8Var.n;
                if (z) {
                    if (f != 0.0f) {
                        zu8Var.n = f - 0.10666667f;
                        invalidate();
                    }
                } else if (f != 1.0f) {
                    zu8Var.n = f + 0.10666667f;
                    invalidate();
                }
                zu8Var.n = Utilities.i(zu8Var.n, 1.0f, 0.0f);
                z2 = zu8Var.e;
                float f2 = zu8Var.h;
                if (z2) {
                    if (f2 != 0.0f) {
                        zu8Var.h = f2 - 0.10666667f;
                        invalidate();
                    }
                } else if (f2 != 1.0f) {
                    zu8Var.h = f2 + 0.10666667f;
                    invalidate();
                }
                zu8Var.h = Utilities.i(zu8Var.h, 1.0f, 0.0f);
                float f3 = mt8Var.t3 * 0.45f;
                float f4 = 1.499267f * f3;
                float measuredWidth = getMeasuredWidth() - f4;
                float measuredHeight = (getMeasuredHeight() - f4) / 2.0f;
                float f5 = f4 - f3;
                imageReceiver2.i0((f5 - (0.02f * f4)) + measuredWidth, (f5 / 2.0f) + measuredHeight, f3, f3);
                imageReceiver2.setAlpha((zu8Var.n * 0.7f) + 0.3f);
                imageReceiver2.h(canvas, null);
                if (zu8Var.h == 0.0f) {
                    imageReceiver.i0(measuredWidth, measuredHeight, f4, f4);
                    imageReceiver.setAlpha(zu8Var.h);
                    imageReceiver.h(canvas, null);
                    return;
                }
                return;
            }
        }
        imageReceiver = imageReceiver3;
        if (!zu8Var.e) {
        }
        if (zu8Var.f) {
        }
        z = zu8Var.f;
        float f6 = zu8Var.n;
        if (z) {
        }
        zu8Var.n = Utilities.i(zu8Var.n, 1.0f, 0.0f);
        z2 = zu8Var.e;
        float f22 = zu8Var.h;
        if (z2) {
        }
        zu8Var.h = Utilities.i(zu8Var.h, 1.0f, 0.0f);
        float f32 = mt8Var.t3 * 0.45f;
        float f42 = 1.499267f * f32;
        float measuredWidth2 = getMeasuredWidth() - f42;
        float measuredHeight2 = (getMeasuredHeight() - f42) / 2.0f;
        float f52 = f42 - f32;
        imageReceiver2.i0((f52 - (0.02f * f42)) + measuredWidth2, (f52 / 2.0f) + measuredHeight2, f32, f32);
        imageReceiver2.setAlpha((zu8Var.n * 0.7f) + 0.3f);
        imageReceiver2.h(canvas, null);
        if (zu8Var.h == 0.0f) {
        }
    }
}
