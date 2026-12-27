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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class y77 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ e87 c;

    public y77(e87 e87Var, HashMap hashMap, HashMap hashMap2) {
        this.c = e87Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        ya8 ya8Var;
        l97 l97Var;
        e87 e87Var = this.c;
        e87Var.Y.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = e87Var.b0;
        if (hashSet == null || e87Var.c0 == null) {
            return;
        }
        int size = hashSet.size() - e87Var.c0.size();
        boolean z = true;
        u77 u77Var = new u77(e87Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = e87Var.Y.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = e87Var.Y.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = e87Var.Y.getChildAt(i);
            l97 l97Var2 = (l97) e87Var.Z.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(l97Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (e87Var.i0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = e87Var.b0;
            if (hashSet2 == null || !hashSet2.contains(l97Var2)) {
                l97Var = l97Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                l97Var = l97Var2;
                alphaAnimation.setDuration(e87Var.C0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(e87Var.B0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(e87Var.E0);
            if (!z2) {
                animationSet.setAnimationListener(u77Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            l97 l97Var3 = l97Var;
            hashMap.remove(l97Var3);
            hashMap2.remove(l97Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            l97 l97Var4 = (l97) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(l97Var4);
            if (e87Var.c0.contains(l97Var4)) {
                ya8Var = new ya8(bitmapDrawable, rect2);
                ya8Var.h = 0.0f;
                ya8Var.e = e87Var.D0;
                ya8Var.d = e87Var.E0;
            } else {
                int i3 = e87Var.i0 * size;
                ya8 ya8Var2 = new ya8(bitmapDrawable, rect2);
                ya8Var2.g = i3;
                ya8Var2.e = e87Var.B0;
                ya8Var2.d = e87Var.E0;
                ya8Var2.l = new ti4(e87Var, l97Var4, false, (byte) 12);
                e87Var.d0.add(l97Var4);
                ya8Var = ya8Var2;
            }
            e87Var.Y.a.add(ya8Var);
        }
    }
}
