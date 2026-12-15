// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vba extends ViewGroup {
    public final /* synthetic */ byte a = 1;
    public AnimatorSet b;
    public boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final /* synthetic */ ScrollView n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vba(wba wbaVar, Context context) {
        super(context);
        this.n = wbaVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    public final void a() {
        ojb ojbVar = (ojb) this.n;
        byte b = 1;
        ojbVar.I = true;
        ArrayList arrayList = ojbVar.e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList.clear();
        for (int i = 0; i < arrayList2.size(); i++) {
            ((gj5) arrayList2.get(i)).setOnClickListener(null);
        }
        c();
        this.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        animatorSet.addListener(new njb(this, arrayList2, b));
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        ArrayList arrayList5 = this.d;
        arrayList5.clear();
        this.e.clear();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            gj5 gj5Var = (gj5) arrayList2.get(i2);
            arrayList5.add(gj5Var);
            arrayList4.add(ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList4.add(ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList4.add(ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) View.ALPHA, 1.0f, 0.0f));
        }
        requestLayout();
    }

    public final void b(boolean z) {
        wba wbaVar = (wba) this.n;
        byte b = 1;
        wbaVar.I = true;
        ArrayList arrayList = wbaVar.e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList.clear();
        for (int i = 0; i < arrayList2.size(); i++) {
            ((gj5) arrayList2.get(i)).setOnClickListener(null);
        }
        c();
        if (z) {
            this.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            this.b = animatorSet;
            animatorSet.addListener(new uba(this, arrayList2, b));
            ArrayList arrayList4 = this.f;
            arrayList4.clear();
            ArrayList arrayList5 = this.d;
            arrayList5.clear();
            this.e.clear();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                gj5 gj5Var = (gj5) arrayList2.get(i2);
                arrayList5.add(gj5Var);
                arrayList4.add(ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) View.SCALE_X, 1.0f, 0.01f));
                arrayList4.add(ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
                arrayList4.add(ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) View.ALPHA, 1.0f, 0.0f));
            }
        } else {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                removeView((View) arrayList2.get(i3));
            }
            arrayList3.clear();
            this.b = null;
            this.c = false;
            wbaVar.b.setAllowDrawCursor(true);
        }
        requestLayout();
    }

    public final void c() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.e;
        int i = 0;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = this.b;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((View) arrayList.get(i2)).setScaleX(1.0f);
                    ((View) arrayList.get(i2)).setScaleY(1.0f);
                    ((View) arrayList.get(i2)).setAlpha(1.0f);
                }
                while (i < arrayList2.size()) {
                    ((View) arrayList2.get(i)).setScaleX(0.0f);
                    ((View) arrayList2.get(i)).setScaleY(0.0f);
                    ((View) arrayList2.get(i)).setAlpha(0.0f);
                    i++;
                }
                arrayList.clear();
                arrayList2.clear();
                break;
            default:
                AnimatorSet animatorSet2 = this.b;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((View) arrayList.get(i3)).setScaleX(1.0f);
                    ((View) arrayList.get(i3)).setScaleY(1.0f);
                    ((View) arrayList.get(i3)).setAlpha(1.0f);
                }
                while (i < arrayList2.size()) {
                    ((View) arrayList2.get(i)).setScaleX(0.0f);
                    ((View) arrayList2.get(i)).setScaleY(0.0f);
                    ((View) arrayList2.get(i)).setAlpha(0.0f);
                    i++;
                }
                arrayList.clear();
                arrayList2.clear();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                int childCount = getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = getChildAt(i5);
                    childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                }
                break;
            default:
                int childCount2 = getChildCount();
                for (int i6 = 0; i6 < childCount2; i6++) {
                    View childAt2 = getChildAt(i6);
                    childAt2.layout(0, 0, childAt2.getMeasuredWidth(), childAt2.getMeasuredHeight());
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x033d  */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int E;
        int i3;
        int i4;
        ?? r7;
        int i5;
        int i6;
        int i7;
        int i8;
        char c;
        int E2;
        ?? r6;
        int i9;
        int i10;
        boolean z;
        int i11;
        int i12;
        float f;
        byte b = this.a;
        ScrollView scrollView = this.n;
        ArrayList arrayList = this.f;
        ArrayList arrayList2 = this.h;
        Property property = View.TRANSLATION_X;
        Property property2 = View.TRANSLATION_Y;
        switch (b) {
            case 0:
                wba wbaVar = (wba) scrollView;
                n7 n7Var = wbaVar.b;
                int childCount = getChildCount();
                int size = View.MeasureSpec.getSize(i);
                int M = size - bm.M(28.0f);
                int M2 = bm.M(10.0f);
                int M3 = bm.M(10.0f);
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (i13 < childCount) {
                    View childAt = getChildAt(i13);
                    int i16 = childCount;
                    if (childAt instanceof gj5) {
                        i5 = i13;
                        int i17 = i14;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                        boolean contains = arrayList2.contains(childAt);
                        if (contains || childAt.getMeasuredWidth() + i17 <= M) {
                            i6 = i17;
                        } else {
                            M2 = ms9.v(4.0f, childAt.getMeasuredHeight(), M2);
                            i6 = 0;
                        }
                        if (childAt.getMeasuredWidth() + i15 > M) {
                            M3 = ms9.v(4.0f, childAt.getMeasuredHeight(), M3);
                            i15 = 0;
                        }
                        int M4 = bm.M(14.0f) + i6;
                        if (!this.c) {
                            if (contains) {
                                childAt.setTranslationX(bm.M(14.0f) + i15);
                                childAt.setTranslationY(M3);
                            } else {
                                if (arrayList2.isEmpty()) {
                                    i7 = M;
                                    childAt.setTranslationX(M4);
                                    childAt.setTranslationY(M2);
                                } else {
                                    float f2 = M4;
                                    i7 = M;
                                    if (childAt.getTranslationX() != f2) {
                                        i8 = 1;
                                        c = 0;
                                        arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property, f2));
                                    } else {
                                        i8 = 1;
                                        c = 0;
                                    }
                                    float f3 = M2;
                                    if (childAt.getTranslationY() != f3) {
                                        float[] fArr = new float[i8];
                                        fArr[c] = f3;
                                        arrayList.add(ObjectAnimator.ofFloat(childAt, (Property<View, Float>) property2, fArr));
                                    }
                                }
                                if (!contains) {
                                    i6 = ms9.v(6.0f, childAt.getMeasuredWidth(), i6);
                                }
                                i15 = ms9.v(6.0f, childAt.getMeasuredWidth(), i15);
                                i14 = i6;
                            }
                        }
                        i7 = M;
                        if (!contains) {
                        }
                        i15 = ms9.v(6.0f, childAt.getMeasuredWidth(), i15);
                        i14 = i6;
                    } else {
                        i7 = M;
                        i5 = i13;
                    }
                    i13 = i5 + 1;
                    childCount = i16;
                    M = i7;
                }
                int i18 = M;
                int i19 = i14;
                if (bm.R1()) {
                    E = bm.M(376.0f) / 3;
                } else {
                    Point point = bm.q;
                    E = zs8.E(154.0f, Math.min(point.x, point.y), 3);
                }
                if (i18 - i19 < E) {
                    M2 += bm.M(36.0f);
                    i3 = 0;
                } else {
                    i3 = i19;
                }
                if (i18 - i15 < E) {
                    M3 += bm.M(36.0f);
                }
                n7Var.measure(View.MeasureSpec.makeMeasureSpec(i18 - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                n7Var.u(n7Var.getMeasuredWidth() > wbaVar.c, true);
                if (!this.c) {
                    int M5 = bm.M(38.0f) + M3;
                    int M6 = bm.M(16.0f) + i3;
                    wbaVar.J = M2;
                    if (this.b != null) {
                        int M7 = bm.M(38.0f) + M2;
                        float f4 = wbaVar.K;
                        float f5 = M7;
                        if (f4 != f5) {
                            i4 = 1;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f5);
                            ofFloat.addUpdateListener(new aaa(wbaVar, true ? 1 : 0));
                            arrayList.add(ofFloat);
                        } else {
                            i4 = 1;
                        }
                        float f6 = M6;
                        if (n7Var.getTranslationX() != f6) {
                            float[] fArr2 = new float[i4];
                            r7 = 0;
                            fArr2[0] = f6;
                            arrayList.add(ObjectAnimator.ofFloat(n7Var, (Property<n7, Float>) property, fArr2));
                        } else {
                            r7 = 0;
                        }
                        float translationY = n7Var.getTranslationY();
                        float f7 = wbaVar.J;
                        if (translationY != f7) {
                            float[] fArr3 = new float[i4];
                            fArr3[r7] = f7;
                            arrayList.add(ObjectAnimator.ofFloat(n7Var, (Property<n7, Float>) property2, fArr3));
                        }
                        n7Var.setAllowDrawCursor(r7);
                        this.b.playTogether(arrayList);
                        this.b.setDuration(180L);
                        this.b.setInterpolator(new LinearInterpolator());
                        this.b.start();
                        this.c = true;
                    } else {
                        wbaVar.K = M5;
                        n7Var.setTranslationX(M6);
                        n7Var.setTranslationY(wbaVar.J);
                    }
                } else if (this.b != null && !wbaVar.I && arrayList2.isEmpty()) {
                    n7Var.bringPointIntoView(n7Var.getSelectionStart());
                }
                setMeasuredDimension(size, (int) wbaVar.K);
                break;
            default:
                ojb ojbVar = (ojb) scrollView;
                cjb cjbVar = ojbVar.h;
                n7 n7Var2 = ojbVar.b;
                int childCount2 = getChildCount();
                int size2 = View.MeasureSpec.getSize(i);
                int M8 = size2 - bm.M(14.0f);
                int M9 = bm.M(10.0f);
                int M10 = bm.M(10.0f);
                int i20 = M9;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                while (i21 < childCount2) {
                    View childAt2 = getChildAt(i21);
                    cjb cjbVar2 = cjbVar;
                    if (childAt2 instanceof gj5) {
                        i9 = childCount2;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                        boolean contains2 = arrayList2.contains(childAt2);
                        if (contains2 || childAt2.getMeasuredWidth() + i22 <= M8) {
                            i10 = i22;
                        } else {
                            i20 = ms9.v(4.0f, childAt2.getMeasuredHeight(), i20);
                            i10 = 0;
                        }
                        if (childAt2.getMeasuredWidth() + i23 > M8) {
                            z = contains2;
                            M10 = ms9.v(4.0f, childAt2.getMeasuredHeight(), M10);
                            i11 = 0;
                        } else {
                            z = contains2;
                            i11 = i23;
                        }
                        int M11 = bm.M(7.0f) + i10;
                        i12 = M8;
                        if (!this.c) {
                            if (z) {
                                childAt2.setTranslationX(bm.M(7.0f) + i11);
                                childAt2.setTranslationY(M10);
                            } else if (arrayList2.isEmpty()) {
                                childAt2.setTranslationX(M11);
                                childAt2.setTranslationY(i20);
                            } else {
                                float f8 = M11;
                                if (childAt2.getTranslationX() != f8) {
                                    arrayList.add(ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) property, f8));
                                }
                                float f9 = i20;
                                if (childAt2.getTranslationY() != f9) {
                                    arrayList.add(ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) property2, f9));
                                }
                            }
                        }
                        if (z) {
                            f = 4.0f;
                        } else {
                            f = 4.0f;
                            i10 = ms9.v(4.0f, childAt2.getMeasuredWidth(), i10);
                        }
                        i23 = ms9.v(f, childAt2.getMeasuredWidth(), i11);
                        i22 = i10;
                    } else {
                        i9 = childCount2;
                        i12 = M8;
                    }
                    i21++;
                    cjbVar = cjbVar2;
                    childCount2 = i9;
                    M8 = i12;
                }
                cjb cjbVar3 = cjbVar;
                int i24 = M8;
                if (bm.R1()) {
                    E2 = bm.M(394.0f) / 3;
                } else {
                    Point point2 = bm.q;
                    E2 = zs8.E(136.0f, Math.min(point2.x, point2.y), 3);
                }
                if (i24 - i22 < E2) {
                    i20 += bm.M(36.0f);
                    i22 = 0;
                }
                if (i24 - i23 < E2) {
                    M10 += bm.M(36.0f);
                }
                n7Var2.measure(View.MeasureSpec.makeMeasureSpec(i24 - i22, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                n7Var2.u(n7Var2.getMeasuredWidth() > ojbVar.c, true);
                if (!this.c) {
                    int M12 = bm.M(38.0f) + M10;
                    int M13 = bm.M(16.0f) + i22;
                    ojbVar.J = i20;
                    if (this.b != null) {
                        int M14 = bm.M(38.0f) + i20;
                        ojbVar.L = M14;
                        float f10 = ojbVar.K;
                        float f11 = M14;
                        if (f10 != f11) {
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f10, f11);
                            boolean z2 = false;
                            ofFloat2.addUpdateListener(new mjb(ojbVar, z2 ? (byte) 1 : (byte) 0));
                            arrayList.add(ofFloat2);
                            r6 = z2;
                        } else {
                            r6 = 0;
                        }
                        float f12 = M13;
                        if (n7Var2.getTranslationX() != f12) {
                            float[] fArr4 = new float[1];
                            fArr4[r6] = f12;
                            arrayList.add(ObjectAnimator.ofFloat(n7Var2, (Property<n7, Float>) property, fArr4));
                        }
                        float translationY2 = n7Var2.getTranslationY();
                        float f13 = ojbVar.J;
                        if (translationY2 != f13) {
                            float[] fArr5 = new float[1];
                            fArr5[r6] = f13;
                            arrayList.add(ObjectAnimator.ofFloat(n7Var2, (Property<n7, Float>) property2, fArr5));
                        }
                        n7Var2.setAllowDrawCursor(r6);
                        this.b.playTogether(arrayList);
                        this.b.setDuration(180L);
                        this.b.setInterpolator(new LinearInterpolator());
                        this.b.start();
                        this.c = true;
                        if (cjbVar3 != null) {
                            cjbVar3.run();
                        }
                    } else {
                        ojbVar.L = M12;
                        ojbVar.K = M12;
                        n7Var2.setTranslationX(M13);
                        n7Var2.setTranslationY(ojbVar.J);
                        if (cjbVar3 != null) {
                            cjbVar3.run();
                        }
                        if (ojbVar.M) {
                            post(new u8b((Object) this, (byte) 19));
                            ojbVar.M = false;
                        }
                    }
                } else if (this.b != null) {
                    if (!ojbVar.I && arrayList2.isEmpty()) {
                        n7Var2.bringPointIntoView(n7Var2.getSelectionStart());
                    }
                    if (ojbVar.M) {
                        ojbVar.fullScroll(ov7.N1);
                        ojbVar.M = false;
                    }
                }
                setMeasuredDimension(size2, (int) ojbVar.K);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vba(ojb ojbVar, Context context) {
        super(context);
        this.n = ojbVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
    }
}
