// default package

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class yx6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ey6 c;

    public yx6(ey6 ey6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = ey6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        uy7 uy7Var;
        mz6 mz6Var;
        ey6 ey6Var = this.c;
        ey6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = ey6Var.Y;
        if (hashSet == null || ey6Var.Z == null) {
            return;
        }
        int size = hashSet.size() - ey6Var.Z.size();
        boolean z = true;
        ux6 ux6Var = new ux6(ey6Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = ey6Var.V.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = ey6Var.V.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = ey6Var.V.getChildAt(i);
            mz6 mz6Var2 = (mz6) ey6Var.W.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(mz6Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (ey6Var.f0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = ey6Var.Y;
            if (hashSet2 == null || !hashSet2.contains(mz6Var2)) {
                mz6Var = mz6Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                mz6Var = mz6Var2;
                alphaAnimation.setDuration(ey6Var.z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(ey6Var.y0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(ey6Var.B0);
            if (!z2) {
                animationSet.setAnimationListener(ux6Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            mz6 mz6Var3 = mz6Var;
            hashMap.remove(mz6Var3);
            hashMap2.remove(mz6Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            mz6 mz6Var4 = (mz6) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(mz6Var4);
            if (ey6Var.Z.contains(mz6Var4)) {
                uy7Var = new uy7(bitmapDrawable, rect2);
                uy7Var.h = 0.0f;
                uy7Var.e = ey6Var.A0;
                uy7Var.d = ey6Var.B0;
            } else {
                int i3 = ey6Var.f0 * size;
                uy7 uy7Var2 = new uy7(bitmapDrawable, rect2);
                uy7Var2.g = i3;
                uy7Var2.e = ey6Var.y0;
                uy7Var2.d = ey6Var.B0;
                uy7Var2.l = new zo4(ey6Var, mz6Var4, false, (byte) 9);
                ey6Var.a0.add(mz6Var4);
                uy7Var = uy7Var2;
            }
            ey6Var.V.a.add(uy7Var);
        }
    }
}
