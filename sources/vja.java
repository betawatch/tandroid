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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class vja extends ScrollView implements c6c {
    public final hn H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public final f6c a;
    public final n7 b;
    public final int c;
    public final uja d;
    public final ArrayList e;
    public eo5 f;
    public boolean h;
    public yvc n;
    public int r;
    public final hn s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public vja(Context context, f6c f6cVar) {
        super(context);
        this.e = new ArrayList();
        i83 i83Var = i83.h;
        this.s = new hn(this, 0L, 300L, i83Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new hn(this, 0L, 300L, i83Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = f6cVar;
        setVerticalScrollBarEnabled(false);
        int v0 = j6c.v0(null, j6c.X5, false);
        this.r = v0;
        cm.x3(this, v0);
        uja ujaVar = new uja(this, context);
        this.d = ujaVar;
        addView(ujaVar, zdf.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 6, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        m7c.l(n7Var, 34, j6c.Gi, f6cVar);
        m7c.X(n7Var, j6c.A6, f6cVar);
        int i = j6c.Hi;
        m7c.l(n7Var, 30, i, f6cVar);
        m7c.l(n7Var, 36, i, f6cVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | v18.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        n7Var.setGravity((on6.a0 ? 5 : 3) | 16);
        ujaVar.addView(n7Var);
        n7Var.setHintText(on6.M0(2131745440, null));
        this.c = (int) n7Var.getPaint().measureText(on6.M0(2131745440, null));
        n7Var.addTextChangedListener(new xr6(this, (byte) 14));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (this.e.contains(view)) {
            eo5 eo5Var = (eo5) view;
            if (!eo5Var.H) {
                eo5 eo5Var2 = this.f;
                if (eo5Var2 != null) {
                    eo5Var2.a();
                    this.f = null;
                }
                this.f = eo5Var;
                eo5Var.b();
                return;
            }
            this.f = null;
            uja ujaVar = this.d;
            vja vjaVar = (vja) ujaVar.n;
            vjaVar.L = true;
            vjaVar.e.remove(eo5Var);
            eo5Var.setOnClickListener(null);
            ujaVar.c();
            ujaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            ujaVar.b = animatorSet;
            animatorSet.addListener(new sf8((Object) ujaVar, (Object) eo5Var, (byte) 17));
            ArrayList arrayList = ujaVar.h;
            arrayList.clear();
            arrayList.add(eo5Var);
            ArrayList arrayList2 = ujaVar.d;
            arrayList2.clear();
            ujaVar.e.clear();
            arrayList2.add(eo5Var);
            ArrayList arrayList3 = ujaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(eo5Var, (Property<eo5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(eo5Var, (Property<eo5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(eo5Var, (Property<eo5, Float>) View.ALPHA, 1.0f, 0.0f));
            ujaVar.requestLayout();
            hashSet.remove(Long.valueOf(eo5Var.getUid()));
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
        ep7 ep7Var;
        Object obj;
        ArrayList arrayList3 = arrayList;
        ep7 s1 = ep7.s1(ztc.w0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            eo5 eo5Var = (eo5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(eo5Var.getUid()))) {
                arrayList4.add(eo5Var);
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
                    Object X1 = longValue >= 0 ? s1.X1(l) : s1.M0(Long.valueOf(-longValue));
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            TLRPC.TL_help_country tL_help_country = (TLRPC.TL_help_country) obj2;
                            ep7Var = s1;
                            if (tL_help_country.default_name.hashCode() == longValue) {
                                obj = tL_help_country;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                s1 = ep7Var;
                            }
                        }
                    }
                    ep7Var = s1;
                    obj = X1;
                    if (obj != null) {
                        eo5 eo5Var2 = new eo5(getContext(), obj, null, true, this.a);
                        eo5Var2.setOnClickListener(new i65(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(eo5Var2);
                    }
                } else {
                    if (((eo5) arrayList2.get(i3)).getUid() == longValue) {
                        ep7Var = s1;
                        break;
                    }
                    i3++;
                }
            }
            arrayList3 = arrayList;
            s1 = ep7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            uja ujaVar = this.d;
            ArrayList arrayList6 = ujaVar.e;
            ArrayList arrayList7 = ujaVar.d;
            ArrayList arrayList8 = ujaVar.f;
            vja vjaVar = (vja) ujaVar.n;
            vjaVar.L = true;
            ArrayList arrayList9 = vjaVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = ujaVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((eo5) arrayList4.get(i5)).setOnClickListener(null);
            }
            ujaVar.c();
            Object[] objArr = 0;
            if (z) {
                ujaVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                ujaVar.b = animatorSet;
                animatorSet.addListener(new tja(ujaVar, arrayList4, objArr == true ? 1 : 0));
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
                    eo5 eo5Var3 = (eo5) arrayList4.get(i6);
                    arrayList6.add(eo5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(eo5Var3, (Property<eo5, Float>) property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(eo5Var3, (Property<eo5, Float>) property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(eo5Var3, (Property<eo5, Float>) property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    eo5 eo5Var4 = (eo5) arrayList5.get(i7);
                    arrayList7.add(eo5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(eo5Var4, (Property<eo5, Float>) property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(eo5Var4, (Property<eo5, Float>) property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(eo5Var4, (Property<eo5, Float>) property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    ujaVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                ujaVar.b = null;
                i = 0;
                ujaVar.c = false;
                vjaVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                ujaVar.addView((View) arrayList5.get(i9));
            }
            ujaVar.requestLayout();
        }
        this.b.setOnKeyListener(new sja(this, hashSet, runnable));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, v18.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float d = this.s.d(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (d * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), cm.M(8.0f) + r0, paint);
        float d2 = this.H.d(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - cm.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (d2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - cm.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = le9.w(20.0f, this.M, rect.top);
        rect.bottom = le9.w(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        uja ujaVar = this.d;
        if (ujaVar != null) {
            ujaVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(yvc yvcVar) {
        this.n = yvcVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override // c6c
    public final void updateColors() {
        try {
            int v0 = j6c.v0(null, j6c.X5, false);
            int i = this.r;
            if (i == 0 || v0 == i) {
                return;
            }
            this.r = v0;
            cm.x3(this, v0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
