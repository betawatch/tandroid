// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x67 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h77 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x67(h77 h77Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = h77Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        h77 h77Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                y67 y67Var = h77Var.d0;
                y67Var.e(canvas);
                ArrayList arrayList = y67Var.J;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    ow3 ow3Var = (ow3) b50.g(1, arrayList);
                    ImageReceiver imageReceiver = ow3Var.r;
                    vo5 vo5Var = imageReceiver.j0;
                    if (vo5Var == null) {
                        vo5Var = imageReceiver.S;
                    }
                    if (vo5Var == null) {
                        vo5Var = imageReceiver.a0;
                    }
                    if (vo5Var != null) {
                        String str = ow3Var.s;
                        if (str == null) {
                            dsb dsbVar = vo5Var.i;
                            if (dsbVar != null) {
                                str = sc4.t("tgs", dsbVar);
                                ow3Var.s = str;
                            } else {
                                str = sc4.t("tgs", vo5Var.f);
                                ow3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = uo5.z().s(ow3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    h77Var.a0.h(f >= 0.0f && f < 1.0f);
                }
                if (!y67Var.J.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (h77Var.H <= 0.0f || h77Var.h == null) {
                    canvas2 = canvas;
                } else {
                    h77Var.n.reset();
                    float width = getWidth() / h77Var.e.getWidth();
                    h77Var.n.postScale(width, width);
                    h77Var.f.setLocalMatrix(h77Var.n);
                    h77Var.h.setAlpha((int) (h77Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), h77Var.h);
                }
                super.dispatchDraw(canvas2);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 1:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                this.b.onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                h77 h77Var = this.b;
                if (!h77Var.j0 || h77Var.k0) {
                    ArrayList arrayList = h77Var.Q;
                    d77 d77Var = h77Var.N;
                    if (h77Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        h77Var.b(iArr);
                        h77Var.a0.setScaleX(h77Var.Z.getScaleX());
                        h77Var.a0.setScaleY(h77Var.Z.getScaleY());
                        int[] iArr2 = h77Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (d77Var.getMeasuredHeight() - h77Var.a0.getHeight()) + (h77Var.h0 != null ? pm.M(320.0f) : 0);
                        int M = pm.M(8.0f) + h77Var.d.b;
                        int M2 = pm.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = h77Var.c0;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (h77Var.J.getMeasuredHeight() - pm.M(8.0f)) - h77Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (h77Var.Z.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - h77Var.Z.getHeight();
                        }
                        h77Var.a0.setX(pm.M(6.0f) + (iArr[0] - (r11.getWidth() - h77Var.a0.l())));
                        h77Var.a0.setY(iArr[1]);
                        if (h77Var.s0) {
                            iArr[0] = iArr[0] - (h77Var.b0 - h77Var.Z.l());
                        }
                        d77Var.setX((pm.M(7.0f) + iArr[0]) - d77Var.getMeasuredWidth());
                        if (h77Var.j0) {
                            qm8.u(d77Var.animate().translationY(((h77Var.a0.getHeight() + iArr[1]) - d77Var.getMeasuredHeight()) - d77Var.getTop()), oa2.V, 250L);
                        } else {
                            d77Var.setY((h77Var.a0.getHeight() + iArr[1]) - d77Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = h77Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((pm.M(7.0f) + iArr[0]) - h77Var.c0.getMeasuredWidth());
                            h77Var.c0.setY(iArr[1] + (arrayList.isEmpty() ? -pm.M(6.0f) : h77Var.a0.getHeight()));
                        }
                        FrameLayout frameLayout = h77Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(b50.d(6.0f, (h77Var.a0.l() + iArr[0]) - h77Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = h77Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = h77Var.g0;
                                float max = Math.max(h77Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                h77Var.f0 = max;
                                frameLayout2.setY(max);
                                a77 a77Var = h77Var.h0;
                                if (a77Var != null) {
                                    a77Var.setY(Math.max(h77Var.d.b, (h77Var.o0.top - pm.M(24.0f)) - h77Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (h77Var.a0.getHeight() + iArr[1]) - d77Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = h77Var.g0;
                                float max2 = Math.max(h77Var.d.b, height - frameLayout3.getMeasuredHeight()) + pm.M(24.0f);
                                h77Var.f0 = max2;
                                frameLayout3.setY(max2);
                                a77 a77Var2 = h77Var.h0;
                                if (a77Var2 != null) {
                                    a77Var2.setY(Math.max(0.0f, (height - a77Var2.getMeasuredHeight()) - h77Var.f0));
                                }
                            }
                        }
                    }
                    h77Var.j0 = true;
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onSizeChanged(i, i2, i3, i4);
                h77 h77Var = this.b;
                mm0.d(h77Var.m0, h77Var.I);
                ViewGroup viewGroup = h77Var.c0;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }
}
