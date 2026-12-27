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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xs8 extends FrameLayout implements m28 {
    public final FrameLayout a;
    public final b6 b;
    public final j4b[] c;
    public final ip d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public xs8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(an.M(56.0f), 0, 0, 0);
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        b6 b6Var = new b6(activity, (byte) 26);
        this.b = b6Var;
        b6Var.setPivotX(an.M(16.0f));
        b6Var.setPadding(an.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, hyg.e(-1, -1, q28.D1));
        this.c = new j4b[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new j4b(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(an.o());
            this.c[i].setDrawablePadding(an.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], hyg.e(-1, -2, 19));
        }
        ip ipVar = new ip(activity, true, false, false);
        this.d = ipVar;
        ipVar.b(0.4f, 320L, c93.h);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setGravity(19);
        ipVar.setTextColor(-1);
        ipVar.setEllipsizeByGradient(true);
        ipVar.setImportantForAccessibility(1);
        ipVar.setAccessibilityLiveRegion(1);
        this.a.addView(ipVar, hyg.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
                this.f.setInterpolator(c93.h);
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
        j4b[] j4bVarArr = this.c;
        j4bVarArr[0].getPaint().setShadowLayer(an.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        j4bVarArr[1].getPaint().setShadowLayer(an.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(an.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        j4b[] j4bVarArr = this.c;
        j4bVarArr[1].setAlpha(0.0f);
        j4bVarArr[1].setVisibility(8);
        CharSequence text = j4bVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            j4b j4bVar = j4bVarArr[0];
            j4bVar.V = 0.0f;
            j4bVar.b();
        }
        j4bVarArr[0].k(charSequence);
        j4bVarArr[0].setAlpha(1.0f);
        j4bVarArr[0].setTranslationX(0.0f);
        j4bVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        j4b[] j4bVarArr = this.c;
        CharSequence text = j4bVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        j4b j4bVar = j4bVarArr[1];
        j4b j4bVar2 = j4bVarArr[0];
        j4bVar.getClass();
        j4bVar.V = j4bVar2.V;
        j4bVar.b();
        j4bVarArr[1].k(j4bVarArr[0].getText());
        j4bVarArr[1].setRightPadding((int) this.r);
        j4b j4bVar3 = j4bVarArr[0];
        j4bVar3.V = 0.0f;
        j4bVar3.b();
        j4bVarArr[0].k(charSequence);
        float M = an.M(8.0f) * (z2 ? 1 : -1);
        j4bVarArr[1].setTranslationX(0.0f);
        j4bVarArr[1].setTranslationY(0.0f);
        if (z) {
            j4bVarArr[0].setTranslationX(0.0f);
            j4bVarArr[0].setTranslationY(-M);
        } else {
            j4bVarArr[0].setTranslationX(-M);
            j4bVarArr[0].setTranslationY(0.0f);
        }
        j4bVarArr[0].setAlpha(0.0f);
        j4bVarArr[1].setAlpha(1.0f);
        j4bVarArr[0].setVisibility(0);
        j4bVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(j4bVarArr[1], (Property<j4b, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(j4bVarArr[0], (Property<j4b, Float>) property, 1.0f));
        j4b j4bVar4 = j4bVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(j4bVar4, (Property<j4b, Float>) (z ? property3 : property2), M));
        j4b j4bVar5 = j4bVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(j4bVar5, (Property<j4b, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new v48(this, (byte) 22));
        this.e.setDuration(320L);
        this.e.setInterpolator(c93.h);
        this.e.start();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            j4b[] j4bVarArr = this.c;
            j4bVarArr[0].invalidate();
            j4bVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.e().b(this, q28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.e().n(this, q28.r4);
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
