// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xt8 extends FrameLayout implements a38 {
    public final FrameLayout a;
    public final b6 b;
    public final i5b[] c;
    public final ip d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public xt8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(an.M(56.0f), 0, 0, 0);
        addView(frameLayout, tzg.e(-1, -1, e38.D1));
        b6 b6Var = new b6(activity, (byte) 26);
        this.b = b6Var;
        b6Var.setPivotX(an.M(16.0f));
        b6Var.setPadding(an.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, tzg.e(-1, -1, e38.D1));
        this.c = new i5b[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new i5b(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(an.o());
            this.c[i].setDrawablePadding(an.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], tzg.e(-1, -2, 19));
        }
        ip ipVar = new ip(activity, true, false, false);
        this.d = ipVar;
        ipVar.b(0.4f, 320L, d93.h);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setGravity(19);
        ipVar.setTextColor(-1);
        ipVar.setEllipsizeByGradient(true);
        ipVar.setImportantForAccessibility(1);
        ipVar.setAccessibilityLiveRegion(1);
        this.a.addView(ipVar, tzg.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        ip ipVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = an.q;
            int M = an.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(ipVar, (Property<ip, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(ipVar, (Property<ip, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : an.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(d93.h);
                this.f.start();
            } else {
                ipVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                ipVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : an.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        ipVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        ipVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        i5b[] i5bVarArr = this.c;
        i5bVarArr[0].getPaint().setShadowLayer(an.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        i5bVarArr[1].getPaint().setShadowLayer(an.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(an.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        i5b[] i5bVarArr = this.c;
        i5bVarArr[1].setAlpha(0.0f);
        i5bVarArr[1].setVisibility(8);
        CharSequence text = i5bVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            i5b i5bVar = i5bVarArr[0];
            i5bVar.V = 0.0f;
            i5bVar.b();
        }
        i5bVarArr[0].k(charSequence);
        i5bVarArr[0].setAlpha(1.0f);
        i5bVarArr[0].setTranslationX(0.0f);
        i5bVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        i5b[] i5bVarArr = this.c;
        CharSequence text = i5bVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        i5b i5bVar = i5bVarArr[1];
        i5b i5bVar2 = i5bVarArr[0];
        i5bVar.getClass();
        i5bVar.V = i5bVar2.V;
        i5bVar.b();
        i5bVarArr[1].k(i5bVarArr[0].getText());
        i5bVarArr[1].setRightPadding((int) this.r);
        i5b i5bVar3 = i5bVarArr[0];
        i5bVar3.V = 0.0f;
        i5bVar3.b();
        i5bVarArr[0].k(charSequence);
        float M = an.M(8.0f) * (z2 ? 1 : -1);
        i5bVarArr[1].setTranslationX(0.0f);
        i5bVarArr[1].setTranslationY(0.0f);
        if (z) {
            i5bVarArr[0].setTranslationX(0.0f);
            i5bVarArr[0].setTranslationY(-M);
        } else {
            i5bVarArr[0].setTranslationX(-M);
            i5bVarArr[0].setTranslationY(0.0f);
        }
        i5bVarArr[0].setAlpha(0.0f);
        i5bVarArr[1].setAlpha(1.0f);
        i5bVarArr[0].setVisibility(0);
        i5bVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(i5bVarArr[1], (Property<i5b, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(i5bVarArr[0], (Property<i5b, Float>) property, 1.0f));
        i5b i5bVar4 = i5bVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(i5bVar4, (Property<i5b, Float>) (z ? property3 : property2), M));
        i5b i5bVar5 = i5bVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(i5bVar5, (Property<i5b, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new j58(this, (byte) 22));
        this.e.setDuration(320L);
        this.e.setInterpolator(d93.h);
        this.e.start();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            i5b[] i5bVarArr = this.c;
            i5bVarArr[0].invalidate();
            i5bVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.r4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, an.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = an.m;
        int i4 = this.s;
        int i5 = an.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
