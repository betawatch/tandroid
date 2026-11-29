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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xv extends ViewGroup implements bpb, dx {
    public CheckBoxBase E;
    public final rk5 a;
    public final ey b;
    public bx c;
    public e99 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public int w;
    public vx x;
    public boolean y;

    public xv(Activity activity, rk5 rk5Var, ey eyVar) {
        super(activity);
        this.a = rk5Var;
        this.b = eyVar;
        setWillNotDraw(false);
    }

    public final int a() {
        vx vxVar = this.x;
        if ((vxVar != null ? vxVar.i : null) == null) {
            return 0;
        }
        rk5 rk5Var = this.a;
        ey eyVar = this.b;
        if (eyVar == null || !eyVar.H) {
            rk5Var.getClass();
            return mk9.y(12.0f, this.x.c.f, (hm.L(15.0f) + this.x.c.c) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int h = um8.h(rk5Var, 15.0f, getMeasuredWidth());
        wx wxVar = this.x.c;
        return (h - wxVar.c) - (hm.L(12.0f) * wxVar.f);
    }

    @Override // dx
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int L = hm.L(18.0f);
        int min = this.E != null ? Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.e - hm.L(26.0f)) - L) : Integer.MAX_VALUE;
        vx vxVar = this.x;
        if (vxVar != null && vxVar.i != null) {
            min = Math.min(min, (this.x.i.k() + a()) - L);
        }
        bx bxVar = this.c;
        if (bxVar != null) {
            min = Math.min(min, (bxVar.k() + bxVar.s) - L);
        }
        e99 e99Var = this.d;
        if (e99Var != null) {
            KeyEvent.Callback callback = e99Var.a;
            if ((callback instanceof dx) && (boundLeft = ((dx) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // dx
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int L = hm.L(18.0f);
        vx vxVar = this.x;
        int max = (vxVar == null || vxVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.l() + a() + L);
        bx bxVar = this.c;
        if (bxVar != null) {
            max = Math.max(max, bxVar.l() + bxVar.s + L);
        }
        e99 e99Var = this.d;
        if (e99Var != null) {
            KeyEvent.Callback callback = e99Var.a;
            if ((callback instanceof dx) && (boundRight = ((dx) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // dx
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        bx bxVar = this.c;
        if (bxVar != null) {
            return um8.C(this.a, 18.0f, bxVar.m() + bxVar.s);
        }
        e99 e99Var = this.d;
        if (e99Var != null) {
            KeyEvent.Callback callback = e99Var.a;
            if ((callback instanceof dx) && (lastLineBoundRight = ((dx) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return um8.a(this);
    }

    @Override // android.view.View, jpb
    public final void invalidate() {
        super.invalidate();
        e99 e99Var = this.d;
        if (e99Var != null) {
            e99Var.a.invalidate();
        }
    }

    @Override // bpb
    public final void k(ArrayList arrayList) {
        e99 e99Var = this.d;
        if (e99Var != null) {
            KeyEvent.Callback callback = e99Var.a;
            if (callback instanceof bpb) {
                ((bpb) callback).k(arrayList);
            }
        }
        bx bxVar = this.c;
        if (bxVar != null) {
            arrayList.add(bxVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bx bxVar = this.c;
        if (bxVar != null) {
            bxVar.i(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bx bxVar = this.c;
        if (bxVar != null) {
            bxVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            bx bxVar = this.x.i;
            rk5 rk5Var = this.a;
            if (bxVar != null) {
                canvas.save();
                ey eyVar = this.b;
                if (eyVar == null || !eyVar.H) {
                    rk5Var.getClass();
                    int L = hm.L(15.0f);
                    vx vxVar = this.x;
                    canvas.translate(mk9.y(12.0f, this.x.c.f, (L + vxVar.c.c) - ((int) Math.ceil(vxVar.i.d.getLineWidth(0)))), (this.f + this.h) - (this.y ? hm.L(1.0f) : 0));
                } else {
                    int h = um8.h(rk5Var, 15.0f, measuredWidth);
                    wx wxVar = this.x.c;
                    canvas.translate((h - wxVar.c) - (hm.L(12.0f) * wxVar.f), (this.f + this.h) - (this.y ? hm.L(1.0f) : 0));
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.E;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - hm.L(26.0f), this.f, hm.L(20.0f), hm.L(20.0f));
                this.E.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(rk5Var, canvas, this, 0);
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
        bx bxVar = this.c;
        if (bxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, bxVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        e99 e99Var = this.d;
        if (e99Var != null) {
            View view = e99Var.a;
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
        rk5 rk5Var;
        int i4;
        int L;
        int L2;
        int i5;
        bx bxVar;
        bw bwVar;
        bx bxVar2;
        bx bxVar3;
        e99 e99Var;
        cpb cpbVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        vx vxVar = this.x;
        int i6 = 1;
        if (vxVar != null) {
            this.c = null;
            int i7 = vxVar.j;
            rk5 rk5Var2 = this.a;
            int i8 = 0;
            if (i7 == 0 && vxVar.c.f == 0) {
                rk5Var2.getClass();
                i3 = hm.L(10.0f);
            } else {
                i3 = 0;
            }
            this.f = i3;
            this.h = 0;
            wx wxVar = this.x.c;
            if (wxVar.d != size2 || wxVar.e != rha.V0) {
                wxVar.d = size2;
                wxVar.e = rha.V0;
                wxVar.c = 0;
                int size3 = wxVar.b.size();
                boolean z = true;
                for (int i9 = 0; i9 < size3; i9++) {
                    vx vxVar2 = (vx) this.x.c.b.get(i9);
                    String str = vxVar2.f;
                    if (str != null) {
                        if (vxVar2.a && "•".equalsIgnoreCase(str)) {
                            vxVar2.i = null;
                        } else {
                            rk5 rk5Var3 = rk5Var2;
                            bx m = o.m(rk5Var3, this, vxVar2.f, null, um8.h(rk5Var2, 54.0f, size2), this.f, this.x, this.b);
                            rk5Var2 = rk5Var3;
                            vxVar2.i = m;
                            wx wxVar2 = this.x.c;
                            wxVar2.c = Math.max(wxVar2.c, (int) Math.ceil(m.d.getLineWidth(0)));
                            z = false;
                        }
                    }
                }
                if (o.p1 != null && !z) {
                    wx wxVar3 = this.x.c;
                    wxVar3.c = Math.max(wxVar3.c, (int) Math.ceil(r2.measureText("00.")));
                }
            }
            vx vxVar3 = this.x;
            this.y = !vxVar3.c.a.ordered;
            if (vxVar3.a) {
                if (this.E == null) {
                    rk5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.E = checkBoxBase;
                    checkBoxBase.h(brb.Yl, brb.z5, brb.k7);
                    this.E.d(10);
                    this.E.k(true);
                    this.E.i(hm.L(5.0f));
                }
                this.E.f(-1, this.x.b, false);
            } else {
                this.E = null;
            }
            ey eyVar = this.b;
            if (eyVar == null || !eyVar.H) {
                rk5Var2.getClass();
                int L3 = hm.L((this.E == null ? 0 : 26) + 24);
                wx wxVar4 = this.x.c;
                this.e = mk9.y(12.0f, wxVar4.f, L3 + wxVar4.c);
            } else {
                rk5Var2.getClass();
                this.e = hm.L(18 + (this.E == null ? 0 : 26));
            }
            int h = um8.h(rk5Var2, 18.0f, size2) - this.e;
            if (eyVar != null && eyVar.H) {
                int L4 = hm.L(6.0f);
                wx wxVar5 = this.x.c;
                h -= (hm.L(12.0f) * wxVar5.f) + (L4 + wxVar5.c);
            }
            vx vxVar4 = this.x;
            rk5 rk5Var4 = rk5Var2;
            TL_iv.RichText richText = vxVar4.e;
            if (richText != null) {
                rk5Var = rk5Var4;
                bx n = o.n(this.a, this, null, richText, h, 0, vxVar4, (eyVar == null || !eyVar.H) ? Layout.Alignment.ALIGN_NORMAL : i3b.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    bx bxVar4 = this.x.i;
                    if (bxVar4 != null && bxVar4.d.getLineCount() > 0) {
                        this.h = (hm.L(2.5f) + this.x.i.d.getLineAscent(0)) - this.c.d.getLineAscent(0);
                    }
                    L = hm.L(8.0f) + this.c.d.getHeight();
                    if (b10.g(1, this.x.c.b) == this.x) {
                        L += hm.L(8.0f);
                    }
                    vx vxVar5 = this.x;
                    i6 = (vxVar5.j == 0 || vxVar5.c.f != 0) ? L : hm.L(10.0f) + L;
                    bxVar3 = this.c;
                    if (bxVar3 != null) {
                        bxVar3.s = this.e;
                        bxVar3.w = this.f;
                    }
                    e99Var = this.d;
                    if (e99Var != null && (e99Var.a instanceof bpb) && (cpbVar = ((o) rk5Var).Q0) != null) {
                        ArrayList arrayList = cpbVar.A0;
                        arrayList.clear();
                        ((bpb) this.d.a).k(arrayList);
                        size = arrayList.size();
                        while (i8 < size) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            mpb mpbVar = (mpb) obj;
                            if (mpbVar instanceof bx) {
                                bx bxVar5 = (bx) mpbVar;
                                bxVar5.s += this.n;
                                bxVar5.w += this.r;
                            }
                        }
                    }
                }
                L = 0;
                if (b10.g(1, this.x.c.b) == this.x) {
                }
                vx vxVar52 = this.x;
                if (vxVar52.j == 0) {
                }
                bxVar3 = this.c;
                if (bxVar3 != null) {
                }
                e99Var = this.d;
                if (e99Var != null) {
                    ArrayList arrayList2 = cpbVar.A0;
                    arrayList2.clear();
                    ((bpb) this.d.a).k(arrayList2);
                    size = arrayList2.size();
                    while (i8 < size) {
                    }
                }
            } else {
                rk5Var = rk5Var4;
                TL_iv.PageBlock pageBlock = vxVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    e99 e99Var2 = this.d;
                    if (e99Var2 != null) {
                        View view = e99Var2.a;
                        if (view instanceof bw) {
                            this.r = i11 - hm.L(8.0f);
                            if (eyVar == null || !eyVar.H) {
                                this.n -= hm.L(18.0f);
                            }
                            h += hm.L(18.0f);
                            i5 = 0 - hm.L(8.0f);
                        } else {
                            if ((view instanceof vv) || (view instanceof qw) || (view instanceof vw) || (view instanceof rw)) {
                                if (eyVar == null || !eyVar.H) {
                                    this.n = i10 - hm.L(18.0f);
                                }
                                L2 = hm.L(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                vx vxVar6 = this.x;
                                i5 = ((vxVar6.j == 0 && vxVar6.c.f == 0) ? 0 - hm.L(10.0f) : 0) - hm.L(8.0f);
                                h = size2;
                            } else {
                                if (this.d.a instanceof uw) {
                                    this.n -= hm.L(18.0f);
                                    L2 = hm.L(36.0f);
                                }
                                i5 = 0;
                            }
                            h += L2;
                            i5 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(h, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof bw) && (bxVar = this.x.i) != null && bxVar.d.getLineCount() > 0 && (bxVar2 = (bwVar = (bw) this.d.a).c) != null && bxVar2.d.getLineCount() > 0) {
                            this.h = (hm.L(2.5f) + this.x.i.d.getLineAscent(0)) - bwVar.c.d.getLineAscent(0);
                        }
                        vx vxVar7 = this.x;
                        if (vxVar7.d instanceof TL_iv.pageBlockDetails) {
                            this.s = true;
                            this.r = 0;
                            if (vxVar7.j == 0 && vxVar7.c.f == 0) {
                                i5 -= hm.L(10.0f);
                            }
                            i5 -= hm.L(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof aw) {
                                this.s = ((aw) view2).w;
                            } else if (view2 instanceof xv) {
                                this.s = ((xv) view2).s;
                            }
                        }
                        if (this.s && this.x.i != null) {
                            this.f = ((this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2) - hm.L(4.0f);
                            this.y = false;
                        }
                        i4 = this.d.a.getMeasuredHeight() + i5;
                    } else {
                        i4 = 0;
                    }
                    L = i4 + hm.L(8.0f);
                    if (b10.g(1, this.x.c.b) == this.x) {
                    }
                    vx vxVar522 = this.x;
                    if (vxVar522.j == 0) {
                    }
                    bxVar3 = this.c;
                    if (bxVar3 != null) {
                    }
                    e99Var = this.d;
                    if (e99Var != null) {
                    }
                }
                L = 0;
                if (b10.g(1, this.x.c.b) == this.x) {
                }
                vx vxVar5222 = this.x;
                if (vxVar5222.j == 0) {
                }
                bxVar3 = this.c;
                if (bxVar3 != null) {
                }
                e99Var = this.d;
                if (e99Var != null) {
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

    public void setBlock(vx vxVar) {
        vx vxVar2 = this.x;
        ey eyVar = this.b;
        if (vxVar2 != vxVar) {
            this.x = vxVar;
            e99 e99Var = this.d;
            if (e99Var != null) {
                removeView(e99Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && eyVar != null) {
                int I = ey.I(pageBlock);
                this.w = I;
                xa9 x = eyVar.x(this, I);
                this.d = (e99) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && eyVar != null) {
            eyVar.H(this.w, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
