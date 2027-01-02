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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w52 extends ViewGroup {
    public long H;
    public v52 I;
    public u52 J;
    public float K;
    public float L;
    public float M;
    public float N;
    public final PointF O;
    public boolean P;
    public final o1 Q;
    public final t52 R;
    public int S;
    public final /* synthetic */ x52 T;
    public final pl1 a;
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
    public w52(x52 x52Var, Context context) {
        super(context);
        this.T = x52Var;
        this.b = new ArrayList();
        this.c = new HashMap();
        this.n = pm.M(16.0f);
        this.r = pm.M(64.0f);
        this.s = 0;
        this.y = null;
        this.H = 0L;
        this.I = null;
        this.J = null;
        this.K = 0.0f;
        this.O = new PointF();
        this.P = false;
        this.Q = new o1(this, (byte) 19);
        this.R = new t52(this);
        this.S = 0;
        setWillNotDraw(false);
        pl1 pl1Var = new pl1(x52Var.M, context, true);
        this.a = pl1Var;
        pl1Var.setCustomText(md6.M0(2131753913, null));
        addView(pl1Var);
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
            ArrayList arrayList2 = (ArrayList) ((v52) arrayList.get(i)).k.f;
            if (arrayList2.size() != 0) {
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    vp6 vp6Var = (vp6) arrayList2.get(i2);
                    HashMap hashMap = this.c;
                    if (hashMap.containsKey(vp6Var)) {
                        Object obj = hashMap.get(vp6Var);
                        this.f.put(obj, vp6Var);
                        this.h.add(obj);
                    } else {
                        int i3 = 0;
                        while (true) {
                            if (i3 < this.e.size()) {
                                Map.Entry entry = (Map.Entry) this.e.get(i3);
                                Object value = entry.getValue();
                                if (value == vp6Var) {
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
                                        if ((value2 instanceof vp6) && (str = ((vp6) value2).I) != null && vp6Var != null && str.equals(vp6Var.I)) {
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
        x52 x52Var = this.T;
        u52 u52Var = x52Var.b0;
        PointF pointF = this.O;
        if (u52Var == null) {
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            return pointF;
        }
        if (x52Var.c0) {
            RectF e = u52Var.e(u52Var.c());
            RectF e2 = x52Var.b0.e(1.0f);
            pointF.x = pm.V1((e.width() / 2.0f) + e2.left, this.L, this.K / this.N);
            pointF.y = pm.V1((e.height() / 2.0f) + x52Var.b0.a.a + e2.top, this.M, this.K / this.N);
            return pointF;
        }
        RectF e3 = u52Var.e(u52Var.c());
        RectF e4 = x52Var.b0.e(1.0f);
        pointF.x = pm.V1((e3.width() / 2.0f) + e4.left, x52Var.S - ((x52Var.V - 0.5f) * x52Var.W), this.K);
        pointF.y = pm.V1((e3.height() / 2.0f) + x52Var.b0.a.a + e4.top, (x52Var.T - ((x52Var.U - 0.5f) * x52Var.a0)) + x52Var.e0, this.K);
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
            ArrayList arrayList2 = ((v52) arrayList.get(i)).h;
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                u52 u52Var = (u52) arrayList2.get(i2);
                vna vnaVar = u52Var.s;
                if (vnaVar != null) {
                    vnaVar.b(u52Var.O.z);
                    u52Var.s = null;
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
            arrayList3.add((vp6) this.d.get(num));
            if (i4 % 10 == 9 || i4 == i3) {
                v52 v52Var = new v52(this);
                v52Var.b(new r52(this.T, arrayList3), false);
                arrayList.add(v52Var);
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
            float a = ((v52) arrayList.get(i)).a() + f;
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
            i = (int) (((v52) arrayList.get(i2)).a() + i);
        }
        pl1 pl1Var = this.a;
        if (pl1Var.getMeasuredHeight() <= 0) {
            pl1Var.measure(View.MeasureSpec.makeMeasureSpec(this.T.d.j0, TLObject.FLAG_30), -2147473649);
        }
        return pl1Var.getMeasuredHeight() + i;
    }

    public final void f(v52 v52Var, vp6 vp6Var, int i) {
        ArrayList arrayList = (ArrayList) v52Var.k.f;
        arrayList.add(Math.min(arrayList.size(), i), vp6Var);
        if (((ArrayList) v52Var.k.f).size() == 11) {
            vp6 vp6Var2 = (vp6) ((ArrayList) v52Var.k.f).get(10);
            ((ArrayList) v52Var.k.f).remove(10);
            ArrayList arrayList2 = this.b;
            int indexOf = arrayList2.indexOf(v52Var);
            if (indexOf >= 0) {
                int i2 = indexOf + 1;
                v52 v52Var2 = i2 == arrayList2.size() ? null : (v52) arrayList2.get(i2);
                if (v52Var2 == null) {
                    v52 v52Var3 = new v52(this);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(vp6Var2);
                    v52Var3.b(new r52(this.T, arrayList3), true);
                    invalidate();
                } else {
                    f(v52Var2, vp6Var2, 0);
                }
            }
        }
        v52Var.b(v52Var.k, true);
    }

    public final void g() {
        float f = this.n;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            v52 v52Var = (v52) arrayList.get(i2);
            float a = v52Var.a();
            v52Var.a = f;
            v52Var.b = i;
            f += a;
            i += ((ArrayList) v52Var.k.f).size();
        }
    }

    public final void h() {
        x52 x52Var = this.T;
        ValueAnimator valueAnimator = x52Var.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        PointF b = b();
        float f = this.K;
        this.N = f;
        this.L = b.x;
        this.M = b.y;
        x52Var.c0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        x52Var.d0 = ofFloat;
        ofFloat.addUpdateListener(new s52(this, (byte) 0));
        x52Var.d0.addListener(new cz0(this, (byte) 21));
        x52Var.d0.setDuration(200L);
        x52Var.d0.start();
        invalidate();
    }

    public final void i(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        int size = chatAttachAlertPhotoLayout.getSelectedPhotosOrder().size();
        a();
        HashMap hashMap = this.f;
        ArrayList arrayList = this.h;
        p52 p52Var = chatAttachAlertPhotoLayout.V;
        f12 f12Var = chatAttachAlertPhotoLayout.d;
        a52 a52Var = chatAttachAlertPhotoLayout.T;
        HashMap hashMap2 = ChatAttachAlertPhotoLayout.V1;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ArrayList arrayList2 = ChatAttachAlertPhotoLayout.W1;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (z) {
            chatAttachAlertPhotoLayout.a1(false);
            chatAttachAlertPhotoLayout.Y0();
            int childCount = a52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = a52Var.getChildAt(i);
                if (childAt instanceof qa8) {
                    int U = RecyclerView.U(childAt);
                    boolean z2 = p52Var.f;
                    boolean z3 = p52Var.d;
                    if (z2 && U > chatAttachAlertPhotoLayout.a1) {
                        U--;
                    }
                    if (z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                        U--;
                    }
                    qa8 qa8Var = (qa8) childAt;
                    if (f12Var.c2 != 0 || f12Var.L0) {
                        qa8Var.getCheckBox().setVisibility(8);
                    }
                    vp6 x0 = chatAttachAlertPhotoLayout.x0(U);
                    if (x0 != null) {
                        int i2 = x0.C;
                        qa8Var.h(x0, hashMap2.size() > 1, z3 && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1, U == p52Var.b() - 1, f12Var.r1);
                        if ((f12Var.n1 instanceof ku1) && f12Var.a3) {
                            qa8Var.e(arrayList2.indexOf(Integer.valueOf(i2)), hashMap2.containsKey(Integer.valueOf(i2)), false);
                        } else {
                            qa8Var.e(-1, hashMap2.containsKey(Integer.valueOf(i2)), false);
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
        f12 f12Var = this.T.d;
        int d = b50.d(45.0f, f12Var.k0 - f12Var.N0(), e);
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
            v52 v52Var = (v52) arrayList.get(i);
            if (((ArrayList) v52Var.k.f).size() < 10 && i < arrayList.size() - 1) {
                int size2 = 10 - ((ArrayList) v52Var.k.f).size();
                v52 v52Var2 = (v52) arrayList.get(i + 1);
                ArrayList arrayList2 = new ArrayList();
                int min = Math.min(size2, ((ArrayList) v52Var2.k.f).size());
                for (int i2 = 0; i2 < min; i2++) {
                    arrayList2.add((vp6) ((ArrayList) v52Var2.k.f).remove(0));
                }
                ((ArrayList) v52Var.k.f).addAll(arrayList2);
                v52Var.b(v52Var.k, true);
                v52Var2.b(v52Var2.k, true);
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
        u52 u52Var;
        float f3 = this.n;
        x52 x52Var = this.T;
        int computeVerticalScrollOffset = x52Var.N.computeVerticalScrollOffset();
        this.w = Math.max(0, computeVerticalScrollOffset - x52Var.getListTopPadding());
        this.x = (r2.getMeasuredHeight() - x52Var.getListTopPadding()) + computeVerticalScrollOffset;
        canvas.save();
        canvas.translate(0.0f, f3);
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        float f4 = f3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size) {
            v52 v52Var = (v52) arrayList2.get(i4);
            float a = v52Var.a();
            v52Var.a = f4;
            v52Var.b = i5;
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
                    i5 = ((ArrayList) v52Var.k.f).size() + i3;
                    i4 = i2 + 1;
                    size = i;
                    arrayList2 = arrayList;
                }
            }
            ArrayList arrayList3 = v52Var.h;
            int i6 = v52Var.l;
            q47 q47Var = v52Var.x;
            w52 w52Var = v52Var.z;
            arrayList = arrayList2;
            float interpolation = v52Var.j.getInterpolation(Math.min(1.0f, (SystemClock.elapsedRealtime() - v52Var.c) / 200.0f));
            boolean z = interpolation < 1.0f;
            x52 x52Var2 = w52Var.T;
            groupHeightUnit = x52Var2.getGroupHeightUnit();
            float previewScale = x52Var2.getPreviewScale() * pm.V1(v52Var.f, v52Var.d, interpolation) * w52Var.getWidth();
            boolean z2 = z;
            float previewScale2 = x52Var2.getPreviewScale() * pm.V1(v52Var.g, v52Var.e, interpolation) * groupHeightUnit;
            if (q47Var != null) {
                f2 = 2.0f;
                v52Var.p = 0.0f;
                float width = w52Var.getWidth();
                float f7 = i6;
                v52Var.n = (width - Math.max(f7, previewScale)) / 2.0f;
                v52Var.o = (Math.max(f7, previewScale) + w52Var.getWidth()) / 2.0f;
                v52Var.q = Math.max(i6 << 1, previewScale2);
                v52Var.x.p(0, (int) previewScale, (int) previewScale2, 0, 0, 0, false, false);
                q47Var.setBounds((int) v52Var.n, (int) v52Var.p, (int) v52Var.o, (int) v52Var.q);
                q47Var.setAlpha((int) ((v52Var.d <= 0.0f ? 1.0f - interpolation : v52Var.f <= 0.0f ? interpolation : 1.0f) * 255.0f));
                q47Var.d(canvas, v52Var.y, null);
                v52Var.p += f7;
                v52Var.n += f7;
                v52Var.q -= f7;
                v52Var.o -= f7;
            } else {
                f2 = 2.0f;
            }
            v52Var.r = v52Var.o - v52Var.n;
            v52Var.s = v52Var.q - v52Var.p;
            int size2 = arrayList3.size();
            for (int i7 = 0; i7 < size2; i7++) {
                u52 u52Var2 = (u52) arrayList3.get(i7);
                if (u52Var2 != null && (((u52Var = x52Var2.b0) == null || u52Var.b != u52Var2.b) && u52Var2.a(canvas, false))) {
                    z2 = true;
                }
            }
            Paint paint = v52Var.w;
            RectF rectF = v52Var.t;
            long j = v52Var.i;
            if (j <= 0) {
                i = size;
                i2 = i4;
                i3 = i5;
                f = a;
            } else {
                if (v52Var.u == null || v52Var.v != j) {
                    v52Var.v = j;
                    v52Var.u = new tre(oxa.j1(false, md6.H(',', "UnlockPaidContent", (int) j), 0.7f, null), 14.0f, pm.o());
                }
                float M = pm.M(28.0f) + v52Var.u.c;
                float M2 = pm.M(32.0f);
                float f8 = v52Var.n;
                float f9 = v52Var.r;
                float f10 = f2;
                float x = op1.x(f9, M, f10, f8);
                i = size;
                float f11 = v52Var.p;
                i2 = i4;
                float f12 = v52Var.s;
                i3 = i5;
                rectF.set(x, op1.x(f12, M2, f10, f11), vd4.y(f9, M, f10, f8), vd4.y(f12, M2, f10, f11));
                paint.setColor(1610612736);
                float f13 = M2 / f10;
                canvas.drawRoundRect(rectF, f13, f13, paint);
                tre treVar = v52Var.u;
                float M3 = pm.M(14.0f) + (((v52Var.r / f10) + v52Var.n) - (M / f10));
                float f14 = v52Var.p + (v52Var.s / f10);
                f = a;
                treVar.c(M3, f14, 1.0f, -1, canvas);
            }
            if (z2) {
                invalidate();
            }
            canvas.translate(0.0f, f);
            f4 += f;
            i5 = ((ArrayList) v52Var.k.f).size() + i3;
            i4 = i2 + 1;
            size = i;
            arrayList2 = arrayList;
        }
        pl1 pl1Var = this.a;
        pl1Var.e0(f4, pl1Var.getMeasuredHeight());
        if (pl1Var.R()) {
            pl1Var.B(canvas, true);
            pl1Var.H(canvas, true);
        }
        pl1Var.draw(canvas);
        canvas.restore();
        if (x52Var.b0 != null) {
            canvas.save();
            PointF b = b();
            canvas.translate(b.x, b.y);
            if (x52Var.b0.a(canvas, true)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pl1 pl1Var = this.a;
        pl1Var.layout(0, 0, pl1Var.getMeasuredWidth(), pl1Var.getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.measure(i, -2147473649);
        if (this.s <= 0) {
            int e = e();
            f12 f12Var = this.T.d;
            this.s = b50.d(45.0f, f12Var.k0 - f12Var.N0(), e);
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
        v52 v52Var;
        u52 u52Var;
        float f;
        v52 v52Var2;
        u52 u52Var2;
        int action;
        boolean z;
        int i;
        u52 u52Var3;
        int i2;
        ku1 ku1Var;
        u52 u52Var4;
        r52 r52Var;
        ArrayList arrayList;
        int i3;
        int i4;
        u52 u52Var5;
        ValueAnimator valueAnimator;
        r52 r52Var2;
        int i5;
        int i6;
        int i7;
        float f2;
        x52 x52Var = this.T;
        f12 f12Var = x52Var.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i8 = 0;
        float f3 = 0.0f;
        while (true) {
            if (i8 >= size) {
                v52Var = null;
                break;
            }
            v52Var = (v52) arrayList2.get(i8);
            float a = v52Var.a();
            if (y >= f3 && y <= f3 + a) {
                break;
            }
            f3 += a;
            i8++;
        }
        if (v52Var != null) {
            ArrayList arrayList3 = v52Var.h;
            int size2 = arrayList3.size();
            for (int i9 = 0; i9 < size2; i9++) {
                u52Var = (u52) arrayList3.get(i9);
                if (u52Var != null && u52Var.b().contains(x, y - f3)) {
                    break;
                }
            }
        }
        u52Var = null;
        u52 u52Var6 = x52Var.b0;
        if (u52Var6 != null) {
            RectF e = u52Var6.e(u52Var6.c());
            PointF b = b();
            RectF rectF = new RectF();
            float f4 = b.x;
            float f5 = b.y;
            f = 2.0f;
            rectF.set(f4 - (e.width() / 2.0f), f5 - (e.height() / 2.0f), (e.width() / 2.0f) + f4, (e.height() / 2.0f) + f5);
            int i10 = 0;
            v52Var2 = null;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (i10 < size) {
                v52 v52Var3 = (v52) arrayList2.get(i10);
                float a2 = v52Var3.a() + f6;
                int i11 = size;
                if (a2 >= rectF.top) {
                    float f8 = rectF.bottom;
                    if (f8 >= f6) {
                        float min = Math.min(a2, f8) - Math.max(f6, rectF.top);
                        if (min > f7) {
                            f7 = min;
                            v52Var2 = v52Var3;
                        }
                    }
                }
                i10++;
                f6 = a2;
                size = i11;
            }
            if (v52Var2 != null) {
                ArrayList arrayList4 = v52Var2.h;
                int size3 = arrayList4.size();
                int i12 = 0;
                u52Var2 = null;
                float f9 = 0.0f;
                while (i12 < size3) {
                    u52 u52Var7 = (u52) arrayList4.get(i12);
                    ArrayList arrayList5 = arrayList4;
                    if (u52Var7 == null || u52Var7 == x52Var.b0) {
                        i5 = size3;
                    } else {
                        i5 = size3;
                        if (((ArrayList) v52Var2.k.f).contains(u52Var7.b)) {
                            RectF b2 = u52Var7.b();
                            int i13 = u52Var7.i;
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
                            if ((u52Var7.i & 8) > 0) {
                                b2.bottom = v52Var2.s;
                            }
                            if (RectF.intersects(rectF, b2)) {
                                i6 = i12;
                                float min2 = ((Math.min(b2.bottom, rectF.bottom) - Math.max(b2.top, rectF.top)) * (Math.min(b2.right, rectF.right) - Math.max(b2.left, rectF.left))) / (rectF.height() * rectF.width());
                                if (min2 > 0.15f && min2 > f9) {
                                    f9 = min2;
                                    u52Var2 = u52Var7;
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
                o1 o1Var = this.Q;
                if (action == 0 || x52Var.b0 != null || x52Var.N.M1 || (((valueAnimator = x52Var.d0) != null && valueAnimator.isRunning()) || v52Var == null || u52Var == null || (r52Var2 = v52Var.k) == null || !((ArrayList) r52Var2.f).contains(u52Var.b))) {
                    if (action == 2 || x52Var.b0 == null || x52Var.c0) {
                        if (action == 1) {
                            u52 u52Var8 = x52Var.b0;
                            if (u52Var8 != null) {
                                if (v52Var == null || u52Var == null || u52Var == u52Var8) {
                                    if (v52Var2 == null || u52Var2 == null || u52Var2 == u52Var8 || u52Var2.b == u52Var8.b) {
                                        v52Var = null;
                                        u52Var = null;
                                    } else {
                                        v52Var = v52Var2;
                                        u52Var = u52Var2;
                                    }
                                }
                                if (v52Var != null) {
                                    ArrayList arrayList6 = v52Var.h;
                                    if (u52Var != null && u52Var != u52Var8) {
                                        int indexOf = ((ArrayList) u52Var8.a.k.f).indexOf(u52Var8.b);
                                        int indexOf2 = ((ArrayList) v52Var.k.f).indexOf(u52Var.b);
                                        if (indexOf >= 0) {
                                            ((ArrayList) x52Var.b0.a.k.f).remove(indexOf);
                                            v52 v52Var4 = x52Var.b0.a;
                                            v52Var4.b(v52Var4.k, true);
                                        }
                                        if (indexOf2 >= 0) {
                                            if (arrayList2.indexOf(v52Var) > arrayList2.indexOf(x52Var.b0.a)) {
                                                indexOf2++;
                                            }
                                            f(v52Var, x52Var.b0.b, indexOf2);
                                            if (x52Var.b0.a != v52Var) {
                                                int size4 = arrayList6.size();
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= size4) {
                                                        u52Var5 = null;
                                                        break;
                                                    }
                                                    u52Var5 = (u52) arrayList6.get(i14);
                                                    if (u52Var5.b == x52Var.b0.b) {
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                if (u52Var5 != null) {
                                                    g();
                                                    u52 u52Var9 = x52Var.b0;
                                                    v52 v52Var5 = u52Var5.O;
                                                    float f10 = u52Var9.j;
                                                    RectF rectF2 = u52Var9.g;
                                                    u52Var5.j = pm.V1(f10, u52Var9.k, u52Var9.c());
                                                    if (u52Var5.f == null) {
                                                        u52Var5.f = new RectF();
                                                    }
                                                    RectF rectF3 = new RectF();
                                                    RectF rectF4 = u52Var5.f;
                                                    RectF rectF5 = u52Var5.g;
                                                    if (rectF4 == null) {
                                                        rectF3.set(rectF5);
                                                    } else {
                                                        pm.Z1(u52Var5.c(), rectF4, rectF5, rectF3);
                                                    }
                                                    RectF rectF6 = u52Var9.f;
                                                    if (rectF6 != null) {
                                                        pm.Z1(u52Var9.c(), rectF6, rectF2, u52Var5.f);
                                                        u52Var5.f.set(rectF3.centerX() - (((u52Var5.f.width() / f) * u52Var9.a.r) / v52Var5.r), rectF3.centerY() - (((u52Var5.f.height() / f) * u52Var9.a.s) / v52Var5.s), (((u52Var5.f.width() / f) * u52Var9.a.r) / v52Var5.r) + rectF3.centerX(), (((u52Var5.f.height() / f) * u52Var9.a.s) / v52Var5.s) + rectF3.centerY());
                                                    } else {
                                                        u52Var5.f.set(rectF3.centerX() - (((rectF2.width() / f) * u52Var9.a.r) / v52Var5.r), rectF3.centerY() - (((rectF2.height() / f) * u52Var9.a.s) / v52Var5.s), (((rectF2.width() / f) * u52Var9.a.r) / v52Var5.r) + rectF3.centerX(), (((rectF2.height() / f) * u52Var9.a.s) / v52Var5.s) + rectF3.centerY());
                                                    }
                                                    u52Var5.j = pm.V1(u52Var5.j, u52Var5.k, u52Var5.c());
                                                    u52Var5.h = SystemClock.elapsedRealtime();
                                                    x52Var.b0 = u52Var5;
                                                    u52Var5.a = v52Var;
                                                    u52Var5.j = 1.0f;
                                                    u52Var5.k = 1.0f;
                                                    g();
                                                    i4 = 7;
                                                    i3 = 2;
                                                    x52Var.performHapticFeedback(i4, i3);
                                                    j();
                                                    i(x52Var.h0, false);
                                                }
                                            }
                                        }
                                        i3 = 2;
                                        i4 = 7;
                                        x52Var.performHapticFeedback(i4, i3);
                                        j();
                                        i(x52Var.h0, false);
                                    }
                                }
                                h();
                            } else if (u52Var8 == null && (u52Var3 = this.J) != null && this.I != null) {
                                if (u52Var3.e && u52Var3.l == 0.0f) {
                                    float x2 = motionEvent.getX();
                                    float y2 = motionEvent.getY();
                                    u52Var3.m = x2;
                                    u52Var3.n = y2;
                                    RectF b3 = u52Var3.b();
                                    u52Var3.o = (float) Math.sqrt(Math.pow(b3.height(), 2.0d) + Math.pow(b3.width(), 2.0d));
                                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration((long) s3i.a(u52Var3.o * 0.3f, 250.0f, 550.0f));
                                    duration.setInterpolator(q33.j);
                                    duration.addUpdateListener(new ds1(u52Var3, (byte) 7));
                                    duration.addListener(new cz0(u52Var3, (byte) 22));
                                    duration.start();
                                } else {
                                    RectF b4 = u52Var3.b();
                                    RectF rectF7 = pm.P;
                                    float M = b4.right - pm.M(36.4f);
                                    float f11 = this.I.p + b4.top;
                                    rectF7.set(M, f11, b4.right, pm.M(36.4f) + f11);
                                    if (!rectF7.contains(x, y - this.J.a.a)) {
                                        a();
                                        ArrayList arrayList7 = new ArrayList();
                                        int size5 = arrayList2.size();
                                        for (int i15 = 0; i15 < size5; i15++) {
                                            v52 v52Var6 = (v52) arrayList2.get(i15);
                                            if (v52Var6 != null && (r52Var = v52Var6.k) != null && (arrayList = (ArrayList) r52Var.f) != null) {
                                                arrayList7.addAll(arrayList);
                                            }
                                        }
                                        int indexOf3 = arrayList7.indexOf(this.J.b);
                                        byte b5 = f12Var.c2;
                                        e eVar = f12Var.n1;
                                        if (b5 != 0) {
                                            i2 = 1;
                                        } else if (eVar instanceof ku1) {
                                            ku1Var = (ku1) eVar;
                                            i2 = 0;
                                            if (eVar == null) {
                                                eVar = LaunchActivity.R();
                                            }
                                            if (!f12Var.g3.x0()) {
                                                pm.x1(eVar.getFragmentView().findFocus());
                                                f12Var.j(f12Var.b.findFocus());
                                            }
                                            PhotoViewer.s0().U1(null, eVar, x52Var.c);
                                            PhotoViewer.s0().V1(f12Var);
                                            PhotoViewer s0 = PhotoViewer.s0();
                                            int i16 = f12Var.Z2;
                                            boolean z2 = f12Var.a3;
                                            s0.h = i16;
                                            s0.n = z2;
                                            this.R.a = arrayList7;
                                            PhotoViewer.s0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, ku1Var);
                                            x52Var.h0.getClass();
                                            if (ChatAttachAlertPhotoLayout.k0()) {
                                                PhotoViewer s02 = PhotoViewer.s0();
                                                Editable text = f12Var.j0().getText();
                                                s02.D7 = true;
                                                s02.E7 = text;
                                                u52Var4 = null;
                                                s02.K1(null, text, false, false);
                                                s02.F2(null);
                                                this.J = u52Var4;
                                                this.H = 0L;
                                                x52Var.b0 = u52Var4;
                                                this.K = 0.0f;
                                            }
                                        } else {
                                            i2 = 4;
                                        }
                                        ku1Var = null;
                                        if (eVar == null) {
                                        }
                                        if (!f12Var.g3.x0()) {
                                        }
                                        PhotoViewer.s0().U1(null, eVar, x52Var.c);
                                        PhotoViewer.s0().V1(f12Var);
                                        PhotoViewer s03 = PhotoViewer.s0();
                                        int i162 = f12Var.Z2;
                                        boolean z22 = f12Var.a3;
                                        s03.h = i162;
                                        s03.n = z22;
                                        this.R.a = arrayList7;
                                        PhotoViewer.s0().p1(new ArrayList(arrayList7), indexOf3, i2, false, this.R, ku1Var);
                                        x52Var.h0.getClass();
                                        if (ChatAttachAlertPhotoLayout.k0()) {
                                        }
                                    } else if (x52Var.getSelectedItemsCount() > 1) {
                                        vp6 vp6Var = this.J.b;
                                        int indexOf4 = ((ArrayList) this.I.k.f).indexOf(vp6Var);
                                        if (indexOf4 >= 0) {
                                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x52Var.h0;
                                            if (chatAttachAlertPhotoLayout != null) {
                                                ArrayList arrayList8 = new ArrayList(chatAttachAlertPhotoLayout.getSelectedPhotos().entrySet());
                                                int size6 = arrayList8.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        break;
                                                    }
                                                    if (((Map.Entry) arrayList8.get(i17)).getValue() == vp6Var) {
                                                        this.c.put(vp6Var, ((Map.Entry) arrayList8.get(i17)).getKey());
                                                        break;
                                                    }
                                                    i17++;
                                                }
                                            }
                                            v52 v52Var7 = this.I;
                                            ((ArrayList) v52Var7.k.f).remove(indexOf4);
                                            v52Var7.b(v52Var7.k, true);
                                            j();
                                            i(x52Var.h0, false);
                                            int i18 = this.S + 1;
                                            this.S = i18;
                                            x52Var.Q.k(0L, 82, vp6Var, null, null, new er6((Object) this, (Object) v52Var7, (Object) vp6Var, indexOf4, (byte) 15));
                                            postDelayed(new ze((Object) this, i18, (byte) 26), 4000L);
                                        }
                                        ValueAnimator valueAnimator2 = x52Var.d0;
                                        if (valueAnimator2 != null) {
                                            valueAnimator2.cancel();
                                        }
                                    }
                                    u52Var4 = null;
                                    this.J = u52Var4;
                                    this.H = 0L;
                                    x52Var.b0 = u52Var4;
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
                    x52Var.S = x;
                    x52Var.T = y;
                    if (!this.P) {
                        this.P = true;
                        postDelayed(o1Var, 16L);
                    }
                    invalidate();
                } else {
                    this.I = v52Var;
                    this.J = u52Var;
                    x52Var.S = x;
                    x52Var.T = y;
                    x52Var.b0 = null;
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.H = elapsedRealtime;
                    pm.i3(new ge2(this, elapsedRealtime, this.J, (byte) 18), ViewConfiguration.getLongPressTimeout());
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
            v52Var2 = null;
        }
        u52Var2 = null;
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
