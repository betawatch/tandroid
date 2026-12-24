// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wc1 extends l97 {
    public final /* synthetic */ byte W;
    public final /* synthetic */ KeyEvent.Callback a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc1(KeyEvent.Callback callback, Context context, long j, e eVar, k0c k0cVar, byte b) {
        super(context, j, 0L, eVar, k0cVar);
        this.W = b;
        this.a0 = callback;
    }

    @Override // l97
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.W) {
            case 0:
                ad1 ad1Var = (ad1) this.a0;
                Paint paint = ad1Var.e;
                RectF rectF = ad1Var.z0;
                rectF.set(rect);
                boolean g = ad1Var.g();
                en0 en0Var = ad1Var.U;
                if (!g) {
                    Paint c = en0Var.c(1.0f);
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
                    ad1Var.h(en0Var, canvas, ad1Var.z0, f, false, -ad1Var.N.getX(), -ad1Var.N.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // l97
    public final boolean h() {
        switch (this.W) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // l97
    public final void i() {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u22) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    break;
                }
                break;
        }
    }

    @Override // l97
    public final void n(boolean z) {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u22) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.l0();
                    break;
                }
                break;
        }
    }
}
