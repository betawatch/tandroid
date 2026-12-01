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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y18 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public x18 h;
    public boolean n;
    public final g87 r;

    public y18(Context context) {
        super(context);
        this.e = true;
        this.r = new g87(this, (byte) 6);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, kv3, org.telegram.ui.Components.EditTextBoldCursor, vv3, w18] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        ne0 ne0Var;
        ?? r2 = 0;
        this.n = false;
        g87 g87Var = this.r;
        removeCallbacks(g87Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                qjc qjcVar = (qjc) arrayList.get(i2);
                byte b = qjcVar.a;
                View view = null;
                if (b == 0) {
                    ne0 ne0Var2 = new ne0(getContext());
                    ne0Var2.setLayerNum(12);
                    ne0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = ne0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.x0 = true;
                        imageReceiver.v0 = r2;
                        if (z2) {
                            imageReceiver.h1 = new at7((byte) 18);
                        }
                    }
                    imageReceiver.Y(jq5.b(qjcVar.B), null, null, null, jq5.c(vd4.x(qjcVar.B.thumbs, 90, r2, null, r2), qjcVar.B), null, null, 0L, "webp", qjcVar.C, 1);
                    if ((qjcVar.b & 2) != 0) {
                        ne0Var2.setScaleX(-1.0f);
                    }
                    qjcVar.I = ne0Var2;
                    z4 = r2;
                    ne0Var = ne0Var2;
                } else if (b == 1 || b == 11) {
                    ?? w18Var = new w18(getContext(), r2);
                    w18Var.setBackgroundColor(r2);
                    w18Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
                    w18Var.setTextSize(r2, qjcVar.m);
                    w18Var.setTypeface(qjcVar.n.b());
                    SpannableString spannableString = new SpannableString(zw3.m(qjcVar.j, w18Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = qjcVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        pjc pjcVar = (pjc) obj;
                        gm gmVar = new gm(pjcVar.document_id, w18Var.getPaint().getFontMetricsInt());
                        int i4 = pjcVar.offset;
                        spannableString.setSpan(gmVar, i4, pjcVar.length + i4, 33);
                    }
                    ww3[] ww3VarArr = (ww3[]) spannableString.getSpans(0, spannableString.length(), ww3.class);
                    if (ww3VarArr != null) {
                        for (ww3 ww3Var : ww3VarArr) {
                            ww3Var.b = 0.85f;
                        }
                    }
                    w18Var.setText(spannableString);
                    w18Var.setGravity(17);
                    int i5 = qjcVar.p;
                    w18Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = qjcVar.p;
                    if (i6 != 1) {
                        boolean z5 = ve6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    w18Var.setTextAlignment(i);
                    w18Var.setHorizontallyScrolling(false);
                    w18Var.setImeOptions(TLObject.FLAG_28);
                    w18Var.setFocusableInTouchMode(true);
                    w18Var.setEnabled(false);
                    w18Var.setInputType(w18Var.getInputType() | TLObject.FLAG_14);
                    w18Var.setBreakStrategy(0);
                    w18Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = qjcVar.l;
                    byte b2 = qjcVar.b;
                    if (b2 == 0) {
                        w18Var.setFrameColor(i7);
                        i7 = gl.B(qjcVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        w18Var.setFrameColor(gl.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        w18Var.setFrameColor(gl.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        w18Var.setFrameColor(0);
                        w18Var.setTextColor(i7);
                        w18Var.setCursorColor(i7);
                        w18Var.setHandlesColor(i7);
                        w18Var.setHighlightColor(ctb.p1(0.4f, i7));
                        if (qjcVar.a == 11) {
                            w18Var.setMaxLines(3);
                            yc1.v(w18Var, qjcVar.b);
                            w18Var.setTallFrame(true);
                            w18Var.setSpokenWords(qjcVar.X);
                            w18Var.setVisibility(4);
                            this.n = true;
                        }
                        qjcVar.I = w18Var;
                        ne0Var = w18Var;
                    }
                    z4 = false;
                    w18Var.setTextColor(i7);
                    w18Var.setCursorColor(i7);
                    w18Var.setHandlesColor(i7);
                    w18Var.setHighlightColor(ctb.p1(0.4f, i7));
                    if (qjcVar.a == 11) {
                    }
                    qjcVar.I = w18Var;
                    ne0Var = w18Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-qjcVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, qjcVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = ne0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(g87Var);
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
        x18 x18Var;
        if (this.b == null || (x18Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((pe8) x18Var).a;
        Drawable[] drawableArr = PhotoViewer.e9;
        okc okcVar = photoViewer.G2;
        long S = okcVar != null ? okcVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            qjc qjcVar = (qjc) entry.getValue();
            if (qjcVar.a == 11) {
                boolean z = !this.f && S >= qjcVar.V && S < qjcVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof vv3)) {
                    ((vv3) view).A(S);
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
        float max = Math.max(measuredWidth / gl.M(120.0f), measuredHeight / gl.M(120.0f));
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
        g87 g87Var = this.r;
        removeCallbacks(g87Var);
        if (this.n) {
            postOnAnimation(g87Var);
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
                qjc qjcVar = (qjc) this.b.get(childAt);
                if (qjcVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof vv3) {
                        if (qjcVar.A) {
                            i5 = ((int) (((qjcVar.f / 2.0f) + qjcVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((qjcVar.g / 2.0f) + qjcVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * qjcVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * qjcVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * qjcVar.c);
                        i6 = (int) (measuredHeight2 * qjcVar.d);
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
                qjc qjcVar = (qjc) this.b.get(childAt);
                if (qjcVar != null) {
                    if (childAt instanceof vv3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(qjcVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = qjcVar.A ? (qjcVar.f * getMeasuredWidth()) / qjcVar.q : qjcVar.v * ((qjcVar.w * measuredWidth) / qjcVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * qjcVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * qjcVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(x18 x18Var) {
        this.h = x18Var;
    }
}
