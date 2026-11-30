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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zv6 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ fw6 c;

    public zv6(fw6 fw6Var, HashMap hashMap, HashMap hashMap2) {
        this.c = fw6Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        jw7 jw7Var;
        nx6 nx6Var;
        fw6 fw6Var = this.c;
        fw6Var.V.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = fw6Var.Y;
        if (hashSet == null || fw6Var.Z == null) {
            return;
        }
        int size = hashSet.size() - fw6Var.Z.size();
        boolean z = true;
        vv6 vv6Var = new vv6(fw6Var, 1 == true ? 1 : 0);
        int firstVisiblePosition = fw6Var.V.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = fw6Var.V.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = fw6Var.V.getChildAt(i);
            nx6 nx6Var2 = (nx6) fw6Var.W.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(nx6Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (fw6Var.f0 * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = fw6Var.Y;
            if (hashSet2 == null || !hashSet2.contains(nx6Var2)) {
                nx6Var = nx6Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                nx6Var = nx6Var2;
                alphaAnimation.setDuration(fw6Var.z0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(fw6Var.y0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(fw6Var.B0);
            if (!z2) {
                animationSet.setAnimationListener(vv6Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            nx6 nx6Var3 = nx6Var;
            hashMap.remove(nx6Var3);
            hashMap2.remove(nx6Var3);
            i++;
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            nx6 nx6Var4 = (nx6) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(nx6Var4);
            if (fw6Var.Z.contains(nx6Var4)) {
                jw7Var = new jw7(bitmapDrawable, rect2);
                jw7Var.h = 0.0f;
                jw7Var.e = fw6Var.A0;
                jw7Var.d = fw6Var.B0;
            } else {
                int i3 = fw6Var.f0 * size;
                jw7 jw7Var2 = new jw7(bitmapDrawable, rect2);
                jw7Var2.g = i3;
                jw7Var2.e = fw6Var.y0;
                jw7Var2.d = fw6Var.B0;
                jw7Var2.l = new rn4(fw6Var, nx6Var4, false, (byte) 10);
                fw6Var.a0.add(nx6Var4);
                jw7Var = jw7Var2;
            }
            fw6Var.V.a.add(jw7Var);
        }
    }
}
