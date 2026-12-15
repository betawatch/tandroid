// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y44 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ a54 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public y44(a54 a54Var, Context context, int i) {
        super(context);
        this.O1 = a54Var;
        this.N1 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        a54 a54Var;
        View view;
        lb6 lb6Var;
        ?? r16;
        ag9 ag9Var;
        a54 a54Var2;
        int i2;
        boolean z;
        n44 n44Var;
        a54 a54Var3 = this.O1;
        m54 m54Var = a54Var3.H;
        y44 y44Var = a54Var3.d;
        if (!y44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (m54Var.u1.z()) {
                i = 2;
            } else {
                ag9 ag9Var2 = m54Var.E0;
                ag9 ag9Var3 = m54Var.Q;
                r44 r44Var = m54Var.k0;
                ag9 ag9Var4 = m54Var.i0;
                AnimatorSet animatorSet = m54Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    m54Var.N0 = null;
                }
                boolean z2 = false;
                m54Var.J0 = false;
                m54Var.r0 = false;
                m54Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        a54Var = m54Var.W;
                        view = m54Var.J;
                        lb6Var = m54Var.R;
                        r16 = z2;
                        ag9Var = ag9Var3;
                    } else if (i4 == 1) {
                        a54Var = m54Var.p0;
                        view = m54Var.q0;
                        lb6Var = m54Var.j0;
                        r16 = z2;
                        ag9Var = ag9Var4;
                    } else {
                        a54Var = m54Var.H0;
                        view = m54Var.C0;
                        lb6Var = m54Var.F0;
                        r16 = z2;
                        ag9Var = ag9Var2;
                    }
                    if (a54Var == null) {
                        a54Var2 = a54Var3;
                        i2 = i3;
                        z = r16;
                    } else if (a54Var3 == a54Var && (n44Var = m54Var.u1) != null && n44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        m54Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            a54Var2 = a54Var3;
                            float f = i4 == i3 ? 0.0f : -bm.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ag9Var, (Property<ag9, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(a54Var, (Property<a54, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            a54Var2 = a54Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -bm.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -bm.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ag9Var, (Property<ag9, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(a54Var, (Property<a54, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        m54Var.N0.setDuration(220L);
                        m54Var.N0.setInterpolator(f73.f);
                        m54Var.N0.addListener(new v5(m54Var, ag9Var, (byte) 22));
                        m54Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        a54Var2 = a54Var3;
                        a54Var.setTranslationY(bm.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-bm.M(40.0f));
                        }
                        if (ag9Var == ag9Var2) {
                            int i6 = r16;
                            ag9Var.setPadding(i6, i6, i6, m54Var.q2);
                        } else {
                            int i7 = r16;
                            if (ag9Var == ag9Var3) {
                                ag9Var.setPadding(bm.M(5.0f), i7, bm.M(5.0f), m54Var.q2);
                            } else if (ag9Var == ag9Var4) {
                                ag9Var.setPadding(i7, m54Var.c1, i7, m54Var.q2);
                            }
                        }
                        if (ag9Var == ag9Var4) {
                            boolean z3 = m54Var.o0.y.size() > 0;
                            r44Var.L = z3;
                            if (z3) {
                                r44Var.G("", true);
                                if (ag9Var4.getAdapter() != r44Var) {
                                    ag9Var4.setAdapter(r44Var);
                                }
                            }
                        }
                        z = false;
                        lb6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    a54Var3 = a54Var2;
                }
                i = i3;
                m54Var.M(z2);
            }
            m54Var.u1.j(this.N1 == 1 ? i : 1);
            y44Var.requestFocus();
            bm.H3(y44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
