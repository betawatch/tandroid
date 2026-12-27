// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp8 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ wp8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // ege
    public final void a(Object obj) {
        boolean z;
        boolean z2;
        int i;
        byte b = this.a;
        byte b2 = 6;
        boolean z3 = true;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                slb slbVar = (slb) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                try {
                    boolean isEmpty = TextUtils.isEmpty(((y07) photoViewer.j7.get(photoViewer.R4)).i);
                    vlb vlbVar = photoViewer.r5;
                    vlbVar.P = true;
                    vlbVar.I = slbVar;
                    Bitmap m = photoViewer.E4.m();
                    int i2 = photoViewer.E4.Y;
                    slb slbVar2 = vlbVar.I;
                    photoViewer.E4.e0(slbVar2 == null ? vlbVar.M : (isEmpty || m == null) ? slbVar2.e() : vlbVar.f(m));
                    photoViewer.v5.setUndoCutState(true);
                    photoViewer.l2(true, true);
                    photoViewer.v5.post(new qp8(photoViewer, b2));
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.i9;
                w51.F(photoViewer.i0, true).j();
                break;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer.P1.Q1 = photoViewer.O1.c();
                photoViewer.i0.invalidate();
                int max = Math.max(((Integer) obj).intValue(), photoViewer.P1.S1);
                float M = (!(photoViewer.P1.w0 instanceof ynd) || max <= 0) ? 0.0f : ((an.q.y - max) - an.M(80.0f)) - photoViewer.P1.getSelectedEntityBottom();
                ValueAnimator valueAnimator = photoViewer.C7;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    photoViewer.C7 = null;
                }
                if (photoViewer.w4 != 3) {
                    M = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(photoViewer.b6, M);
                photoViewer.C7 = ofFloat;
                ofFloat.addUpdateListener(new op8(photoViewer, (byte) 9));
                photoViewer.C7.setDuration(320L);
                ValueAnimator valueAnimator2 = photoViewer.C7;
                c93 c93Var = c93.h;
                valueAnimator2.setInterpolator(c93Var);
                photoViewer.C7.start();
                AnimatorSet animatorSet = photoViewer.N1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new op8(photoViewer, b2));
                AnimatorSet animatorSet2 = new AnimatorSet();
                photoViewer.N1 = animatorSet2;
                vc8 vc8Var = photoViewer.P1.P0;
                Property property = View.TRANSLATION_Y;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(vc8Var, (Property<vc8, Float>) property, (-max) / 2.5f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(photoViewer.P1.G0, (Property<lb6, Float>) property, Math.min(0, an.M(40.0f) + r15));
                h7 h7Var = photoViewer.P1.J0;
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, max > an.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.P1.e0, (Property<qa8, Float>) property2, max > an.M(20.0f) ? 0.0f : 1.0f), ObjectAnimator.ofFloat(photoViewer.P1.f0, (Property<va8, Float>) property2, max > an.M(20.0f) ? 0.0f : 1.0f), ofFloat2);
                animatorSet2.setDuration(320L);
                animatorSet2.setInterpolator(c93Var);
                animatorSet2.start();
                bs8 bs8Var = photoViewer.P1;
                ab8 ab8Var = bs8Var.Y0;
                if (ab8Var != null) {
                    if (bs8Var.Q1) {
                        ab8Var.a(R.drawable.input_smile);
                    } else if (bs8Var.P1) {
                        ab8Var.a(R.drawable.input_keyboard);
                    } else {
                        ab8Var.a(R.drawable.msg_add);
                    }
                }
                TextView textView = bs8Var.d1;
                if (bs8Var.Q1 || bs8Var.P1) {
                    z = false;
                    z2 = false;
                } else {
                    z = true;
                    z2 = false;
                }
                an.T3(1.0f, textView, z, z2);
                an.T3(1.0f, bs8Var.a1, (bs8Var.Q1 || bs8Var.P1) ? z2 : true, z2);
                an.T3(1.0f, bs8Var.f1, (bs8Var.Q1 || bs8Var.P1) ? true : z2, z2);
                TextView textView2 = bs8Var.e1;
                if (!bs8Var.Q1 && !bs8Var.P1) {
                    z3 = z2;
                }
                an.T3(1.0f, textView2, z3, z2);
                break;
            case 3:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                cke ckeVar = photoViewer.J2;
                if (ckeVar != null && photoViewer.F2 != null) {
                    if (photoViewer.O3) {
                        photoViewer.J3 = (byte) 2;
                    }
                    ckeVar.z0(null);
                    photoViewer.J2.z0(photoViewer.F2);
                    photoViewer.F2.setVisibility(0);
                    photoViewer.I3 = false;
                    photoViewer.i0.invalidate();
                    if (photoViewer.J2.c0()) {
                        an.i3(new qp8(photoViewer, (byte) 17), 500L);
                    } else {
                        photoViewer.c9 = true;
                        photoViewer.r(false);
                    }
                }
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 4:
                f17 f17Var = (f17) obj;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                if (!photoViewer.s5.b.U && (i = photoViewer.R4) >= 0 && i < photoViewer.j7.size() && (photoViewer.j7.get(photoViewer.R4) instanceof f17)) {
                    ft8 ft8Var = photoViewer.s5;
                    k35 k35Var = ft8Var.h;
                    if (k35Var != null) {
                        k35Var.dismiss();
                        ft8Var.h = null;
                    }
                    photoViewer.s5.b.setLoading(true);
                    Utilities.e.b(new cb7(photoViewer, f17Var, (f17) photoViewer.j7.get(photoViewer.R4), PhotoViewer.y0(), (byte) 21));
                    break;
                }
                break;
            case 5:
                Integer num = (Integer) obj;
                Drawable[] drawableArr6 = PhotoViewer.i9;
                Object obj2 = photoViewer.j7.get(photoViewer.R4);
                if (obj2 instanceof f17) {
                    ((f17) obj2).x = num.intValue();
                } else if (obj2 instanceof j17) {
                    ((j17) obj2).x = num.intValue();
                }
                if (num.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.W1();
                }
                photoViewer.Z1.setTimer(num.intValue());
                break;
            case 6:
                Integer num2 = (Integer) obj;
                Drawable[] drawableArr7 = PhotoViewer.i9;
                FrameLayout frameLayout = photoViewer.b8;
                if (frameLayout != null && frameLayout.getVisibility() != 8) {
                    photoViewer.b8.setTranslationY(photoViewer.T0.getTranslationY() - (photoViewer.Y1.getAlpha() * w50.d(46.0f, photoViewer.Y1.getEditTextHeight(), 0)));
                }
                photoViewer.i1.setTranslationY(photoViewer.Y1.getAlpha() * (-w50.d(46.0f, num2.intValue(), 0)));
                photoViewer.j1.setTranslationY(photoViewer.Y1.getAlpha() * (-w50.d(46.0f, num2.intValue(), 0)));
                photoViewer.k1.setTranslationY(photoViewer.Y1.getAlpha() * (-w50.d(46.0f, num2.intValue(), 0)));
                ie1 ie1Var = photoViewer.Y1.Q;
                if (ie1Var != null) {
                    ie1Var.setTranslationY((-num2.intValue()) - an.M(14.0f));
                    break;
                }
                break;
            case 7:
                Integer num3 = (Integer) obj;
                Drawable[] drawableArr8 = PhotoViewer.i9;
                Object obj3 = photoViewer.j7.get(photoViewer.R4);
                if (obj3 instanceof f17) {
                    ((f17) obj3).x = num3.intValue();
                } else if (obj3 instanceof j17) {
                    ((j17) obj3).x = num3.intValue();
                }
                if (num3.intValue() != 0 && !photoViewer.d.w(photoViewer.R4)) {
                    photoViewer.W1();
                }
                photoViewer.Y1.setTimer(num3.intValue());
                break;
            case 8:
                Integer num4 = (Integer) obj;
                Drawable[] drawableArr9 = PhotoViewer.i9;
                ie1 ie1Var2 = photoViewer.Z1.Q;
                if (ie1Var2 != null) {
                    ie1Var2.setTranslationY(num4.intValue());
                    break;
                }
                break;
            case 9:
                Drawable[] drawableArr10 = PhotoViewer.i9;
                photoViewer.v(0, false);
                break;
            default:
                Drawable[] drawableArr11 = PhotoViewer.i9;
                photoViewer.v(0, false);
                break;
        }
    }
}
