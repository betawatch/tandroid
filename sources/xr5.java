// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class xr5 extends FrameLayout {
    public int a;
    public final byte b;
    public final byte c;
    public final TextView d;
    public final kp e;
    public final p5b f;
    public int h;
    public final boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public xr5(Context context, int i, int i2, int i3, int i4, boolean z, boolean z2, h8c h8cVar) {
        super(context);
        this.h = 40;
        this.b = i2;
        this.c = i4;
        this.n = z2;
        if (z2) {
            kp kpVar = new kp(getContext(), false, false, false);
            this.e = kpVar;
            kpVar.setTextSize(cn.M(14.0f));
            kpVar.setTypeface(cn.o());
            kpVar.setGravity((xo6.a0 ? 5 : 3) | 16);
            n9c.U(kpVar, i, h8cVar);
            kpVar.setTag(Integer.valueOf(i));
            kpVar.getDrawable().r(true, false);
            float f = i2;
            addView(kpVar, mgf.d(-1, this.h - i3, (xo6.a0 ? 5 : 3) | 48, f, i3, f, z ? 0.0f : i4));
        } else {
            TextView textView = new TextView(getContext());
            this.d = textView;
            ax2.t(textView, 1, 14.0f);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity((xo6.a0 ? 5 : 3) | 16);
            textView.setMinHeight(cn.M(this.h - i3));
            n9c.X(textView, i, h8cVar);
            textView.setTag(Integer.valueOf(i));
            float f2 = i2;
            addView(textView, mgf.d(-1, -1.0f, (xo6.a0 ? 5 : 3) | 48, f2, i3, f2, z ? 0.0f : i4));
        }
        if (z) {
            p5b p5bVar = new p5b(getContext());
            this.f = p5bVar;
            p5bVar.setTextSize(13);
            p5bVar.setGravity((xo6.a0 ? 3 : 5) | 48);
            float f3 = i2;
            addView(p5bVar, mgf.d(-1, -1.0f, (xo6.a0 ? 3 : 5) | 48, f3, 21.0f, f3, i4));
        }
        WeakHashMap weakHashMap = m4d.a;
        new a4d(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(ArrayList arrayList, boolean z) {
        TextView textView = this.d;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            textView.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public final void b(boolean z) {
        super.setEnabled(z);
        this.d.animate().alpha(z ? 1.0f : 0.5f).start();
    }

    public final void c(CharSequence charSequence, boolean z) {
        int i;
        boolean z2 = xo6.a0;
        if (this.n) {
            i = z2 ? 5 : 3;
            kp kpVar = this.e;
            kpVar.setGravity(i | 16);
            kpVar.c(charSequence, z, true);
            return;
        }
        i = z2 ? 5 : 3;
        TextView textView = this.d;
        textView.setGravity(i | 16);
        textView.setText(charSequence);
    }

    public float getAnimatedWidth() {
        return this.e.getDrawable().c();
    }

    public TextView getTextView() {
        return this.d;
    }

    public p5b getTextView2() {
        return this.f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (Build.VERSION.SDK_INT >= 28) {
            accessibilityNodeInfo.setHeading(true);
        } else {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
            if (collectionItemInfo != null) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo.getRowIndex(), collectionItemInfo.getRowSpan(), collectionItemInfo.getColumnIndex(), collectionItemInfo.getColumnSpan(), true));
            }
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
    }

    public void setBottomMargin(int i) {
        float f = i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = cn.M(f);
        p5b p5bVar = this.f;
        if (p5bVar != null) {
            ((FrameLayout.LayoutParams) p5bVar.getLayoutParams()).bottomMargin = cn.M(f);
        }
    }

    public void setHeight(int i) {
        this.h = i;
        int M = cn.M(i);
        TextView textView = this.d;
        int i2 = M - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
        if (textView.getMinHeight() != i2) {
            textView.setMinHeight(i2);
            requestLayout();
        }
    }

    public void setOnWidthUpdateListener(Runnable runnable) {
        this.e.setOnWidthUpdatedListener(runnable);
    }

    public void setText(CharSequence charSequence) {
        c(charSequence, false);
    }

    public void setText2(CharSequence charSequence) {
        p5b p5bVar = this.f;
        if (p5bVar == null) {
            return;
        }
        p5bVar.l(charSequence, false);
    }

    public void setTextColor(int i) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(i);
        }
        kp kpVar = this.e;
        if (kpVar != null) {
            kpVar.setTextColor(i);
        }
    }

    public void setTextSize(float f) {
        if (!this.n) {
            this.d.setTextSize(1, f);
        } else {
            this.e.setTextSize(cn.M(f));
        }
    }

    public void setTopMargin(int i) {
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = cn.M(i);
        setHeight(this.h);
    }

    public xr5(Context context, h8c h8cVar) {
        this(context, l8c.F6, 20, 7, false, h8cVar);
    }

    public xr5(Context context, int i) {
        this(context, l8c.F6, i, 7, false, null);
    }

    public xr5(Context context, int i, int i2, int i3, boolean z, h8c h8cVar) {
        this(context, i, i2, i3, 0, z, false, h8cVar);
    }

    public xr5(Context context) {
        this(context, l8c.F6, 20, 7, false, null);
    }
}
