// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wc1 extends u77 {
    public final /* synthetic */ byte W;
    public final /* synthetic */ KeyEvent.Callback a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc1(KeyEvent.Callback callback, Context context, long j, e eVar, iwb iwbVar, byte b) {
        super(context, j, 0L, eVar, iwbVar);
        this.W = b;
        this.a0 = callback;
    }

    @Override // u77
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.W) {
            case 0:
                ad1 ad1Var = (ad1) this.a0;
                Paint paint = ad1Var.e;
                RectF rectF = ad1Var.z0;
                rectF.set(rect);
                boolean g = ad1Var.g();
                fn0 fn0Var = ad1Var.U;
                if (!g) {
                    Paint c = fn0Var.c(1.0f);
                    if (c != null) {
                        canvas.drawRoundRect(rectF, f, f, c);
                        paint.setAlpha(80);
                        canvas.drawRoundRect(rectF, f, f, paint);
                        break;
                    } else {
                        paint.setAlpha(128);
                        canvas.drawRoundRect(rectF, f, f, paint);
                        break;
                    }
                } else {
                    ad1Var.h(fn0Var, canvas, ad1Var.z0, f, false, -ad1Var.N.getX(), -ad1Var.N.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // u77
    public final boolean h() {
        switch (this.W) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // u77
    public final void i() {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((f32) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                    break;
                }
                break;
        }
    }

    @Override // u77
    public final void n(boolean z) {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((f32) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.k0();
                    break;
                }
                break;
        }
    }
}
