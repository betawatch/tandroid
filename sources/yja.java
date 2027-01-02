// default package

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yja extends LinearLayout {
    public final sja a;
    public final boolean b;
    public final HashMap c;
    public final ArrayList d;
    public final j86 e;
    public boolean f;

    public yja(Context context, sja sjaVar, boolean z) {
        super(context);
        this.c = new HashMap();
        this.d = new ArrayList();
        this.e = new j86(new wja(this), q33.h, 380L);
        this.f = true;
        this.a = sjaVar;
        this.b = z;
        setOrientation(0);
        setGravity(21);
    }

    public static int e(View view) {
        int measuredWidth;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (view.getMeasuredWidth() > 0 || (measuredWidth = layoutParams.width) <= 0) {
            measuredWidth = view.getMeasuredWidth();
        }
        return measuredWidth + layoutParams.leftMargin + layoutParams.rightMargin;
    }

    public static boolean g(View view) {
        if (view.getVisibility() != 8) {
            return !(view instanceof zja) || ((zja) view).I0;
        }
        return false;
    }

    public final zja a(int i, int i2) {
        return b(i, i2, null, null, pm.M(48.0f), null);
    }

    public final zja b(int i, int i2, String str, Drawable drawable, int i3, String str2) {
        LinearLayout.LayoutParams layoutParams;
        Context context = getContext();
        sja sjaVar = this.a;
        boolean z = this.b;
        zja zjaVar = new zja(context, this, z ? sjaVar.x0 : sjaVar.w0, z ? sjaVar.v0 : sjaVar.u0, str != null, sjaVar.a);
        zjaVar.setTag(Integer.valueOf(i));
        if (str != null) {
            zjaVar.I.setText(str);
            if (i3 == 0) {
                i3 = -2;
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int M = pm.M(6.0f);
            layoutParams.rightMargin = M;
            layoutParams.leftMargin = M;
        } else {
            boolean z2 = drawable instanceof n39;
            p39 p39Var = zjaVar.y;
            if (z2) {
                p39Var.setAnimation((n39) drawable);
            } else if (drawable != null) {
                p39Var.setImageDrawable(drawable);
            } else if (i2 != 0) {
                p39Var.setImageResource(i2);
            }
            layoutParams = new LinearLayout.LayoutParams(i3, -1);
            int i4 = -pm.M(5.0f);
            layoutParams.rightMargin = i4;
            layoutParams.leftMargin = i4;
        }
        addView(zjaVar, -1, layoutParams);
        zjaVar.setOnClickListener(new ag((Object) this, (Object) zjaVar, i, (byte) 17));
        if (str2 != null) {
            zjaVar.setContentDescription(str2);
        }
        return zjaVar;
    }

    public final zja c(int i, int i2, int i3, String str) {
        return b(i, i2, null, null, i3, str);
    }

    public final void d() {
        int i;
        Iterator it = this.c.values().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            } else {
                ((xja) it.next()).b = false;
            }
        }
        float width = getWidth() - getPaddingRight();
        j86 j86Var = this.e;
        float f = j86Var.d.f.a;
        float min = Math.min(1.0f, getPillWidth() / pm.M(46.0f));
        ArrayList arrayList = j86Var.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g86 g86Var = (g86) obj;
            xja xjaVar = (xja) g86Var.a;
            View view = xjaVar.a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            RectF b = g86Var.b();
            xjaVar.b = true;
            view.setTranslationX((((width - Math.max(f, b.right)) + b.left) + layoutParams.leftMargin) - view.getLeft());
            xjaVar.c(g86Var.c(), min);
        }
    }

    public final void f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof t7) {
                ((t7) childAt).p();
            }
        }
    }

    public float getPillWidth() {
        i86 i86Var = this.e.d;
        return (pm.M(8.0f) * i86Var.c.a) + i86Var.f.a;
    }

    public float getTargetPillWidth() {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i = 0; i < childCount; i++) {
            if (g(getChildAt(i))) {
                f += e(r4);
            }
        }
        if (f > 0.0f) {
            return f + pm.M(8.0f);
        }
        return 0.0f;
    }

    public final void h() {
        int i;
        sja sjaVar = this.a;
        boolean z = this.b;
        int i2 = z ? sjaVar.v0 : sjaVar.u0;
        int i3 = z ? sjaVar.x0 : sjaVar.w0;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                TextView textView = t7Var.I;
                t7Var.setIconColor(i2);
                if (textView != null) {
                    textView.setTextColor(i2);
                    i = 5;
                } else {
                    i = 1;
                }
                t7Var.setBackground(eve.d0(i3, i, -1));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        HashMap hashMap;
        super.onLayout(z, i, i2, i3, i4);
        ArrayList arrayList = this.d;
        arrayList.clear();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            hashMap = this.c;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            xja xjaVar = (xja) hashMap.get(childAt);
            if (xjaVar != null && g(childAt)) {
                arrayList.add(xjaVar);
            }
            i5++;
        }
        this.e.m(arrayList, !this.f && isLaidOut());
        this.f = false;
        d();
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            View childAt2 = getChildAt(i6);
            xja xjaVar2 = (xja) hashMap.get(childAt2);
            if (xjaVar2 != null && !xjaVar2.b && childAt2.getVisibility() != 8 && !g(childAt2)) {
                if (childAt2 instanceof zja) {
                    ((zja) childAt2).Y();
                } else {
                    childAt2.setVisibility(8);
                }
            }
        }
        this.a.invalidate();
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.c.put(view, new xja(view));
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view);
    }
}
