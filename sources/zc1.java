// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zc1 extends g87 {
    public final /* synthetic */ byte W;
    public final /* synthetic */ KeyEvent.Callback a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zc1(KeyEvent.Callback callback, Context context, long j, e eVar, yxb yxbVar, byte b) {
        super(context, j, 0L, eVar, yxbVar);
        this.W = b;
        this.a0 = callback;
    }

    @Override // g87
    public final void f(Canvas canvas, Rect rect, float f) {
        switch (this.W) {
            case 0:
                dd1 dd1Var = (dd1) this.a0;
                Paint paint = dd1Var.e;
                RectF rectF = dd1Var.z0;
                rectF.set(rect);
                boolean g = dd1Var.g();
                gn0 gn0Var = dd1Var.U;
                if (!g) {
                    Paint c = gn0Var.c(1.0f);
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
                    dd1Var.h(gn0Var, canvas, dd1Var.z0, f, false, -dd1Var.N.getX(), -dd1Var.N.getY(), false);
                    break;
                }
            default:
                super.f(canvas, rect, f);
                break;
        }
    }

    @Override // g87
    public final boolean h() {
        switch (this.W) {
            case 0:
                return true;
            default:
                return super.h();
        }
    }

    @Override // g87
    public final void i() {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b32) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                }
                break;
        }
    }

    @Override // g87
    public final void n(boolean z) {
        switch (this.W) {
            case 1:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b32) this.a0).p1;
                if (chatAttachAlertPhotoLayout != null) {
                    chatAttachAlertPhotoLayout.m0();
                    break;
                }
                break;
        }
    }
}
