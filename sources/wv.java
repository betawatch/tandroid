// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wv extends ViewGroup implements j4c, cx {
    public CheckBoxBase H;
    public final bu5 a;
    public final dy b;
    public ax c;
    public lm9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public ux x;
    public boolean y;

    public wv(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.a = bu5Var;
        this.b = dyVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ux uxVar = this.x;
        if ((uxVar != null ? uxVar.i : null) == null) {
            return 0;
        }
        bu5 bu5Var = this.a;
        dy dyVar = this.b;
        if (dyVar == null || !dyVar.K) {
            bu5Var.getClass();
            return le9.y(12.0f, this.x.c.f, (cm.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = wz8.h(bu5Var, 15.0f, getMeasuredWidth());
        vx vxVar = this.x.c;
        return (h - vxVar.c) - (cm.M(12.0f) * vxVar.f);
    }

    @Override // cx
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = cm.M(18.0f);
        int min = this.H != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - cm.M(26.0f)) - M) : Integer.MAX_VALUE;
        ux uxVar = this.x;
        if (uxVar != null && uxVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
        ax axVar = this.c;
        if (axVar != null) {
            min = Math.min(min, (axVar.m() + axVar.s) - M);
        }
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            KeyEvent.Callback callback = lm9Var.a;
            if ((callback instanceof cx) && (boundLeft = ((cx) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // cx
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = cm.M(18.0f);
        ux uxVar = this.x;
        int max = (uxVar == null || uxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        ax axVar = this.c;
        if (axVar != null) {
            max = Math.max(max, axVar.n() + axVar.s + M);
        }
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            KeyEvent.Callback callback = lm9Var.a;
            if ((callback instanceof cx) && (boundRight = ((cx) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // cx
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        ax axVar = this.c;
        if (axVar != null) {
            return wz8.D(this.a, 18.0f, axVar.o() + axVar.s);
        }
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            KeyEvent.Callback callback = lm9Var.a;
            if ((callback instanceof cx) && (lastLineBoundRight = ((cx) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return wz8.a(this);
    }

    @Override // android.view.View, r4c
    public final void invalidate() {
        super.invalidate();
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            lm9Var.a.invalidate();
        }
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            KeyEvent.Callback callback = lm9Var.a;
            if (callback instanceof j4c) {
                ((j4c) callback).j(arrayList);
            }
        }
        ax axVar = this.c;
        if (axVar != null) {
            arrayList.add(axVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ax axVar = this.c;
        if (axVar != null) {
            axVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            ax axVar = this.x.i;
            bu5 bu5Var = this.a;
            if (axVar != null) {
                canvas.save();
                dy dyVar = this.b;
                if (dyVar == null || !dyVar.K) {
                    bu5Var.getClass();
                    int M = cm.M(15.0f);
                    ux uxVar = this.x;
                    canvas.translate(le9.y(12.0f, this.x.c.f, (M + uxVar.c.c) - ((int) Math.ceil(uxVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? cm.M(1.0f) : 0));
                } else {
                    int h = wz8.h(bu5Var, 15.0f, measuredWidth);
                    vx vxVar = this.x.c;
                    canvas.translate((h - vxVar.c) - (cm.M(12.0f) * vxVar.f), (this.f + this.h) - (this.y ? cm.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.H;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - cm.M(26.0f), this.f, cm.M(20.0f), cm.M(20.0f));
                this.H.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(bu5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        ax axVar = this.c;
        if (axVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, axVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lm9 lm9Var = this.d;
        if (lm9Var != null) {
            View view = lm9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0392  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        bu5 bu5Var;
        int i4;
        int M;
        int M2;
        int i5;
        ax axVar;
        aw awVar;
        ax axVar2;
        ax axVar3;
        lm9 lm9Var;
        k4c k4cVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        ux uxVar = this.x;
        int i6 = 1;
        if (uxVar != null) {
            this.c = null;
            int i7 = uxVar.j;
            bu5 bu5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && uxVar.c.f == 0) {
                bu5Var2.getClass();
                i3 = cm.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            vx vxVar = this.x.c;
            if (vxVar.d != size2 || vxVar.e != hwa.V0) {
                vxVar.d = size2;
                vxVar.e = hwa.V0;
                vxVar.c = 0;
                int size3 = vxVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    ux uxVar2 = (ux) this.x.c.b.get(i9);
                    String str = uxVar2.f;
                    if (str != null) {
                        if (uxVar2.a && "•".equalsIgnoreCase(str)) {
                            uxVar2.i = null;
                        } else {
                            bu5 bu5Var3 = bu5Var2;
                            ax m = o.m(bu5Var3, this, uxVar2.f, null, wz8.h(bu5Var2, 54.0f, size2), this.f, this.x, this.b);
                            bu5Var2 = bu5Var3;
                            uxVar2.i = m;
                            vx vxVar2 = this.x.c;
                            vxVar2.c = Math.max(vxVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.s1 != null && !z) {
                    vx vxVar3 = this.x.c;
                    vxVar3.c = Math.max(vxVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            ux uxVar3 = this.x;
            this.y = !uxVar3.c.a.ordered;
            if (uxVar3.a) {
                if (this.H == null) {
                    bu5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.H = checkBoxBase;
                    checkBoxBase.h(j6c.Ql, j6c.t5, j6c.e7);
                    this.H.d(10);
                    this.H.k(true);
                    this.H.i(cm.M(5.0f));
                }
                this.H.f(-1, this.x.b, false);
            } else {
                this.H = null;
            }
            dy dyVar = this.b;
            if (dyVar == null || !dyVar.K) {
                bu5Var2.getClass();
                int M3 = cm.M((this.H == null ? 0 : 26) + 24);
                vx vxVar4 = this.x.c;
                this.e = le9.y(12.0f, vxVar4.f, M3 + vxVar4.c);
            } else {
                bu5Var2.getClass();
                this.e = cm.M(18 + (this.H == null ? 0 : 26));
            }
            int h = wz8.h(bu5Var2, 18.0f, size2) - this.e;
            if (dyVar != null && dyVar.K) {
                int M4 = cm.M(6.0f);
                vx vxVar5 = this.x.c;
                h -= (cm.M(12.0f) * vxVar5.f) + (M4 + vxVar5.c);
            }
            ux uxVar4 = this.x;
            bu5 bu5Var4 = bu5Var2;
            TL_iv.RichText richText = uxVar4.e;
            if (richText != null) {
                bu5Var = bu5Var4;
                ax n = o.n(this.a, this, null, richText, h, 0, uxVar4, (dyVar == null || !dyVar.K) ? Layout.Alignment.ALIGN_NORMAL : gib.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    ax axVar4 = this.x.i;
                    if (axVar4 != null && axVar4.d.getLineCount() > 0) {
                        this.h = (cm.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = cm.M(8.0f) + this.c.d.getHeight();
                    if (y40.g(1, this.x.c.b) == this.x) {
                        M += cm.M(8.0f);
                    }
                    ux uxVar5 = this.x;
                    i6 = (uxVar5.j == 0 || uxVar5.c.f != 0) ? M : cm.M(10.0f) + M;
                    axVar3 = this.c;
                    if (axVar3 != null) {
                        axVar3.s = this.e;
                        axVar3.w = this.f;
                    }
                    lm9Var = this.d;
                    if (lm9Var != null && (lm9Var.a instanceof j4c) && (k4cVar = ((o) bu5Var).T0) != null) {
                        ArrayList arrayList = k4cVar.A0;
                        arrayList.clear();
                        ((j4c) this.d.a).j(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            u4c u4cVar = (u4c) obj;
                            if (u4cVar instanceof ax) {
                                ax axVar5 = (ax) u4cVar;
                                axVar5.s += this.n;
                                axVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (y40.g(1, this.x.c.b) == this.x) {
                }
                ux uxVar52 = this.x;
                if (uxVar52.j == 0) {
                }
                axVar3 = this.c;
                if (axVar3 != null) {
                }
                lm9Var = this.d;
                if (lm9Var != null) {
                    ArrayList arrayList2 = k4cVar.A0;
                    arrayList2.clear();
                    ((j4c) this.d.a).j(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                bu5Var = bu5Var4;
                TL_iv.PageBlock pageBlock = uxVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    lm9 lm9Var2 = this.d;
                    if (lm9Var2 != null) {
                        View view = lm9Var2.a;
                        if (view instanceof aw) {
                            this.r = i11 - cm.M(8.0f);
                            if (dyVar == null || !dyVar.K) {
                                this.n -= cm.M(18.0f);
                            }
                            h += cm.M(18.0f);
                            i5 = 0 - cm.M(8.0f);
                        } else {
                            if ((view instanceof uv) || (view instanceof pw) || (view instanceof uw) || (view instanceof qw)) {
                                if (dyVar == null || !dyVar.K) {
                                    this.n = i10 - cm.M(18.0f);
                                }
                                M2 = cm.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                ux uxVar6 = this.x;
                                i5 = ((uxVar6.j == 0 && uxVar6.c.f == 0) ? 0 - cm.M(10.0f) : 0) - cm.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof tw) {
                                    this.n -= cm.M(18.0f);
                                    M2 = cm.M(36.0f);
                                }
                                i5 = 0;
                            }
                            h += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof aw) && (axVar = this.x.i) != null && axVar.d.getLineCount() > 0 && (axVar2 = (awVar = (aw) this.d.a).c) != null && axVar2.d.getLineCount() > 0) {
                            this.h = (cm.M(2.5f) + this.x.i.d.getLineAscent(0)) - awVar.c.d.getLineAscent(0);
                        }
                        ux uxVar7 = this.x;
                        if (uxVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (uxVar7.j == 0 && uxVar7.c.f == 0) {
                                i5 -= cm.M(10.0f);
                            }
                            i5 -= cm.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof zv) {
                                this.s = ((zv) view2).w;
                            } else if (view2 instanceof wv) {
                                this.s = ((wv) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - cm.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + cm.M(8.0f);
                    if (y40.g(1, this.x.c.b) == this.x) {
                    }
                    ux uxVar522 = this.x;
                    if (uxVar522.j == 0) {
                    }
                    axVar3 = this.c;
                    if (axVar3 != null) {
                    }
                    lm9Var = this.d;
                    if (lm9Var != null) {
                    }
                }
                M = 0;
                if (y40.g(1, this.x.c.b) == this.x) {
                }
                ux uxVar5222 = this.x;
                if (uxVar5222.j == 0) {
                }
                axVar3 = this.c;
                if (axVar3 != null) {
                }
                lm9Var = this.d;
                if (lm9Var != null) {
                }
            }
        }
        setMeasuredDimension(size2, i6);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.e, this.f)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBlock(ux uxVar) {
        ux uxVar2 = this.x;
        dy dyVar = this.b;
        if (uxVar2 != uxVar) {
            this.x = uxVar;
            lm9 lm9Var = this.d;
            if (lm9Var != null) {
                removeView(lm9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && dyVar != null) {
                int I = dy.I(pageBlock);
                this.w = I;
                co9 x = dyVar.x(this, I);
                this.d = (lm9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && dyVar != null) {
            dyVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
