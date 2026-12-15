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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xv extends ViewGroup implements gwb, ax {
    public final hp5 a;
    public final ay b;
    public yw c;
    public of9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public ux x;
    public CheckBoxBase y;

    public xv(Activity activity, hp5 hp5Var, ay ayVar) {
        super(activity);
        this.a = hp5Var;
        this.b = ayVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ux uxVar = this.x;
        if ((uxVar != null ? uxVar.i : null) == null) {
            return 0;
        }
        hp5 hp5Var = this.a;
        ay ayVar = this.b;
        if (ayVar == null || !ayVar.H) {
            hp5Var.getClass();
            return qs9.x(20.0f, this.x.c.e, (bm.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = dt8.h(hp5Var, 18.0f, getMeasuredWidth());
        vx vxVar = this.x.c;
        return (h - vxVar.b) - (bm.M(20.0f) * vxVar.e);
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
        of9 of9Var = this.d;
        if (of9Var != null) {
            KeyEvent.Callback callback = of9Var.a;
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
        of9 of9Var = this.d;
        if (of9Var != null) {
            KeyEvent.Callback callback = of9Var.a;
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
            return dt8.D(this.a, 18.0f, ywVar.o() + ywVar.s);
        }
        of9 of9Var = this.d;
        if (of9Var != null) {
            KeyEvent.Callback callback = of9Var.a;
            if ((callback instanceof ax) && (lastLineBoundRight = ((ax) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return dt8.a(this);
    }

    @Override // android.view.View, owb
    public final void invalidate() {
        super.invalidate();
        of9 of9Var = this.d;
        if (of9Var != null) {
            of9Var.a.invalidate();
        }
    }

    @Override // gwb
    public final void j(ArrayList arrayList) {
        of9 of9Var = this.d;
        if (of9Var != null) {
            KeyEvent.Callback callback = of9Var.a;
            if (callback instanceof gwb) {
                ((gwb) callback).j(arrayList);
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
            hp5 hp5Var = this.a;
            if (ywVar != null) {
                canvas.save();
                ay ayVar = this.b;
                if (ayVar == null || !ayVar.H) {
                    hp5Var.getClass();
                    int M = bm.M(18.0f);
                    ux uxVar = this.x;
                    canvas.translate(qs9.x(20.0f, this.x.c.e, (M + uxVar.c.b) - ((int) Math.ceil(uxVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int h = dt8.h(hp5Var, 18.0f, measuredWidth);
                    vx vxVar = this.x.c;
                    canvas.translate((h - vxVar.b) - (bm.M(20.0f) * vxVar.e), this.f + this.h);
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
                o.s(hp5Var, canvas, this, 0);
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
        of9 of9Var = this.d;
        if (of9Var != null) {
            View view = of9Var.a;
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
        hp5 hp5Var;
        int i3;
        int M;
        int M2;
        int i4;
        yw ywVar;
        yv yvVar;
        yw ywVar2;
        yw ywVar3;
        of9 of9Var;
        hwb hwbVar;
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
            hp5 hp5Var2 = this.a;
            if (i7 != size2 || vxVar.d != hoa.V0) {
                vxVar.c = size2;
                vxVar.d = hoa.V0;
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
                        hp5 hp5Var3 = hp5Var2;
                        yw m = o.m(hp5Var3, this, str, null, dt8.h(hp5Var2, 54.0f, size2), this.f, this.x, this.b);
                        hp5Var2 = hp5Var3;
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
                    hp5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(eyb.Ql, eyb.t5, eyb.e7);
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
                hp5Var2.getClass();
                int M3 = bm.M((this.y == null ? 0 : 26) + 24);
                vx vxVar4 = this.x.c;
                this.e = qs9.x(20.0f, vxVar4.e, M3 + vxVar4.b);
            } else {
                hp5Var2.getClass();
                this.e = bm.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int h = dt8.h(hp5Var2, 18.0f, size2) - this.e;
            if (ayVar != null && ayVar.H) {
                int M4 = bm.M(6.0f);
                vx vxVar5 = this.x.c;
                h -= (bm.M(20.0f) * vxVar5.e) + (M4 + vxVar5.b);
            }
            ux uxVar4 = this.x;
            hp5 hp5Var4 = hp5Var2;
            TL_iv.RichText richText = uxVar4.e;
            if (richText != null) {
                hp5Var = hp5Var4;
                yw n = o.n(this.a, this, null, richText, h, 0, uxVar4, (ayVar == null || !ayVar.H) ? Layout.Alignment.ALIGN_NORMAL : lab.a(), 0, this.b);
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
                    of9Var = this.d;
                    if (of9Var != null && (of9Var.a instanceof gwb) && (hwbVar = ((o) hp5Var).Q0) != null) {
                        ArrayList arrayList = hwbVar.A0;
                        arrayList.clear();
                        ((gwb) this.d.a).j(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            rwb rwbVar = (rwb) obj;
                            if (rwbVar instanceof yw) {
                                yw ywVar6 = (yw) rwbVar;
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
                of9Var = this.d;
                if (of9Var != null) {
                    ArrayList arrayList2 = hwbVar.A0;
                    arrayList2.clear();
                    ((gwb) this.d.a).j(arrayList2);
                    size = arrayList2.size();
                    while (i6 < size) {
                    }
                }
            } else {
                hp5Var = hp5Var4;
                TL_iv.PageBlock pageBlock = uxVar4.d;
                if (pageBlock != null) {
                    int i9 = this.e;
                    this.n = i9;
                    int i10 = this.f;
                    this.r = i10;
                    of9 of9Var2 = this.d;
                    if (of9Var2 != null) {
                        View view = of9Var2.a;
                        if (view instanceof yv) {
                            this.r = i10 - bm.M(8.0f);
                            if (ayVar == null || !ayVar.H) {
                                this.n -= bm.M(18.0f);
                            }
                            h += bm.M(18.0f);
                            i4 = 0 - bm.M(8.0f);
                        } else {
                            if ((view instanceof sv) || (view instanceof nw) || (view instanceof sw) || (view instanceof ow)) {
                                if (ayVar == null || !ayVar.H) {
                                    this.n = i9 - bm.M(18.0f);
                                }
                                M2 = bm.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - bm.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof rw) {
                                    this.n -= bm.M(18.0f);
                                    M2 = bm.M(36.0f);
                                }
                                i4 = 0;
                            }
                            h += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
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
                    of9Var = this.d;
                    if (of9Var != null) {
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
                of9Var = this.d;
                if (of9Var != null) {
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
            of9 of9Var = this.d;
            if (of9Var != null) {
                removeView(of9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && ayVar != null) {
                int I = ay.I(pageBlock);
                this.s = I;
                fh9 x = ayVar.x(this, I);
                this.d = (of9) x;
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
