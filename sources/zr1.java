// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zr1 implements kh8, ni1 {
    public final /* synthetic */ cv1 a;

    public /* synthetic */ zr1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // kh8
    public final TextureView R() {
        return this.a.N8;
    }

    @Override // kh8
    public final void b0(a77 a77Var) {
        cv1 cv1Var;
        if (a77Var == null) {
            return;
        }
        if (MediaController.z().H(a77Var)) {
            int i = 0;
            while (true) {
                int childCount = this.a.A0.getChildCount();
                cv1Var = this.a;
                if (i >= childCount) {
                    break;
                }
                if (cv1Var.A0.getChildAt(i) instanceof fc2) {
                    fc2 fc2Var = (fc2) this.a.A0.getChildAt(i);
                    if (fc2Var.getMessageObject() != null && fc2Var.getMessageObject().e1() == a77Var.e1()) {
                        lm m = fc2Var.getPhotoImage().m();
                        if (m.c0) {
                            m.stop();
                        }
                        Bitmap m2 = m.m();
                        if (m2 != null) {
                            try {
                                yr1 yr1Var = this.a.Va;
                                int width = m2.getWidth();
                                int height = m2.getHeight();
                                mh8 mh8Var = yr1Var.d;
                                Bitmap bitmap = mh8Var == null ? null : mh8Var.b.getBitmap(width, height);
                                new Canvas(m2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                                bitmap.recycle();
                            } catch (Throwable th) {
                                ed4.g(th, true);
                            }
                        }
                    }
                }
                i++;
            }
            cv1Var.d6(true);
            MediaController z = MediaController.z();
            cv1 cv1Var2 = this.a;
            z.s0(cv1Var2.N8, cv1Var2.M8, cv1Var2.K8, true);
        }
        this.a.A0.invalidate();
    }

    @Override // ni1
    public final void d0(boolean z) {
        ha2 ha2Var = this.a.U;
        ha2Var.e = !z;
        ha2Var.invalidate();
    }

    @Override // ni1
    public final void l0(RectF rectF) {
        rectF.set(this.a.U.r.S.m);
    }

    @Override // kh8
    public final void n(a77 a77Var) {
        cv1 cv1Var = this.a;
        cv1Var.A0.L0(true);
        cv1Var.A0.F0();
        if (MediaController.z().H(a77Var)) {
            cv1Var.m1.removeView(cv1Var.K8);
            cv1Var.K8 = null;
            cv1Var.N8 = null;
            cv1Var.M8 = null;
        }
        for (int i = 0; i < cv1Var.A0.getChildCount(); i++) {
            if (cv1Var.A0.getChildAt(i) instanceof fc2) {
                fc2 fc2Var = (fc2) cv1Var.A0.getChildAt(i);
                if (fc2Var.getMessageObject() != null && fc2Var.getMessageObject().e1() == a77Var.e1()) {
                    fc2Var.getPhotoImage().v0(false, true);
                }
            }
        }
    }

    @Override // ni1
    public final View w0() {
        return this.a.U;
    }
}
