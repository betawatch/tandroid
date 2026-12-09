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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x72 extends ViewGroup {
    public long E;
    public w72 F;
    public v72 G;
    public float H;
    public float I;
    public float J;
    public float K;
    public final PointF L;
    public boolean M;
    public final p1 N;
    public final u72 O;
    public int P;
    public final /* synthetic */ y72 Q;
    public final pm1 a;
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
    public x72(y72 y72Var, Context context) {
        super(context);
        this.Q = y72Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = bm.M(16.0f);
        this.r = bm.M(64.0f);
        this.s = 0;
        this.y = null;
        this.E = 0L;
        this.F = null;
        this.G = null;
        this.H = 0.0f;
        this.L = new PointF();
        this.M = false;
        this.N = new p1(this, (byte) 18);
        this.O = new u72(this);
        this.P = 0;
        setWillNotDraw(false);
        pm1 pm1Var = new pm1(y72Var.J, context, true);
        this.a = pm1Var;
        pm1Var.setCustomText(kh6.M0(2131753945, null));
        addView(pm1Var);
    }

    public final void a() {
        String str;
        this.d = this.Q.e0.getSelectedPhotos();
        this.e = new ArrayList(this.d.entrySet());
        this.f = new HashMap();
        this.h = new ArrayList();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = (ArrayList) ((w72) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    hu6 hu6Var = (hu6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(hu6Var)) {
                        Object obj = hashMap.get(hu6Var);
                        this.f.put(obj, hu6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == hu6Var) {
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
                                        if ((value2 instanceof hu6) && (str = ((hu6) value2).I) != null && hu6Var != null && str.equals(hu6Var.I)) {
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
        y72 y72Var = this.Q;
        v72 v72Var = y72Var.V;
        PointF pointF = this.L;
        if (v72Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (y72Var.W) {
            RectF e = v72Var.e(v72Var.c());
            RectF e2 = y72Var.V.e(1.0f);
            pointF.x = bm.U1((e.width() / 2.0f) + e2.left, this.I, this.H / this.K);
            pointF.y = bm.U1((e.height() / 2.0f) + y72Var.V.a.a + e2.top, this.J, this.H / this.K);
            return pointF;
        }
        RectF e3 = v72Var.e(v72Var.c());
        RectF e4 = y72Var.V.e(1.0f);
        pointF.x = bm.U1((e3.width() / 2.0f) + e4.left, y72Var.P - ((y72Var.S - 0.5f) * y72Var.T), this.H);
        pointF.y = bm.U1((e3.height() / 2.0f) + y72Var.V.a.a + e4.top, (y72Var.Q - ((y72Var.R - 0.5f) * y72Var.U)) + y72Var.b0, this.H);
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
            ArrayList arrayList2 = ((w72) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                v72 v72Var = (v72) arrayList2.get(i2);
                vxa vxaVar = v72Var.s;
                if (vxaVar != null) {
                    vxaVar.b(v72Var.O.z);
                    v72Var.s = null;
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
            arrayList3.add((hu6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                w72 w72Var = new w72(this);
                w72Var.b(new s72(this.Q, arrayList3), false);
                arrayList.add(w72Var);
                arrayList3 = new ArrayList();
            }
        }
    }

    public final boolean[] d() {
        ArrayList arrayList = this.b;
        boolean[] zArr = new boolean[arrayList.size()];
        float f = this.n;
        int computeVerticalScrollOffset = this.Q.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - r3.getListTopPadding());
        this.x = (r4.getMeasuredHeight() - r3.getListTopPadding()) + computeVerticalScrollOffset;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            float a = ((w72) arrayList.get(i)).a() + f;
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
            i = (int) (((w72) arrayList.get(i2)).a() + i);
        }
        pm1 pm1Var = this.a;
        if (pm1Var.getMeasuredHeight() <= 0) {
            pm1Var.measure(View.MeasureSpec.makeMeasureSpec(this.Q.d.g0, TLObject.FLAG_30), -2147473649);
        }
        return pm1Var.getMeasuredHeight() + i;
    }

    public final void f(w72 w72Var, hu6 hu6Var, int i) {
        ArrayList arrayList = (ArrayList) w72Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), hu6Var);
        if (((ArrayList) w72Var.k.f).size() == 11) {
            hu6 hu6Var2 = (hu6) ((ArrayList) w72Var.k.f).get(10);
            ((ArrayList) w72Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(w72Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                w72 w72Var2 = i2 == arrayList2.size() ? null : (w72) arrayList2.get(i2);
                if (w72Var2 == null) {
                    w72 w72Var3 = new w72(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(hu6Var2);
                    w72Var3.b(new s72(this.Q, arrayList3), true);
                    invalidate();
                } else {
                    f(w72Var2, hu6Var2, 0);
                }
            }
        }
        w72Var.b(w72Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            w72 w72Var = (w72) arrayList.get(i2);
            float a = w72Var.a();
            w72Var.a = f;
            w72Var.b = i;
            f += a;
            i += ((ArrayList) w72Var.k.f).size();
        }
    }

    public final void h() {
        y72 y72Var = this.Q;
        ValueAnimator valueAnimator = y72Var.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.H;
        this.K = f;
        this.I = b.x;
        this.J = b.y;
        y72Var.W = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        y72Var.a0 = ofFloat;
        ofFloat.addUpdateListener(new t72(this, (byte) 0));
        y72Var.a0.addListener(new l91((Object) this, (byte) 19));
        y72Var.a0.setDuration(200L);
        y72Var.a0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        q72 q72Var = chatAttachAlertPhotoLayout.S;
        f32 f32Var = chatAttachAlertPhotoLayout.d;
        b72 b72Var = chatAttachAlertPhotoLayout.Q;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.L1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.M1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.R0(false);
            chatAttachAlertPhotoLayout.P0();
            int childCount = b72Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = b72Var.getChildAt(i);
                if (childAt instanceof xf8) {
                    int S = RecyclerView.S(childAt);
                    boolean z2 = q72Var.f;
                    boolean z3 = q72Var.d;
                    if (z2 && S > chatAttachAlertPhotoLayout.Y0) {
                        S--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1) {
                        S--;
                    }
                    xf8 xf8Var = (xf8) childAt;
                    if (f32Var.Z1 != 0 || f32Var.I0) {
                        xf8Var.getCheckBox().setVisibility(8);
                    }
                    hu6 t0 = chatAttachAlertPhotoLayout.t0(S);
                    if (t0 != null) {
                        int i2 = t0.C;
                        xf8Var.e(t0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.f1 == chatAttachAlertPhotoLayout.g1, S == q72Var.b() - 1, f32Var.o1);
                        if ((f32Var.k1 instanceof kw1) && f32Var.X2) {
                            xf8Var.c(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            xf8Var.c(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
                        }
                    }
                }
            }
        }
        if (size != this.h.size()) {
            this.Q.d.m1(1);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        int e = e();
        f32 f32Var = this.Q.d;
        int d = k10.d(45.0f, f32Var.h0 - f32Var.N0(), e);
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
            w72 w72Var = (w72) arrayList.get(i);
            if (((ArrayList) w72Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) w72Var.k.f).size();
                w72 w72Var2 = (w72) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) w72Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((hu6) ((ArrayList) w72Var2.k.f).remove(0));
                }
                ((ArrayList) w72Var.k.f).addAll(arrayList2);
                w72Var.b(w72Var.k, true);
                w72Var2.b(w72Var2.k, true);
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
        v72 v72Var;
        float f3 = this.n;
        y72 y72Var = this.Q;
        int computeVerticalScrollOffset = y72Var.K.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - y72Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - y72Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            w72 w72Var = (w72) arrayList2.get(i4);
            float a = w72Var.a();
            w72Var.a = f4;
            w72Var.b = i5;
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
                    i5 = ((ArrayList) w72Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = w72Var.h;
            int i6 = w72Var.l;
            n97 n97Var = w72Var.x;
            x72 x72Var = w72Var.z;
            arrayList = arrayList2;
            float interpolation = w72Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - w72Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            y72 y72Var2 = x72Var.Q;
            groupHeightUnit = y72Var2.getGroupHeightUnit();
            float previewScale = y72Var2.getPreviewScale() * bm.U1(w72Var.f, w72Var.d, interpolation) * x72Var.getWidth();
            boolean z2 = z;
            float previewScale2 = y72Var2.getPreviewScale() * bm.U1(w72Var.g, w72Var.e, interpolation) * groupHeightUnit;
            if (n97Var != null) {
                f2 = 2.0f;
                w72Var.p = 0.0f;
                float width = x72Var.getWidth();
                float f7 = i6;
                w72Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                w72Var.o = (Math.max(f7, previewScale) + x72Var.getWidth()) / 2.0f;
                w72Var.q = Math.max(i6 << 1, previewScale2);
                w72Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                n97Var.setBounds((int) w72Var.n, (int) w72Var.p, (int) w72Var.o, (int) w72Var.q);
                n97Var.setAlpha((int) ((w72Var.d <= 0.0f ? 1.0f - interpolation : w72Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                n97Var.d(canvas, w72Var.y, null);
                w72Var.p += f7;
                w72Var.n += f7;
                w72Var.q -= f7;
                w72Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            w72Var.r = w72Var.o - w72Var.n;
            w72Var.s = w72Var.q - w72Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                v72 v72Var2 = (v72) arrayList3.get(i7);
                if (v72Var2 != null && (((v72Var = y72Var2.V) == null || v72Var.b != v72Var2.b) && v72Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = w72Var.w;
            RectF rectF = w72Var.t;
            long j = w72Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (w72Var.u == null || w72Var.v != j) {
                    w72Var.v = j;
                    w72Var.u = new dtb(y7b.b1(false, kh6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, bm.o());
                }
                float M = bm.M(28.0f) + w72Var.u.c;
                float M2 = bm.M(32.0f);
                float f8 = w72Var.n;
                float f9 = w72Var.r;
                float f10 = f2;
                float y = nq1.y(f9, M, f10, f8);
                i = size;
                float f11 = w72Var.p;
                i2 = i4;
                float f12 = w72Var.s;
                i3 = i5;
                rectF.set(y, nq1.y(f12, M2, f10, f11), bh4.e(f9, M, f10, f8), bh4.e(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                dtb dtbVar = w72Var.u;
                float M3 = bm.M(14.0f) + (((w72Var.r / f10) + w72Var.n) - (M / f10));
                float f14 = w72Var.p + (w72Var.s / f10);
                f = a;
                dtbVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) w72Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        pm1 pm1Var = this.a;
        pm1Var.i0(f4, pm1Var.getMeasuredHeight());
        if (pm1Var.Q()) {
            pm1Var.F(canvas, true);
            pm1Var.I(canvas, true);
        }
        pm1Var.draw(canvas);
        canvas.restore();
        if (y72Var.V != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (y72Var.V.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pm1 pm1Var = this.a;
        pm1Var.layout(0, 0, pm1Var.getMeasuredWidth(), pm1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            f32 f32Var = this.Q.d;
            this.s = k10.d(45.0f, f32Var.h0 - f32Var.N0(), e);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(View.MeasureSpec.getSize(i2), this.s), TLObject.FLAG_30));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:118|(1:120)|(4:122|(1:124)|125|(3:127|(1:(2:129|(1:131)(1:132))(2:151|152))|(10:134|(1:136)|137|(1:139)(1:150)|140|(1:142)(1:149)|143|144|145|146)))|153|144|145|146) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05dd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w72 w72Var;
        v72 v72Var;
        float f;
        w72 w72Var2;
        v72 v72Var2;
        int action;
        boolean z;
        int i;
        v72 v72Var3;
        int i2;
        kw1 kw1Var;
        v72 v72Var4;
        s72 s72Var;
        ArrayList arrayList;
        int i3;
        int i4;
        v72 v72Var5;
        ValueAnimator valueAnimator;
        s72 s72Var2;
        int i5;
        int i6;
        int i7;
        float f2;
        y72 y72Var = this.Q;
        f32 f32Var = y72Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i8 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i8 >= size) {
                w72Var = null;
                break;
            }
            w72Var = (w72) arrayList2.get(i8);
            float a = w72Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i8++;
        }
        if (w72Var != null) {
            ArrayList arrayList3 = w72Var.h;
            int size2 = arrayList3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                v72Var = (v72) arrayList3.get(i9);
                if (v72Var != null && v72Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        v72Var = null;
        v72 v72Var6 = y72Var.V;
        if (v72Var6 != null) {
            RectF e = v72Var6.e(v72Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i10 = 0;
            w72Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i10 < size) {
                w72 w72Var3 = (w72) arrayList2.get(i10);
                float a2 = w72Var3.a() + f6;
                int i11 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            w72Var2 = w72Var3;
                        }
                    }
                }
                i10++;
                f6 = a2;
                size = i11;
            }
            if (w72Var2 != null) {
                ArrayList arrayList4 = w72Var2.h;
                int size3 = arrayList4.size();
                int i12 = 0;
                v72Var2 = null;
                float f9 = 0.0f;
                while (i12 < size3) {
                    v72 v72Var7 = (v72) arrayList4.get(i12);
                    ArrayList arrayList5 = arrayList4;
                    if (v72Var7 == null || v72Var7 == y72Var.V) {
                        i5 = size3;
                    } else {
                        i5 = size3;
                        if (((ArrayList) w72Var2.k.f).contains(v72Var7.b)) {
                            RectF b2 = v72Var7.b();
                            int i13 = v72Var7.i;
                            if ((i13 & 4) > 0) {
                                i7 = i13;
                                f2 = 0.0f;
                                b2.top = 0.0f;
                            } else {
                                i7 = i13;
                                f2 = 0.0f;
                            }
                            if ((i7 & 1) > 0) {
                                b2.left = f2;
                            }
                            if ((i7 & 2) > 0) {
                                b2.right = getWidth();
                            }
                            if ((v72Var7.i & 8) > 0) {
                                b2.bottom = w72Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i6 = i12;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    v72Var2 = v72Var7;
                                }
                                i12 = i6 + 1;
                                arrayList4 = arrayList5;
                                size3 = i5;
                            }
                        }
                    }
                    i6 = i12;
                    i12 = i6 + 1;
                    arrayList4 = arrayList5;
                    size3 = i5;
                }
                action = motionEvent.getAction();
                p1 p1Var = this.N;
                if (action == 0 || y72Var.V != null || y72Var.K.J1 || (((valueAnimator = y72Var.a0) != null && valueAnimator.isRunning()) || w72Var == null || v72Var == null || (s72Var2 = w72Var.k) == null || !((ArrayList) s72Var2.f).contains(v72Var.b))) {
                    if (action == 2 || y72Var.V == null || y72Var.W) {
                        if (action == 1) {
                            v72 v72Var8 = y72Var.V;
                            if (v72Var8 != null) {
                                if (w72Var == null || v72Var == null || v72Var == v72Var8) {
                                    if (w72Var2 == null || v72Var2 == null || v72Var2 == v72Var8 || v72Var2.b == v72Var8.b) {
                                        w72Var = null;
                                        v72Var = null;
                                    } else {
                                        w72Var = w72Var2;
                                        v72Var = v72Var2;
                                    }
                                }
                                if (w72Var != null) {
                                    ArrayList arrayList6 = w72Var.h;
                                    if (v72Var != null && v72Var != v72Var8) {
                                        int indexOf = ((ArrayList) v72Var8.a.k.f).indexOf(v72Var8.b);
                                        int indexOf2 = ((ArrayList) w72Var.k.f).indexOf(v72Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) y72Var.V.a.k.f).remove(indexOf);
                                            w72 w72Var4 = y72Var.V.a;
                                            w72Var4.b(w72Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(w72Var) > arrayList2.indexOf(y72Var.V.a)) {
                                                indexOf2++;
                                            }
                                            f(w72Var, y72Var.V.b, indexOf2);
                                            if (y72Var.V.a != w72Var) {
                                                int size4 = arrayList6.size();
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= size4) {
                                                        v72Var5 = null;
                                                        break;
                                                    }
                                                    v72Var5 = (v72) arrayList6.get(i14);
                                                    if (v72Var5.b == y72Var.V.b) {
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                if (v72Var5 != null) {
                                                    g();
                                                    v72 v72Var9 = y72Var.V;
                                                    w72 w72Var5 = v72Var5.O;
                                                    float f10 = v72Var9.j;
                                                    RectF rectF2 = v72Var9.g;
                                                    v72Var5.j = bm.U1(f10, v72Var9.k, v72Var9.c());
                                                    if (v72Var5.f == null) {
                                                        v72Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = v72Var5.f;
                                                    RectF rectF5 = v72Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        bm.Y1(v72Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = v72Var9.f;
                                                    if (rectF6 != null) {
                                                        bm.Y1(v72Var9.c(), rectF6, rectF2, v72Var5.f);
                                                        v72Var5.f.set(rectF3.centerX() - (((v72Var5.f.width() / f) * v72Var9.a.r) / w72Var5.r), rectF3.centerY() - (((v72Var5.f.height() / f) * v72Var9.a.s) / w72Var5.s), (((v72Var5.f.width() / f) * v72Var9.a.r) / w72Var5.r) + rectF3.centerX(), (((v72Var5.f.height() / f) * v72Var9.a.s) / w72Var5.s) + rectF3.centerY());
                                                    } else {
                                                        v72Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * v72Var9.a.r) / w72Var5.r), rectF3.centerY() - (((rectF2.height() / f) * v72Var9.a.s) / w72Var5.s), (((rectF2.width() / f) * v72Var9.a.r) / w72Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * v72Var9.a.s) / w72Var5.s) + rectF3.centerY());
                                                    }
                                                    v72Var5.j = bm.U1(v72Var5.j, v72Var5.k, v72Var5.c());
                                                    v72Var5.h = SystemClock.elapsedRealtime();
                                                    y72Var.V = v72Var5;
                                                    v72Var5.a = w72Var;
                                                    v72Var5.j = 1.0f;
                                                    v72Var5.k = 1.0f;
                                                    g();
                                                    i4 = 7;
                                                    i3 = 2;
                                                    y72Var.performHapticFeedback(i4, i3);
                                                    j();
                                                    i(y72Var.e0, false);
                                                }
                                            }
                                        }
                                        i3 = 2;
                                        i4 = 7;
                                        y72Var.performHapticFeedback(i4, i3);
                                        j();
                                        i(y72Var.e0, false);
                                    }
                                }
                                h();
                            } else if (v72Var8 == null && (v72Var3 = this.G) != null && this.F != null) {
                                if (v72Var3.e && v72Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    v72Var3.m = x2;
                                    v72Var3.n = y2;
                                    RectF b3 = v72Var3.b();
                                    v72Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) r2f.a(v72Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(t63.j);
                                    duration.addUpdateListener(new eq1(v72Var3, (byte) 7));
                                    duration.addListener(new l91((Object) v72Var3, (byte) 20));
                                    duration.start();
                                } else {
                                    RectF b4 = v72Var3.b();
                                    RectF rectF7 = bm.P;
                                    float M = b4.right - bm.M(36.4f);
                                    float f11 = this.F.p + b4.top;
                                    rectF7.set(M, f11, b4.right, bm.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.G.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i15 = 0; i15 < size5; i15++) {
                                            w72 w72Var6 = (w72) arrayList2.get(i15);
                                            if (w72Var6 != null && (s72Var = w72Var6.k) != null && (arrayList = (ArrayList) s72Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.G.b);
                                        byte b5 = f32Var.Z1;
                                        e eVar = f32Var.k1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof kw1) {
                                            kw1Var = (kw1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.Q();
                                            }
                                            if (!f32Var.d3.w()) {
                                                bm.w1(eVar.getFragmentView().findFocus());
                                                f32Var.j(f32Var.b.findFocus());
                                            }
                                            PhotoViewer.r0().T1(null, eVar, y72Var.c);
                                            PhotoViewer.r0().U1(f32Var);
                                            PhotoViewer r0 = PhotoViewer.r0();
                                            int i16 = f32Var.W2;
                                            boolean z2 = f32Var.X2;
                                            r0.h = i16;
                                            r0.n = z2;
                                            this.O.a = arrayList7;
                                            PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, kw1Var);
                                            y72Var.e0.getClass();
                                            if (ChatAttachAlertPhotoLayout.i0()) {
                                                PhotoViewer r02 = PhotoViewer.r0();
                                                Editable text = f32Var.j0().getText();
                                                r02.w7 = true;
                                                r02.x7 = text;
                                                v72Var4 = null;
                                                r02.J1(null, text, false, false);
                                                r02.E2(null);
                                                this.G = v72Var4;
                                                this.E = 0L;
                                                y72Var.V = v72Var4;
                                                this.H = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        kw1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!f32Var.d3.w()) {
                                        }
                                        PhotoViewer.r0().T1(null, eVar, y72Var.c);
                                        PhotoViewer.r0().U1(f32Var);
                                        PhotoViewer r03 = PhotoViewer.r0();
                                        int i162 = f32Var.W2;
                                        boolean z22 = f32Var.X2;
                                        r03.h = i162;
                                        r03.n = z22;
                                        this.O.a = arrayList7;
                                        PhotoViewer.r0().o1(new ArrayList(arrayList7), indexOf3, i2, false, this.O, kw1Var);
                                        y72Var.e0.getClass();
                                        if (ChatAttachAlertPhotoLayout.i0()) {
                                        }
                                    } else if (y72Var.getSelectedItemsCount() > 1) {
                                        hu6 hu6Var = this.G.b;
                                        int indexOf4 = ((ArrayList) this.F.k.f).indexOf(hu6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y72Var.e0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i17)).getValue() == hu6Var) {
                                                        this.c.put(hu6Var, ((Map.Entry) arrayList8.get(i17)).getKey());
                                                        break;
                                                    }
                                                    i17++;
                                                }
                                            }
                                            w72 w72Var7 = this.F;
                                            ((ArrayList) w72Var7.k.f).remove(indexOf4);
                                            w72Var7.b(w72Var7.k, true);
                                            j();
                                            i(y72Var.e0, false);
                                            int i18 = this.P + 1;
                                            this.P = i18;
                                            y72Var.N.k(0L, 82, hu6Var, null, null, new av6((Object) this, (Object) w72Var7, (Object) hu6Var, indexOf4, (byte) 15));
                                            postDelayed(new be((Object) this, i18, (byte) 26), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = y72Var.a0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    v72Var4 = null;
                                    this.G = v72Var4;
                                    this.E = 0L;
                                    y72Var.V = v72Var4;
                                    this.H = 0.0f;
                                }
                            }
                            z = true;
                            i = 1;
                            if (action != i || action == 3) {
                                this.E = 0L;
                                removeCallbacks(p1Var);
                                this.M = false;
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
                        this.E = 0L;
                        removeCallbacks(p1Var);
                        this.M = false;
                        if (!z) {
                        }
                        return z;
                    }
                    y72Var.P = x;
                    y72Var.Q = y;
                    if (!this.M) {
                        this.M = true;
                        postDelayed(p1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.F = w72Var;
                    this.G = v72Var;
                    y72Var.P = x;
                    y72Var.Q = y;
                    y72Var.V = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.E = elapsedRealtime;
                    bm.g3(new tg2(this, elapsedRealtime, this.G, (byte) 18), ViewConfiguration.getLongPressTimeout());
                    invalidate();
                }
                z = true;
                i = 1;
                if (action != i) {
                }
                this.E = 0L;
                removeCallbacks(p1Var);
                this.M = false;
                if (!z) {
                }
                return z;
            }
        } else {
            f = 2.0f;
            w72Var2 = null;
        }
        v72Var2 = null;
        action = motionEvent.getAction();
        p1 p1Var2 = this.N;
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
        this.E = 0L;
        removeCallbacks(p1Var2);
        this.M = false;
        if (!z) {
        }
        return z;
    }
}
