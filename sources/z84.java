// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z84 extends EditTextBoldCursor {
    public final /* synthetic */ byte Q1;
    public final /* synthetic */ b94 R1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z84(b94 b94Var, Context context, int i) {
        super(context);
        this.R1 = b94Var;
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
        b94 b94Var;
        View view;
        bi6 bi6Var;
        ?? r16;
        un9 un9Var;
        b94 b94Var2;
        int i2;
        boolean z;
        o84 o84Var;
        b94 b94Var3 = this.R1;
        n94 n94Var = b94Var3.K;
        z84 z84Var = b94Var3.d;
        if (!z84Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (n94Var.x1.z()) {
                i = 2;
            } else {
                un9 un9Var2 = n94Var.H0;
                un9 un9Var3 = n94Var.T;
                s84 s84Var = n94Var.n0;
                un9 un9Var4 = n94Var.l0;
                AnimatorSet animatorSet = n94Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    n94Var.Q0 = null;
                }
                boolean z2 = false;
                n94Var.M0 = false;
                n94Var.u0 = false;
                n94Var.g0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        b94Var = n94Var.c0;
                        view = n94Var.M;
                        bi6Var = n94Var.U;
                        r16 = z2;
                        un9Var = un9Var3;
                    } else if (i4 == 1) {
                        b94Var = n94Var.s0;
                        view = n94Var.t0;
                        bi6Var = n94Var.m0;
                        r16 = z2;
                        un9Var = un9Var4;
                    } else {
                        b94Var = n94Var.K0;
                        view = n94Var.F0;
                        bi6Var = n94Var.I0;
                        r16 = z2;
                        un9Var = un9Var2;
                    }
                    if (b94Var == null) {
                        b94Var2 = b94Var3;
                        i2 = i3;
                        z = r16;
                    } else if (b94Var3 == b94Var && (o84Var = n94Var.x1) != null && o84Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        n94Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            b94Var2 = b94Var3;
                            float f = i4 == i3 ? 0.0f : -cn.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(un9Var, (Property<un9, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = cn.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(b94Var, (Property<b94, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            b94Var2 = b94Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -cn.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -cn.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(un9Var, (Property<un9, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = cn.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(b94Var, (Property<b94, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        n94Var.Q0.setDuration(220L);
                        n94Var.Q0.setInterpolator(k93.f);
                        n94Var.Q0.addListener(new v5(n94Var, un9Var, (byte) 22));
                        n94Var.Q0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        b94Var2 = b94Var3;
                        b94Var.setTranslationY(cn.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-cn.M(40.0f));
                        }
                        if (un9Var == un9Var2) {
                            int i6 = r16;
                            un9Var.setPadding(i6, i6, i6, n94Var.s2);
                        } else {
                            int i7 = r16;
                            if (un9Var == un9Var3) {
                                un9Var.setPadding(cn.M(5.0f), i7, cn.M(5.0f), n94Var.s2);
                            } else if (un9Var == un9Var4) {
                                un9Var.setPadding(i7, n94Var.f1, i7, n94Var.s2);
                            }
                        }
                        if (un9Var == un9Var4) {
                            boolean z3 = n94Var.r0.y.size() > 0;
                            s84Var.O = z3;
                            if (z3) {
                                s84Var.G("", true);
                                if (un9Var4.getAdapter() != s84Var) {
                                    un9Var4.setAdapter(s84Var);
                                }
                            }
                        }
                        z = false;
                        bi6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    b94Var3 = b94Var2;
                }
                i = i3;
                n94Var.L(z2);
            }
            n94Var.x1.j(this.Q1 == 1 ? i : 1);
            z84Var.requestFocus();
            cn.I3(z84Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
