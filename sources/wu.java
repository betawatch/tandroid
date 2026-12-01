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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wu extends ViewGroup implements drb, cw {
    public CheckBoxBase E;
    public final yl5 a;
    public final cx b;
    public aw c;
    public db9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public uw x;
    public boolean y;

    public wu(Activity activity, yl5 yl5Var, cx cxVar) {
        super(activity);
        this.a = yl5Var;
        this.b = cxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        uw uwVar = this.x;
        if ((uwVar != null ? uwVar.i : null) == null) {
            return 0;
        }
        yl5 yl5Var = this.a;
        cx cxVar = this.b;
        if (cxVar == null || !cxVar.H) {
            yl5Var.getClass();
            return mm9.y(12.0f, this.x.c.f, (gl.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = yo8.h(yl5Var, 15.0f, getMeasuredWidth());
        vw vwVar = this.x.c;
        return (h - vwVar.c) - (gl.M(12.0f) * vwVar.f);
    }

    @Override // cw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = gl.M(18.0f);
        int min = this.E != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - gl.M(26.0f)) - M) : Integer.MAX_VALUE;
        uw uwVar = this.x;
        if (uwVar != null && uwVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
        aw awVar = this.c;
        if (awVar != null) {
            min = Math.min(min, (awVar.m() + awVar.s) - M);
        }
        db9 db9Var = this.d;
        if (db9Var != null) {
            KeyEvent.Callback callback = db9Var.a;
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
        uw uwVar = this.x;
        int max = (uwVar == null || uwVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        aw awVar = this.c;
        if (awVar != null) {
            max = Math.max(max, awVar.n() + awVar.s + M);
        }
        db9 db9Var = this.d;
        if (db9Var != null) {
            KeyEvent.Callback callback = db9Var.a;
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
            return yo8.C(this.a, 18.0f, awVar.o() + awVar.s);
        }
        db9 db9Var = this.d;
        if (db9Var != null) {
            KeyEvent.Callback callback = db9Var.a;
            if ((callback instanceof cw) && (lastLineBoundRight = ((cw) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return yo8.a(this);
    }

    @Override // android.view.View, lrb
    public final void invalidate() {
        super.invalidate();
        db9 db9Var = this.d;
        if (db9Var != null) {
            db9Var.a.invalidate();
        }
    }

    @Override // drb
    public final void k(ArrayList arrayList) {
        db9 db9Var = this.d;
        if (db9Var != null) {
            KeyEvent.Callback callback = db9Var.a;
            if (callback instanceof drb) {
                ((drb) callback).k(arrayList);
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
            yl5 yl5Var = this.a;
            if (awVar != null) {
                canvas.save();
                cx cxVar = this.b;
                if (cxVar == null || !cxVar.H) {
                    yl5Var.getClass();
                    int M = gl.M(15.0f);
                    uw uwVar = this.x;
                    canvas.translate(mm9.y(12.0f, this.x.c.f, (M + uwVar.c.c) - ((int) Math.ceil(uwVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? gl.M(1.0f) : 0));
                } else {
                    int h = yo8.h(yl5Var, 15.0f, measuredWidth);
                    vw vwVar = this.x.c;
                    canvas.translate((h - vwVar.c) - (gl.M(12.0f) * vwVar.f), (this.f + this.h) - (this.y ? gl.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - gl.M(26.0f), this.f, gl.M(20.0f), gl.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(yl5Var, canvas, this, 0);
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
        db9 db9Var = this.d;
        if (db9Var != null) {
            View view = db9Var.a;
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
        yl5 yl5Var;
        int i4;
        int M;
        int M2;
        int i5;
        aw awVar;
        av avVar;
        aw awVar2;
        aw awVar3;
        db9 db9Var;
        erb erbVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        uw uwVar = this.x;
        int i6 = 1;
        if (uwVar != null) {
            this.c = null;
            int i7 = uwVar.j;
            yl5 yl5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && uwVar.c.f == 0) {
                yl5Var2.getClass();
                i3 = gl.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            vw vwVar = this.x.c;
            if (vwVar.d != size2 || vwVar.e != vja.V0) {
                vwVar.d = size2;
                vwVar.e = vja.V0;
                vwVar.c = 0;
                int size3 = vwVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    uw uwVar2 = (uw) this.x.c.b.get(i9);
                    String str = uwVar2.f;
                    if (str != null) {
                        if (uwVar2.a && "•".equalsIgnoreCase(str)) {
                            uwVar2.i = null;
                        } else {
                            yl5 yl5Var3 = yl5Var2;
                            aw m = o.m(yl5Var3, this, uwVar2.f, null, yo8.h(yl5Var2, 54.0f, size2), this.f, this.x, this.b);
                            yl5Var2 = yl5Var3;
                            uwVar2.i = m;
                            vw vwVar2 = this.x.c;
                            vwVar2.c = Math.max(vwVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.p1 != null && !z) {
                    vw vwVar3 = this.x.c;
                    vwVar3.c = Math.max(vwVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            uw uwVar3 = this.x;
            this.y = !uwVar3.c.a.ordered;
            if (uwVar3.a) {
                if (this.E == null) {
                    yl5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.E = checkBoxBase;
                    checkBoxBase.h(ctb.Yl, ctb.z5, ctb.k7);
                    this.E.d(10);
                    this.E.k(true);
                    this.E.i(gl.M(5.0f));
                }
                this.E.f(-1, this.x.b, false);
            } else {
                this.E = null;
            }
            cx cxVar = this.b;
            if (cxVar == null || !cxVar.H) {
                yl5Var2.getClass();
                int M3 = gl.M((this.E == null ? 0 : 26) + 24);
                vw vwVar4 = this.x.c;
                this.e = mm9.y(12.0f, vwVar4.f, M3 + vwVar4.c);
            } else {
                yl5Var2.getClass();
                this.e = gl.M(18 + (this.E == null ? 0 : 26));
            }
            int h = yo8.h(yl5Var2, 18.0f, size2) - this.e;
            if (cxVar != null && cxVar.H) {
                int M4 = gl.M(6.0f);
                vw vwVar5 = this.x.c;
                h -= (gl.M(12.0f) * vwVar5.f) + (M4 + vwVar5.c);
            }
            uw uwVar4 = this.x;
            yl5 yl5Var4 = yl5Var2;
            TL_iv.RichText richText = uwVar4.e;
            if (richText != null) {
                yl5Var = yl5Var4;
                aw n = o.n(this.a, this, null, richText, h, 0, uwVar4, (cxVar == null || !cxVar.H) ? Layout.Alignment.ALIGN_NORMAL : m5b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    aw awVar4 = this.x.i;
                    if (awVar4 != null && awVar4.d.getLineCount() > 0) {
                        this.h = (gl.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = gl.M(8.0f) + this.c.d.getHeight();
                    if (m00.g(1, this.x.c.b) == this.x) {
                        M += gl.M(8.0f);
                    }
                    uw uwVar5 = this.x;
                    i6 = (uwVar5.j == 0 || uwVar5.c.f != 0) ? M : gl.M(10.0f) + M;
                    awVar3 = this.c;
                    if (awVar3 != null) {
                        awVar3.s = this.e;
                        awVar3.w = this.f;
                    }
                    db9Var = this.d;
                    if (db9Var != null && (db9Var.a instanceof drb) && (erbVar = ((o) yl5Var).Q0) != null) {
                        ArrayList arrayList = erbVar.A0;
                        arrayList.clear();
                        ((drb) this.d.a).k(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            orb orbVar = (orb) obj;
                            if (orbVar instanceof aw) {
                                aw awVar5 = (aw) orbVar;
                                awVar5.s += this.n;
                                awVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (m00.g(1, this.x.c.b) == this.x) {
                }
                uw uwVar52 = this.x;
                if (uwVar52.j == 0) {
                }
                awVar3 = this.c;
                if (awVar3 != null) {
                }
                db9Var = this.d;
                if (db9Var != null) {
                    ArrayList arrayList2 = erbVar.A0;
                    arrayList2.clear();
                    ((drb) this.d.a).k(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                yl5Var = yl5Var4;
                TL_iv.PageBlock pageBlock = uwVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    db9 db9Var2 = this.d;
                    if (db9Var2 != null) {
                        View view = db9Var2.a;
                        if (view instanceof av) {
                            this.r = i11 - gl.M(8.0f);
                            if (cxVar == null || !cxVar.H) {
                                this.n -= gl.M(18.0f);
                            }
                            h += gl.M(18.0f);
                            i5 = 0 - gl.M(8.0f);
                        } else {
                            if ((view instanceof uu) || (view instanceof pv) || (view instanceof uv) || (view instanceof qv)) {
                                if (cxVar == null || !cxVar.H) {
                                    this.n = i10 - gl.M(18.0f);
                                }
                                M2 = gl.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                uw uwVar6 = this.x;
                                i5 = ((uwVar6.j == 0 && uwVar6.c.f == 0) ? 0 - gl.M(10.0f) : 0) - gl.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof tv) {
                                    this.n -= gl.M(18.0f);
                                    M2 = gl.M(36.0f);
                                }
                                i5 = 0;
                            }
                            h += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof av) && (awVar = this.x.i) != null && awVar.d.getLineCount() > 0 && (awVar2 = (avVar = (av) this.d.a).c) != null && awVar2.d.getLineCount() > 0) {
                            this.h = (gl.M(2.5f) + this.x.i.d.getLineAscent(0)) - avVar.c.d.getLineAscent(0);
                        }
                        uw uwVar7 = this.x;
                        if (uwVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (uwVar7.j == 0 && uwVar7.c.f == 0) {
                                i5 -= gl.M(10.0f);
                            }
                            i5 -= gl.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof zu) {
                                this.s = ((zu) view2).w;
                            } else if (view2 instanceof wu) {
                                this.s = ((wu) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - gl.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + gl.M(8.0f);
                    if (m00.g(1, this.x.c.b) == this.x) {
                    }
                    uw uwVar522 = this.x;
                    if (uwVar522.j == 0) {
                    }
                    awVar3 = this.c;
                    if (awVar3 != null) {
                    }
                    db9Var = this.d;
                    if (db9Var != null) {
                    }
                }
                M = 0;
                if (m00.g(1, this.x.c.b) == this.x) {
                }
                uw uwVar5222 = this.x;
                if (uwVar5222.j == 0) {
                }
                awVar3 = this.c;
                if (awVar3 != null) {
                }
                db9Var = this.d;
                if (db9Var != null) {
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

    public void setBlock(uw uwVar) {
        uw uwVar2 = this.x;
        cx cxVar = this.b;
        if (uwVar2 != uwVar) {
            this.x = uwVar;
            db9 db9Var = this.d;
            if (db9Var != null) {
                removeView(db9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && cxVar != null) {
                int I = cx.I(pageBlock);
                this.w = I;
                yc9 x = cxVar.x(this, I);
                this.d = (db9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && cxVar != null) {
            cxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
