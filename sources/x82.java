// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x82 extends ViewGroup {
    public long H;
    public w82 I;
    public v82 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final u82 R;
    public int S;
    public final /* synthetic */ y82 T;
    public final hn1 a;
    public final ArrayList b;
    public final HashMap c;
    public HashMap d;
    public ArrayList e;
    public HashMap f;
    public ArrayList h;
    public final int n;
    public final int r;
    public int s;
    public float w;
    public float x;
    public boolean[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x82(y82 y82Var, Context context) {
        super(context);
        this.T = y82Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = cm.M(16.0f);
        this.r = cm.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 18);
        this.R = new u82(this);
        this.S = 0;
        setWillNotDraw(false);
        hn1 hn1Var = new hn1(y82Var.M, context, true);
        this.a = hn1Var;
        hn1Var.setCustomText(on6.M0(2131753945, null));
        addView(hn1Var);
    }

    public final void a() {
        String str;
        this.d = this.T.h0.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((w82) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    p07 p07Var = (p07) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(p07Var)) {
                        Object obj = hashMap.get(p07Var);
                        this.f.put(obj, p07Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == p07Var) {
                                    Object key = entry.getKey();
                                    this.f.put(key, value);
                                    this.h.add(key);
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < this.e.size()) {
                                        Map.Entry entry2 = (Map.Entry) this.e.get(i4);
                                        Object value2 = entry2.getValue();
                                        if ((value2 instanceof p07) && (str = ((p07) value2).I) != null && p07Var != null && str.equals(p07Var.I)) {
                                            Object key2 = entry2.getKey();
                                            this.f.put(key2, value2);
                                            this.h.add(key2);
                                            break;
                                        }
                                        i4++;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final PointF b() {
        y82 y82Var = this.T;
        v82 v82Var = y82Var.b0;
        PointF pointF = this.O;
        if (v82Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (y82Var.c0) {
            RectF e = v82Var.e(v82Var.c());
            RectF e2 = y82Var.b0.e(1.0f);
            pointF.x = cm.U1((e.width() / 2.0f) + e2.left, this.L, this.K / this.N);
            pointF.y = cm.U1((e.height() / 2.0f) + y82Var.b0.a.a + e2.top, this.M, this.K / this.N);
            return pointF;
        }
        RectF e3 = v82Var.e(v82Var.c());
        RectF e4 = y82Var.b0.e(1.0f);
        pointF.x = cm.U1((e3.width() / 2.0f) + e4.left, y82Var.S - ((y82Var.V - 0.5f) * y82Var.W), this.K);
        pointF.y = cm.U1((e3.height() / 2.0f) + y82Var.b0.a.a + e4.top, (y82Var.T - ((y82Var.U - 0.5f) * y82Var.a0)) + y82Var.e0, this.K);
        return pointF;
    }

    public final void c() {
        ArrayList arrayList;
        int i = 0;
        while (true) {
            arrayList = this.b;
            if (i >= arrayList.size()) {
                break;
            }
            ArrayList arrayList2 = ((w82) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                v82 v82Var = (v82) arrayList2.get(i2);
                a7b a7bVar = v82Var.s;
                if (a7bVar != null) {
                    a7bVar.b(v82Var.O.z);
                    v82Var.s = null;
                }
            }
            i++;
        }
        arrayList.clear();
        ArrayList arrayList3 = new ArrayList();
        int size = this.h.size();
        int i3 = size - 1;
        for (int i4 = 0; i4 < size; i4++) {
            Integer num = (Integer) this.h.get(i4);
            num.getClass();
            arrayList3.add((p07) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                w82 w82Var = new w82(this);
                w82Var.b(new s82(this.T, arrayList3), false);
                arrayList.add(w82Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.T.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - r3.getListTopPadding());
        this.x = (r4.getMeasuredHeight() - r3.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((w82) arrayList.get(i)).a() + f;
            float f2 = this.w;
            zArr[i] = (f >= f2 && f <= this.x) || (a >= f2 && a <= this.x) || (f <= f2 && a >= this.x);
            i++;
            f = a;
        }
        return zArr;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final int e() {
        int i = this.n + this.r;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            i = (int) (((w82) arrayList.get(i2)).a() + i);
        }
        hn1 hn1Var = this.a;
        if (hn1Var.getMeasuredHeight() <= 0) {
            hn1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, TLObject.FLAG_30), -2147473649);
        }
        return hn1Var.getMeasuredHeight() + i;
    }

    public final void f(w82 w82Var, p07 p07Var, int i) {
        ArrayList arrayList = (ArrayList) w82Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), p07Var);
        if (((ArrayList) w82Var.k.f).size() == 11) {
            p07 p07Var2 = (p07) ((ArrayList) w82Var.k.f).get(10);
            ((ArrayList) w82Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(w82Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                w82 w82Var2 = i2 == arrayList2.size() ? null : (w82) arrayList2.get(i2);
                if (w82Var2 == null) {
                    w82 w82Var3 = new w82(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(p07Var2);
                    w82Var3.b(new s82(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(w82Var2, p07Var2, 0);
                }
            }
        }
        w82Var.b(w82Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            w82 w82Var = (w82) arrayList.get(i2);
            float a = w82Var.a();
            w82Var.a = f;
            w82Var.b = i;
            f += a;
            i += ((ArrayList) w82Var.k.f).size();
        }
    }

    public final void h() {
        y82 y82Var = this.T;
        ValueAnimator valueAnimator = y82Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        y82Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        y82Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new t82(this, (byte) 0));
        y82Var.d0.addListener(new fa1((Object) this, (byte) 20));
        y82Var.d0.setDuration(200L);
        y82Var.d0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        q82 q82Var = chatAttachAlertPhotoLayout.V;
        d42 d42Var = chatAttachAlertPhotoLayout.d;
        a82 a82Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = a82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = a82Var.getChildAt(i);
                if (childAt instanceof mn8) {
                    int U = RecyclerView.U(childAt);
                    boolean z2 = q82Var.f;
                    boolean z3 = q82Var.d;
                    if (z2 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    mn8 mn8Var = (mn8) childAt;
                    if (d42Var.c2 != 0 || d42Var.L0) {
                        mn8Var.getCheckBox().setVisibility(8);
                    }
                    p07 w0 = chatAttachAlertPhotoLayout.w0(U);
                    if (w0 != null) {
                        int i2 = w0.C;
                        mn8Var.h(w0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, U == q82Var.b() - 1, d42Var.r1);
                        if ((d42Var.n1 instanceof zw1) && d42Var.a3) {
                            mn8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            mn8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.T.d.m1(1);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        int e = e();
        d42 d42Var = this.T.d;
        int d = y40.d(45.0f, d42Var.k0 - d42Var.N0(), e);
        if (this.s != d) {
            this.s = d;
            requestLayout();
        }
        super.invalidate();
    }

    public final void j() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            w82 w82Var = (w82) arrayList.get(i);
            if (((ArrayList) w82Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) w82Var.k.f).size();
                w82 w82Var2 = (w82) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) w82Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((p07) ((ArrayList) w82Var2.k.f).remove(0));
                }
                ((ArrayList) w82Var.k.f).addAll(arrayList2);
                w82Var.b(w82Var.k, true);
                w82Var2.b(w82Var2.k, true);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        float groupHeightUnit;
        float f2;
        v82 v82Var;
        float f3 = this.n;
        y82 y82Var = this.T;
        int computeVerticalScrollOffset = y82Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - y82Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - y82Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            w82 w82Var = (w82) arrayList2.get(i4);
            float a = w82Var.a();
            w82Var.a = f4;
            w82Var.b = i5;
            float f5 = this.w;
            if (f4 < f5 || f4 > this.x) {
                float f6 = f4 + a;
                if ((f6 < f5 || f6 > this.x) && (f4 > f5 || f6 < this.x)) {
                    f = a;
                    arrayList = arrayList2;
                    i = size;
                    i2 = i4;
                    i3 = i5;
                    canvas.translate(0.0f, f);
                    f4 += f;
                    i5 = ((ArrayList) w82Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = w82Var.h;
            int i6 = w82Var.l;
            sf7 sf7Var = w82Var.x;
            x82 x82Var = w82Var.z;
            arrayList = arrayList2;
            float interpolation = w82Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - w82Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            y82 y82Var2 = x82Var.T;
            groupHeightUnit = y82Var2.getGroupHeightUnit();
            float previewScale = y82Var2.getPreviewScale() * cm.U1(w82Var.f, w82Var.d, interpolation) * x82Var.getWidth();
            boolean z2 = z;
            float previewScale2 = y82Var2.getPreviewScale() * cm.U1(w82Var.g, w82Var.e, interpolation) * groupHeightUnit;
            if (sf7Var != null) {
                f2 = 2.0f;
                w82Var.p = 0.0f;
                float width = x82Var.getWidth();
                float f7 = i6;
                w82Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                w82Var.o = (Math.max(f7, previewScale) + x82Var.getWidth()) / 2.0f;
                w82Var.q = Math.max(i6 << 1, previewScale2);
                w82Var.x.q(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                sf7Var.setBounds((int) w82Var.n, (int) w82Var.p, (int) w82Var.o, (int) w82Var.q);
                sf7Var.setAlpha((int) ((w82Var.d <= 0.0f ? 1.0f - interpolation : w82Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                sf7Var.e(canvas, w82Var.y, null);
                w82Var.p += f7;
                w82Var.n += f7;
                w82Var.q -= f7;
                w82Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            w82Var.r = w82Var.o - w82Var.n;
            w82Var.s = w82Var.q - w82Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                v82 v82Var2 = (v82) arrayList3.get(i7);
                if (v82Var2 != null && (((v82Var = y82Var2.b0) == null || v82Var.b != v82Var2.b) && v82Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = w82Var.w;
            RectF rectF = w82Var.t;
            long j = w82Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (w82Var.u == null || w82Var.v != j) {
                    w82Var.v = j;
                    w82Var.u = new y2c(fhb.j1(false, on6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, cm.o());
                }
                float M = cm.M(28.0f) + w82Var.u.c;
                float M2 = cm.M(32.0f);
                float f8 = w82Var.n;
                float f9 = w82Var.r;
                float f10 = f2;
                float x = fr1.x(f9, M, f10, f8);
                i = size;
                float f11 = w82Var.p;
                i2 = i4;
                float f12 = w82Var.s;
                i3 = i5;
                rectF.set(x, fr1.x(f12, M2, f10, f11), nk4.x(f9, M, f10, f8), nk4.x(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                y2c y2cVar = w82Var.u;
                float M3 = cm.M(14.0f) + (((w82Var.r / f10) + w82Var.n) - (M / f10));
                float f14 = w82Var.p + (w82Var.s / f10);
                f = a;
                y2cVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) w82Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        hn1 hn1Var = this.a;
        hn1Var.g0(f4, hn1Var.getMeasuredHeight());
        if (hn1Var.V()) {
            hn1Var.D(canvas, true);
            hn1Var.K(canvas, true);
        }
        hn1Var.draw(canvas);
        canvas.restore();
        if (y82Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (y82Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hn1 hn1Var = this.a;
        hn1Var.layout(0, 0, hn1Var.getMeasuredWidth(), hn1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            d42 d42Var = this.T.d;
            this.s = y40.d(45.0f, d42Var.k0 - d42Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), TLObject.FLAG_30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05da  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w82 w82Var;
        v82 v82Var;
        float f;
        w82 w82Var2;
        v82 v82Var2;
        int action;
        boolean z;
        int i;
        v82 v82Var3;
        int i2;
        zw1 zw1Var;
        v82 v82Var4;
        s82 s82Var;
        ArrayList arrayList;
        v82 v82Var5;
        ValueAnimator valueAnimator;
        s82 s82Var2;
        int i3;
        int i4;
        int i5;
        float f2;
        y82 y82Var = this.T;
        d42 d42Var = y82Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i6 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i6 >= size) {
                w82Var = null;
                break;
            }
            w82Var = (w82) arrayList2.get(i6);
            float a = w82Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i6++;
        }
        if (w82Var != null) {
            ArrayList arrayList3 = w82Var.h;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                v82Var = (v82) arrayList3.get(i7);
                if (v82Var != null && v82Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        v82Var = null;
        v82 v82Var6 = y82Var.b0;
        if (v82Var6 != null) {
            RectF e = v82Var6.e(v82Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i8 = 0;
            w82Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i8 < size) {
                w82 w82Var3 = (w82) arrayList2.get(i8);
                float a2 = w82Var3.a() + f6;
                int i9 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            w82Var2 = w82Var3;
                        }
                    }
                }
                i8++;
                f6 = a2;
                size = i9;
            }
            if (w82Var2 != null) {
                ArrayList arrayList4 = w82Var2.h;
                int size3 = arrayList4.size();
                int i10 = 0;
                v82Var2 = null;
                float f9 = 0.0f;
                while (i10 < size3) {
                    v82 v82Var7 = (v82) arrayList4.get(i10);
                    ArrayList arrayList5 = arrayList4;
                    if (v82Var7 == null || v82Var7 == y82Var.b0) {
                        i3 = size3;
                    } else {
                        i3 = size3;
                        if (((ArrayList) w82Var2.k.f).contains(v82Var7.b)) {
                            RectF b2 = v82Var7.b();
                            int i11 = v82Var7.i;
                            if ((i11 & 4) > 0) {
                                i5 = i11;
                                f2 = 0.0f;
                                b2.top = 0.0f;
                            } else {
                                i5 = i11;
                                f2 = 0.0f;
                            }
                            if ((i5 & 1) > 0) {
                                b2.left = f2;
                            }
                            if ((i5 & 2) > 0) {
                                b2.right = getWidth();
                            }
                            if ((v82Var7.i & 8) > 0) {
                                b2.bottom = w82Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i4 = i10;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    v82Var2 = v82Var7;
                                }
                                i10 = i4 + 1;
                                arrayList4 = arrayList5;
                                size3 = i3;
                            }
                        }
                    }
                    i4 = i10;
                    i10 = i4 + 1;
                    arrayList4 = arrayList5;
                    size3 = i3;
                }
                action = motionEvent.getAction();
                o1 o1Var = this.Q;
                if (action == 0 || y82Var.b0 != null || y82Var.N.M1 || (((valueAnimator = y82Var.d0) != null && valueAnimator.isRunning()) || w82Var == null || v82Var == null || (s82Var2 = w82Var.k) == null || !((ArrayList) s82Var2.f).contains(v82Var.b))) {
                    if (action == 2 || y82Var.b0 == null || y82Var.c0) {
                        if (action == 1) {
                            v82 v82Var8 = y82Var.b0;
                            if (v82Var8 != null) {
                                if (w82Var == null || v82Var == null || v82Var == v82Var8) {
                                    if (w82Var2 == null || v82Var2 == null || v82Var2 == v82Var8 || v82Var2.b == v82Var8.b) {
                                        w82Var = null;
                                        v82Var = null;
                                    } else {
                                        w82Var = w82Var2;
                                        v82Var = v82Var2;
                                    }
                                }
                                if (w82Var != null) {
                                    ArrayList arrayList6 = w82Var.h;
                                    if (v82Var != null && v82Var != v82Var8) {
                                        int indexOf = ((ArrayList) v82Var8.a.k.f).indexOf(v82Var8.b);
                                        int indexOf2 = ((ArrayList) w82Var.k.f).indexOf(v82Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) y82Var.b0.a.k.f).remove(indexOf);
                                            w82 w82Var4 = y82Var.b0.a;
                                            w82Var4.b(w82Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(w82Var) > arrayList2.indexOf(y82Var.b0.a)) {
                                                indexOf2++;
                                            }
                                            f(w82Var, y82Var.b0.b, indexOf2);
                                            if (y82Var.b0.a != w82Var) {
                                                int size4 = arrayList6.size();
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 >= size4) {
                                                        v82Var5 = null;
                                                        break;
                                                    }
                                                    v82Var5 = (v82) arrayList6.get(i12);
                                                    if (v82Var5.b == y82Var.b0.b) {
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (v82Var5 != null) {
                                                    g();
                                                    v82 v82Var9 = y82Var.b0;
                                                    w82 w82Var5 = v82Var5.O;
                                                    float f10 = v82Var9.j;
                                                    RectF rectF2 = v82Var9.g;
                                                    v82Var5.j = cm.U1(f10, v82Var9.k, v82Var9.c());
                                                    if (v82Var5.f == null) {
                                                        v82Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = v82Var5.f;
                                                    RectF rectF5 = v82Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        cm.Y1(v82Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = v82Var9.f;
                                                    if (rectF6 != null) {
                                                        cm.Y1(v82Var9.c(), rectF6, rectF2, v82Var5.f);
                                                        v82Var5.f.set(rectF3.centerX() - (((v82Var5.f.width() / f) * v82Var9.a.r) / w82Var5.r), rectF3.centerY() - (((v82Var5.f.height() / f) * v82Var9.a.s) / w82Var5.s), (((v82Var5.f.width() / f) * v82Var9.a.r) / w82Var5.r) + rectF3.centerX(), (((v82Var5.f.height() / f) * v82Var9.a.s) / w82Var5.s) + rectF3.centerY());
                                                    } else {
                                                        v82Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * v82Var9.a.r) / w82Var5.r), rectF3.centerY() - (((rectF2.height() / f) * v82Var9.a.s) / w82Var5.s), (((rectF2.width() / f) * v82Var9.a.r) / w82Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * v82Var9.a.s) / w82Var5.s) + rectF3.centerY());
                                                    }
                                                    v82Var5.j = cm.U1(v82Var5.j, v82Var5.k, v82Var5.c());
                                                    v82Var5.h = SystemClock.elapsedRealtime();
                                                    y82Var.b0 = v82Var5;
                                                    v82Var5.a = w82Var;
                                                    v82Var5.j = 1.0f;
                                                    v82Var5.k = 1.0f;
                                                    g();
                                                }
                                            }
                                        }
                                        try {
                                            y82Var.performHapticFeedback(7, 2);
                                        } catch (Exception unused) {
                                        }
                                        j();
                                        i(y82Var.h0, false);
                                    }
                                }
                                h();
                            } else if (v82Var8 == null && (v82Var3 = this.J) != null && this.I != null) {
                                if (v82Var3.e && v82Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    v82Var3.m = x2;
                                    v82Var3.n = y2;
                                    RectF b3 = v82Var3.b();
                                    v82Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) dff.a(v82Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(i83.j);
                                    duration.addUpdateListener(new h12(v82Var3, (byte) 6));
                                    duration.addListener(new fa1((Object) v82Var3, (byte) 21));
                                    duration.start();
                                } else {
                                    RectF b4 = v82Var3.b();
                                    RectF rectF7 = cm.P;
                                    float M = b4.right - cm.M(36.4f);
                                    float f11 = this.I.p + b4.top;
                                    rectF7.set(M, f11, b4.right, cm.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.J.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i13 = 0; i13 < size5; i13++) {
                                            w82 w82Var6 = (w82) arrayList2.get(i13);
                                            if (w82Var6 != null && (s82Var = w82Var6.k) != null && (arrayList = (ArrayList) s82Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.J.b);
                                        byte b5 = d42Var.c2;
                                        e eVar = d42Var.n1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof zw1) {
                                            zw1Var = (zw1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.Q();
                                            }
                                            if (!d42Var.g3.F()) {
                                                cm.w1(eVar.getFragmentView().findFocus());
                                                d42Var.j(d42Var.b.findFocus());
                                            }
                                            PhotoViewer.q0().T1(null, eVar, y82Var.c);
                                            PhotoViewer.q0().U1(d42Var);
                                            PhotoViewer q0 = PhotoViewer.q0();
                                            int i14 = d42Var.Z2;
                                            boolean z2 = d42Var.a3;
                                            q0.h = i14;
                                            q0.n = z2;
                                            this.R.a = arrayList7;
                                            PhotoViewer.q0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, zw1Var);
                                            y82Var.h0.getClass();
                                            if (ChatAttachAlertPhotoLayout.j0()) {
                                                PhotoViewer q02 = PhotoViewer.q0();
                                                Editable text = d42Var.i0().getText();
                                                q02.z7 = true;
                                                q02.A7 = text;
                                                v82Var4 = null;
                                                q02.J1(null, text, false, false);
                                                q02.E2(null);
                                                this.J = v82Var4;
                                                this.H = 0L;
                                                y82Var.b0 = v82Var4;
                                                this.K = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        zw1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!d42Var.g3.F()) {
                                        }
                                        PhotoViewer.q0().T1(null, eVar, y82Var.c);
                                        PhotoViewer.q0().U1(d42Var);
                                        PhotoViewer q03 = PhotoViewer.q0();
                                        int i142 = d42Var.Z2;
                                        boolean z22 = d42Var.a3;
                                        q03.h = i142;
                                        q03.n = z22;
                                        this.R.a = arrayList7;
                                        PhotoViewer.q0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, zw1Var);
                                        y82Var.h0.getClass();
                                        if (ChatAttachAlertPhotoLayout.j0()) {
                                        }
                                    } else if (y82Var.getSelectedItemsCount() > 1) {
                                        p07 p07Var = this.J.b;
                                        int indexOf4 = ((ArrayList) this.I.k.f).indexOf(p07Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y82Var.h0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i15 = 0;
                                                while (true) {
                                                    if (i15 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i15)).getValue() == p07Var) {
                                                        this.c.put(p07Var, ((Map.Entry) arrayList8.get(i15)).getKey());
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                            }
                                            w82 w82Var7 = this.I;
                                            ((ArrayList) w82Var7.k.f).remove(indexOf4);
                                            w82Var7.b(w82Var7.k, true);
                                            j();
                                            i(y82Var.h0, false);
                                            int i16 = this.S + 1;
                                            this.S = i16;
                                            y82Var.Q.k(0L, 82, p07Var, null, null, new i17((Object) this, (Object) w82Var7, (Object) p07Var, indexOf4, (byte) 15));
                                            postDelayed(new ce((Object) this, i16, (byte) 26), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = y82Var.d0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    v82Var4 = null;
                                    this.J = v82Var4;
                                    this.H = 0L;
                                    y82Var.b0 = v82Var4;
                                    this.K = 0.0f;
                                }
                            }
                            z = true;
                            i = 1;
                            if (action != i || action == 3) {
                                this.H = 0L;
                                removeCallbacks(o1Var);
                                this.P = false;
                                if (!z) {
                                    h();
                                    return i;
                                }
                            }
                            return z;
                        }
                        z = false;
                        i = 1;
                        if (action != i) {
                        }
                        this.H = 0L;
                        removeCallbacks(o1Var);
                        this.P = false;
                        if (!z) {
                        }
                        return z;
                    }
                    y82Var.S = x;
                    y82Var.T = y;
                    if (!this.P) {
                        this.P = true;
                        postDelayed(o1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.I = w82Var;
                    this.J = v82Var;
                    y82Var.S = x;
                    y82Var.T = y;
                    y82Var.b0 = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.H = elapsedRealtime;
                    cm.g3(new ei2(this, elapsedRealtime, this.J, (byte) 18), ViewConfiguration.getLongPressTimeout());
                    invalidate();
                }
                z = true;
                i = 1;
                if (action != i) {
                }
                this.H = 0L;
                removeCallbacks(o1Var);
                this.P = false;
                if (!z) {
                }
                return z;
            }
        } else {
            f = 2.0f;
            w82Var2 = null;
        }
        v82Var2 = null;
        action = motionEvent.getAction();
        o1 o1Var2 = this.Q;
        if (action == 0) {
        }
        if (action == 2) {
        }
        if (action == 1) {
        }
        z = false;
        i = 1;
        if (action != i) {
        }
        this.H = 0L;
        removeCallbacks(o1Var2);
        this.P = false;
        if (!z) {
        }
        return z;
    }
}
