// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zw extends FrameLayout implements jqe, ete {
    public final ik5 a;
    public final hy b;
    public final mw c;
    public gx d;
    public final kqe e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public kkc s;
    public final yw w;

    public zw(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.w = new yw(this, (byte) 0);
        this.a = ik5Var;
        this.b = hyVar;
        mw mwVar = new mw(this, activity, ik5Var, (byte) 1);
        this.c = mwVar;
        mwVar.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        mwVar.setClipToPadding(false);
        addView(mwVar, f2i.c(-2.0f, -1));
        kqe kqeVar = new kqe(activity, this, ((l) ik5Var).T0);
        this.e = kqeVar;
        kqeVar.setOrientation(0);
        kqeVar.setRowOrderPreserved(true);
        mwVar.addView(kqeVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i = this.d == null ? 0 : 1;
        kqe kqeVar = this.e;
        int childCount = kqeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            eqe e = kqeVar.e(i2);
            dqe dqeVar = e.b;
            if (dqeVar != null) {
                dqeVar.l((pm.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override // jqe
    public final void b(dqe dqeVar, int i) {
        if (!(dqeVar instanceof gx)) {
            return;
        }
        ik5 ik5Var = this.a;
        if (ik5Var.I.isEmpty() || ik5Var.J == null) {
            return;
        }
        gx gxVar = (gx) dqeVar;
        String lowerCase = gxVar.d.getText().toString().toLowerCase();
        int i2 = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(ik5Var.J, i2);
            if (indexOf < 0) {
                return;
            }
            int length = ik5Var.J.length() + indexOf;
            if (indexOf == 0 || pm.M1(lowerCase.charAt(indexOf - 1))) {
                HashMap hashMap = this.b.H;
                String str = ik5Var.J + this.s + gxVar.r + indexOf;
                StaticLayout staticLayout = gxVar.d;
                hashMap.put(str, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
            }
            i2 = length;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.a.getClass();
        } else if (actionMasked != 2 && (actionMasked == 1 || actionMasked == 3)) {
            removeCallbacks(this.w);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Paint getHalfLinePaint() {
        return l.y1;
    }

    @Override // jqe
    public Paint getHeaderPaint() {
        return l.z1;
    }

    @Override // jqe
    public Paint getLinePaint() {
        return l.x1;
    }

    @Override // jqe
    public Paint getStripPaint() {
        return l.A1;
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        gx gxVar = this.d;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        kqe kqeVar = this.e;
        int childCount = kqeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            dqe dqeVar = kqeVar.e(i).b;
            if (dqeVar != null) {
                arrayList.add(dqeVar);
            }
        }
    }

    @Override // android.view.View, lte
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override // jqe
    public final dqe j(dlc dlcVar, int i) {
        if (dlcVar == null) {
            return null;
        }
        return l.n(this.a, this, null, dlcVar.text, i, -1, this.s, dlcVar.align_right ? Layout.Alignment.ALIGN_OPPOSITE : dlcVar.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.d;
        if (gxVar != null) {
            gxVar.k(this);
        }
        kqe kqeVar = this.e;
        int childCount = kqeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            dqe dqeVar = kqeVar.e(i).b;
            if (dqeVar != null) {
                dqeVar.k(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.d;
        if (gxVar != null) {
            gxVar.f(this);
        }
        kqe kqeVar = this.e;
        int childCount = kqeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            dqe dqeVar = kqeVar.e(i).b;
            if (dqeVar != null) {
                dqeVar.f(this);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        gx gxVar = this.d;
        ik5 ik5Var = this.a;
        if (gxVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            l.s(ik5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, ik5Var, this.s, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(md6.M0(2131754850, null));
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.f;
        int i6 = this.h;
        mw mwVar = this.c;
        mwVar.layout(i5, i6, mwVar.getMeasuredWidth() + i5, mwVar.getMeasuredHeight() + this.h);
        if (this.r) {
            hy hyVar = this.b;
            if (hyVar == null || !hyVar.K) {
                mwVar.setScrollX(0);
            } else {
                mwVar.setScrollX(pm.M(36.0f) + (this.e.getMeasuredWidth() - mwVar.getMeasuredWidth()));
            }
            this.r = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        zw zwVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        kkc kkcVar = this.s;
        if (kkcVar != null) {
            int i5 = kkcVar.level;
            ik5 ik5Var = this.a;
            if (i5 > 0) {
                int M2 = pm.M(i5 * 14);
                this.f = M2;
                M = qm8.D(ik5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                ik5Var.getClass();
                this.n = pm.M(18.0f);
                M = pm.M(36.0f);
            }
            int i6 = size - M;
            kkc kkcVar2 = this.s;
            zwVar = this;
            gx n = l.n(this.a, zwVar, null, kkcVar2.title, i6, 0, kkcVar2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            zwVar.d = n;
            if (n != null) {
                i4 = pm.M(8.0f) + n.d.getHeight();
                zwVar.h = i4;
                gx gxVar = zwVar.d;
                gxVar.s = zwVar.n;
                gxVar.w = 0;
            } else {
                zwVar.h = pm.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - zwVar.f, TLObject.FLAG_30);
            mw mwVar = zwVar.c;
            mwVar.measure(makeMeasureSpec, 0);
            i3 = s98.u(8.0f, mwVar.getMeasuredHeight(), i4);
            kkc kkcVar3 = zwVar.s;
            if (kkcVar3.level > 0 && !kkcVar3.bottom) {
                i3 += pm.M(8.0f);
            }
        } else {
            zwVar = this;
            i3 = 1;
        }
        zwVar.setMeasuredDimension(size, i3);
        zwVar.a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zw zwVar;
        MotionEvent motionEvent2;
        kqe kqeVar = this.e;
        int childCount = kqeVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            eqe e = kqeVar.e(i);
            dqe dqeVar = e.b;
            if (dqeVar instanceof gx) {
                gx gxVar = (gx) dqeVar;
                mw mwVar = this.c;
                zw zwVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                zwVar = zwVar2;
                if (l.i(this.a, this.b, motionEvent3, zwVar2, gxVar, e.b() + (mwVar.getPaddingLeft() - mwVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                zwVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = zwVar;
        }
        zw zwVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        return l.i(zwVar3.a, zwVar3.b, motionEvent4, zwVar3, zwVar3.d, zwVar3.n, 0) || super.onTouchEvent(motionEvent4);
    }

    public void setBlock(kkc kkcVar) {
        int i;
        this.s = kkcVar;
        int i2 = eve.X5;
        ((l) this.a).getClass();
        pm.y3(this.c, eve.v0(null, i2, false));
        kqe kqeVar = this.e;
        kqeVar.U.clear();
        kqeVar.O.clear();
        kqeVar.i();
        kqeVar.setDrawLines(this.s.bordered);
        kqeVar.setStriped(this.s.striped);
        hy hyVar = this.b;
        kqeVar.setRtl(hyVar != null && hyVar.K);
        if (this.s.rows.isEmpty()) {
            i = 0;
        } else {
            elc elcVar = this.s.rows.get(0);
            int size = elcVar.cells.size();
            i = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = elcVar.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i += i4;
            }
        }
        int size2 = this.s.rows.size();
        for (int i5 = 0; i5 < size2; i5++) {
            elc elcVar2 = this.s.rows.get(i5);
            int size3 = elcVar2.cells.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size3; i7++) {
                dlc dlcVar = elcVar2.cells.get(i7);
                int i8 = dlcVar.colspan;
                if (i8 == 0) {
                    i8 = 1;
                }
                int i9 = dlcVar.rowspan;
                if (i9 == 0) {
                    i9 = 1;
                }
                if (dlcVar.text != null) {
                    kqeVar.c(dlcVar, i6, i5, i8);
                } else {
                    kqeVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        kqeVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
