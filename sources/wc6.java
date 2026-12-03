// default package

import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wc6 extends LinearLayout {
    public final ArrayList a;
    public RenderNode b;
    public float c;
    public kc5 d;
    public Runnable e;
    public int f;
    public final qc6 h;

    public wc6(LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = new ArrayList();
        this.h = new qc6(this, (byte) 1);
        setOrientation(1);
        setGravity(80);
        setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        setClipToPadding(false);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        layoutTransition.setDuration(320L);
        j63 j63Var = j63.h;
        layoutTransition.setInterpolator(4, j63Var);
        layoutTransition.setInterpolator(0, j63Var);
        layoutTransition.setInterpolator(1, j63Var);
        Property property = View.ALPHA;
        layoutTransition.setAnimator(2, ObjectAnimator.ofPropertyValuesHolder(null, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.0f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 0.6f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.6f, 1.0f)));
        layoutTransition.setInterpolator(2, j63Var);
        layoutTransition.setAnimator(3, ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) property, 1.0f, 0.0f));
        layoutTransition.setStartDelay(2, 0L);
        layoutTransition.setStartDelay(0, 0L);
        layoutTransition.setStartDelay(3, 0L);
        layoutTransition.setStartDelay(1, 0L);
        setLayoutTransition(layoutTransition);
    }

    public final void a(int i, long j, long j2, String str, boolean z) {
        vc6 vc6Var;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                vc6Var = null;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            vc6Var = (vc6) obj;
            if (vc6Var.a == j2) {
                break;
            }
        }
        if (vc6Var == null) {
            if (str.trim().isEmpty()) {
                return;
            }
            vc6Var = new vc6(this, getContext(), j2);
            TLObject b2 = zg7.s1(i).b2(j);
            String k = b2 instanceof TLRPC.User ? mhc.k((TLRPC.User) b2, true) : b2 instanceof TLRPC.Chat ? ((TLRPC.Chat) b2).title : "";
            oc0 oc0Var = new oc0((stb) null);
            oc0Var.o(b2);
            vc6Var.d.U(b2, oc0Var, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k);
            spannableStringBuilder.setSpan(new zdc(ol.o()), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ");
            vc6Var.x = spannableStringBuilder.length();
            vc6Var.e.setText(spannableStringBuilder, TextView.BufferType.EDITABLE);
            arrayList.add(vc6Var);
            addView(vc6Var, tye.k(0.0f, 6.0f, 0.0f, 0.0f, -1, -2));
            while (arrayList.size() > 3) {
                View view = (vc6) arrayList.get(0);
                arrayList.remove(view);
                removeView(view);
            }
        }
        vc6Var.f.e(vc6Var.x, -1, str.trim());
        vc6Var.b = z;
        vc6Var.c = SystemClock.uptimeMillis();
        Runnable runnable = this.h;
        removeCallbacks(runnable);
        if (arrayList.isEmpty()) {
            return;
        }
        postDelayed(runnable, 500L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float height = getHeight();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && childAt.getAlpha() > 0.0f) {
                height = Math.min(height, childAt.getY() - ol.M(6.0f));
            }
        }
        int max = Math.max(0, Math.round(getHeight() - height));
        if (max != this.f) {
            this.f = max;
            Runnable runnable = this.e;
            if (runnable != null) {
                post(runnable);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public int getContentHeight() {
        return this.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.h);
    }

    public void setOnContentHeightChanged(Runnable runnable) {
        this.e = runnable;
    }
}
