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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vj8 extends FrameLayout implements ut7 {
    public final FrameLayout a;
    public final b6 b;
    public final tta[] c;
    public final ao d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public vj8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(ul.M(56.0f), 0, 0, 0);
        addView(frameLayout, n0f.e(-1, -1, yt7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(ul.M(16.0f));
        b6Var.setPadding(ul.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, n0f.e(-1, -1, yt7.D1));
        this.c = new tta[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new tta(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(ul.o());
            this.c[i].setDrawablePadding(ul.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], n0f.e(-1, -2, 19));
        }
        ao aoVar = new ao(activity, true, false, false);
        this.d = aoVar;
        aoVar.b(0.4f, 320L, n63.h);
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setGravity(19);
        aoVar.setTextColor(-1);
        aoVar.setEllipsizeByGradient(true);
        aoVar.setImportantForAccessibility(1);
        aoVar.setAccessibilityLiveRegion(1);
        this.a.addView(aoVar, n0f.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        ao aoVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = ul.q;
            int M = ul.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(aoVar, (Property<ao, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(aoVar, (Property<ao, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : ul.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(n63.h);
                this.f.start();
            } else {
                aoVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                aoVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : ul.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        aoVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        aoVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        tta[] ttaVarArr = this.c;
        ttaVarArr[0].getPaint().setShadowLayer(ul.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        ttaVarArr[1].getPaint().setShadowLayer(ul.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(ul.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        tta[] ttaVarArr = this.c;
        ttaVarArr[1].setAlpha(0.0f);
        ttaVarArr[1].setVisibility(8);
        CharSequence text = ttaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            tta ttaVar = ttaVarArr[0];
            ttaVar.S = 0.0f;
            ttaVar.b();
        }
        ttaVarArr[0].k(charSequence);
        ttaVarArr[0].setAlpha(1.0f);
        ttaVarArr[0].setTranslationX(0.0f);
        ttaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        tta[] ttaVarArr = this.c;
        CharSequence text = ttaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        tta ttaVar = ttaVarArr[1];
        tta ttaVar2 = ttaVarArr[0];
        ttaVar.getClass();
        ttaVar.S = ttaVar2.S;
        ttaVar.b();
        ttaVarArr[1].k(ttaVarArr[0].getText());
        ttaVarArr[1].setRightPadding((int) this.r);
        tta ttaVar3 = ttaVarArr[0];
        ttaVar3.S = 0.0f;
        ttaVar3.b();
        ttaVarArr[0].k(charSequence);
        float M = ul.M(8.0f) * (z2 ? 1 : -1);
        ttaVarArr[1].setTranslationX(0.0f);
        ttaVarArr[1].setTranslationY(0.0f);
        if (z) {
            ttaVarArr[0].setTranslationX(0.0f);
            ttaVarArr[0].setTranslationY(-M);
        } else {
            ttaVarArr[0].setTranslationX(-M);
            ttaVarArr[0].setTranslationY(0.0f);
        }
        ttaVarArr[0].setAlpha(0.0f);
        ttaVarArr[1].setAlpha(1.0f);
        ttaVarArr[0].setVisibility(0);
        ttaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(ttaVarArr[1], (Property<tta, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(ttaVarArr[0], (Property<tta, Float>) property, 1.0f));
        tta ttaVar4 = ttaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(ttaVar4, (Property<tta, Float>) (z ? property3 : property2), M));
        tta ttaVar5 = ttaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(ttaVar5, (Property<tta, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new m58(this, (byte) 17));
        this.e.setDuration(320L);
        this.e.setInterpolator(n63.h);
        this.e.start();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            tta[] ttaVarArr = this.c;
            ttaVarArr[0].invalidate();
            ttaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, ul.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = ul.m;
        int i4 = this.s;
        int i5 = ul.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
