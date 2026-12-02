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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zu extends ViewGroup implements frb, cw {
    public final xl5 a;
    public final cx b;
    public aw c;
    public eb9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public ww x;
    public CheckBoxBase y;

    public zu(Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.a = xl5Var;
        this.b = cxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        ww wwVar = this.x;
        if ((wwVar != null ? wwVar.i : null) == null) {
            return 0;
        }
        xl5 xl5Var = this.a;
        cx cxVar = this.b;
        if (cxVar == null || !cxVar.H) {
            xl5Var.getClass();
            return nm9.y(20.0f, this.x.c.e, (gl.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = zo8.h(xl5Var, 18.0f, getMeasuredWidth());
        xw xwVar = this.x.c;
        return (h - xwVar.b) - (gl.M(20.0f) * xwVar.e);
    }

    @Override // cw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = gl.M(18.0f);
        ww wwVar = this.x;
        int min = (wwVar == null || wwVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.m() + a()) - M);
        aw awVar = this.c;
        if (awVar != null) {
            min = Math.min(min, (awVar.m() + awVar.s) - M);
        }
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            KeyEvent.Callback callback = eb9Var.a;
            if ((callback instanceof cw) && (boundLeft = ((cw) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // cw
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = gl.M(18.0f);
        ww wwVar = this.x;
        int max = (wwVar == null || wwVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        aw awVar = this.c;
        if (awVar != null) {
            max = Math.max(max, awVar.n() + awVar.s + M);
        }
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            KeyEvent.Callback callback = eb9Var.a;
            if ((callback instanceof cw) && (boundRight = ((cw) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // cw
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        aw awVar = this.c;
        if (awVar != null) {
            return zo8.C(this.a, 18.0f, awVar.o() + awVar.s);
        }
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            KeyEvent.Callback callback = eb9Var.a;
            if ((callback instanceof cw) && (lastLineBoundRight = ((cw) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return zo8.a(this);
    }

    @Override // android.view.View, nrb
    public final void invalidate() {
        super.invalidate();
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            eb9Var.a.invalidate();
        }
    }

    @Override // frb
    public final void k(ArrayList arrayList) {
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            KeyEvent.Callback callback = eb9Var.a;
            if (callback instanceof frb) {
                ((frb) callback).k(arrayList);
            }
        }
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            aw awVar = this.x.i;
            xl5 xl5Var = this.a;
            if (awVar != null) {
                canvas.save();
                cx cxVar = this.b;
                if (cxVar == null || !cxVar.H) {
                    xl5Var.getClass();
                    int M = gl.M(18.0f);
                    ww wwVar = this.x;
                    canvas.translate(nm9.y(20.0f, this.x.c.e, (M + wwVar.c.b) - ((int) Math.ceil(wwVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int h = zo8.h(xl5Var, 18.0f, measuredWidth);
                    xw xwVar = this.x.c;
                    canvas.translate((h - xwVar.b) - (gl.M(20.0f) * xwVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - gl.M(26.0f), this.f, gl.M(20.0f), gl.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(xl5Var, canvas, this, 0);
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
        aw awVar = this.c;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, awVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        eb9 eb9Var = this.d;
        if (eb9Var != null) {
            View view = eb9Var.a;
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
        ww wwVar;
        xl5 xl5Var;
        int i3;
        int M;
        int M2;
        int i4;
        aw awVar;
        av avVar;
        aw awVar2;
        aw awVar3;
        eb9 eb9Var;
        grb grbVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        ww wwVar2 = this.x;
        int i5 = 1;
        if (wwVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (wwVar2.j == 0 && wwVar2.c.e == 0) ? gl.M(10.0f) : 0;
            this.h = 0;
            xw xwVar = this.x.c;
            int i7 = xwVar.c;
            xl5 xl5Var2 = this.a;
            if (i7 != size2 || xwVar.d != wja.V0) {
                xwVar.c = size2;
                xwVar.d = wja.V0;
                xwVar.b = 0;
                int size3 = xwVar.a.size();
                int i8 = 0;
                while (true) {
                    wwVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    ww wwVar3 = (ww) wwVar.c.a.get(i8);
                    String str = wwVar3.f;
                    if (str != null) {
                        xl5 xl5Var3 = xl5Var2;
                        aw m = o.m(xl5Var3, this, str, null, zo8.h(xl5Var2, 54.0f, size2), this.f, this.x, this.b);
                        xl5Var2 = xl5Var3;
                        wwVar3.i = m;
                        xw xwVar2 = this.x.c;
                        xwVar2.b = Math.max(xwVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                xw xwVar3 = wwVar.c;
                xwVar3.b = Math.max(xwVar3.b, (int) Math.ceil(o.p1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    xl5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(etb.Yl, etb.z5, etb.k7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(gl.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            cx cxVar = this.b;
            if (cxVar == null || !cxVar.H) {
                xl5Var2.getClass();
                int M3 = gl.M((this.y == null ? 0 : 26) + 24);
                xw xwVar4 = this.x.c;
                this.e = nm9.y(20.0f, xwVar4.e, M3 + xwVar4.b);
            } else {
                xl5Var2.getClass();
                this.e = gl.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int h = zo8.h(xl5Var2, 18.0f, size2) - this.e;
            if (cxVar != null && cxVar.H) {
                int M4 = gl.M(6.0f);
                xw xwVar5 = this.x.c;
                h -= (gl.M(20.0f) * xwVar5.e) + (M4 + xwVar5.b);
            }
            ww wwVar4 = this.x;
            xl5 xl5Var4 = xl5Var2;
            TL_iv.RichText richText = wwVar4.e;
            if (richText != null) {
                xl5Var = xl5Var4;
                aw n = o.n(this.a, this, null, richText, h, 0, wwVar4, (cxVar == null || !cxVar.H) ? Layout.Alignment.ALIGN_NORMAL : n5b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    aw awVar4 = this.x.i;
                    if (awVar4 != null && awVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = gl.M(8.0f) + this.c.d.getHeight();
                    if (m00.g(1, this.x.c.a) == this.x) {
                        M += gl.M(8.0f);
                    }
                    ww wwVar5 = this.x;
                    i5 = (wwVar5.j == 0 || wwVar5.c.e != 0) ? M : gl.M(10.0f) + M;
                    awVar3 = this.c;
                    if (awVar3 != null) {
                        awVar3.s = this.e;
                        awVar3.w = this.f;
                        aw awVar5 = this.x.i;
                        if (awVar5 != null) {
                            awVar3.y = awVar5.d.getText();
                        }
                    }
                    eb9Var = this.d;
                    if (eb9Var != null && (eb9Var.a instanceof frb) && (grbVar = ((o) xl5Var).Q0) != null) {
                        ArrayList arrayList = grbVar.A0;
                        arrayList.clear();
                        ((frb) this.d.a).k(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            qrb qrbVar = (qrb) obj;
                            if (qrbVar instanceof aw) {
                                aw awVar6 = (aw) qrbVar;
                                awVar6.s += this.n;
                                awVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (m00.g(1, this.x.c.a) == this.x) {
                }
                ww wwVar52 = this.x;
                if (wwVar52.j == 0) {
                }
                awVar3 = this.c;
                if (awVar3 != null) {
                }
                eb9Var = this.d;
                if (eb9Var != null) {
                    ArrayList arrayList2 = grbVar.A0;
                    arrayList2.clear();
                    ((frb) this.d.a).k(arrayList2);
                    size = arrayList2.size();
                    while (i6 < size) {
                    }
                }
            } else {
                xl5Var = xl5Var4;
                TL_iv.PageBlock pageBlock = wwVar4.d;
                if (pageBlock != null) {
                    int i9 = this.e;
                    this.n = i9;
                    int i10 = this.f;
                    this.r = i10;
                    eb9 eb9Var2 = this.d;
                    if (eb9Var2 != null) {
                        View view = eb9Var2.a;
                        if (view instanceof av) {
                            this.r = i10 - gl.M(8.0f);
                            if (cxVar == null || !cxVar.H) {
                                this.n -= gl.M(18.0f);
                            }
                            h += gl.M(18.0f);
                            i4 = 0 - gl.M(8.0f);
                        } else {
                            if ((view instanceof uu) || (view instanceof pv) || (view instanceof uv) || (view instanceof qv)) {
                                if (cxVar == null || !cxVar.H) {
                                    this.n = i9 - gl.M(18.0f);
                                }
                                M2 = gl.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - gl.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof tv) {
                                    this.n -= gl.M(18.0f);
                                    M2 = gl.M(36.0f);
                                }
                                i4 = 0;
                            }
                            h += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof av) && (awVar = this.x.i) != null && awVar.d.getLineCount() > 0 && (awVar2 = (avVar = (av) this.d.a).c) != null && awVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - avVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof TL_iv.pageBlockDetails) {
                            this.w = true;
                            this.r = 0;
                            i4 -= gl.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof zu) {
                                this.w = ((zu) view2).w;
                            } else if (view2 instanceof wu) {
                                this.w = ((wu) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + gl.M(8.0f);
                    if (m00.g(1, this.x.c.a) == this.x) {
                    }
                    ww wwVar522 = this.x;
                    if (wwVar522.j == 0) {
                    }
                    awVar3 = this.c;
                    if (awVar3 != null) {
                    }
                    eb9Var = this.d;
                    if (eb9Var != null) {
                    }
                }
                M = 0;
                if (m00.g(1, this.x.c.a) == this.x) {
                }
                ww wwVar5222 = this.x;
                if (wwVar5222.j == 0) {
                }
                awVar3 = this.c;
                if (awVar3 != null) {
                }
                eb9Var = this.d;
                if (eb9Var != null) {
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

    public void setBlock(ww wwVar) {
        ww wwVar2 = this.x;
        cx cxVar = this.b;
        if (wwVar2 != wwVar) {
            this.x = wwVar;
            eb9 eb9Var = this.d;
            if (eb9Var != null) {
                removeView(eb9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && cxVar != null) {
                int I = cx.I(pageBlock);
                this.s = I;
                zc9 x = cxVar.x(this, I);
                this.d = (eb9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && cxVar != null) {
            cxVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
