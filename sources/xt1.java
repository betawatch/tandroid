// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xt1 implements nt8, rk1 {
    public final /* synthetic */ zw1 a;

    public /* synthetic */ xt1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override // rk1
    public final void D(boolean z) {
        dd2 dd2Var = this.a.X;
        dd2Var.e = !z;
        dd2Var.invalidate();
    }

    @Override // rk1
    public final void J(RectF rectF) {
        rectF.set(this.a.X.r.W.m);
    }

    @Override // rk1
    public final View L() {
        return this.a.X;
    }

    @Override // nt8
    public final TextureView N() {
        return this.a.R8;
    }

    @Override // nt8
    public final void i0(ug7 ug7Var) {
        zw1 zw1Var;
        if (ug7Var == null) {
            return;
        }
        if (MediaController.x().H(ug7Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.D0.getChildCount();
                zw1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (zw1Var.D0.getChildAt(i) instanceof bf2) {
                    bf2 bf2Var = (bf2) this.a.D0.getChildAt(i);
                    if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().f1() == ug7Var.f1()) {
                        gn l = bf2Var.getPhotoImage().l();
                        if (l.f0) {
                            l.stop();
                        }
                        Bitmap m = l.m();
                        if (m != null) {
                            try {
                                wt1 wt1Var = this.a.cb;
                                int width = m.getWidth();
                                int height = m.getHeight();
                                pt8 pt8Var = wt1Var.d;
                                Bitmap bitmap = pt8Var == null ? null : pt8Var.b.getBitmap(width, height);
                                new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                pj4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            zw1Var.k6(true);
            MediaController x = MediaController.x();
            zw1 zw1Var2 = this.a;
            x.o0(zw1Var2.R8, zw1Var2.P8, zw1Var2.N8, true);
        }
        this.a.D0.invalidate();
    }

    @Override // nt8
    public final void l(ug7 ug7Var) {
        zw1 zw1Var = this.a;
        zw1Var.D0.O0(true);
        zw1Var.D0.I0();
        if (MediaController.x().H(ug7Var)) {
            zw1Var.p1.removeView(zw1Var.N8);
            zw1Var.N8 = null;
            zw1Var.R8 = null;
            zw1Var.P8 = null;
        }
        for (int i = 0; i < zw1Var.D0.getChildCount(); i++) {
            if (zw1Var.D0.getChildAt(i) instanceof bf2) {
                bf2 bf2Var = (bf2) zw1Var.D0.getChildAt(i);
                if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().f1() == ug7Var.f1()) {
                    bf2Var.getPhotoImage().u0(false, true);
                }
            }
        }
    }
}
