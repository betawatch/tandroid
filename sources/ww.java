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
public final class ww extends ViewGroup implements e5c, dy {
    public CheckBoxBase H;
    public final ev5 a;
    public final dz b;
    public ay c;
    public en9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public vy x;
    public boolean y;

    public ww(Activity activity, ev5 ev5Var, dz dzVar) {
        super(activity);
        this.a = ev5Var;
        this.b = dzVar;
        setWillNotDraw(false);
    }

    public final int a() {
        vy vyVar = this.x;
        if ((vyVar != null ? vyVar.i : null) == null) {
            return 0;
        }
        ev5 ev5Var = this.a;
        dz dzVar = this.b;
        if (dzVar == null || !dzVar.K) {
            ev5Var.getClass();
            return hd9.x(12.0f, this.x.c.f, (cn.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = k09.i(ev5Var, 15.0f, getMeasuredWidth());
        wy wyVar = this.x.c;
        return (i - wyVar.c) - (cn.M(12.0f) * wyVar.f);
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
        int min = this.H != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - cn.M(26.0f)) - M) : Integer.MAX_VALUE;
        vy vyVar = this.x;
        if (vyVar != null && vyVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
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
        vy vyVar = this.x;
        int max = (vyVar == null || vyVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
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
                    int M = cn.M(15.0f);
                    vy vyVar = this.x;
                    canvas.translate(hd9.x(12.0f, this.x.c.f, (M + vyVar.c.c) - ((int) Math.ceil(vyVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? cn.M(1.0f) : 0));
                } else {
                    int i = k09.i(ev5Var, 15.0f, measuredWidth);
                    wy wyVar = this.x.c;
                    canvas.translate((i - wyVar.c) - (cn.M(12.0f) * wyVar.f), (this.f + this.h) - (this.y ? cn.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.H;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - cn.M(26.0f), this.f, cn.M(20.0f), cn.M(20.0f));
                this.H.a(canvas);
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
        ev5 ev5Var;
        int i4;
        int M;
        int M2;
        int i5;
        ay ayVar;
        ax axVar;
        ay ayVar2;
        ay ayVar3;
        en9 en9Var;
        f5c f5cVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        vy vyVar = this.x;
        int i6 = 1;
        if (vyVar != null) {
            this.c = null;
            int i7 = vyVar.j;
            ev5 ev5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && vyVar.c.f == 0) {
                ev5Var2.getClass();
                i3 = cn.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            wy wyVar = this.x.c;
            if (wyVar.d != size2 || wyVar.e != xwa.V0) {
                wyVar.d = size2;
                wyVar.e = xwa.V0;
                wyVar.c = 0;
                int size3 = wyVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    vy vyVar2 = (vy) this.x.c.b.get(i9);
                    String str = vyVar2.f;
                    if (str != null) {
                        if (vyVar2.a && "•".equalsIgnoreCase(str)) {
                            vyVar2.i = null;
                        } else {
                            ev5 ev5Var3 = ev5Var2;
                            ay m = o.m(ev5Var3, this, vyVar2.f, null, k09.i(ev5Var2, 54.0f, size2), this.f, this.x, this.b);
                            ev5Var2 = ev5Var3;
                            vyVar2.i = m;
                            wy wyVar2 = this.x.c;
                            wyVar2.c = Math.max(wyVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.s1 != null && !z) {
                    wy wyVar3 = this.x.c;
                    wyVar3.c = Math.max(wyVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            vy vyVar3 = this.x;
            this.y = !vyVar3.c.a.ordered;
            if (vyVar3.a) {
                if (this.H == null) {
                    ev5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.H = checkBoxBase;
                    checkBoxBase.h(d7c.Ql, d7c.t5, d7c.e7);
                    this.H.d(10);
                    this.H.k(true);
                    this.H.i(cn.M(5.0f));
                }
                this.H.f(-1, this.x.b, false);
            } else {
                this.H = null;
            }
            dz dzVar = this.b;
            if (dzVar == null || !dzVar.K) {
                ev5Var2.getClass();
                int M3 = cn.M((this.H == null ? 0 : 26) + 24);
                wy wyVar4 = this.x.c;
                this.e = hd9.x(12.0f, wyVar4.f, M3 + wyVar4.c);
            } else {
                ev5Var2.getClass();
                this.e = cn.M(18 + (this.H == null ? 0 : 26));
            }
            int i10 = k09.i(ev5Var2, 18.0f, size2) - this.e;
            if (dzVar != null && dzVar.K) {
                int M4 = cn.M(6.0f);
                wy wyVar5 = this.x.c;
                i10 -= (cn.M(12.0f) * wyVar5.f) + (M4 + wyVar5.c);
            }
            vy vyVar4 = this.x;
            ev5 ev5Var4 = ev5Var2;
            TL_iv.RichText richText = vyVar4.e;
            if (richText != null) {
                ev5Var = ev5Var4;
                ay n = o.n(this.a, this, null, richText, i10, 0, vyVar4, (dzVar == null || !dzVar.K) ? Layout.Alignment.ALIGN_NORMAL : fjb.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    ay ayVar4 = this.x.i;
                    if (ayVar4 != null && ayVar4.d.getLineCount() > 0) {
                        this.h = (cn.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = cn.M(8.0f) + this.c.d.getHeight();
                    if (y50.g(1, this.x.c.b) == this.x) {
                        M += cn.M(8.0f);
                    }
                    vy vyVar5 = this.x;
                    i6 = (vyVar5.j == 0 || vyVar5.c.f != 0) ? M : cn.M(10.0f) + M;
                    ayVar3 = this.c;
                    if (ayVar3 != null) {
                        ayVar3.s = this.e;
                        ayVar3.w = this.f;
                    }
                    en9Var = this.d;
                    if (en9Var != null && (en9Var.a instanceof e5c) && (f5cVar = ((o) ev5Var).T0) != null) {
                        ArrayList arrayList = f5cVar.A0;
                        arrayList.clear();
                        ((e5c) this.d.a).g(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            p5c p5cVar = (p5c) obj;
                            if (p5cVar instanceof ay) {
                                ay ayVar5 = (ay) p5cVar;
                                ayVar5.s += this.n;
                                ayVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (y50.g(1, this.x.c.b) == this.x) {
                }
                vy vyVar52 = this.x;
                if (vyVar52.j == 0) {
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
                    while (i8 < size) {
                    }
                }
            } else {
                ev5Var = ev5Var4;
                TL_iv.PageBlock pageBlock = vyVar4.d;
                if (pageBlock != null) {
                    int i11 = this.e;
                    this.n = i11;
                    int i12 = this.f;
                    this.r = i12;
                    en9 en9Var2 = this.d;
                    if (en9Var2 != null) {
                        View view = en9Var2.a;
                        if (view instanceof ax) {
                            this.r = i12 - cn.M(8.0f);
                            if (dzVar == null || !dzVar.K) {
                                this.n -= cn.M(18.0f);
                            }
                            i10 += cn.M(18.0f);
                            i5 = 0 - cn.M(8.0f);
                        } else {
                            if ((view instanceof uw) || (view instanceof px) || (view instanceof ux) || (view instanceof qx)) {
                                if (dzVar == null || !dzVar.K) {
                                    this.n = i11 - cn.M(18.0f);
                                }
                                M2 = cn.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                vy vyVar6 = this.x;
                                i5 = ((vyVar6.j == 0 && vyVar6.c.f == 0) ? 0 - cn.M(10.0f) : 0) - cn.M(8.0f);
                                i10 = size2;
                            } else {
                                if (this.d.a instanceof tx) {
                                    this.n -= cn.M(18.0f);
                                    M2 = cn.M(36.0f);
                                }
                                i5 = 0;
                            }
                            i10 += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(i10, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof ax) && (ayVar = this.x.i) != null && ayVar.d.getLineCount() > 0 && (ayVar2 = (axVar = (ax) this.d.a).c) != null && ayVar2.d.getLineCount() > 0) {
                            this.h = (cn.M(2.5f) + this.x.i.d.getLineAscent(0)) - axVar.c.d.getLineAscent(0);
                        }
                        vy vyVar7 = this.x;
                        if (vyVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (vyVar7.j == 0 && vyVar7.c.f == 0) {
                                i5 -= cn.M(10.0f);
                            }
                            i5 -= cn.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof zw) {
                                this.s = ((zw) view2).w;
                            } else if (view2 instanceof ww) {
                                this.s = ((ww) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - cn.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + cn.M(8.0f);
                    if (y50.g(1, this.x.c.b) == this.x) {
                    }
                    vy vyVar522 = this.x;
                    if (vyVar522.j == 0) {
                    }
                    ayVar3 = this.c;
                    if (ayVar3 != null) {
                    }
                    en9Var = this.d;
                    if (en9Var != null) {
                    }
                }
                M = 0;
                if (y50.g(1, this.x.c.b) == this.x) {
                }
                vy vyVar5222 = this.x;
                if (vyVar5222.j == 0) {
                }
                ayVar3 = this.c;
                if (ayVar3 != null) {
                }
                en9Var = this.d;
                if (en9Var != null) {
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

    public void setBlock(vy vyVar) {
        vy vyVar2 = this.x;
        dz dzVar = this.b;
        if (vyVar2 != vyVar) {
            this.x = vyVar;
            en9 en9Var = this.d;
            if (en9Var != null) {
                removeView(en9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && dzVar != null) {
                int I = dz.I(pageBlock);
                this.w = I;
                vo9 x = dzVar.x(this, I);
                this.d = (en9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && dzVar != null) {
            dzVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
