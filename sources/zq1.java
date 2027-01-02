// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.TextureView;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zq1 implements q7, pg8, ft1 {
    public final /* synthetic */ ku1 a;

    public /* synthetic */ zq1(ku1 ku1Var) {
        this.a = ku1Var;
    }

    @Override // pg8
    public final void d(n57 n57Var) {
        ku1 ku1Var = this.a;
        ku1Var.E0.P0(true);
        ku1Var.E0.I0();
        if (MediaController.x().H(n57Var)) {
            ku1Var.q1.removeView(ku1Var.Q8);
            ku1Var.Q8 = null;
            ku1Var.U8 = null;
            ku1Var.S8 = null;
        }
        for (int i = 0; i < ku1Var.E0.getChildCount(); i++) {
            if (ku1Var.E0.getChildAt(i) instanceof nb2) {
                nb2 nb2Var = (nb2) ku1Var.E0.getChildAt(i);
                if (nb2Var.getMessageObject() != null && nb2Var.getMessageObject().j1() == n57Var.j1()) {
                    nb2Var.getPhotoImage().t0(false, true);
                }
            }
        }
    }

    @Override // ft1
    public final void h(String str) {
        this.a.Da(str, false);
    }

    @Override // q7
    public final void n() {
        fu9.d(new bm1(this.a, (byte) 0));
    }

    @Override // ft1
    public final void o(int i) {
        this.a.m(i, 0, true, 0, true, 0);
    }

    @Override // pg8
    public final TextureView p() {
        return this.a.U8;
    }

    @Override // pg8
    public final void s(n57 n57Var) {
        ku1 ku1Var;
        if (n57Var == null) {
            return;
        }
        if (MediaController.x().H(n57Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.E0.getChildCount();
                ku1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (ku1Var.E0.getChildAt(i) instanceof nb2) {
                    nb2 nb2Var = (nb2) this.a.E0.getChildAt(i);
                    if (nb2Var.getMessageObject() != null && nb2Var.getMessageObject().j1() == n57Var.j1()) {
                        tn l = nb2Var.getPhotoImage().l();
                        if (l.f0) {
                            l.stop();
                        }
                        Bitmap m = l.m();
                        if (m != null) {
                            try {
                                wr1 wr1Var = this.a.fb;
                                int width = m.getWidth();
                                int height = m.getHeight();
                                rg8 rg8Var = wr1Var.d;
                                Bitmap bitmap = rg8Var == null ? null : rg8Var.b.getBitmap(width, height);
                                new Canvas(m).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                xc4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            ku1Var.l6(true);
            MediaController x = MediaController.x();
            ku1 ku1Var2 = this.a;
            x.o0(ku1Var2.U8, ku1Var2.S8, ku1Var2.Q8, true);
        }
        this.a.E0.invalidate();
    }

    @Override // q7
    public final void m() {
    }

    @Override // ft1
    public final void e(boolean z, boolean z2) {
    }
}
