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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zw extends ViewGroup implements e5c, dy {
    public final ev5 a;
    public final dz b;
    public ay c;
    public en9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public xy x;
    public CheckBoxBase y;

    public zw(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.a = ev5Var;
        this.b = dzVar;
        setWillNotDraw(false);
    }

    public final int a() {
        xy xyVar = this.x;
        if ((xyVar != null ? xyVar.i : null) == null) {
            return 0;
        }
        ev5 ev5Var = this.a;
        dz dzVar = this.b;
        if (dzVar == null || !dzVar.K) {
            ev5Var.getClass();
            return hd9.x(20.0f, this.x.c.e, (cn.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = k09.i(ev5Var, 18.0f, getMeasuredWidth());
        yy yyVar = this.x.c;
        return (i - yyVar.b) - (cn.M(20.0f) * yyVar.e);
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        en9 en9Var = this.d;
        if (en9Var != null) {
            KeyEvent.Callback callback = en9Var.a;
            if (callback instanceof e5c) {
                ((e5c) callback).g(arrayList);
            }
        }
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
    }

    @Override // dy
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = cn.M(18.0f);
        xy xyVar = this.x;
        int min = (xyVar == null || xyVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.m() + a()) - M);
        ay ayVar = this.c;
        if (ayVar != null) {
            min = Math.min(min, (ayVar.m() + ayVar.s) - M);
        }
        en9 en9Var = this.d;
        if (en9Var != null) {
            KeyEvent.Callback callback = en9Var.a;
            if ((callback instanceof dy) && (boundLeft = ((dy) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // dy
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = cn.M(18.0f);
        xy xyVar = this.x;
        int max = (xyVar == null || xyVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        ay ayVar = this.c;
        if (ayVar != null) {
            max = Math.max(max, ayVar.n() + ayVar.s + M);
        }
        en9 en9Var = this.d;
        if (en9Var != null) {
            KeyEvent.Callback callback = en9Var.a;
            if ((callback instanceof dy) && (boundRight = ((dy) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // dy
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        ay ayVar = this.c;
        if (ayVar != null) {
            return k09.D(this.a, 18.0f, ayVar.o() + ayVar.s);
        }
        en9 en9Var = this.d;
        if (en9Var != null) {
            KeyEvent.Callback callback = en9Var.a;
            if ((callback instanceof dy) && (lastLineBoundRight = ((dy) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return k09.a(this);
    }

    @Override // android.view.View, m5c
    public final void invalidate() {
        super.invalidate();
        en9 en9Var = this.d;
        if (en9Var != null) {
            en9Var.a.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            ay ayVar = this.x.i;
            ev5 ev5Var = this.a;
            if (ayVar != null) {
                canvas.save();
                dz dzVar = this.b;
                if (dzVar == null || !dzVar.K) {
                    ev5Var.getClass();
                    int M = cn.M(18.0f);
                    xy xyVar = this.x;
                    canvas.translate(hd9.x(20.0f, this.x.c.e, (M + xyVar.c.b) - ((int) Math.ceil(xyVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int i = k09.i(ev5Var, 18.0f, measuredWidth);
                    yy yyVar = this.x.c;
                    canvas.translate((i - yyVar.b) - (cn.M(20.0f) * yyVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - cn.M(26.0f), this.f, cn.M(20.0f), cn.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(ev5Var, canvas, this, 0);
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
        ay ayVar = this.c;
        if (ayVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, ayVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        en9 en9Var = this.d;
        if (en9Var != null) {
            View view = en9Var.a;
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
        xy xyVar;
        ev5 ev5Var;
        int i3;
        int M;
        int M2;
        int i4;
        ay ayVar;
        ax axVar;
        ay ayVar2;
        ay ayVar3;
        en9 en9Var;
        f5c f5cVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        xy xyVar2 = this.x;
        int i5 = 1;
        if (xyVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (xyVar2.j == 0 && xyVar2.c.e == 0) ? cn.M(10.0f) : 0;
            this.h = 0;
            yy yyVar = this.x.c;
            int i7 = yyVar.c;
            ev5 ev5Var2 = this.a;
            if (i7 != size2 || yyVar.d != xwa.V0) {
                yyVar.c = size2;
                yyVar.d = xwa.V0;
                yyVar.b = 0;
                int size3 = yyVar.a.size();
                int i8 = 0;
                while (true) {
                    xyVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    xy xyVar3 = (xy) xyVar.c.a.get(i8);
                    String str = xyVar3.f;
                    if (str != null) {
                        ev5 ev5Var3 = ev5Var2;
                        ay m = o.m(ev5Var3, this, str, null, k09.i(ev5Var2, 54.0f, size2), this.f, this.x, this.b);
                        ev5Var2 = ev5Var3;
                        xyVar3.i = m;
                        yy yyVar2 = this.x.c;
                        yyVar2.b = Math.max(yyVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                yy yyVar3 = xyVar.c;
                yyVar3.b = Math.max(yyVar3.b, (int) Math.ceil(o.s1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    ev5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(d7c.Ql, d7c.t5, d7c.e7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(cn.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            dz dzVar = this.b;
            if (dzVar == null || !dzVar.K) {
                ev5Var2.getClass();
                int M3 = cn.M((this.y == null ? 0 : 26) + 24);
                yy yyVar4 = this.x.c;
                this.e = hd9.x(20.0f, yyVar4.e, M3 + yyVar4.b);
            } else {
                ev5Var2.getClass();
                this.e = cn.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int i9 = k09.i(ev5Var2, 18.0f, size2) - this.e;
            if (dzVar != null && dzVar.K) {
                int M4 = cn.M(6.0f);
                yy yyVar5 = this.x.c;
                i9 -= (cn.M(20.0f) * yyVar5.e) + (M4 + yyVar5.b);
            }
            xy xyVar4 = this.x;
            ev5 ev5Var4 = ev5Var2;
            TL_iv.RichText richText = xyVar4.e;
            if (richText != null) {
                ev5Var = ev5Var4;
                ay n = o.n(this.a, this, null, richText, i9, 0, xyVar4, (dzVar == null || !dzVar.K) ? Layout.Alignment.ALIGN_NORMAL : fjb.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    ay ayVar4 = this.x.i;
                    if (ayVar4 != null && ayVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = cn.M(8.0f) + this.c.d.getHeight();
                    if (y50.g(1, this.x.c.a) == this.x) {
                        M += cn.M(8.0f);
                    }
                    xy xyVar5 = this.x;
                    i5 = (xyVar5.j == 0 || xyVar5.c.e != 0) ? M : cn.M(10.0f) + M;
                    ayVar3 = this.c;
                    if (ayVar3 != null) {
                        ayVar3.s = this.e;
                        ayVar3.w = this.f;
                        ay ayVar5 = this.x.i;
                        if (ayVar5 != null) {
                            ayVar3.y = ayVar5.d.getText();
                        }
                    }
                    en9Var = this.d;
                    if (en9Var != null && (en9Var.a instanceof e5c) && (f5cVar = ((o) ev5Var).T0) != null) {
                        ArrayList arrayList = f5cVar.A0;
                        arrayList.clear();
                        ((e5c) this.d.a).g(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            p5c p5cVar = (p5c) obj;
                            if (p5cVar instanceof ay) {
                                ay ayVar6 = (ay) p5cVar;
                                ayVar6.s += this.n;
                                ayVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (y50.g(1, this.x.c.a) == this.x) {
                }
                xy xyVar52 = this.x;
                if (xyVar52.j == 0) {
                }
                ayVar3 = this.c;
                if (ayVar3 != null) {
                }
                en9Var = this.d;
                if (en9Var != null) {
                    ArrayList arrayList2 = f5cVar.A0;
                    arrayList2.clear();
                    ((e5c) this.d.a).g(arrayList2);
                    size = arrayList2.size();
                    while (i6 < size) {
                    }
                }
            } else {
                ev5Var = ev5Var4;
                TL_iv.PageBlock pageBlock = xyVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    en9 en9Var2 = this.d;
                    if (en9Var2 != null) {
                        View view = en9Var2.a;
                        if (view instanceof ax) {
                            this.r = i11 - cn.M(8.0f);
                            if (dzVar == null || !dzVar.K) {
                                this.n -= cn.M(18.0f);
                            }
                            i9 += cn.M(18.0f);
                            i4 = 0 - cn.M(8.0f);
                        } else {
                            if ((view instanceof uw) || (view instanceof px) || (view instanceof ux) || (view instanceof qx)) {
                                if (dzVar == null || !dzVar.K) {
                                    this.n = i10 - cn.M(18.0f);
                                }
                                M2 = cn.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - cn.M(8.0f);
                                i9 = size2;
                            } else {
                                if (this.d.a instanceof tx) {
                                    this.n -= cn.M(18.0f);
                                    M2 = cn.M(36.0f);
                                }
                                i4 = 0;
                            }
                            i9 += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(i9, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof ax) && (ayVar = this.x.i) != null && ayVar.d.getLineCount() > 0 && (ayVar2 = (axVar = (ax) this.d.a).c) != null && ayVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - axVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof TL_iv.pageBlockDetails) {
                            this.w = true;
                            this.r = 0;
                            i4 -= cn.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof zw) {
                                this.w = ((zw) view2).w;
                            } else if (view2 instanceof ww) {
                                this.w = ((ww) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + cn.M(8.0f);
                    if (y50.g(1, this.x.c.a) == this.x) {
                    }
                    xy xyVar522 = this.x;
                    if (xyVar522.j == 0) {
                    }
                    ayVar3 = this.c;
                    if (ayVar3 != null) {
                    }
                    en9Var = this.d;
                    if (en9Var != null) {
                    }
                }
                M = 0;
                if (y50.g(1, this.x.c.a) == this.x) {
                }
                xy xyVar5222 = this.x;
                if (xyVar5222.j == 0) {
                }
                ayVar3 = this.c;
                if (ayVar3 != null) {
                }
                en9Var = this.d;
                if (en9Var != null) {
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

    public void setBlock(xy xyVar) {
        xy xyVar2 = this.x;
        dz dzVar = this.b;
        if (xyVar2 != xyVar) {
            this.x = xyVar;
            en9 en9Var = this.d;
            if (en9Var != null) {
                removeView(en9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && dzVar != null) {
                int I = dz.I(pageBlock);
                this.s = I;
                vo9 x = dzVar.x(this, I);
                this.d = (en9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && dzVar != null) {
            dzVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
