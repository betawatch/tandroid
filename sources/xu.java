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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xu extends ViewGroup implements xpb, dw {
    public CheckBoxBase E;
    public final al5 a;
    public final dx b;
    public bw c;
    public ba9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public vw x;
    public boolean y;

    public xu(Activity activity, al5 al5Var, dx dxVar) {
        super(activity);
        this.a = al5Var;
        this.b = dxVar;
        setWillNotDraw(false);
    }

    public final int a() {
        vw vwVar = this.x;
        if ((vwVar != null ? vwVar.i : null) == null) {
            return 0;
        }
        al5 al5Var = this.a;
        dx dxVar = this.b;
        if (dxVar == null || !dxVar.H) {
            al5Var.getClass();
            return jl9.y(12.0f, this.x.c.f, (hl.M(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = tn8.h(al5Var, 15.0f, getMeasuredWidth());
        ww wwVar = this.x.c;
        return (h - wwVar.c) - (hl.M(12.0f) * wwVar.f);
    }

    @Override // dw
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = hl.M(18.0f);
        int min = this.E != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - hl.M(26.0f)) - M) : Integer.MAX_VALUE;
        vw vwVar = this.x;
        if (vwVar != null && vwVar.i != null) {
            min = Math.min(min, (this.x.i.m() + a()) - M);
        }
        bw bwVar = this.c;
        if (bwVar != null) {
            min = Math.min(min, (bwVar.m() + bwVar.s) - M);
        }
        ba9 ba9Var = this.d;
        if (ba9Var != null) {
            KeyEvent.Callback callback = ba9Var.a;
            if ((callback instanceof dw) && (boundLeft = ((dw) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // dw
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = hl.M(18.0f);
        vw vwVar = this.x;
        int max = (vwVar == null || vwVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        bw bwVar = this.c;
        if (bwVar != null) {
            max = Math.max(max, bwVar.n() + bwVar.s + M);
        }
        ba9 ba9Var = this.d;
        if (ba9Var != null) {
            KeyEvent.Callback callback = ba9Var.a;
            if ((callback instanceof dw) && (boundRight = ((dw) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // dw
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        bw bwVar = this.c;
        if (bwVar != null) {
            return tn8.C(this.a, 18.0f, bwVar.o() + bwVar.s);
        }
        ba9 ba9Var = this.d;
        if (ba9Var != null) {
            KeyEvent.Callback callback = ba9Var.a;
            if ((callback instanceof dw) && (lastLineBoundRight = ((dw) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return tn8.a(this);
    }

    @Override // android.view.View, fqb
    public final void invalidate() {
        super.invalidate();
        ba9 ba9Var = this.d;
        if (ba9Var != null) {
            ba9Var.a.invalidate();
        }
    }

    @Override // xpb
    public final void k(ArrayList arrayList) {
        ba9 ba9Var = this.d;
        if (ba9Var != null) {
            KeyEvent.Callback callback = ba9Var.a;
            if (callback instanceof xpb) {
                ((xpb) callback).k(arrayList);
            }
        }
        bw bwVar = this.c;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw bwVar = this.c;
        if (bwVar != null) {
            bwVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            bw bwVar = this.x.i;
            al5 al5Var = this.a;
            if (bwVar != null) {
                canvas.save();
                dx dxVar = this.b;
                if (dxVar == null || !dxVar.H) {
                    al5Var.getClass();
                    int M = hl.M(15.0f);
                    vw vwVar = this.x;
                    canvas.translate(jl9.y(12.0f, this.x.c.f, (M + vwVar.c.c) - ((int) Math.ceil(vwVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? hl.M(1.0f) : 0));
                } else {
                    int h = tn8.h(al5Var, 15.0f, measuredWidth);
                    ww wwVar = this.x.c;
                    canvas.translate((h - wwVar.c) - (hl.M(12.0f) * wwVar.f), (this.f + this.h) - (this.y ? hl.M(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - hl.M(26.0f), this.f, hl.M(20.0f), hl.M(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(al5Var, canvas, this, 0);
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
        bw bwVar = this.c;
        if (bwVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, bwVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ba9 ba9Var = this.d;
        if (ba9Var != null) {
            View view = ba9Var.a;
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
        al5 al5Var;
        int i4;
        int M;
        int M2;
        int i5;
        bw bwVar;
        bv bvVar;
        bw bwVar2;
        bw bwVar3;
        ba9 ba9Var;
        ypb ypbVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        vw vwVar = this.x;
        int i6 = 1;
        if (vwVar != null) {
            this.c = null;
            int i7 = vwVar.j;
            al5 al5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && vwVar.c.f == 0) {
                al5Var2.getClass();
                i3 = hl.M(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            ww wwVar = this.x.c;
            if (wwVar.d != size2 || wwVar.e != qia.V0) {
                wwVar.d = size2;
                wwVar.e = qia.V0;
                wwVar.c = 0;
                int size3 = wwVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    vw vwVar2 = (vw) this.x.c.b.get(i9);
                    String str = vwVar2.f;
                    if (str != null) {
                        if (vwVar2.a && "•".equalsIgnoreCase(str)) {
                            vwVar2.i = null;
                        } else {
                            al5 al5Var3 = al5Var2;
                            bw m = o.m(al5Var3, this, vwVar2.f, null, tn8.h(al5Var2, 54.0f, size2), this.f, this.x, this.b);
                            al5Var2 = al5Var3;
                            vwVar2.i = m;
                            ww wwVar2 = this.x.c;
                            wwVar2.c = Math.max(wwVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.p1 != null && !z) {
                    ww wwVar3 = this.x.c;
                    wwVar3.c = Math.max(wwVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            vw vwVar3 = this.x;
            this.y = !vwVar3.c.a.ordered;
            if (vwVar3.a) {
                if (this.E == null) {
                    al5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.E = checkBoxBase;
                    checkBoxBase.h(xrb.Yl, xrb.z5, xrb.k7);
                    this.E.d(10);
                    this.E.k(true);
                    this.E.i(hl.M(5.0f));
                }
                this.E.f(-1, this.x.b, false);
            } else {
                this.E = null;
            }
            dx dxVar = this.b;
            if (dxVar == null || !dxVar.H) {
                al5Var2.getClass();
                int M3 = hl.M((this.E == null ? 0 : 26) + 24);
                ww wwVar4 = this.x.c;
                this.e = jl9.y(12.0f, wwVar4.f, M3 + wwVar4.c);
            } else {
                al5Var2.getClass();
                this.e = hl.M(18 + (this.E == null ? 0 : 26));
            }
            int h = tn8.h(al5Var2, 18.0f, size2) - this.e;
            if (dxVar != null && dxVar.H) {
                int M4 = hl.M(6.0f);
                ww wwVar5 = this.x.c;
                h -= (hl.M(12.0f) * wwVar5.f) + (M4 + wwVar5.c);
            }
            vw vwVar4 = this.x;
            al5 al5Var4 = al5Var2;
            TL_iv.RichText richText = vwVar4.e;
            if (richText != null) {
                al5Var = al5Var4;
                bw n = o.n(this.a, this, null, richText, h, 0, vwVar4, (dxVar == null || !dxVar.H) ? Layout.Alignment.ALIGN_NORMAL : i4b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    bw bwVar4 = this.x.i;
                    if (bwVar4 != null && bwVar4.d.getLineCount() > 0) {
                        this.h = (hl.M(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    M = hl.M(8.0f) + this.c.d.getHeight();
                    if (b00.g(1, this.x.c.b) == this.x) {
                        M += hl.M(8.0f);
                    }
                    vw vwVar5 = this.x;
                    i6 = (vwVar5.j == 0 || vwVar5.c.f != 0) ? M : hl.M(10.0f) + M;
                    bwVar3 = this.c;
                    if (bwVar3 != null) {
                        bwVar3.s = this.e;
                        bwVar3.w = this.f;
                    }
                    ba9Var = this.d;
                    if (ba9Var != null && (ba9Var.a instanceof xpb) && (ypbVar = ((o) al5Var).Q0) != null) {
                        ArrayList arrayList = ypbVar.A0;
                        arrayList.clear();
                        ((xpb) this.d.a).k(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            iqb iqbVar = (iqb) obj;
                            if (iqbVar instanceof bw) {
                                bw bwVar5 = (bw) iqbVar;
                                bwVar5.s += this.n;
                                bwVar5.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (b00.g(1, this.x.c.b) == this.x) {
                }
                vw vwVar52 = this.x;
                if (vwVar52.j == 0) {
                }
                bwVar3 = this.c;
                if (bwVar3 != null) {
                }
                ba9Var = this.d;
                if (ba9Var != null) {
                    ArrayList arrayList2 = ypbVar.A0;
                    arrayList2.clear();
                    ((xpb) this.d.a).k(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                al5Var = al5Var4;
                TL_iv.PageBlock pageBlock = vwVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    ba9 ba9Var2 = this.d;
                    if (ba9Var2 != null) {
                        View view = ba9Var2.a;
                        if (view instanceof bv) {
                            this.r = i11 - hl.M(8.0f);
                            if (dxVar == null || !dxVar.H) {
                                this.n -= hl.M(18.0f);
                            }
                            h += hl.M(18.0f);
                            i5 = 0 - hl.M(8.0f);
                        } else {
                            if ((view instanceof vu) || (view instanceof qv) || (view instanceof vv) || (view instanceof rv)) {
                                if (dxVar == null || !dxVar.H) {
                                    this.n = i10 - hl.M(18.0f);
                                }
                                M2 = hl.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                vw vwVar6 = this.x;
                                i5 = ((vwVar6.j == 0 && vwVar6.c.f == 0) ? 0 - hl.M(10.0f) : 0) - hl.M(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof uv) {
                                    this.n -= hl.M(18.0f);
                                    M2 = hl.M(36.0f);
                                }
                                i5 = 0;
                            }
                            h += M2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof bv) && (bwVar = this.x.i) != null && bwVar.d.getLineCount() > 0 && (bwVar2 = (bvVar = (bv) this.d.a).c) != null && bwVar2.d.getLineCount() > 0) {
                            this.h = (hl.M(2.5f) + this.x.i.d.getLineAscent(0)) - bvVar.c.d.getLineAscent(0);
                        }
                        vw vwVar7 = this.x;
                        if (vwVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (vwVar7.j == 0 && vwVar7.c.f == 0) {
                                i5 -= hl.M(10.0f);
                            }
                            i5 -= hl.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof av) {
                                this.s = ((av) view2).w;
                            } else if (view2 instanceof xu) {
                                this.s = ((xu) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - hl.M(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    M = i4 + hl.M(8.0f);
                    if (b00.g(1, this.x.c.b) == this.x) {
                    }
                    vw vwVar522 = this.x;
                    if (vwVar522.j == 0) {
                    }
                    bwVar3 = this.c;
                    if (bwVar3 != null) {
                    }
                    ba9Var = this.d;
                    if (ba9Var != null) {
                    }
                }
                M = 0;
                if (b00.g(1, this.x.c.b) == this.x) {
                }
                vw vwVar5222 = this.x;
                if (vwVar5222.j == 0) {
                }
                bwVar3 = this.c;
                if (bwVar3 != null) {
                }
                ba9Var = this.d;
                if (ba9Var != null) {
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

    public void setBlock(vw vwVar) {
        vw vwVar2 = this.x;
        dx dxVar = this.b;
        if (vwVar2 != vwVar) {
            this.x = vwVar;
            ba9 ba9Var = this.d;
            if (ba9Var != null) {
                removeView(ba9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && dxVar != null) {
                int I = dx.I(pageBlock);
                this.w = I;
                ub9 x = dxVar.x(this, I);
                this.d = (ba9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && dxVar != null) {
            dxVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
