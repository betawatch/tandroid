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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wv extends ViewGroup implements kub, zw {
    public final jo5 a;
    public final zx b;
    public xw c;
    public ie9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public tx x;
    public CheckBoxBase y;

    public wv(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.a = jo5Var;
        this.b = zxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        tx txVar = this.x;
        if ((txVar != null ? txVar.i : null) == null) {
            return 0;
        }
        jo5 jo5Var = this.a;
        zx zxVar = this.b;
        if (zxVar == null || !zxVar.H) {
            jo5Var.getClass();
            return gp9.y(20.0f, this.x.c.e, (am.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = zr8.h(jo5Var, 18.0f, getMeasuredWidth());
        ux uxVar = this.x.c;
        return (h - uxVar.b) - (am.M(20.0f) * uxVar.e);
    }

    @Override // zw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = am.M(18.0f);
        tx txVar = this.x;
        int min = (txVar == null || txVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.m() + a()) - M);
        xw xwVar = this.c;
        if (xwVar != null) {
            min = Math.min(min, (xwVar.m() + xwVar.s) - M);
        }
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            KeyEvent.Callback callback = ie9Var.a;
            if ((callback instanceof zw) && (boundLeft = ((zw) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // zw
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = am.M(18.0f);
        tx txVar = this.x;
        int max = (txVar == null || txVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        xw xwVar = this.c;
        if (xwVar != null) {
            max = Math.max(max, xwVar.n() + xwVar.s + M);
        }
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            KeyEvent.Callback callback = ie9Var.a;
            if ((callback instanceof zw) && (boundRight = ((zw) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // zw
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        xw xwVar = this.c;
        if (xwVar != null) {
            return zr8.C(this.a, 18.0f, xwVar.o() + xwVar.s);
        }
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            KeyEvent.Callback callback = ie9Var.a;
            if ((callback instanceof zw) && (lastLineBoundRight = ((zw) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return zr8.a(this);
    }

    @Override // android.view.View, sub
    public final void invalidate() {
        super.invalidate();
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            ie9Var.a.invalidate();
        }
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            KeyEvent.Callback callback = ie9Var.a;
            if (callback instanceof kub) {
                ((kub) callback).j(arrayList);
            }
        }
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            xw xwVar = this.x.i;
            jo5 jo5Var = this.a;
            if (xwVar != null) {
                canvas.save();
                zx zxVar = this.b;
                if (zxVar == null || !zxVar.H) {
                    jo5Var.getClass();
                    int M = am.M(18.0f);
                    tx txVar = this.x;
                    canvas.translate(gp9.y(20.0f, this.x.c.e, (M + txVar.c.b) - ((int) Math.ceil(txVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int h = zr8.h(jo5Var, 18.0f, measuredWidth);
                    ux uxVar = this.x.c;
                    canvas.translate((h - uxVar.b) - (am.M(20.0f) * uxVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - am.M(26.0f), this.f, am.M(20.0f), am.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(jo5Var, canvas, this, 0);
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
        xw xwVar = this.c;
        if (xwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, xwVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ie9 ie9Var = this.d;
        if (ie9Var != null) {
            View view = ie9Var.a;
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
        tx txVar;
        jo5 jo5Var;
        int i3;
        int M;
        int M2;
        int i4;
        xw xwVar;
        xv xvVar;
        xw xwVar2;
        xw xwVar3;
        ie9 ie9Var;
        lub lubVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        tx txVar2 = this.x;
        int i5 = 1;
        if (txVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (txVar2.j == 0 && txVar2.c.e == 0) ? am.M(10.0f) : 0;
            this.h = 0;
            ux uxVar = this.x.c;
            int i7 = uxVar.c;
            jo5 jo5Var2 = this.a;
            if (i7 != size2 || uxVar.d != uma.U0) {
                uxVar.c = size2;
                uxVar.d = uma.U0;
                uxVar.b = 0;
                int size3 = uxVar.a.size();
                int i8 = 0;
                while (true) {
                    txVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    tx txVar3 = (tx) txVar.c.a.get(i8);
                    String str = txVar3.f;
                    if (str != null) {
                        jo5 jo5Var3 = jo5Var2;
                        xw m = o.m(jo5Var3, this, str, null, zr8.h(jo5Var2, 54.0f, size2), this.f, this.x, this.b);
                        jo5Var2 = jo5Var3;
                        txVar3.i = m;
                        ux uxVar2 = this.x.c;
                        uxVar2.b = Math.max(uxVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                ux uxVar3 = txVar.c;
                uxVar3.b = Math.max(uxVar3.b, (int) Math.ceil(o.p1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    jo5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(jwb.Wl, jwb.z5, jwb.k7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(am.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            zx zxVar = this.b;
            if (zxVar == null || !zxVar.H) {
                jo5Var2.getClass();
                int M3 = am.M((this.y == null ? 0 : 26) + 24);
                ux uxVar4 = this.x.c;
                this.e = gp9.y(20.0f, uxVar4.e, M3 + uxVar4.b);
            } else {
                jo5Var2.getClass();
                this.e = am.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int h = zr8.h(jo5Var2, 18.0f, size2) - this.e;
            if (zxVar != null && zxVar.H) {
                int M4 = am.M(6.0f);
                ux uxVar5 = this.x.c;
                h -= (am.M(20.0f) * uxVar5.e) + (M4 + uxVar5.b);
            }
            tx txVar4 = this.x;
            jo5 jo5Var4 = jo5Var2;
            TL_iv.RichText richText = txVar4.e;
            if (richText != null) {
                jo5Var = jo5Var4;
                xw n = o.n(this.a, this, null, richText, h, 0, txVar4, (zxVar == null || !zxVar.H) ? Layout.Alignment.ALIGN_NORMAL : u8b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    xw xwVar4 = this.x.i;
                    if (xwVar4 != null && xwVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = am.M(8.0f) + this.c.d.getHeight();
                    if (j10.g(1, this.x.c.a) == this.x) {
                        M += am.M(8.0f);
                    }
                    tx txVar5 = this.x;
                    i5 = (txVar5.j == 0 || txVar5.c.e != 0) ? M : am.M(10.0f) + M;
                    xwVar3 = this.c;
                    if (xwVar3 != null) {
                        xwVar3.s = this.e;
                        xwVar3.w = this.f;
                        xw xwVar5 = this.x.i;
                        if (xwVar5 != null) {
                            xwVar3.y = xwVar5.d.getText();
                        }
                    }
                    ie9Var = this.d;
                    if (ie9Var != null && (ie9Var.a instanceof kub) && (lubVar = ((o) jo5Var).Q0) != null) {
                        ArrayList arrayList = lubVar.A0;
                        arrayList.clear();
                        ((kub) this.d.a).j(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            vub vubVar = (vub) obj;
                            if (vubVar instanceof xw) {
                                xw xwVar6 = (xw) vubVar;
                                xwVar6.s += this.n;
                                xwVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (j10.g(1, this.x.c.a) == this.x) {
                }
                tx txVar52 = this.x;
                if (txVar52.j == 0) {
                }
                xwVar3 = this.c;
                if (xwVar3 != null) {
                }
                ie9Var = this.d;
                if (ie9Var != null) {
                    ArrayList arrayList2 = lubVar.A0;
                    arrayList2.clear();
                    ((kub) this.d.a).j(arrayList2);
                    size = arrayList2.size();
                    while (i6 < size) {
                    }
                }
            } else {
                jo5Var = jo5Var4;
                TL_iv.PageBlock pageBlock = txVar4.d;
                if (pageBlock != null) {
                    int i9 = this.e;
                    this.n = i9;
                    int i10 = this.f;
                    this.r = i10;
                    ie9 ie9Var2 = this.d;
                    if (ie9Var2 != null) {
                        View view = ie9Var2.a;
                        if (view instanceof xv) {
                            this.r = i10 - am.M(8.0f);
                            if (zxVar == null || !zxVar.H) {
                                this.n -= am.M(18.0f);
                            }
                            h += am.M(18.0f);
                            i4 = 0 - am.M(8.0f);
                        } else {
                            if ((view instanceof rv) || (view instanceof mw) || (view instanceof rw) || (view instanceof nw)) {
                                if (zxVar == null || !zxVar.H) {
                                    this.n = i9 - am.M(18.0f);
                                }
                                M2 = am.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - am.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof qw) {
                                    this.n -= am.M(18.0f);
                                    M2 = am.M(36.0f);
                                }
                                i4 = 0;
                            }
                            h += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof xv) && (xwVar = this.x.i) != null && xwVar.d.getLineCount() > 0 && (xwVar2 = (xvVar = (xv) this.d.a).c) != null && xwVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - xvVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof TL_iv.pageBlockDetails) {
                            this.w = true;
                            this.r = 0;
                            i4 -= am.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof wv) {
                                this.w = ((wv) view2).w;
                            } else if (view2 instanceof tv) {
                                this.w = ((tv) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + am.M(8.0f);
                    if (j10.g(1, this.x.c.a) == this.x) {
                    }
                    tx txVar522 = this.x;
                    if (txVar522.j == 0) {
                    }
                    xwVar3 = this.c;
                    if (xwVar3 != null) {
                    }
                    ie9Var = this.d;
                    if (ie9Var != null) {
                    }
                }
                M = 0;
                if (j10.g(1, this.x.c.a) == this.x) {
                }
                tx txVar5222 = this.x;
                if (txVar5222.j == 0) {
                }
                xwVar3 = this.c;
                if (xwVar3 != null) {
                }
                ie9Var = this.d;
                if (ie9Var != null) {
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

    public void setBlock(tx txVar) {
        tx txVar2 = this.x;
        zx zxVar = this.b;
        if (txVar2 != txVar) {
            this.x = txVar;
            ie9 ie9Var = this.d;
            if (ie9Var != null) {
                removeView(ie9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && zxVar != null) {
                int I = zx.I(pageBlock);
                this.s = I;
                zf9 x = zxVar.x(this, I);
                this.d = (ie9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && zxVar != null) {
            zxVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
