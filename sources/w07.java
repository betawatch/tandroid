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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class w07 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ c17 c;

    public w07(c17 c17Var, HashMap hashMap, HashMap hashMap2) {
        this.c = c17Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        v28 v28Var;
        j27 j27Var;
        c17 c17Var = this.c;
        c17Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = c17Var.Y;
        if (hashSet == null || c17Var.Z == null) {
            return;
        }
        int size = hashSet.size() - c17Var.Z.size();
        boolean z = true;
        s07 s07Var = new s07(c17Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = c17Var.V.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = c17Var.V.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = c17Var.V.getChildAt(i);
            j27 j27Var2 = (j27) c17Var.W.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(j27Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (c17Var.f0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = c17Var.Y;
            if (hashSet2 == null || !hashSet2.contains(j27Var2)) {
                j27Var = j27Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                j27Var = j27Var2;
                alphaAnimation.setDuration(c17Var.z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(c17Var.y0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(c17Var.B0);
            if (!z2) {
                animationSet.setAnimationListener(s07Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            j27 j27Var3 = j27Var;
            hashMap.remove(j27Var3);
            hashMap2.remove(j27Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            j27 j27Var4 = (j27) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(j27Var4);
            if (c17Var.Z.contains(j27Var4)) {
                v28Var = new v28(bitmapDrawable, rect2);
                v28Var.h = 0.0f;
                v28Var.e = c17Var.A0;
                v28Var.d = c17Var.B0;
            } else {
                int i3 = c17Var.f0 * size;
                v28 v28Var2 = new v28(bitmapDrawable, rect2);
                v28Var2.g = i3;
                v28Var2.e = c17Var.y0;
                v28Var2.d = c17Var.B0;
                v28Var2.l = new vt4(c17Var, j27Var4, false, (byte) 8);
                c17Var.a0.add(j27Var4);
                v28Var = v28Var2;
            }
            c17Var.V.a.add(v28Var);
        }
    }
}
