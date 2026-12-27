// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v62 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v62(Object obj, ht4 ht4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = ht4Var;
        this.c = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v29 */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i;
        byte b = this.a;
        int i2 = this.c;
        ht4 ht4Var = this.b;
        Object obj = this.d;
        int i3 = 2;
        switch (b) {
            case 0:
                x62 x62Var = (x62) obj;
                y62 y62Var = x62Var.b0;
                y62Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = y62Var.N.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (0; i < childCount; i + 1) {
                    View childAt = y62Var.N.getChildAt(i);
                    if (ht4Var != null) {
                        y62Var.N.getClass();
                        i = RecyclerView.U(childAt) < i2 ? i + 1 : 0;
                    }
                    childAt.setAlpha(0.0f);
                    int min = (int) ((Math.min(y62Var.N.getMeasuredHeight(), Math.max(0, childAt.getTop())) / y62Var.N.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay(min);
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new u62(this));
                x62Var.Y.d();
                animatorSet.start();
                if (ht4Var != null && ht4Var.getParent() == null) {
                    y62Var.N.addView(ht4Var);
                    bo9 layoutManager = y62Var.N.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(ht4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ht4Var, (Property<ht4, Float>) View.ALPHA, ht4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new u62(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                gk2 gk2Var = (gk2) obj;
                gk2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = gk2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = gk2Var.c.getChildAt(i4);
                    if (childAt2 != ht4Var) {
                        gk2Var.c.getClass();
                        if (RecyclerView.U(childAt2) >= i2) {
                            childAt2.setAlpha(0.0f);
                            int min2 = (int) ((Math.min(gk2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / gk2Var.c.getMeasuredHeight()) * 100.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay(min2);
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (ht4Var != null && ht4Var.getParent() == null) {
                    gk2Var.c.addView(ht4Var);
                    bo9 layoutManager2 = gk2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(ht4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ht4Var, (Property<ht4, Float>) View.ALPHA, ht4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new pi2(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                np4 np4Var = (np4) obj;
                np4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                cw cwVar = np4Var.b;
                int childCount3 = cwVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = cwVar.getChildAt(i5);
                    if (ht4Var != null) {
                        cwVar.getClass();
                        if (RecyclerView.U(childAt3) < i2) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    int min3 = (int) ((Math.min(cwVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / cwVar.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay(min3);
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new cp4(this));
                np4Var.p0.d();
                animatorSet3.start();
                if (ht4Var != null && ht4Var.getParent() == null) {
                    cwVar.addView(ht4Var);
                    bo9 layoutManager3 = cwVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(ht4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ht4Var, (Property<ht4, Float>) View.ALPHA, ht4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new cp4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                um9 um9Var = (um9) obj;
                SparseArray sparseArray = um9Var.b;
                pn9 pn9Var = um9Var.a;
                pn9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                um9Var.h.remove(this);
                int childCount4 = pn9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = pn9Var.getChildAt(i6);
                    pn9Var.getClass();
                    int U = RecyclerView.U(childAt4);
                    if (childAt4 != ht4Var && U >= i2 - 1 && sparseArray.get(U, null) == null) {
                        sparseArray.put(U, Float.valueOf(0.0f));
                        um9Var.d = true;
                        pn9Var.invalidate();
                        float[] fArr = new float[i3];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new tz0(this, U, i3));
                        ofFloat7.addListener(new dp(this, U, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(pn9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / pn9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i3 = 2;
                }
                um9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new ag8(this, animatorSet4, (byte) 10));
                return false;
        }
    }
}
