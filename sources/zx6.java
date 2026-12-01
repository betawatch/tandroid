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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zx6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ fy6 c;

    public zx6(fy6 fy6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = fy6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        ty7 ty7Var;
        nz6 nz6Var;
        fy6 fy6Var = this.c;
        fy6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = fy6Var.Y;
        if (hashSet == null || fy6Var.Z == null) {
            return;
        }
        int size = hashSet.size() - fy6Var.Z.size();
        boolean z = true;
        vx6 vx6Var = new vx6(fy6Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = fy6Var.V.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = fy6Var.V.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = fy6Var.V.getChildAt(i);
            nz6 nz6Var2 = (nz6) fy6Var.W.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(nz6Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (fy6Var.f0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = fy6Var.Y;
            if (hashSet2 == null || !hashSet2.contains(nz6Var2)) {
                nz6Var = nz6Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                nz6Var = nz6Var2;
                alphaAnimation.setDuration(fy6Var.z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(fy6Var.y0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(fy6Var.B0);
            if (!z2) {
                animationSet.setAnimationListener(vx6Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            nz6 nz6Var3 = nz6Var;
            hashMap.remove(nz6Var3);
            hashMap2.remove(nz6Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            nz6 nz6Var4 = (nz6) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(nz6Var4);
            if (fy6Var.Z.contains(nz6Var4)) {
                ty7Var = new ty7(bitmapDrawable, rect2);
                ty7Var.h = 0.0f;
                ty7Var.e = fy6Var.A0;
                ty7Var.d = fy6Var.B0;
            } else {
                int i3 = fy6Var.f0 * size;
                ty7 ty7Var2 = new ty7(bitmapDrawable, rect2);
                ty7Var2.g = i3;
                ty7Var2.e = fy6Var.y0;
                ty7Var2.d = fy6Var.B0;
                ty7Var2.l = new ap4(fy6Var, nz6Var4, false, (byte) 9);
                fy6Var.a0.add(nz6Var4);
                ty7Var = ty7Var2;
            }
            fy6Var.V.a.add(ty7Var);
        }
    }
}
