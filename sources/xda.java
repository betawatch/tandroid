// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.Property;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class xda extends ScrollView implements h0c {
    public final gn E;
    public final LinearGradient F;
    public final Paint G;
    public final Matrix H;
    public boolean I;
    public int J;
    public float K;
    public final k0c a;
    public final n7 b;
    public final int c;
    public final wda d;
    public final ArrayList e;
    public wj5 f;
    public boolean h;
    public cqc n;
    public int r;
    public final gn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public xda(Context context, k0c k0cVar) {
        super(context);
        this.e = new ArrayList();
        a73 a73Var = a73.h;
        this.s = new gn(this, 0L, 300L, a73Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.E = new gn(this, 0L, 300L, a73Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.F = linearGradient2;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = k0cVar;
        setVerticalScrollBarEnabled(false);
        int v0 = p0c.v0(null, p0c.X5, false);
        this.r = v0;
        bm.y3(this, v0);
        wda wdaVar = new wda(this, context);
        this.d = wdaVar;
        addView(wdaVar, n6f.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 6, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        r1c.l(n7Var, 34, p0c.Gi, k0cVar);
        r1c.X(n7Var, p0c.A6, k0cVar);
        int i = p0c.Hi;
        r1c.l(n7Var, 30, i, k0cVar);
        r1c.l(n7Var, 36, i, k0cVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | xw7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        n7Var.setGravity((wi6.a0 ? 5 : 3) | 16);
        wdaVar.addView(n7Var);
        n7Var.setHintText(wi6.M0(2131745426, null));
        this.c = (int) n7Var.getPaint().measureText(wi6.M0(2131745426, null));
        n7Var.addTextChangedListener(new fn6(this, (byte) 14));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (this.e.contains(view)) {
            wj5 wj5Var = (wj5) view;
            if (!wj5Var.E) {
                wj5 wj5Var2 = this.f;
                if (wj5Var2 != null) {
                    wj5Var2.a();
                    this.f = null;
                }
                this.f = wj5Var;
                wj5Var.b();
                return;
            }
            this.f = null;
            wda wdaVar = this.d;
            xda xdaVar = (xda) wdaVar.n;
            xdaVar.I = true;
            xdaVar.e.remove(wj5Var);
            wj5Var.setOnClickListener(null);
            wdaVar.c();
            wdaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            wdaVar.b = animatorSet;
            animatorSet.addListener(new sa8((Object) wdaVar, (Object) wj5Var, (byte) 17));
            ArrayList arrayList = wdaVar.h;
            arrayList.clear();
            arrayList.add(wj5Var);
            ArrayList arrayList2 = wdaVar.d;
            arrayList2.clear();
            wdaVar.e.clear();
            arrayList2.add(wj5Var);
            ArrayList arrayList3 = wdaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(wj5Var, (Property<wj5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(wj5Var, (Property<wj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(wj5Var, (Property<wj5, Float>) View.ALPHA, 1.0f, 0.0f));
            wdaVar.requestLayout();
            hashSet.remove(Long.valueOf(wj5Var.getUid()));
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(boolean z, HashSet hashSet, Runnable runnable, ArrayList arrayList) {
        ArrayList arrayList2;
        int i;
        Property property;
        Property property2;
        Property property3;
        pk7 pk7Var;
        Object obj;
        ArrayList arrayList3 = arrayList;
        pk7 u1 = pk7.u1(znc.t0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            wj5 wj5Var = (wj5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(wj5Var.getUid()))) {
                arrayList4.add(wj5Var);
            }
            i2++;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    Object Z1 = longValue >= 0 ? u1.Z1(l) : u1.M0(Long.valueOf(-longValue));
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj2;
                            pk7Var = u1;
                            if (tL_help_country.default_name.hashCode() == longValue) {
                                obj = tL_help_country;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                u1 = pk7Var;
                            }
                        }
                    }
                    pk7Var = u1;
                    obj = Z1;
                    if (obj != null) {
                        wj5 wj5Var2 = new wj5(getContext(), obj, null, true, this.a);
                        wj5Var2.setOnClickListener(new p25(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(wj5Var2);
                    }
                } else {
                    if (((wj5) arrayList2.get(i3)).getUid() == longValue) {
                        pk7Var = u1;
                        break;
                    }
                    i3++;
                }
            }
            arrayList3 = arrayList;
            u1 = pk7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            wda wdaVar = this.d;
            ArrayList arrayList6 = wdaVar.e;
            ArrayList arrayList7 = wdaVar.d;
            ArrayList arrayList8 = wdaVar.f;
            xda xdaVar = (xda) wdaVar.n;
            xdaVar.I = true;
            ArrayList arrayList9 = xdaVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = wdaVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((wj5) arrayList4.get(i5)).setOnClickListener(null);
            }
            wdaVar.c();
            Object[] objArr = 0;
            if (z) {
                wdaVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                wdaVar.b = animatorSet;
                animatorSet.addListener(new vda(wdaVar, arrayList4, objArr == true ? 1 : 0));
                arrayList8.clear();
                arrayList7.clear();
                arrayList6.clear();
                int i6 = 0;
                while (true) {
                    int size2 = arrayList4.size();
                    property = View.ALPHA;
                    property2 = View.SCALE_Y;
                    property3 = View.SCALE_X;
                    if (i6 >= size2) {
                        break;
                    }
                    wj5 wj5Var3 = (wj5) arrayList4.get(i6);
                    arrayList6.add(wj5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(wj5Var3, (Property<wj5, Float>) property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(wj5Var3, (Property<wj5, Float>) property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(wj5Var3, (Property<wj5, Float>) property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    wj5 wj5Var4 = (wj5) arrayList5.get(i7);
                    arrayList7.add(wj5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(wj5Var4, (Property<wj5, Float>) property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(wj5Var4, (Property<wj5, Float>) property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(wj5Var4, (Property<wj5, Float>) property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    wdaVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                wdaVar.b = null;
                i = 0;
                wdaVar.c = false;
                xdaVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                wdaVar.addView((View) arrayList5.get(i9));
            }
            wdaVar.requestLayout();
        }
        this.b.setOnKeyListener(new uda(this, hashSet, runnable));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, xw7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float e = this.s.e(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (e * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), bm.M(8.0f) + r0, paint);
        float e2 = this.E.e(canScrollVertically(1));
        Matrix matrix2 = this.H;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - bm.M(8.0f));
        this.F.setLocalMatrix(matrix2);
        Paint paint2 = this.G;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - bm.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.I) {
            this.I = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = nu9.w(20.0f, this.J, rect.top);
        rect.bottom = nu9.w(50.0f, this.J, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.K = f;
        wda wdaVar = this.d;
        if (wdaVar != null) {
            wdaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(cqc cqcVar) {
        this.n = cqcVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override // h0c
    public final void updateColors() {
        try {
            int v0 = p0c.v0(null, p0c.X5, false);
            int i = this.r;
            if (i == 0 || v0 == i) {
                return;
            }
            this.r = v0;
            bm.y3(this, v0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
