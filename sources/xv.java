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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xv extends ViewGroup implements pyb, ax {
    public final up5 a;
    public final ay b;
    public yw c;
    public lh9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public ux x;
    public CheckBoxBase y;

    public xv(Activity activity, up5 up5Var, ay ayVar) {
        super(activity);
        this.a = up5Var;
        this.b = ayVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ux uxVar = this.x;
        if ((uxVar != null ? uxVar.i : null) == null) {
            return 0;
        }
        up5 up5Var = this.a;
        ay ayVar = this.b;
        if (ayVar == null || !ayVar.H) {
            up5Var.getClass();
            return nu9.y(20.0f, this.x.c.e, (bm.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = vu8.i(up5Var, 18.0f, getMeasuredWidth());
        vx vxVar = this.x.c;
        return (i - vxVar.b) - (bm.M(20.0f) * vxVar.e);
    }

    @Override // ax
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = bm.M(18.0f);
        ux uxVar = this.x;
        int min = (uxVar == null || uxVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.m() + a()) - M);
        yw ywVar = this.c;
        if (ywVar != null) {
            min = Math.min(min, (ywVar.m() + ywVar.s) - M);
        }
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            KeyEvent.Callback callback = lh9Var.a;
            if ((callback instanceof ax) && (boundLeft = ((ax) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // ax
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = bm.M(18.0f);
        ux uxVar = this.x;
        int max = (uxVar == null || uxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        yw ywVar = this.c;
        if (ywVar != null) {
            max = Math.max(max, ywVar.n() + ywVar.s + M);
        }
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            KeyEvent.Callback callback = lh9Var.a;
            if ((callback instanceof ax) && (boundRight = ((ax) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // ax
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        yw ywVar = this.c;
        if (ywVar != null) {
            return vu8.D(this.a, 18.0f, ywVar.o() + ywVar.s);
        }
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            KeyEvent.Callback callback = lh9Var.a;
            if ((callback instanceof ax) && (lastLineBoundRight = ((ax) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return vu8.a(this);
    }

    @Override // android.view.View, xyb
    public final void invalidate() {
        super.invalidate();
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            lh9Var.a.invalidate();
        }
    }

    @Override // pyb
    public final void j(ArrayList arrayList) {
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            KeyEvent.Callback callback = lh9Var.a;
            if (callback instanceof pyb) {
                ((pyb) callback).j(arrayList);
            }
        }
        yw ywVar = this.c;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yw ywVar = this.c;
        if (ywVar != null) {
            ywVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            yw ywVar = this.x.i;
            up5 up5Var = this.a;
            if (ywVar != null) {
                canvas.save();
                ay ayVar = this.b;
                if (ayVar == null || !ayVar.H) {
                    up5Var.getClass();
                    int M = bm.M(18.0f);
                    ux uxVar = this.x;
                    canvas.translate(nu9.y(20.0f, this.x.c.e, (M + uxVar.c.b) - ((int) Math.ceil(uxVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int i = vu8.i(up5Var, 18.0f, measuredWidth);
                    vx vxVar = this.x.c;
                    canvas.translate((i - vxVar.b) - (bm.M(20.0f) * vxVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - bm.M(26.0f), this.f, bm.M(20.0f), bm.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(up5Var, canvas, this, 0);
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
        yw ywVar = this.c;
        if (ywVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, ywVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lh9 lh9Var = this.d;
        if (lh9Var != null) {
            View view = lh9Var.a;
            int i5 = this.n;
            view.layout(i5, this.r, view.getMeasuredWidth() + i5, this.d.a.getMeasuredHeight() + this.r);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0343  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        ux uxVar;
        up5 up5Var;
        int i3;
        int M;
        int M2;
        int i4;
        yw ywVar;
        yv yvVar;
        yw ywVar2;
        yw ywVar3;
        lh9 lh9Var;
        qyb qybVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        ux uxVar2 = this.x;
        int i5 = 1;
        if (uxVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (uxVar2.j == 0 && uxVar2.c.e == 0) ? bm.M(10.0f) : 0;
            this.h = 0;
            vx vxVar = this.x.c;
            int i7 = vxVar.c;
            up5 up5Var2 = this.a;
            if (i7 != size2 || vxVar.d != hqa.W0) {
                vxVar.c = size2;
                vxVar.d = hqa.W0;
                vxVar.b = 0;
                int size3 = vxVar.a.size();
                int i8 = 0;
                while (true) {
                    uxVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    ux uxVar3 = (ux) uxVar.c.a.get(i8);
                    String str = uxVar3.f;
                    if (str != null) {
                        up5 up5Var3 = up5Var2;
                        yw m = o.m(up5Var3, this, str, null, vu8.i(up5Var2, 54.0f, size2), this.f, this.x, this.b);
                        up5Var2 = up5Var3;
                        uxVar3.i = m;
                        vx vxVar2 = this.x.c;
                        vxVar2.b = Math.max(vxVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                vx vxVar3 = uxVar.c;
                vxVar3.b = Math.max(vxVar3.b, (int) Math.ceil(o.p1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    up5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(p0c.Ql, p0c.t5, p0c.e7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(bm.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            ay ayVar = this.b;
            if (ayVar == null || !ayVar.H) {
                up5Var2.getClass();
                int M3 = bm.M((this.y == null ? 0 : 26) + 24);
                vx vxVar4 = this.x.c;
                this.e = nu9.y(20.0f, vxVar4.e, M3 + vxVar4.b);
            } else {
                up5Var2.getClass();
                this.e = bm.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int i9 = vu8.i(up5Var2, 18.0f, size2) - this.e;
            if (ayVar != null && ayVar.H) {
                int M4 = bm.M(6.0f);
                vx vxVar5 = this.x.c;
                i9 -= (bm.M(20.0f) * vxVar5.e) + (M4 + vxVar5.b);
            }
            ux uxVar4 = this.x;
            up5 up5Var4 = up5Var2;
            TL_iv.RichText richText = uxVar4.e;
            if (richText != null) {
                up5Var = up5Var4;
                yw n = o.n(this.a, this, null, richText, i9, 0, uxVar4, (ayVar == null || !ayVar.H) ? Layout.Alignment.ALIGN_NORMAL : gcb.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    yw ywVar4 = this.x.i;
                    if (ywVar4 != null && ywVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = bm.M(8.0f) + this.c.d.getHeight();
                    if (o40.h(1, this.x.c.a) == this.x) {
                        M += bm.M(8.0f);
                    }
                    ux uxVar5 = this.x;
                    i5 = (uxVar5.j == 0 || uxVar5.c.e != 0) ? M : bm.M(10.0f) + M;
                    ywVar3 = this.c;
                    if (ywVar3 != null) {
                        ywVar3.s = this.e;
                        ywVar3.w = this.f;
                        yw ywVar5 = this.x.i;
                        if (ywVar5 != null) {
                            ywVar3.y = ywVar5.d.getText();
                        }
                    }
                    lh9Var = this.d;
                    if (lh9Var != null && (lh9Var.a instanceof pyb) && (qybVar = ((o) up5Var).Q0) != null) {
                        ArrayList arrayList = qybVar.A0;
                        arrayList.clear();
                        ((pyb) this.d.a).j(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            azb azbVar = (azb) obj;
                            if (azbVar instanceof yw) {
                                yw ywVar6 = (yw) azbVar;
                                ywVar6.s += this.n;
                                ywVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (o40.h(1, this.x.c.a) == this.x) {
                }
                ux uxVar52 = this.x;
                if (uxVar52.j == 0) {
                }
                ywVar3 = this.c;
                if (ywVar3 != null) {
                }
                lh9Var = this.d;
                if (lh9Var != null) {
                    ArrayList arrayList2 = qybVar.A0;
                    arrayList2.clear();
                    ((pyb) this.d.a).j(arrayList2);
                    size = arrayList2.size();
                    while (i6 < size) {
                    }
                }
            } else {
                up5Var = up5Var4;
                TL_iv.PageBlock pageBlock = uxVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    lh9 lh9Var2 = this.d;
                    if (lh9Var2 != null) {
                        View view = lh9Var2.a;
                        if (view instanceof yv) {
                            this.r = i11 - bm.M(8.0f);
                            if (ayVar == null || !ayVar.H) {
                                this.n -= bm.M(18.0f);
                            }
                            i9 += bm.M(18.0f);
                            i4 = 0 - bm.M(8.0f);
                        } else {
                            if ((view instanceof sv) || (view instanceof nw) || (view instanceof sw) || (view instanceof ow)) {
                                if (ayVar == null || !ayVar.H) {
                                    this.n = i10 - bm.M(18.0f);
                                }
                                M2 = bm.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - bm.M(8.0f);
                                i9 = size2;
                            } else {
                                if (this.d.a instanceof rw) {
                                    this.n -= bm.M(18.0f);
                                    M2 = bm.M(36.0f);
                                }
                                i4 = 0;
                            }
                            i9 += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(i9, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof yv) && (ywVar = this.x.i) != null && ywVar.d.getLineCount() > 0 && (ywVar2 = (yvVar = (yv) this.d.a).c) != null && ywVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - yvVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof TL_iv.pageBlockDetails) {
                            this.w = true;
                            this.r = 0;
                            i4 -= bm.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof xv) {
                                this.w = ((xv) view2).w;
                            } else if (view2 instanceof uv) {
                                this.w = ((uv) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + bm.M(8.0f);
                    if (o40.h(1, this.x.c.a) == this.x) {
                    }
                    ux uxVar522 = this.x;
                    if (uxVar522.j == 0) {
                    }
                    ywVar3 = this.c;
                    if (ywVar3 != null) {
                    }
                    lh9Var = this.d;
                    if (lh9Var != null) {
                    }
                }
                M = 0;
                if (o40.h(1, this.x.c.a) == this.x) {
                }
                ux uxVar5222 = this.x;
                if (uxVar5222.j == 0) {
                }
                ywVar3 = this.c;
                if (ywVar3 != null) {
                }
                lh9Var = this.d;
                if (lh9Var != null) {
                }
            }
        }
        setMeasuredDimension(size2, i5);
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
        ay ayVar = this.b;
        if (uxVar2 != uxVar) {
            this.x = uxVar;
            lh9 lh9Var = this.d;
            if (lh9Var != null) {
                removeView(lh9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && ayVar != null) {
                int I = ay.I(pageBlock);
                this.s = I;
                cj9 x = ayVar.x(this, I);
                this.d = (lh9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && ayVar != null) {
            ayVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
