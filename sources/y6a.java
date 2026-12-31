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
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class y6a extends ScrollView implements tue {
    public final un H;
    public final LinearGradient I;
    public final Paint J;
    public final Matrix K;
    public boolean L;
    public int M;
    public float N;
    public final wue a;
    public final n7 b;
    public final int c;
    public final x6a d;
    public final ArrayList e;
    public sg5 f;
    public boolean h;
    public yjf n;
    public int r;
    public final un s;
    public final LinearGradient w;
    public final Paint x;
    public final Matrix y;

    public y6a(Context context, wue wueVar) {
        super(context);
        this.e = new ArrayList();
        t43 t43Var = t43.h;
        this.s = new un(this, 0L, 300L, t43Var);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(8.0f), new int[]{-16777216, 0}, new float[]{0.0f, 1.0f}, tileMode);
        this.w = linearGradient;
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Matrix();
        this.H = new un(this, 0L, 300L, t43Var);
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(8.0f), new int[]{0, -16777216}, new float[]{0.0f, 1.0f}, tileMode);
        this.I = linearGradient2;
        Paint paint2 = new Paint(1);
        this.J = paint2;
        this.K = new Matrix();
        paint.setShader(linearGradient);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_OUT;
        paint.setXfermode(new PorterDuffXfermode(mode));
        paint2.setShader(linearGradient2);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.a = wueVar;
        setVerticalScrollBarEnabled(false);
        int v0 = ave.v0(null, ave.X5, false);
        this.r = v0;
        pm.z3(this, v0);
        x6a x6aVar = new x6a(this, context);
        this.d = x6aVar;
        addView(x6aVar, g2i.c(-2.0f, -1));
        n7 n7Var = new n7((byte) 6, context, this);
        this.b = n7Var;
        if (Build.VERSION.SDK_INT >= 25) {
            n7Var.setRevealOnFocusHint(false);
        }
        n7Var.setTextSize(1, 16.0f);
        bwe.l(n7Var, 34, ave.Gi, wueVar);
        bwe.X(n7Var, ave.A6, wueVar);
        int i = ave.Hi;
        bwe.l(n7Var, 30, i, wueVar);
        bwe.l(n7Var, 36, i, wueVar);
        n7Var.setCursorWidth(1.5f);
        n7Var.setInputType(n7Var.getInputType() | ws7.F2);
        n7Var.setSingleLine(true);
        n7Var.setBackgroundDrawable(null);
        n7Var.setVerticalScrollBarEnabled(false);
        n7Var.setHorizontalScrollBarEnabled(false);
        n7Var.setTextIsSelectable(false);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setImeOptions(268435462);
        n7Var.setGravity((rf6.a0 ? 5 : 3) | 16);
        x6aVar.addView(n7Var);
        n7Var.setHintText(rf6.M0(2131745365, null));
        this.c = (int) n7Var.getPaint().measureText(rf6.M0(2131745365, null));
        n7Var.addTextChangedListener(new ez4(this, (byte) 26));
    }

    public final void a(View view, HashSet hashSet, Runnable runnable) {
        if (this.e.contains(view)) {
            sg5 sg5Var = (sg5) view;
            if (!sg5Var.H) {
                sg5 sg5Var2 = this.f;
                if (sg5Var2 != null) {
                    sg5Var2.a();
                    this.f = null;
                }
                this.f = sg5Var;
                sg5Var.b();
                return;
            }
            this.f = null;
            x6a x6aVar = this.d;
            y6a y6aVar = (y6a) x6aVar.n;
            y6aVar.L = true;
            y6aVar.e.remove(sg5Var);
            sg5Var.setOnClickListener(null);
            x6aVar.c();
            x6aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            x6aVar.b = animatorSet;
            animatorSet.addListener(new j68((Object) x6aVar, (Object) sg5Var, (byte) 18));
            ArrayList arrayList = x6aVar.h;
            arrayList.clear();
            arrayList.add(sg5Var);
            ArrayList arrayList2 = x6aVar.d;
            arrayList2.clear();
            x6aVar.e.clear();
            arrayList2.add(sg5Var);
            ArrayList arrayList3 = x6aVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(sg5Var, (Property<sg5, Float>) View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(sg5Var, (Property<sg5, Float>) View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(sg5Var, (Property<sg5, Float>) View.ALPHA, 1.0f, 0.0f));
            x6aVar.requestLayout();
            hashSet.remove(Long.valueOf(sg5Var.getUid()));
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
        gg7 gg7Var;
        Object obj;
        ArrayList arrayList3 = arrayList;
        gg7 w1 = gg7.w1(zhf.w0);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i2 = 0;
        while (true) {
            arrayList2 = this.e;
            if (i2 >= arrayList2.size()) {
                break;
            }
            sg5 sg5Var = (sg5) arrayList2.get(i2);
            if (!hashSet.contains(Long.valueOf(sg5Var.getUid()))) {
                arrayList4.add(sg5Var);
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
                    Object b2 = longValue >= 0 ? w1.b2(l) : w1.O0(Long.valueOf(-longValue));
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj2 = arrayList3.get(i4);
                            i4++;
                            qjd qjdVar = (qjd) obj2;
                            gg7Var = w1;
                            if (qjdVar.default_name.hashCode() == longValue) {
                                obj = qjdVar;
                                break;
                            } else {
                                arrayList3 = arrayList;
                                w1 = gg7Var;
                            }
                        }
                    }
                    gg7Var = w1;
                    obj = b2;
                    if (obj != null) {
                        sg5 sg5Var2 = new sg5(getContext(), obj, null, true, this.a);
                        sg5Var2.setOnClickListener(new v05(this, hashSet, runnable, (byte) 20));
                        arrayList5.add(sg5Var2);
                    }
                } else {
                    if (((sg5) arrayList2.get(i3)).getUid() == longValue) {
                        gg7Var = w1;
                        break;
                    }
                    i3++;
                }
            }
            arrayList3 = arrayList;
            w1 = gg7Var;
        }
        if (!arrayList4.isEmpty() || !arrayList5.isEmpty()) {
            x6a x6aVar = this.d;
            ArrayList arrayList6 = x6aVar.e;
            ArrayList arrayList7 = x6aVar.d;
            ArrayList arrayList8 = x6aVar.f;
            y6a y6aVar = (y6a) x6aVar.n;
            y6aVar.L = true;
            ArrayList arrayList9 = y6aVar.e;
            arrayList9.removeAll(arrayList4);
            arrayList9.addAll(arrayList5);
            ArrayList arrayList10 = x6aVar.h;
            arrayList10.clear();
            arrayList10.addAll(arrayList4);
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((sg5) arrayList4.get(i5)).setOnClickListener(null);
            }
            x6aVar.c();
            Object[] objArr = 0;
            if (z) {
                x6aVar.c = false;
                AnimatorSet animatorSet = new AnimatorSet();
                x6aVar.b = animatorSet;
                animatorSet.addListener(new w6a(x6aVar, arrayList4, objArr == true ? 1 : 0));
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
                    sg5 sg5Var3 = (sg5) arrayList4.get(i6);
                    arrayList6.add(sg5Var3);
                    arrayList8.add(ObjectAnimator.ofFloat(sg5Var3, (Property<sg5, Float>) property3, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(sg5Var3, (Property<sg5, Float>) property2, 1.0f, 0.01f));
                    arrayList8.add(ObjectAnimator.ofFloat(sg5Var3, (Property<sg5, Float>) property, 1.0f, 0.0f));
                    i6++;
                }
                for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                    sg5 sg5Var4 = (sg5) arrayList5.get(i7);
                    arrayList7.add(sg5Var4);
                    arrayList8.add(ObjectAnimator.ofFloat(sg5Var4, (Property<sg5, Float>) property3, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(sg5Var4, (Property<sg5, Float>) property2, 0.01f, 1.0f));
                    arrayList8.add(ObjectAnimator.ofFloat(sg5Var4, (Property<sg5, Float>) property, 0.0f, 1.0f));
                }
                i = 0;
            } else {
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    x6aVar.removeView((View) arrayList4.get(i8));
                }
                arrayList10.clear();
                x6aVar.b = null;
                i = 0;
                x6aVar.c = false;
                y6aVar.b.setAllowDrawCursor(true);
            }
            for (int i9 = i; i9 < arrayList5.size(); i9++) {
                x6aVar.addView((View) arrayList5.get(i9));
            }
            x6aVar.requestLayout();
        }
        this.b.setOnKeyListener(new v6a(this, hashSet, runnable));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float scrollY = getScrollY();
        canvas.saveLayerAlpha(0.0f, scrollY, getWidth(), getHeight() + r0, ws7.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float e = this.s.e(canScrollVertically(-1));
        Matrix matrix = this.y;
        matrix.reset();
        matrix.postTranslate(0.0f, scrollY);
        this.w.setLocalMatrix(matrix);
        Paint paint = this.x;
        paint.setAlpha((int) (e * 255.0f));
        canvas.drawRect(0.0f, scrollY, getWidth(), pm.M(8.0f) + r0, paint);
        float e2 = this.H.e(canScrollVertically(1));
        Matrix matrix2 = this.K;
        matrix2.reset();
        matrix2.postTranslate(0.0f, (getHeight() + r0) - pm.M(8.0f));
        this.I.setLocalMatrix(matrix2);
        Paint paint2 = this.J;
        paint2.setAlpha((int) (e2 * 255.0f));
        canvas.drawRect(0.0f, (getHeight() + r0) - pm.M(8.0f), getWidth(), getHeight() + r0, paint2);
        canvas.restore();
        canvas.restore();
    }

    public EditTextBoldCursor getEditText() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(150.0f), TLObject.FLAG_31));
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.L) {
            this.L = false;
            return false;
        }
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        rect.top = dd8.v(20.0f, this.M, rect.top);
        rect.bottom = dd8.v(50.0f, this.M, rect.bottom);
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    public void setContainerHeight(float f) {
        this.N = f;
        x6a x6aVar = this.d;
        if (x6aVar != null) {
            x6aVar.requestLayout();
        }
    }

    public void setOnSearchTextChange(yjf yjfVar) {
        this.n = yjfVar;
    }

    public void setText(CharSequence charSequence) {
        this.h = true;
        this.b.setText(charSequence);
        this.h = false;
    }

    @Override // tue
    public final void updateColors() {
        try {
            int v0 = ave.v0(null, ave.X5, false);
            int i = this.r;
            if (i == 0 || v0 == i) {
                return;
            }
            this.r = v0;
            pm.z3(this, v0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
