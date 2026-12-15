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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wl8 extends FrameLayout implements nv7 {
    public final FrameLayout a;
    public final b6 b;
    public final vva[] c;
    public final jo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public wl8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(bm.M(56.0f), 0, 0, 0);
        addView(frameLayout, h3f.e(-1, -1, rv7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(bm.M(16.0f));
        b6Var.setPadding(bm.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, h3f.e(-1, -1, rv7.D1));
        this.c = new vva[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new vva(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(bm.o());
            this.c[i].setDrawablePadding(bm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], h3f.e(-1, -2, 19));
        }
        jo joVar = new jo(activity, true, false, false);
        this.d = joVar;
        joVar.b(0.4f, 320L, f73.h);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(19);
        joVar.setTextColor(-1);
        joVar.setEllipsizeByGradient(true);
        joVar.setImportantForAccessibility(1);
        joVar.setAccessibilityLiveRegion(1);
        this.a.addView(joVar, h3f.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        jo joVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = bm.q;
            int M = bm.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(joVar, (Property<jo, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(joVar, (Property<jo, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : bm.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(f73.h);
                this.f.start();
            } else {
                joVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                joVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : bm.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        joVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        joVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        vva[] vvaVarArr = this.c;
        vvaVarArr[0].getPaint().setShadowLayer(bm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        vvaVarArr[1].getPaint().setShadowLayer(bm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(bm.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        vva[] vvaVarArr = this.c;
        vvaVarArr[1].setAlpha(0.0f);
        vvaVarArr[1].setVisibility(8);
        CharSequence text = vvaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            vva vvaVar = vvaVarArr[0];
            vvaVar.S = 0.0f;
            vvaVar.b();
        }
        vvaVarArr[0].k(charSequence);
        vvaVarArr[0].setAlpha(1.0f);
        vvaVarArr[0].setTranslationX(0.0f);
        vvaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        vva[] vvaVarArr = this.c;
        CharSequence text = vvaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        vva vvaVar = vvaVarArr[1];
        vva vvaVar2 = vvaVarArr[0];
        vvaVar.getClass();
        vvaVar.S = vvaVar2.S;
        vvaVar.b();
        vvaVarArr[1].k(vvaVarArr[0].getText());
        vvaVarArr[1].setRightPadding((int) this.r);
        vva vvaVar3 = vvaVarArr[0];
        vvaVar3.S = 0.0f;
        vvaVar3.b();
        vvaVarArr[0].k(charSequence);
        float M = bm.M(8.0f) * (z2 ? 1 : -1);
        vvaVarArr[1].setTranslationX(0.0f);
        vvaVarArr[1].setTranslationY(0.0f);
        if (z) {
            vvaVarArr[0].setTranslationX(0.0f);
            vvaVarArr[0].setTranslationY(-M);
        } else {
            vvaVarArr[0].setTranslationX(-M);
            vvaVarArr[0].setTranslationY(0.0f);
        }
        vvaVarArr[0].setAlpha(0.0f);
        vvaVarArr[1].setAlpha(1.0f);
        vvaVarArr[0].setVisibility(0);
        vvaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(vvaVarArr[1], (Property<vva, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(vvaVarArr[0], (Property<vva, Float>) property, 1.0f));
        vva vvaVar4 = vvaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(vvaVar4, (Property<vva, Float>) (z ? property3 : property2), M));
        vva vvaVar5 = vvaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(vvaVar5, (Property<vva, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new b48(this, (byte) 20));
        this.e.setDuration(320L);
        this.e.setInterpolator(f73.h);
        this.e.start();
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.n4) {
            vva[] vvaVarArr = this.c;
            vvaVarArr[0].invalidate();
            vvaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.e().b(this, rv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.e().n(this, rv7.n4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, bm.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = bm.m;
        int i4 = this.s;
        int i5 = bm.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
