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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yaa extends ViewGroup {
    public final /* synthetic */ byte a = 1;
    public AnimatorSet b;
    public boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final /* synthetic */ ScrollView n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yaa(zaa zaaVar, Context context) {
        super(context);
        this.n = zaaVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    public final void a() {
        hib hibVar = (hib) this.n;
        byte b = 1;
        hibVar.I = true;
        ArrayList arrayList = hibVar.e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList.clear();
        for (int i = 0; i < arrayList2.size(); i++) {
            ((mi5) arrayList2.get(i)).setOnClickListener(null);
        }
        c();
        this.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        animatorSet.addListener(new gib(this, arrayList2, b));
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        ArrayList arrayList5 = this.d;
        arrayList5.clear();
        this.e.clear();
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            mi5 mi5Var = (mi5) arrayList2.get(i2);
            arrayList5.add(mi5Var);
            arrayList4.add(ObjectAnimator.ofFloat(mi5Var, (Property<mi5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList4.add(ObjectAnimator.ofFloat(mi5Var, (Property<mi5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList4.add(ObjectAnimator.ofFloat(mi5Var, (Property<mi5, Float>) View.ALPHA, 1.0f, 0.0f));
        }
        requestLayout();
    }

    public final void b(boolean z) {
        zaa zaaVar = (zaa) this.n;
        byte b = 1;
        zaaVar.I = true;
        ArrayList arrayList = zaaVar.e;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = this.h;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
        arrayList.clear();
        for (int i = 0; i < arrayList2.size(); i++) {
            ((mi5) arrayList2.get(i)).setOnClickListener(null);
        }
        c();
        if (z) {
            this.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            this.b = animatorSet;
            animatorSet.addListener(new xaa(this, arrayList2, b));
            ArrayList arrayList4 = this.f;
            arrayList4.clear();
            ArrayList arrayList5 = this.d;
            arrayList5.clear();
            this.e.clear();
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                mi5 mi5Var = (mi5) arrayList2.get(i2);
                arrayList5.add(mi5Var);
                arrayList4.add(ObjectAnimator.ofFloat(mi5Var, (Property<mi5, Float>) View.SCALE_X, 1.0f, 0.01f));
                arrayList4.add(ObjectAnimator.ofFloat(mi5Var, (Property<mi5, Float>) View.SCALE_Y, 1.0f, 0.01f));
                arrayList4.add(ObjectAnimator.ofFloat(mi5Var, (Property<mi5, Float>) View.ALPHA, 1.0f, 0.0f));
            }
        } else {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                removeView((View) arrayList2.get(i3));
            }
            arrayList3.clear();
            this.b = null;
            this.c = false;
            zaaVar.b.setAllowDrawCursor(true);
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
    /* JADX WARN: Removed duplicated region for block: B:121:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0113  */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int E;
        int i3;
        ?? r5;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        char c;
        int E2;
        int i9;
        int i10;
        int i11;
        boolean z;
        int i12;
        int i13;
        int i14;
        float f;
        int i15;
        byte b = this.a;
        ScrollView scrollView = this.n;
        ArrayList arrayList = this.f;
        ArrayList arrayList2 = this.h;
        Property property = View.TRANSLATION_X;
        Property property2 = View.TRANSLATION_Y;
        switch (b) {
            case 0:
                zaa zaaVar = (zaa) scrollView;
                n7 n7Var = zaaVar.b;
                int childCount = getChildCount();
                int size = View.MeasureSpec.getSize(i);
                int M = size - bm.M(28.0f);
                int M2 = bm.M(10.0f);
                int M3 = bm.M(10.0f);
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                while (i16 < childCount) {
                    View childAt = getChildAt(i16);
                    int i19 = childCount;
                    if (childAt instanceof mi5) {
                        i5 = i16;
                        int i20 = i17;
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                        boolean contains = arrayList2.contains(childAt);
                        if (contains || childAt.getMeasuredWidth() + i20 <= M) {
                            i6 = i20;
                        } else {
                            M2 = op9.w(4.0f, childAt.getMeasuredHeight(), M2);
                            i6 = 0;
                        }
                        if (childAt.getMeasuredWidth() + i18 > M) {
                            M3 = op9.w(4.0f, childAt.getMeasuredHeight(), M3);
                            i18 = 0;
                        }
                        int M4 = bm.M(14.0f) + i6;
                        if (!this.c) {
                            if (contains) {
                                childAt.setTranslationX(bm.M(14.0f) + i18);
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
                                    i6 = op9.w(6.0f, childAt.getMeasuredWidth(), i6);
                                }
                                i18 = op9.w(6.0f, childAt.getMeasuredWidth(), i18);
                                i17 = i6;
                            }
                        }
                        i7 = M;
                        if (!contains) {
                        }
                        i18 = op9.w(6.0f, childAt.getMeasuredWidth(), i18);
                        i17 = i6;
                    } else {
                        i7 = M;
                        i5 = i16;
                    }
                    i16 = i5 + 1;
                    childCount = i19;
                    M = i7;
                }
                int i21 = M;
                int i22 = i17;
                if (bm.R1()) {
                    E = bm.M(376.0f) / 3;
                } else {
                    Point point = bm.q;
                    E = js8.E(154.0f, Math.min(point.x, point.y), 3);
                }
                if (i21 - i22 < E) {
                    M2 += bm.M(36.0f);
                    i3 = 0;
                } else {
                    i3 = i22;
                }
                if (i21 - i18 < E) {
                    M3 += bm.M(36.0f);
                }
                n7Var.measure(View.MeasureSpec.makeMeasureSpec(i21 - i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                n7Var.u(n7Var.getMeasuredWidth() > zaaVar.c, true);
                if (!this.c) {
                    int M5 = bm.M(38.0f) + M3;
                    int M6 = bm.M(16.0f) + i3;
                    zaaVar.J = M2;
                    if (this.b != null) {
                        int M7 = bm.M(38.0f) + M2;
                        float f4 = zaaVar.K;
                        float f5 = M7;
                        if (f4 != f5) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f5);
                            ofFloat.addUpdateListener(new y8a(zaaVar, (byte) 2));
                            arrayList.add(ofFloat);
                        }
                        float f6 = M6;
                        if (n7Var.getTranslationX() != f6) {
                            i4 = 1;
                            r5 = 0;
                            arrayList.add(ObjectAnimator.ofFloat(n7Var, (Property<n7, Float>) property, f6));
                        } else {
                            r5 = 0;
                            i4 = 1;
                        }
                        float translationY = n7Var.getTranslationY();
                        float f7 = zaaVar.J;
                        if (translationY != f7) {
                            float[] fArr2 = new float[i4];
                            fArr2[r5] = f7;
                            arrayList.add(ObjectAnimator.ofFloat(n7Var, (Property<n7, Float>) property2, fArr2));
                        }
                        n7Var.setAllowDrawCursor(r5);
                        this.b.playTogether(arrayList);
                        this.b.setDuration(180L);
                        this.b.setInterpolator(new LinearInterpolator());
                        this.b.start();
                        this.c = true;
                    } else {
                        zaaVar.K = M5;
                        n7Var.setTranslationX(M6);
                        n7Var.setTranslationY(zaaVar.J);
                    }
                } else if (this.b != null && !zaaVar.I && arrayList2.isEmpty()) {
                    n7Var.bringPointIntoView(n7Var.getSelectionStart());
                }
                setMeasuredDimension(size, (int) zaaVar.K);
                break;
            default:
                hib hibVar = (hib) scrollView;
                vhb vhbVar = hibVar.h;
                n7 n7Var2 = hibVar.b;
                int childCount2 = getChildCount();
                int size2 = View.MeasureSpec.getSize(i);
                int M8 = size2 - bm.M(14.0f);
                int M9 = bm.M(10.0f);
                int M10 = bm.M(10.0f);
                int i23 = M9;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                while (i24 < childCount2) {
                    View childAt2 = getChildAt(i24);
                    vhb vhbVar2 = vhbVar;
                    if (childAt2 instanceof mi5) {
                        i10 = childCount2;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                        boolean contains2 = arrayList2.contains(childAt2);
                        if (contains2 || childAt2.getMeasuredWidth() + i25 <= M8) {
                            i11 = i25;
                        } else {
                            i23 = op9.w(4.0f, childAt2.getMeasuredHeight(), i23);
                            i11 = 0;
                        }
                        if (childAt2.getMeasuredWidth() + i26 > M8) {
                            z = contains2;
                            M10 = op9.w(4.0f, childAt2.getMeasuredHeight(), M10);
                            i12 = 0;
                        } else {
                            z = contains2;
                            i12 = i26;
                        }
                        int M11 = bm.M(7.0f) + i11;
                        i13 = M8;
                        if (!this.c) {
                            if (z) {
                                childAt2.setTranslationX(bm.M(7.0f) + i12);
                                childAt2.setTranslationY(M10);
                            } else {
                                if (arrayList2.isEmpty()) {
                                    i14 = M10;
                                    childAt2.setTranslationX(M11);
                                    childAt2.setTranslationY(i23);
                                } else {
                                    float f8 = M11;
                                    i14 = M10;
                                    if (childAt2.getTranslationX() != f8) {
                                        i15 = 1;
                                        arrayList.add(ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) property, f8));
                                    } else {
                                        i15 = 1;
                                    }
                                    float f9 = i23;
                                    if (childAt2.getTranslationY() != f9) {
                                        float[] fArr3 = new float[i15];
                                        fArr3[0] = f9;
                                        arrayList.add(ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) property2, fArr3));
                                    }
                                }
                                if (z) {
                                    f = 4.0f;
                                    i11 = op9.w(4.0f, childAt2.getMeasuredWidth(), i11);
                                } else {
                                    f = 4.0f;
                                }
                                i26 = op9.w(f, childAt2.getMeasuredWidth(), i12);
                                M10 = i14;
                                i25 = i11;
                            }
                        }
                        i14 = M10;
                        if (z) {
                        }
                        i26 = op9.w(f, childAt2.getMeasuredWidth(), i12);
                        M10 = i14;
                        i25 = i11;
                    } else {
                        i10 = childCount2;
                        i13 = M8;
                    }
                    i24++;
                    vhbVar = vhbVar2;
                    childCount2 = i10;
                    M8 = i13;
                }
                vhb vhbVar3 = vhbVar;
                int i27 = M8;
                if (bm.R1()) {
                    E2 = bm.M(394.0f) / 3;
                } else {
                    Point point2 = bm.q;
                    E2 = js8.E(136.0f, Math.min(point2.x, point2.y), 3);
                }
                if (i27 - i25 < E2) {
                    i23 += bm.M(36.0f);
                    i25 = 0;
                }
                if (i27 - i26 < E2) {
                    M10 += bm.M(36.0f);
                }
                n7Var2.measure(View.MeasureSpec.makeMeasureSpec(i27 - i25, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(28.0f), TLObject.FLAG_30));
                n7Var2.u(n7Var2.getMeasuredWidth() > hibVar.c, true);
                if (!this.c) {
                    int M12 = bm.M(38.0f) + M10;
                    int M13 = bm.M(16.0f) + i25;
                    hibVar.J = i23;
                    if (this.b != null) {
                        int M14 = bm.M(38.0f) + i23;
                        hibVar.L = M14;
                        float f10 = hibVar.K;
                        float f11 = M14;
                        if (f10 != f11) {
                            i9 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f10, f11);
                            ofFloat2.addUpdateListener(new whb(hibVar, 1 == true ? 1 : 0));
                            arrayList.add(ofFloat2);
                        } else {
                            i9 = 1;
                        }
                        float f12 = M13;
                        if (n7Var2.getTranslationX() != f12) {
                            float[] fArr4 = new float[i9];
                            fArr4[0] = f12;
                            arrayList.add(ObjectAnimator.ofFloat(n7Var2, (Property<n7, Float>) property, fArr4));
                        }
                        float translationY2 = n7Var2.getTranslationY();
                        float f13 = hibVar.J;
                        if (translationY2 != f13) {
                            float[] fArr5 = new float[i9];
                            fArr5[0] = f13;
                            arrayList.add(ObjectAnimator.ofFloat(n7Var2, (Property<n7, Float>) property2, fArr5));
                        }
                        n7Var2.setAllowDrawCursor(false);
                        this.b.playTogether(arrayList);
                        this.b.setDuration(180L);
                        this.b.setInterpolator(new LinearInterpolator());
                        this.b.start();
                        this.c = true;
                        if (vhbVar3 != null) {
                            vhbVar3.run();
                        }
                    } else {
                        hibVar.L = M12;
                        hibVar.K = M12;
                        n7Var2.setTranslationX(M13);
                        n7Var2.setTranslationY(hibVar.J);
                        if (vhbVar3 != null) {
                            vhbVar3.run();
                        }
                        if (hibVar.M) {
                            post(new n7b((Object) this, (byte) 18));
                            hibVar.M = false;
                        }
                    }
                } else if (this.b != null) {
                    if (!hibVar.I && arrayList2.isEmpty()) {
                        n7Var2.bringPointIntoView(n7Var2.getSelectionStart());
                    }
                    if (hibVar.M) {
                        hibVar.fullScroll(dv7.N1);
                        hibVar.M = false;
                    }
                }
                setMeasuredDimension(size2, (int) hibVar.K);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yaa(hib hibVar, Context context) {
        super(context);
        this.n = hibVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
    }
}
