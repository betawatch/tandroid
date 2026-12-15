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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ f17 c;

    public z07(f17 f17Var, HashMap hashMap, HashMap hashMap2) {
        this.c = f17Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        z28 z28Var;
        m27 m27Var;
        f17 f17Var = this.c;
        f17Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = f17Var.Y;
        if (hashSet == null || f17Var.Z == null) {
            return;
        }
        int size = hashSet.size() - f17Var.Z.size();
        boolean z = true;
        v07 v07Var = new v07(f17Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = f17Var.V.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = f17Var.V.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = f17Var.V.getChildAt(i);
            m27 m27Var2 = (m27) f17Var.W.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(m27Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (f17Var.f0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = f17Var.Y;
            if (hashSet2 == null || !hashSet2.contains(m27Var2)) {
                m27Var = m27Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                m27Var = m27Var2;
                alphaAnimation.setDuration(f17Var.z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(f17Var.y0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(f17Var.B0);
            if (!z2) {
                animationSet.setAnimationListener(v07Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            m27 m27Var3 = m27Var;
            hashMap.remove(m27Var3);
            hashMap2.remove(m27Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            m27 m27Var4 = (m27) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(m27Var4);
            if (f17Var.Z.contains(m27Var4)) {
                z28Var = new z28(bitmapDrawable, rect2);
                z28Var.h = 0.0f;
                z28Var.e = f17Var.A0;
                z28Var.d = f17Var.B0;
            } else {
                int i3 = f17Var.f0 * size;
                z28 z28Var2 = new z28(bitmapDrawable, rect2);
                z28Var2.g = i3;
                z28Var2.e = f17Var.y0;
                z28Var2.d = f17Var.B0;
                z28Var2.l = new xt4(f17Var, m27Var4, false, (byte) 8);
                f17Var.a0.add(m27Var4);
                z28Var = z28Var2;
            }
            f17Var.V.a.add(z28Var);
        }
    }
}
