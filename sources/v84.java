// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v84 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ x84 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v84(x84 x84Var, Context context, int i) {
        super(context);
        this.R1 = x84Var;
        this.Q1 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        x84 x84Var;
        View view;
        xh6 xh6Var;
        ?? r16;
        oo9 oo9Var;
        x84 x84Var2;
        int i2;
        boolean z;
        k84 k84Var;
        x84 x84Var3 = this.R1;
        j94 j94Var = x84Var3.K;
        v84 v84Var = x84Var3.d;
        if (!v84Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (j94Var.x1.z()) {
                i = 2;
            } else {
                oo9 oo9Var2 = j94Var.H0;
                oo9 oo9Var3 = j94Var.T;
                o84 o84Var = j94Var.n0;
                oo9 oo9Var4 = j94Var.l0;
                AnimatorSet animatorSet = j94Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    j94Var.Q0 = null;
                }
                boolean z2 = false;
                j94Var.M0 = false;
                j94Var.u0 = false;
                j94Var.g0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        x84Var = j94Var.c0;
                        view = j94Var.M;
                        xh6Var = j94Var.U;
                        r16 = z2;
                        oo9Var = oo9Var3;
                    } else if (i4 == 1) {
                        x84Var = j94Var.s0;
                        view = j94Var.t0;
                        xh6Var = j94Var.m0;
                        r16 = z2;
                        oo9Var = oo9Var4;
                    } else {
                        x84Var = j94Var.K0;
                        view = j94Var.F0;
                        xh6Var = j94Var.I0;
                        r16 = z2;
                        oo9Var = oo9Var2;
                    }
                    if (x84Var == null) {
                        x84Var2 = x84Var3;
                        i2 = i3;
                        z = r16;
                    } else if (x84Var3 == x84Var && (k84Var = j94Var.x1) != null && k84Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        j94Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            x84Var2 = x84Var3;
                            float f = i4 == i3 ? 0.0f : -an.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(oo9Var, (Property<oo9, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = an.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(x84Var, (Property<x84, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            x84Var2 = x84Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -an.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -an.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(oo9Var, (Property<oo9, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = an.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(x84Var, (Property<x84, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        j94Var.Q0.setDuration(220L);
                        j94Var.Q0.setInterpolator(d93.f);
                        j94Var.Q0.addListener(new v5(j94Var, oo9Var, (byte) 22));
                        j94Var.Q0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        x84Var2 = x84Var3;
                        x84Var.setTranslationY(an.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-an.M(40.0f));
                        }
                        if (oo9Var == oo9Var2) {
                            int i6 = r16;
                            oo9Var.setPadding(i6, i6, i6, j94Var.s2);
                        } else {
                            int i7 = r16;
                            if (oo9Var == oo9Var3) {
                                oo9Var.setPadding(an.M(5.0f), i7, an.M(5.0f), j94Var.s2);
                            } else if (oo9Var == oo9Var4) {
                                oo9Var.setPadding(i7, j94Var.f1, i7, j94Var.s2);
                            }
                        }
                        if (oo9Var == oo9Var4) {
                            boolean z3 = j94Var.r0.y.size() > 0;
                            o84Var.O = z3;
                            if (z3) {
                                o84Var.G("", true);
                                if (oo9Var4.getAdapter() != o84Var) {
                                    oo9Var4.setAdapter(o84Var);
                                }
                            }
                        }
                        z = false;
                        xh6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    x84Var3 = x84Var2;
                }
                i = i3;
                j94Var.K(z2);
            }
            j94Var.x1.j(this.Q1 == 1 ? i : 1);
            v84Var.requestFocus();
            an.J3(v84Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
