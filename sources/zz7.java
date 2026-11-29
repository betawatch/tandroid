// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zz7 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public yz7 h;
    public boolean n;
    public final pk7 r;

    public zz7(Context context) {
        super(context);
        this.e = true;
        this.r = new pk7(this, (byte) 4);
    }

    public final void a() {
        this.a = null;
        this.d = null;
        setBackground(null);
        HashMap hashMap = this.b;
        if (hashMap != null) {
            hashMap.clear();
        }
        removeAllViews();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01de  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, kv3, org.telegram.ui.Components.EditTextBoldCursor, rv3, xz7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        df0 df0Var;
        ?? r2 = 0;
        this.n = false;
        pk7 pk7Var = this.r;
        removeCallbacks(pk7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                ohc ohcVar = (ohc) arrayList.get(i2);
                byte b = ohcVar.a;
                View view = null;
                if (b == 0) {
                    df0 df0Var2 = new df0(getContext());
                    df0Var2.setLayerNum(12);
                    df0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = df0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.x0 = true;
                        imageReceiver.v0 = r2;
                        if (z2) {
                            imageReceiver.h1 = new pw7((byte) 13);
                        }
                    }
                    imageReceiver.Y(ep5.b(ohcVar.B), null, null, null, ep5.c(ad4.w(ohcVar.B.thumbs, 90, r2, null, r2), ohcVar.B), null, null, 0L, "webp", ohcVar.C, 1);
                    if ((ohcVar.b & 2) != 0) {
                        df0Var2.setScaleX(-1.0f);
                    }
                    ohcVar.I = df0Var2;
                    z4 = r2;
                    df0Var = df0Var2;
                } else if (b == 1 || b == 11) {
                    ?? xz7Var = new xz7(getContext(), r2);
                    xz7Var.setBackgroundColor(r2);
                    xz7Var.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
                    xz7Var.setTextSize(r2, ohcVar.m);
                    xz7Var.setTypeface(ohcVar.n.b());
                    SpannableString spannableString = new SpannableString(uw3.m(ohcVar.j, xz7Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = ohcVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        nhc nhcVar = (nhc) obj;
                        hn hnVar = new hn(nhcVar.document_id, xz7Var.getPaint().getFontMetricsInt());
                        int i4 = nhcVar.offset;
                        spannableString.setSpan(hnVar, i4, nhcVar.length + i4, 33);
                    }
                    rw3[] rw3VarArr = (rw3[]) spannableString.getSpans(0, spannableString.length(), rw3.class);
                    if (rw3VarArr != null) {
                        for (rw3 rw3Var : rw3VarArr) {
                            rw3Var.b = 0.85f;
                        }
                    }
                    xz7Var.setText(spannableString);
                    xz7Var.setGravity(17);
                    int i5 = ohcVar.p;
                    xz7Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = ohcVar.p;
                    if (i6 != 1) {
                        boolean z5 = nd6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    xz7Var.setTextAlignment(i);
                    xz7Var.setHorizontallyScrolling(false);
                    xz7Var.setImeOptions(TLObject.FLAG_28);
                    xz7Var.setFocusableInTouchMode(true);
                    xz7Var.setEnabled(false);
                    xz7Var.setInputType(xz7Var.getInputType() | TLObject.FLAG_14);
                    xz7Var.setBreakStrategy(0);
                    xz7Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = ohcVar.l;
                    byte b2 = ohcVar.b;
                    if (b2 == 0) {
                        xz7Var.setFrameColor(i7);
                        i7 = hm.B(ohcVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        xz7Var.setFrameColor(hm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        xz7Var.setFrameColor(hm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        xz7Var.setFrameColor(0);
                        xz7Var.setTextColor(i7);
                        xz7Var.setCursorColor(i7);
                        xz7Var.setHandlesColor(i7);
                        xz7Var.setHighlightColor(brb.p1(0.4f, i7));
                        if (ohcVar.a == 11) {
                            xz7Var.setMaxLines(3);
                            md1.v(xz7Var, ohcVar.b);
                            xz7Var.setTallFrame(true);
                            xz7Var.setSpokenWords(ohcVar.X);
                            xz7Var.setVisibility(4);
                            this.n = true;
                        }
                        ohcVar.I = xz7Var;
                        df0Var = xz7Var;
                    }
                    z4 = false;
                    xz7Var.setTextColor(i7);
                    xz7Var.setCursorColor(i7);
                    xz7Var.setHandlesColor(i7);
                    xz7Var.setHighlightColor(brb.p1(0.4f, i7));
                    if (ohcVar.a == 11) {
                    }
                    ohcVar.I = xz7Var;
                    df0Var = xz7Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-ohcVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, ohcVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = df0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(pk7Var);
        }
    }

    public final void c() {
        this.f = false;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setVisibility(0);
        }
        setBackground(this.d);
    }

    public final void d() {
        yz7 yz7Var;
        if (this.b == null || (yz7Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((oc8) yz7Var).a;
        Drawable[] drawableArr = PhotoViewer.e9;
        mic micVar = photoViewer.G2;
        long S = micVar != null ? micVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            ohc ohcVar = (ohc) entry.getValue();
            if (ohcVar.a == 11) {
                boolean z = !this.f && S >= ohcVar.V && S < ohcVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof rv3)) {
                    ((rv3) view).A(S);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.e) {
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    public Bitmap getBitmap() {
        return this.a;
    }

    public Bitmap getThumb() {
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float max = Math.max(measuredWidth / hm.L(120.0f), measuredHeight / hm.L(120.0f));
        Bitmap createBitmap = Bitmap.createBitmap((int) (measuredWidth / max), (int) (measuredHeight / max), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f = 1.0f / max;
        canvas.scale(f, f);
        draw(canvas);
        return createBitmap;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pk7 pk7Var = this.r;
        removeCallbacks(pk7Var);
        if (this.n) {
            postOnAnimation(pk7Var);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.r);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int measuredHeight;
        if (this.b != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight2 = getMeasuredHeight();
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = getChildAt(i8);
                ohc ohcVar = (ohc) this.b.get(childAt);
                if (ohcVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof rv3) {
                        if (ohcVar.A) {
                            i5 = ((int) (((ohcVar.f / 2.0f) + ohcVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((ohcVar.g / 2.0f) + ohcVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * ohcVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * ohcVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * ohcVar.c);
                        i6 = (int) (measuredHeight2 * ohcVar.d);
                    }
                    childAt.layout(i5, i6, measuredWidth2 + i5, measuredHeight3 + i6);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.c = true;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.b != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                ohc ohcVar = (ohc) this.b.get(childAt);
                if (ohcVar != null) {
                    if (childAt instanceof rv3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(ohcVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = ohcVar.A ? (ohcVar.f * getMeasuredWidth()) / ohcVar.q : ohcVar.v * ((ohcVar.w * measuredWidth) / ohcVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * ohcVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * ohcVar.g), TLObject.FLAG_30));
                    }
                }
            }
        }
        this.c = false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        BitmapDrawable bitmapDrawable = this.d;
        if (bitmapDrawable != null) {
            bitmapDrawable.setAlpha((int) (255.0f * f));
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null && childAt.getParent() == this) {
                childAt.setAlpha(f);
            }
        }
    }

    public void setBitmap(Bitmap bitmap) {
        this.a = bitmap;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
        this.d = bitmapDrawable;
        setBackground(bitmapDrawable);
    }

    public void setVideoPosition(yz7 yz7Var) {
        this.h = yz7Var;
    }
}
