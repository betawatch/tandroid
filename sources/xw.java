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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xw extends ViewGroup implements ppd, ay {
    public final zu5 a;
    public final bz b;
    public yx c;
    public yn9 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public vy x;
    public CheckBoxBase y;

    public xw(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.a = zu5Var;
        this.b = bzVar;
        setWillNotDraw(false);
    }

    public final int a() {
        vy vyVar = this.x;
        if ((vyVar != null ? vyVar.i : null) == null) {
            return 0;
        }
        zu5 zu5Var = this.a;
        bz bzVar = this.b;
        if (bzVar == null || !bzVar.K) {
            zu5Var.getClass();
            return de9.x(20.0f, this.x.c.e, (an.M(18.0f) + this.x.c.b) - ((int) Math.ceil(r0.d.getLineWidth(0))));
        }
        int i = g19.i(zu5Var, 18.0f, getMeasuredWidth());
        wy wyVar = this.x.c;
        return (i - wyVar.b) - (an.M(20.0f) * wyVar.e);
    }

    @Override // ppd
    public final void g(ArrayList arrayList) {
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            KeyEvent.Callback callback = yn9Var.a;
            if (callback instanceof ppd) {
                ((ppd) callback).g(arrayList);
            }
        }
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override // ay
    public int getBoundLeft() {
        int boundLeft;
        this.a.getClass();
        int M = an.M(18.0f);
        vy vyVar = this.x;
        int min = (vyVar == null || vyVar.i == null) ? Integer.MAX_VALUE : Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (this.x.i.m() + a()) - M);
        yx yxVar = this.c;
        if (yxVar != null) {
            min = Math.min(min, (yxVar.m() + yxVar.s) - M);
        }
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            KeyEvent.Callback callback = yn9Var.a;
            if ((callback instanceof ay) && (boundLeft = ((ay) callback).getBoundLeft()) != -1) {
                min = Math.min(min, this.n + boundLeft);
            }
        }
        if (min == Integer.MAX_VALUE) {
            return -1;
        }
        return min;
    }

    @Override // ay
    public int getBoundRight() {
        int boundRight;
        this.a.getClass();
        int M = an.M(18.0f);
        vy vyVar = this.x;
        int max = (vyVar == null || vyVar.i == null) ? Integer.MIN_VALUE : Math.max(TLObject.FLAG_31, this.x.i.n() + a() + M);
        yx yxVar = this.c;
        if (yxVar != null) {
            max = Math.max(max, yxVar.n() + yxVar.s + M);
        }
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            KeyEvent.Callback callback = yn9Var.a;
            if ((callback instanceof ay) && (boundRight = ((ay) callback).getBoundRight()) != -1) {
                max = Math.max(max, this.n + boundRight);
            }
        }
        if (max == Integer.MIN_VALUE) {
            return -1;
        }
        return max;
    }

    @Override // ay
    public int getLastLineBoundRight() {
        int lastLineBoundRight;
        yx yxVar = this.c;
        if (yxVar != null) {
            return g19.D(this.a, 18.0f, yxVar.o() + yxVar.s);
        }
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            KeyEvent.Callback callback = yn9Var.a;
            if ((callback instanceof ay) && (lastLineBoundRight = ((ay) callback).getLastLineBoundRight()) != -1) {
                return this.n + lastLineBoundRight;
            }
        }
        return -1;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return g19.a(this);
    }

    @Override // android.view.View, xpd
    public final void invalidate() {
        super.invalidate();
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            yn9Var.a.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x != null) {
            int measuredWidth = getMeasuredWidth();
            yx yxVar = this.x.i;
            zu5 zu5Var = this.a;
            if (yxVar != null) {
                canvas.save();
                bz bzVar = this.b;
                if (bzVar == null || !bzVar.K) {
                    zu5Var.getClass();
                    int M = an.M(18.0f);
                    vy vyVar = this.x;
                    canvas.translate(de9.x(20.0f, this.x.c.e, (M + vyVar.c.b) - ((int) Math.ceil(vyVar.i.d.getLineWidth(0)))), this.f + this.h);
                } else {
                    int i = g19.i(zu5Var, 18.0f, measuredWidth);
                    wy wyVar = this.x.c;
                    canvas.translate((i - wyVar.b) - (an.M(20.0f) * wyVar.e), this.f + this.h);
                }
                this.x.i.d(canvas, this);
                canvas.restore();
            }
            CheckBoxBase checkBoxBase = this.y;
            if (checkBoxBase != null) {
                checkBoxBase.e(this.e - an.M(26.0f), this.f, an.M(20.0f), an.M(20.0f));
                this.y.a(canvas);
            }
            if (this.c != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(zu5Var, canvas, this, 0);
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
        yx yxVar = this.c;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, yxVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yn9 yn9Var = this.d;
        if (yn9Var != null) {
            View view = yn9Var.a;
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
        vy vyVar;
        zu5 zu5Var;
        int i3;
        int M;
        int M2;
        int i4;
        yx yxVar;
        yw ywVar;
        yx yxVar2;
        yx yxVar3;
        yn9 yn9Var;
        qpd qpdVar;
        int size;
        int size2 = View.MeasureSpec.getSize(i);
        vy vyVar2 = this.x;
        int i5 = 1;
        if (vyVar2 != null) {
            this.c = null;
            int i6 = 0;
            this.f = (vyVar2.j == 0 && vyVar2.c.e == 0) ? an.M(10.0f) : 0;
            this.h = 0;
            wy wyVar = this.x.c;
            int i7 = wyVar.c;
            zu5 zu5Var2 = this.a;
            if (i7 != size2 || wyVar.d != pxa.V0) {
                wyVar.c = size2;
                wyVar.d = pxa.V0;
                wyVar.b = 0;
                int size3 = wyVar.a.size();
                int i8 = 0;
                while (true) {
                    vyVar = this.x;
                    if (i8 >= size3) {
                        break;
                    }
                    vy vyVar3 = (vy) vyVar.c.a.get(i8);
                    String str = vyVar3.f;
                    if (str != null) {
                        zu5 zu5Var3 = zu5Var2;
                        yx m = o.m(zu5Var3, this, str, null, g19.i(zu5Var2, 54.0f, size2), this.f, this.x, this.b);
                        zu5Var2 = zu5Var3;
                        vyVar3.i = m;
                        wy wyVar2 = this.x.c;
                        wyVar2.b = Math.max(wyVar2.b, (int) Math.ceil(m.d.getLineWidth(0)));
                    }
                    i8++;
                }
                wy wyVar3 = vyVar.c;
                wyVar3.b = Math.max(wyVar3.b, (int) Math.ceil(o.s1.measureText("00.")));
            }
            if (this.x.a) {
                if (this.y == null) {
                    zu5Var2.getClass();
                    CheckBoxBase checkBoxBase = new CheckBoxBase(20, null, this);
                    this.y = checkBoxBase;
                    checkBoxBase.h(ord.Ql, ord.t5, ord.e7);
                    this.y.d(10);
                    this.y.k(true);
                    this.y.i(an.M(5.0f));
                }
                this.y.f(-1, this.x.b, false);
            } else {
                this.y = null;
            }
            bz bzVar = this.b;
            if (bzVar == null || !bzVar.K) {
                zu5Var2.getClass();
                int M3 = an.M((this.y == null ? 0 : 26) + 24);
                wy wyVar4 = this.x.c;
                this.e = de9.x(20.0f, wyVar4.e, M3 + wyVar4.b);
            } else {
                zu5Var2.getClass();
                this.e = an.M(18 + (this.y == null ? 0 : 26));
            }
            this.w = false;
            int i9 = g19.i(zu5Var2, 18.0f, size2) - this.e;
            if (bzVar != null && bzVar.K) {
                int M4 = an.M(6.0f);
                wy wyVar5 = this.x.c;
                i9 -= (an.M(20.0f) * wyVar5.e) + (M4 + wyVar5.b);
            }
            vy vyVar4 = this.x;
            zu5 zu5Var4 = zu5Var2;
            TL_iv.RichText richText = vyVar4.e;
            if (richText != null) {
                zu5Var = zu5Var4;
                yx n = o.n(this.a, this, null, richText, i9, 0, vyVar4, (bzVar == null || !bzVar.K) ? Layout.Alignment.ALIGN_NORMAL : xjb.a(), 0, this.b);
                this.c = n;
                if (n != null && n.d.getLineCount() > 0) {
                    yx yxVar4 = this.x.i;
                    if (yxVar4 != null && yxVar4.d.getLineCount() > 0) {
                        this.h = this.x.i.d.getLineAscent(0) - this.c.d.getLineAscent(0);
                    }
                    M = an.M(8.0f) + this.c.d.getHeight();
                    if (w50.g(1, this.x.c.a) == this.x) {
                        M += an.M(8.0f);
                    }
                    vy vyVar5 = this.x;
                    i5 = (vyVar5.j == 0 || vyVar5.c.e != 0) ? M : an.M(10.0f) + M;
                    yxVar3 = this.c;
                    if (yxVar3 != null) {
                        yxVar3.s = this.e;
                        yxVar3.w = this.f;
                        yx yxVar5 = this.x.i;
                        if (yxVar5 != null) {
                            yxVar3.y = yxVar5.d.getText();
                        }
                    }
                    yn9Var = this.d;
                    if (yn9Var != null && (yn9Var.a instanceof ppd) && (qpdVar = ((o) zu5Var).T0) != null) {
                        ArrayList arrayList = qpdVar.A0;
                        arrayList.clear();
                        ((ppd) this.d.a).g(arrayList);
                        size = arrayList.size();
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            aqd aqdVar = (aqd) obj;
                            if (aqdVar instanceof yx) {
                                yx yxVar6 = (yx) aqdVar;
                                yxVar6.s += this.n;
                                yxVar6.w += this.r;
                            }
                        }
                    }
                }
                M = 0;
                if (w50.g(1, this.x.c.a) == this.x) {
                }
                vy vyVar52 = this.x;
                if (vyVar52.j == 0) {
                }
                yxVar3 = this.c;
                if (yxVar3 != null) {
                }
                yn9Var = this.d;
                if (yn9Var != null) {
                    ArrayList arrayList2 = qpdVar.A0;
                    arrayList2.clear();
                    ((ppd) this.d.a).g(arrayList2);
                    size = arrayList2.size();
                    while (i6 < size) {
                    }
                }
            } else {
                zu5Var = zu5Var4;
                TL_iv.PageBlock pageBlock = vyVar4.d;
                if (pageBlock != null) {
                    int i10 = this.e;
                    this.n = i10;
                    int i11 = this.f;
                    this.r = i11;
                    yn9 yn9Var2 = this.d;
                    if (yn9Var2 != null) {
                        View view = yn9Var2.a;
                        if (view instanceof yw) {
                            this.r = i11 - an.M(8.0f);
                            if (bzVar == null || !bzVar.K) {
                                this.n -= an.M(18.0f);
                            }
                            i9 += an.M(18.0f);
                            i4 = 0 - an.M(8.0f);
                        } else {
                            if ((view instanceof sw) || (view instanceof nx) || (view instanceof sx) || (view instanceof ox)) {
                                if (bzVar == null || !bzVar.K) {
                                    this.n = i10 - an.M(18.0f);
                                }
                                M2 = an.M(18.0f);
                            } else if (o.I(pageBlock)) {
                                this.n = 0;
                                this.r = 0;
                                this.f = 0;
                                i4 = 0 - an.M(8.0f);
                                i9 = size2;
                            } else {
                                if (this.d.a instanceof rx) {
                                    this.n -= an.M(18.0f);
                                    M2 = an.M(36.0f);
                                }
                                i4 = 0;
                            }
                            i9 += M2;
                            i4 = 0;
                        }
                        this.d.a.measure(View.MeasureSpec.makeMeasureSpec(i9, TLObject.FLAG_30), 0);
                        if ((this.d.a instanceof yw) && (yxVar = this.x.i) != null && yxVar.d.getLineCount() > 0 && (yxVar2 = (ywVar = (yw) this.d.a).c) != null && yxVar2.d.getLineCount() > 0) {
                            this.h = this.x.i.d.getLineAscent(0) - ywVar.c.d.getLineAscent(0);
                        }
                        if (this.x.d instanceof TL_iv.pageBlockDetails) {
                            this.w = true;
                            this.r = 0;
                            i4 -= an.M(8.0f);
                        } else {
                            View view2 = this.d.a;
                            if (view2 instanceof xw) {
                                this.w = ((xw) view2).w;
                            } else if (view2 instanceof uw) {
                                this.w = ((uw) view2).s;
                            }
                        }
                        if (this.w && this.x.i != null) {
                            this.f = (this.d.a.getMeasuredHeight() - this.x.i.d.getHeight()) / 2;
                        }
                        i3 = this.d.a.getMeasuredHeight() + i4;
                    } else {
                        i3 = 0;
                    }
                    M = i3 + an.M(8.0f);
                    if (w50.g(1, this.x.c.a) == this.x) {
                    }
                    vy vyVar522 = this.x;
                    if (vyVar522.j == 0) {
                    }
                    yxVar3 = this.c;
                    if (yxVar3 != null) {
                    }
                    yn9Var = this.d;
                    if (yn9Var != null) {
                    }
                }
                M = 0;
                if (w50.g(1, this.x.c.a) == this.x) {
                }
                vy vyVar5222 = this.x;
                if (vyVar5222.j == 0) {
                }
                yxVar3 = this.c;
                if (yxVar3 != null) {
                }
                yn9Var = this.d;
                if (yn9Var != null) {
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

    public void setBlock(vy vyVar) {
        vy vyVar2 = this.x;
        bz bzVar = this.b;
        if (vyVar2 != vyVar) {
            this.x = vyVar;
            yn9 yn9Var = this.d;
            if (yn9Var != null) {
                removeView(yn9Var.a);
                this.d = null;
            }
            TL_iv.PageBlock pageBlock = this.x.d;
            if (pageBlock != null && bzVar != null) {
                int I = bz.I(pageBlock);
                this.s = I;
                pp9 x = bzVar.x(this, I);
                this.d = (yn9) x;
                addView(x.a);
            }
        }
        TL_iv.PageBlock pageBlock2 = this.x.d;
        if (pageBlock2 != null && bzVar != null) {
            bzVar.H(this.s, this.d, pageBlock2, 0, 0, false);
        }
        requestLayout();
    }
}
