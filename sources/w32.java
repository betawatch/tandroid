// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w32 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ w32(Object obj, pl4 pl4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = pl4Var;
        this.c = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i;
        byte b = this.a;
        int i2 = this.c;
        pl4 pl4Var = this.b;
        Object obj = this.d;
        int i3 = 2;
        switch (b) {
            case 0:
                y32 y32Var = (y32) obj;
                z32 z32Var = y32Var.Y;
                z32Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = z32Var.r.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (0; i < childCount; i + 1) {
                    View childAt = z32Var.r.getChildAt(i);
                    if (pl4Var != null) {
                        z32Var.r.getClass();
                        i = RecyclerView.S(childAt) < i2 ? i + 1 : 0;
                    }
                    childAt.setAlpha(0.0f);
                    int min = (int) ((Math.min(z32Var.r.getMeasuredHeight(), Math.max(0, childAt.getTop())) / z32Var.r.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay(min);
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new v32(this));
                y32Var.V.d();
                animatorSet.start();
                if (pl4Var != null && pl4Var.getParent() == null) {
                    z32Var.r.addView(pl4Var);
                    y99 layoutManager = z32Var.r.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(pl4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(pl4Var, (Property<pl4, Float>) View.ALPHA, pl4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new v32(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                kg2 kg2Var = (kg2) obj;
                kg2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = kg2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = kg2Var.c.getChildAt(i4);
                    if (childAt2 != pl4Var) {
                        kg2Var.c.getClass();
                        if (RecyclerView.S(childAt2) >= i2) {
                            childAt2.setAlpha(0.0f);
                            int min2 = (int) ((Math.min(kg2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / kg2Var.c.getMeasuredHeight()) * 100.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay(min2);
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (pl4Var != null && pl4Var.getParent() == null) {
                    kg2Var.c.addView(pl4Var);
                    y99 layoutManager2 = kg2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(pl4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(pl4Var, (Property<pl4, Float>) View.ALPHA, pl4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new lb1(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                vh4 vh4Var = (vh4) obj;
                vh4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                fu fuVar = vh4Var.b;
                int childCount3 = fuVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = fuVar.getChildAt(i5);
                    if (pl4Var != null) {
                        fuVar.getClass();
                        if (RecyclerView.S(childAt3) < i2) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    int min3 = (int) ((Math.min(fuVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / fuVar.getMeasuredHeight()) * 100.0f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay(min3);
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new kh4(this));
                vh4Var.m0.d();
                animatorSet3.start();
                if (pl4Var != null && pl4Var.getParent() == null) {
                    fuVar.addView(pl4Var);
                    y99 layoutManager3 = fuVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(pl4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(pl4Var, (Property<pl4, Float>) View.ALPHA, pl4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new kh4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                q89 q89Var = (q89) obj;
                SparseArray sparseArray = q89Var.b;
                l99 l99Var = q89Var.a;
                l99Var.getViewTreeObserver().removeOnPreDrawListener(this);
                q89Var.h.remove(this);
                int childCount4 = l99Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = l99Var.getChildAt(i6);
                    l99Var.getClass();
                    int S = RecyclerView.S(childAt4);
                    if (childAt4 != pl4Var && S >= i2 - 1 && sparseArray.get(S, null) == null) {
                        sparseArray.put(S, Float.valueOf(0.0f));
                        q89Var.d = true;
                        l99Var.invalidate();
                        float[] fArr = new float[i3];
                        // fill-array-data instruction
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new dx0(this, S, (byte) 3));
                        ofFloat7.addListener(new cn(this, S, (byte) 9));
                        ofFloat7.setStartDelay((int) ((Math.min(l99Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / l99Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i3 = 2;
                }
                q89Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new xf8(this, animatorSet4, (byte) 8));
                return false;
        }
    }
}
