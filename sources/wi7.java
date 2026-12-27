// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wi7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wi7(hj7 hj7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = hj7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        hj7 hj7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                xi7 xi7Var = hj7Var.d0;
                xi7Var.e(canvas);
                ArrayList arrayList = xi7Var.J;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    r24 r24Var = (r24) w50.g(1, arrayList);
                    ImageReceiver imageReceiver = r24Var.r;
                    mz5 mz5Var = imageReceiver.j0;
                    if (mz5Var == null) {
                        mz5Var = imageReceiver.S;
                    }
                    if (mz5Var == null) {
                        mz5Var = imageReceiver.a0;
                    }
                    if (mz5Var != null) {
                        String str = r24Var.s;
                        if (str == null) {
                            TLRPC.Document document = mz5Var.i;
                            if (document != null) {
                                str = gk4.t("tgs", document);
                                r24Var.s = str;
                            } else {
                                str = gk4.t("tgs", mz5Var.f);
                                r24Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = lz5.z().s(r24Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    hj7Var.a0.h(f >= 0.0f && f < 1.0f);
                }
                if (!xi7Var.J.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (hj7Var.H <= 0.0f || hj7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    hj7Var.n.reset();
                    float width = getWidth() / hj7Var.e.getWidth();
                    hj7Var.n.postScale(width, width);
                    hj7Var.f.setLocalMatrix(hj7Var.n);
                    hj7Var.h.setAlpha((int) (hj7Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), hj7Var.h);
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
                hj7 hj7Var = this.b;
                if (!hj7Var.j0 || hj7Var.k0) {
                    ArrayList arrayList = hj7Var.Q;
                    dj7 dj7Var = hj7Var.N;
                    if (hj7Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        hj7Var.b(iArr);
                        hj7Var.a0.setScaleX(hj7Var.Z.getScaleX());
                        hj7Var.a0.setScaleY(hj7Var.Z.getScaleY());
                        int[] iArr2 = hj7Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (dj7Var.getMeasuredHeight() - hj7Var.a0.getHeight()) + (hj7Var.h0 != null ? an.M(320.0f) : 0);
                        int M = an.M(8.0f) + hj7Var.d.b;
                        int M2 = an.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = hj7Var.c0;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (hj7Var.J.getMeasuredHeight() - an.M(8.0f)) - hj7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (hj7Var.Z.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - hj7Var.Z.getHeight();
                        }
                        hj7Var.a0.setX(an.M(6.0f) + (iArr[0] - (r11.getWidth() - hj7Var.a0.l())));
                        hj7Var.a0.setY(iArr[1]);
                        if (hj7Var.s0) {
                            iArr[0] = iArr[0] - (hj7Var.b0 - hj7Var.Z.l());
                        }
                        dj7Var.setX((an.M(7.0f) + iArr[0]) - dj7Var.getMeasuredWidth());
                        if (hj7Var.j0) {
                            g09.u(dj7Var.animate().translationY(((hj7Var.a0.getHeight() + iArr[1]) - dj7Var.getMeasuredHeight()) - dj7Var.getTop()), xe2.V, 250L);
                        } else {
                            dj7Var.setY((hj7Var.a0.getHeight() + iArr[1]) - dj7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = hj7Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((an.M(7.0f) + iArr[0]) - hj7Var.c0.getMeasuredWidth());
                            hj7Var.c0.setY(iArr[1] + (arrayList.isEmpty() ? -an.M(6.0f) : hj7Var.a0.getHeight()));
                        }
                        FrameLayout frameLayout = hj7Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(w50.d(6.0f, (hj7Var.a0.l() + iArr[0]) - hj7Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = hj7Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = hj7Var.g0;
                                float max = Math.max(hj7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                hj7Var.f0 = max;
                                frameLayout2.setY(max);
                                zi7 zi7Var = hj7Var.h0;
                                if (zi7Var != null) {
                                    zi7Var.setY(Math.max(hj7Var.d.b, (hj7Var.o0.top - an.M(24.0f)) - hj7Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (hj7Var.a0.getHeight() + iArr[1]) - dj7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = hj7Var.g0;
                                float max2 = Math.max(hj7Var.d.b, height - frameLayout3.getMeasuredHeight()) + an.M(24.0f);
                                hj7Var.f0 = max2;
                                frameLayout3.setY(max2);
                                zi7 zi7Var2 = hj7Var.h0;
                                if (zi7Var2 != null) {
                                    zi7Var2.setY(Math.max(0.0f, (height - zi7Var2.getMeasuredHeight()) - hj7Var.f0));
                                }
                            }
                        }
                    }
                    hj7Var.j0 = true;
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
                hj7 hj7Var = this.b;
                rn0.d(hj7Var.m0, hj7Var.I);
                ViewGroup viewGroup = hj7Var.c0;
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
