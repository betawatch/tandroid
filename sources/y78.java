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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class y78 extends FrameLayout {
    public Bitmap a;
    public HashMap b;
    public boolean c;
    public BitmapDrawable d;
    public boolean e;
    public boolean f;
    public x78 h;
    public boolean n;
    public final ke7 r;

    public y78(Context context) {
        super(context);
        this.e = true;
        this.r = new ke7(this, (byte) 5);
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
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.View, android.widget.TextView, ex3, org.telegram.ui.Components.EditTextBoldCursor, ox3, w78] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        mf0 mf0Var;
        ?? r2 = 0;
        this.n = false;
        ke7 ke7Var = this.r;
        removeCallbacks(ke7Var);
        setClipChildren(z3);
        a();
        this.b = new HashMap();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                dsc dscVar = (dsc) arrayList.get(i2);
                byte b = dscVar.a;
                View view = null;
                if (b == 0) {
                    mf0 mf0Var2 = new mf0(getContext());
                    mf0Var2.setLayerNum(12);
                    mf0Var2.setAspectFit(true);
                    ImageReceiver imageReceiver = mf0Var2.getImageReceiver();
                    if (z) {
                        imageReceiver.x0 = true;
                        imageReceiver.v0 = r2;
                        if (z2) {
                            imageReceiver.h1 = new ut7((byte) 23);
                        }
                    }
                    imageReceiver.W(gu5.b(dscVar.B), null, null, null, gu5.c(uf4.y(dscVar.B.thumbs, 90, r2, null, r2), dscVar.B), null, null, 0L, "webp", dscVar.C, 1);
                    if ((dscVar.b & 2) != 0) {
                        mf0Var2.setScaleX(-1.0f);
                    }
                    dscVar.I = mf0Var2;
                    z4 = r2;
                    mf0Var = mf0Var2;
                } else if (b == 1 || b == 11) {
                    ?? w78Var = new w78(getContext(), r2);
                    w78Var.setBackgroundColor(r2);
                    w78Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
                    w78Var.setTextSize(r2, dscVar.m);
                    w78Var.setTypeface(dscVar.n.b());
                    SpannableString spannableString = new SpannableString(sy3.m(dscVar.j, w78Var.getPaint().getFontMetricsInt(), r2, null, r2));
                    ArrayList arrayList2 = dscVar.k;
                    int size2 = arrayList2.size();
                    int i3 = r2;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        csc cscVar = (csc) obj;
                        bn bnVar = new bn(cscVar.document_id, w78Var.getPaint().getFontMetricsInt());
                        int i4 = cscVar.offset;
                        spannableString.setSpan(bnVar, i4, cscVar.length + i4, 33);
                    }
                    py3[] py3VarArr = (py3[]) spannableString.getSpans(0, spannableString.length(), py3.class);
                    if (py3VarArr != null) {
                        for (py3 py3Var : py3VarArr) {
                            py3Var.b = 0.85f;
                        }
                    }
                    w78Var.setText(spannableString);
                    w78Var.setGravity(17);
                    int i5 = dscVar.p;
                    w78Var.setGravity(i5 != 1 ? i5 != 2 ? 19 : 21 : 17);
                    int i6 = dscVar.p;
                    if (i6 != 1) {
                        boolean z5 = wi6.a0;
                        i = (i6 == 2 ? !z5 : z5) ? 3 : 2;
                    } else {
                        i = 4;
                    }
                    w78Var.setTextAlignment(i);
                    w78Var.setHorizontallyScrolling(false);
                    w78Var.setImeOptions(TLObject.FLAG_28);
                    w78Var.setFocusableInTouchMode(true);
                    w78Var.setEnabled(false);
                    w78Var.setInputType(w78Var.getInputType() | TLObject.FLAG_14);
                    w78Var.setBreakStrategy(0);
                    w78Var.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    int i7 = dscVar.l;
                    byte b2 = dscVar.b;
                    if (b2 == 0) {
                        w78Var.setFrameColor(i7);
                        i7 = bm.B(dscVar.l) >= 0.721f ? -16777216 : -1;
                    } else if (b2 == 1) {
                        w78Var.setFrameColor(bm.B(i7) >= 0.25f ? -1728053248 : -1711276033);
                    } else if (b2 == 2) {
                        w78Var.setFrameColor(bm.B(i7) >= 0.25f ? -16777216 : -1);
                    } else {
                        z4 = false;
                        w78Var.setFrameColor(0);
                        w78Var.setTextColor(i7);
                        w78Var.setCursorColor(i7);
                        w78Var.setHandlesColor(i7);
                        w78Var.setHighlightColor(p0c.p1(0.4f, i7));
                        if (dscVar.a == 11) {
                            w78Var.setMaxLines(3);
                            vd1.v(w78Var, dscVar.b);
                            w78Var.setTallFrame(true);
                            w78Var.setSpokenWords(dscVar.X);
                            w78Var.setVisibility(4);
                            this.n = true;
                        }
                        dscVar.I = w78Var;
                        mf0Var = w78Var;
                    }
                    z4 = false;
                    w78Var.setTextColor(i7);
                    w78Var.setCursorColor(i7);
                    w78Var.setHandlesColor(i7);
                    w78Var.setHighlightColor(p0c.p1(0.4f, i7));
                    if (dscVar.a == 11) {
                    }
                    dscVar.I = w78Var;
                    mf0Var = w78Var;
                } else {
                    z4 = r2;
                    if (view == null) {
                        addView(view);
                        view.setRotation((float) (((-dscVar.e) / 3.141592653589793d) * 180.0d));
                        this.b.put(view, dscVar);
                    }
                    i2++;
                    r2 = z4;
                }
                view = mf0Var;
                if (view == null) {
                }
                i2++;
                r2 = z4;
            }
        }
        if (this.n && isAttachedToWindow()) {
            d();
            postOnAnimation(ke7Var);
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
        x78 x78Var;
        if (this.b == null || (x78Var = this.h) == null) {
            return;
        }
        PhotoViewer photoViewer = ((nk8) x78Var).a;
        Drawable[] drawableArr = PhotoViewer.f9;
        ctc ctcVar = photoViewer.G2;
        long S = ctcVar != null ? ctcVar.S() : 0L;
        for (Map.Entry entry : this.b.entrySet()) {
            dsc dscVar = (dsc) entry.getValue();
            if (dscVar.a == 11) {
                boolean z = !this.f && S >= dscVar.V && S < dscVar.W;
                View view = (View) entry.getKey();
                if ((view.getVisibility() == 0) != z) {
                    view.setVisibility(z ? 0 : 4);
                }
                if (z && (view instanceof ox3)) {
                    ((ox3) view).B(S);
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
        float max = Math.max(measuredWidth / bm.M(120.0f), measuredHeight / bm.M(120.0f));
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
        ke7 ke7Var = this.r;
        removeCallbacks(ke7Var);
        if (this.n) {
            postOnAnimation(ke7Var);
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
                dsc dscVar = (dsc) this.b.get(childAt);
                if (dscVar != null) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    int measuredHeight3 = childAt.getMeasuredHeight();
                    if (childAt instanceof ox3) {
                        if (dscVar.A) {
                            i5 = ((int) (((dscVar.f / 2.0f) + dscVar.c) * measuredWidth)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (((dscVar.g / 2.0f) + dscVar.d) * measuredHeight2);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        } else {
                            i5 = ((int) (measuredWidth * dscVar.y)) - (childAt.getMeasuredWidth() / 2);
                            i7 = (int) (measuredHeight2 * dscVar.z);
                            measuredHeight = childAt.getMeasuredHeight() / 2;
                        }
                        i6 = i7 - measuredHeight;
                    } else {
                        i5 = (int) (measuredWidth * dscVar.c);
                        i6 = (int) (measuredHeight2 * dscVar.d);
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
                dsc dscVar = (dsc) this.b.get(childAt);
                if (dscVar != null) {
                    if (childAt instanceof ox3) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(dscVar.q, TLObject.FLAG_30), 0);
                        float measuredWidth2 = dscVar.A ? (dscVar.f * getMeasuredWidth()) / dscVar.q : dscVar.v * ((dscVar.w * measuredWidth) / dscVar.q);
                        childAt.setScaleX(measuredWidth2);
                        childAt.setScaleY(measuredWidth2);
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (measuredWidth * dscVar.f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (measuredHeight * dscVar.g), TLObject.FLAG_30));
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

    public void setVideoPosition(x78 x78Var) {
        this.h = x78Var;
    }
}
