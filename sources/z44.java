// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class z44 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ b54 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z44(b54 b54Var, Context context, int i) {
        super(context);
        this.O1 = b54Var;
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
        b54 b54Var;
        View view;
        cc6 cc6Var;
        ?? r16;
        bi9 bi9Var;
        b54 b54Var2;
        int i2;
        boolean z;
        o44 o44Var;
        b54 b54Var3 = this.O1;
        n54 n54Var = b54Var3.H;
        z44 z44Var = b54Var3.d;
        if (!z44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i3 = 2;
            if (n54Var.u1.z()) {
                i = 2;
            } else {
                bi9 bi9Var2 = n54Var.E0;
                bi9 bi9Var3 = n54Var.Q;
                s44 s44Var = n54Var.k0;
                bi9 bi9Var4 = n54Var.i0;
                AnimatorSet animatorSet = n54Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    n54Var.N0 = null;
                }
                boolean z2 = false;
                n54Var.J0 = false;
                n54Var.r0 = false;
                n54Var.d0 = false;
                int i4 = 0;
                while (i4 < 3) {
                    if (i4 == 0) {
                        b54Var = n54Var.W;
                        view = n54Var.J;
                        cc6Var = n54Var.R;
                        r16 = z2;
                        bi9Var = bi9Var3;
                    } else if (i4 == 1) {
                        b54Var = n54Var.p0;
                        view = n54Var.q0;
                        cc6Var = n54Var.j0;
                        r16 = z2;
                        bi9Var = bi9Var4;
                    } else {
                        b54Var = n54Var.H0;
                        view = n54Var.C0;
                        cc6Var = n54Var.F0;
                        r16 = z2;
                        bi9Var = bi9Var2;
                    }
                    if (b54Var == null) {
                        b54Var2 = b54Var3;
                        i2 = i3;
                        z = r16;
                    } else if (b54Var3 == b54Var && (o44Var = n54Var.u1) != null && o44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        n54Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view == null || i4 == i3) {
                            b54Var2 = b54Var3;
                            float f = i4 == i3 ? 0.0f : -bm.M(36.0f);
                            float[] fArr = new float[1];
                            fArr[r16] = f;
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bi9Var, (Property<bi9, Float>) property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(b54Var, (Property<b54, Float>) property, fArr2);
                            Animator[] animatorArr = new Animator[2];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            int i5 = i3;
                            b54Var2 = b54Var3;
                            float[] fArr3 = new float[1];
                            fArr3[r16] = -bm.M(40.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr3);
                            float[] fArr4 = new float[1];
                            fArr4[r16] = -bm.M(36.0f);
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(bi9Var, (Property<bi9, Float>) property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(b54Var, (Property<b54, Float>) property, fArr5);
                            Animator[] animatorArr2 = new Animator[3];
                            animatorArr2[r16] = ofFloat3;
                            animatorArr2[1] = ofFloat4;
                            animatorArr2[i5] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        n54Var.N0.setDuration(220L);
                        n54Var.N0.setInterpolator(a73.f);
                        n54Var.N0.addListener(new v5(n54Var, bi9Var, (byte) 22));
                        n54Var.N0.start();
                        z = r16;
                        i2 = 2;
                    } else {
                        b54Var2 = b54Var3;
                        b54Var.setTranslationY(bm.M(0.0f));
                        i2 = 2;
                        if (view != null && i4 != 2) {
                            view.setTranslationY(-bm.M(40.0f));
                        }
                        if (bi9Var == bi9Var2) {
                            int i6 = r16;
                            bi9Var.setPadding(i6, i6, i6, n54Var.p2);
                        } else {
                            int i7 = r16;
                            if (bi9Var == bi9Var3) {
                                bi9Var.setPadding(bm.M(5.0f), i7, bm.M(5.0f), n54Var.p2);
                            } else if (bi9Var == bi9Var4) {
                                bi9Var.setPadding(i7, n54Var.c1, i7, n54Var.p2);
                            }
                        }
                        if (bi9Var == bi9Var4) {
                            boolean z3 = n54Var.o0.y.size() > 0;
                            s44Var.L = z3;
                            if (z3) {
                                s44Var.G("", true);
                                if (bi9Var4.getAdapter() != s44Var) {
                                    bi9Var4.setAdapter(s44Var);
                                }
                            }
                        }
                        z = false;
                        cc6Var.g1(0, 0);
                    }
                    i4++;
                    i3 = i2;
                    z2 = z;
                    b54Var3 = b54Var2;
                }
                i = i3;
                n54Var.L(z2);
            }
            n54Var.u1.j(this.N1 == 1 ? i : 1);
            z44Var.requestFocus();
            bm.I3(z44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
