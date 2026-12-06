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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class vj5 extends FrameLayout {
    public int a;
    public final byte b;
    public final byte c;
    public final TextView d;
    public final ao e;
    public final tta f;
    public int h;
    public final boolean n;

    /* JADX WARN: Multi-variable type inference failed */
    public vj5(Context context, int i, int i2, int i3, int i4, boolean z, boolean z2, nvb nvbVar) {
        super(context);
        this.h = 40;
        this.b = i2;
        this.c = i4;
        this.n = z2;
        if (z2) {
            ao aoVar = new ao(getContext(), false, false, false);
            this.e = aoVar;
            aoVar.setTextSize(ul.M(14.0f));
            aoVar.setTypeface(ul.o());
            aoVar.setGravity((fg6.a0 ? 5 : 3) | 16);
            qwb.U(aoVar, i, nvbVar);
            aoVar.setTag(Integer.valueOf(i));
            aoVar.getDrawable().r(true, false);
            float f = i2;
            addView(aoVar, n0f.d(-1, this.h - i3, (fg6.a0 ? 5 : 3) | 48, f, i3, f, z ? 0.0f : i4));
        } else {
            TextView textView = new TextView(getContext());
            this.d = textView;
            gu2.s(textView, 1, 14.0f);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity((fg6.a0 ? 5 : 3) | 16);
            textView.setMinHeight(ul.M(this.h - i3));
            qwb.X(textView, i, nvbVar);
            textView.setTag(Integer.valueOf(i));
            float f2 = i2;
            addView(textView, n0f.d(-1, -1.0f, (fg6.a0 ? 5 : 3) | 48, f2, i3, f2, z ? 0.0f : i4));
        }
        if (z) {
            tta ttaVar = new tta(getContext());
            this.f = ttaVar;
            ttaVar.setTextSize(13);
            ttaVar.setGravity((fg6.a0 ? 3 : 5) | 48);
            float f3 = i2;
            addView(ttaVar, n0f.d(-1, -1.0f, (fg6.a0 ? 3 : 5) | 48, f3, 21.0f, f3, i4));
        }
        WeakHashMap weakHashMap = gpc.a;
        new uoc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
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
        boolean z2 = fg6.a0;
        if (this.n) {
            i = z2 ? 5 : 3;
            ao aoVar = this.e;
            aoVar.setGravity(i | 16);
            aoVar.c(charSequence, z, true);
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

    public tta getTextView2() {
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
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = ul.M(f);
        tta ttaVar = this.f;
        if (ttaVar != null) {
            ((FrameLayout.LayoutParams) ttaVar.getLayoutParams()).bottomMargin = ul.M(f);
        }
    }

    public void setHeight(int i) {
        this.h = i;
        int M = ul.M(i);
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
        tta ttaVar = this.f;
        if (ttaVar == null) {
            return;
        }
        ttaVar.l(charSequence, false);
    }

    public void setTextColor(int i) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(i);
        }
        ao aoVar = this.e;
        if (aoVar != null) {
            aoVar.setTextColor(i);
        }
    }

    public void setTextSize(float f) {
        if (!this.n) {
            this.d.setTextSize(1, f);
        } else {
            this.e.setTextSize(ul.M(f));
        }
    }

    public void setTopMargin(int i) {
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).topMargin = ul.M(i);
        setHeight(this.h);
    }

    public vj5(Context context, nvb nvbVar) {
        this(context, svb.L6, 20, 7, false, nvbVar);
    }

    public vj5(Context context, int i) {
        this(context, svb.L6, i, 7, false, null);
    }

    public vj5(Context context, int i, int i2, int i3, boolean z, nvb nvbVar) {
        this(context, i, i2, i3, 0, z, false, nvbVar);
    }

    public vj5(Context context) {
        this(context, svb.L6, 20, 7, false, null);
    }
}
