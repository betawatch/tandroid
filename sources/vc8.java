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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vc8 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public uc8 h;
    public boolean n;
    public final zi7 r;

    public vc8(Context context) {
        super(context);
        this.e = true;
        this.r = new zi7(this, (byte) 5);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, org.telegram.ui.Components.EditTextBoldCursor, pz3, tc8, zz3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        xf0 xf0Var;
        ?? r2 = 0;
        this.n = false;
        zi7 zi7Var = this.r;
        removeCallbacks(zi7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                zxc zxcVar = (zxc) arrayList.get(i2);
                byte b = zxcVar.a;
                View view = null;
                if (b == 0) {
                    xf0 xf0Var2 = new xf0(getContext());
                    xf0Var2.setLayerNum(12);
                    xf0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = xf0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.A0 = true;
                        imageReceiver.y0 = r2;
                        if (z2) {
                            imageReceiver.k1 = new tr7((byte) 28);
                        }
                    }
                    imageReceiver.X(qy5.b(zxcVar.B), null, null, null, qy5.c(kj4.x(zxcVar.B.thumbs, 90, r2, null, r2), zxcVar.B), null, null, 0L, "webp", zxcVar.C, 1);
                    if ((zxcVar.b & 2) != 0) {
                        xf0Var2.setScaleX(-1.0f);
                    }
                    zxcVar.I = xf0Var2;
                    z4 = r2;
                    xf0Var = xf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? tc8Var = new tc8(getContext(), r2);
                    tc8Var.setBackgroundColor(r2);
                    tc8Var.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
                    tc8Var.setTextSize(r2, zxcVar.m);
                    tc8Var.setTypeface(zxcVar.n.b());
                    SpannableString spannableString = new SpannableString(m14.m(zxcVar.j, tc8Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = zxcVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        yxc yxcVar = (yxc) obj;
                        cn cnVar = new cn(yxcVar.document_id, tc8Var.getPaint().getFontMetricsInt());
                        int i4 = yxcVar.offset;
                        spannableString.setSpan(cnVar, i4, yxcVar.length + i4, 33);
                    }
                    j14[] j14VarArr = (j14[]) spannableString.getSpans(0, spannableString.length(), j14.class);
                    if (j14VarArr != null) {
                        for (j14 j14Var : j14VarArr) {
                            j14Var.b = 0.85f;
                        }
                    }
                    tc8Var.setText(spannableString);
                    tc8Var.setGravity(17);
                    int i5 = zxcVar.p;
                    tc8Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = zxcVar.p;
                    if (i6 != 1) {
                        boolean z5 = on6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    tc8Var.setTextAlignment(i);
                    tc8Var.setHorizontallyScrolling(false);
                    tc8Var.setImeOptions(TLObject.FLAG_28);
                    tc8Var.setFocusableInTouchMode(true);
                    tc8Var.setEnabled(false);
                    tc8Var.setInputType(tc8Var.getInputType() | TLObject.FLAG_14);
                    tc8Var.setBreakStrategy(0);
                    tc8Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = zxcVar.l;
                    byte b2 = zxcVar.b;
                    if (b2 == 0) {
                        tc8Var.setFrameColor(i7);
                        i7 = cm.B(zxcVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        tc8Var.setFrameColor(cm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        tc8Var.setFrameColor(cm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        tc8Var.setFrameColor(0);
                        tc8Var.setTextColor(i7);
                        tc8Var.setCursorColor(i7);
                        tc8Var.setHandlesColor(i7);
                        tc8Var.setHighlightColor(j6c.p1(0.4f, i7));
                        if (zxcVar.a == 11) {
                            tc8Var.setMaxLines(3);
                            pe1.v(tc8Var, zxcVar.b);
                            tc8Var.setTallFrame(true);
                            tc8Var.setSpokenWords(zxcVar.X);
                            tc8Var.setVisibility(4);
                            this.n = true;
                        }
                        zxcVar.I = tc8Var;
                        xf0Var = tc8Var;
                    }
                    z4 = false;
                    tc8Var.setTextColor(i7);
                    tc8Var.setCursorColor(i7);
                    tc8Var.setHandlesColor(i7);
                    tc8Var.setHighlightColor(j6c.p1(0.4f, i7));
                    if (zxcVar.a == 11) {
                    }
                    zxcVar.I = tc8Var;
                    xf0Var = tc8Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-zxcVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, zxcVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = xf0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(zi7Var);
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
        uc8 uc8Var;
        if (this.b == null || (uc8Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((op8) uc8Var).a;
        Drawable[] drawableArr = PhotoViewer.i9;
        b0d b0dVar = photoViewer.J2;
        long S = b0dVar != null ? b0dVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            zxc zxcVar = (zxc) entry.getValue();
            if (zxcVar.a == 11) {
                boolean z = !this.f && S >= zxcVar.V && S < zxcVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof zz3)) {
                    ((zz3) view).B(S);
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
        float max = Math.max(measuredWidth / cm.M(120.0f), measuredHeight / cm.M(120.0f));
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
        zi7 zi7Var = this.r;
        removeCallbacks(zi7Var);
        if (this.n) {
            postOnAnimation(zi7Var);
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
                zxc zxcVar = (zxc) this.b.get(childAt);
                if (zxcVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof zz3) {
                        if (zxcVar.A) {
                            i5 = ((int) (((zxcVar.f / 2.0f) + zxcVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((zxcVar.g / 2.0f) + zxcVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * zxcVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * zxcVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * zxcVar.c);
                        i6 = (int) (measuredHeight2 * zxcVar.d);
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
                zxc zxcVar = (zxc) this.b.get(childAt);
                if (zxcVar != null) {
                    if (childAt instanceof zz3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(zxcVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = zxcVar.A ? (zxcVar.f * getMeasuredWidth()) / zxcVar.q : zxcVar.v * ((zxcVar.w * measuredWidth) / zxcVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * zxcVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * zxcVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(uc8 uc8Var) {
        this.h = uc8Var;
    }
}
