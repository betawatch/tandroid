// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vu extends View implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public tw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public vu(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
    }

    @Override // vw
    public int getBoundLeft() {
        int i;
        gn5 gn5Var = this.a;
        gn5Var.getClass();
        int M = ul.M(18.0f);
        tw twVar = this.c;
        if (twVar != null) {
            i = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (twVar.m() + twVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            i = Math.min(i, (twVar2.m() + twVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return er8.h(gn5Var, 18.0f, i);
    }

    @Override // vw
    public int getBoundRight() {
        int i;
        gn5 gn5Var = this.a;
        gn5Var.getClass();
        int M = ul.M(18.0f);
        tw twVar = this.c;
        if (twVar != null) {
            i = Math.max(TLObject.FLAG_31, twVar.n() + twVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            i = Math.max(i, twVar2.n() + twVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return er8.C(gn5Var, 18.0f, i);
    }

    @Override // vw
    public int getLastLineBoundRight() {
        tw twVar = this.d;
        gn5 gn5Var = this.a;
        if (twVar != null) {
            int o = twVar.o() + twVar.s;
            gn5Var.getClass();
            return ul.M(18.0f) + o;
        }
        tw twVar2 = this.c;
        if (twVar2 == null) {
            return -1;
        }
        int o2 = twVar2.o() + twVar2.s;
        gn5Var.getClass();
        return ul.M(18.0f) + o2;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return er8.a(this);
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            arrayList.add(twVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        tw twVar = this.c;
        gn5 gn5Var = this.a;
        int i = 0;
        if (twVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(gn5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(gn5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        vx vxVar = this.b;
        if (vxVar == null || !vxVar.H) {
            gn5Var.getClass();
            float M = ul.M((this.n.level * 14) + 18);
            float M2 = ul.M(6.0f);
            gn5Var.getClass();
            canvas.drawRect(M, M2, ul.M((this.n.level * 14) + 20), getMeasuredHeight() - ul.M(6.0f), o.s1);
        } else {
            canvas.drawRect(getMeasuredWidth() - ul.M(20.0f), ul.M(6.0f), ul.M(2.0f) + r3, getMeasuredHeight() - ul.M(6.0f), o.s1);
        }
        o.r(canvas, gn5Var, this.n, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        CharSequence g2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        tw twVar = this.c;
        vx vxVar = this.b;
        gn5 gn5Var = this.a;
        if (twVar != null && (g2 = o.g(gn5Var, vxVar, twVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        tw twVar2 = this.d;
        if (twVar2 != null && (g = o.g(gn5Var, vxVar, twVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) fg6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        vu vuVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        gn5 gn5Var = this.a;
        gn5Var.getClass();
        this.h = ul.M(8.0f);
        if (this.n != null) {
            int h = er8.h(gn5Var, 50.0f, size);
            if (this.n.level > 0) {
                h -= ul.M(r2 * 14);
            }
            int i4 = h;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            vuVar = this;
            tw m = o.m(this.a, vuVar, null, pageblockblockquote.text, i4, this.h, pageblockblockquote, this.b);
            vuVar.c = m;
            if (m != null) {
                gn5Var.getClass();
                i3 = vuVar.c.d.getHeight() + ul.M(8.0f);
            } else {
                i3 = 0;
            }
            int i5 = vuVar.n.level;
            vx vxVar = vuVar.b;
            if (i5 > 0) {
                if (vxVar == null || !vxVar.H) {
                    vuVar.f = er8.C(gn5Var, 32.0f, ul.M(i5 * 14));
                } else {
                    vuVar.f = ul.M((i5 * 14) + 14);
                }
            } else if (vxVar == null || !vxVar.H) {
                gn5Var.getClass();
                vuVar.f = ul.M(32.0f);
            } else {
                vuVar.f = ul.M(14.0f);
            }
            int C = er8.C(gn5Var, 8.0f, i3);
            vuVar.e = C;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = vuVar.n;
            tw m2 = o.m(vuVar.a, vuVar, null, pageblockblockquote2.caption, i4, C, pageblockblockquote2, vuVar.b);
            vuVar.d = m2;
            if (m2 != null) {
                gn5Var.getClass();
                i3 += vuVar.d.d.getHeight() + ul.M(8.0f);
            }
            if (i3 != 0) {
                i3 = er8.C(gn5Var, 8.0f, i3);
            }
            tw twVar = vuVar.c;
            if (twVar != null) {
                twVar.s = vuVar.f;
                twVar.w = vuVar.h;
            }
            tw twVar2 = vuVar.d;
            if (twVar2 != null) {
                twVar2.s = vuVar.f;
                twVar2.w = vuVar.e;
            }
        } else {
            vuVar = this;
            i3 = 1;
        }
        vuVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.f, this.h)) {
            return true;
        }
        return o.i(this.a, this.b, motionEvent, this, this.d, this.f, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockBlockquote pageblockblockquote) {
        this.n = pageblockblockquote;
        requestLayout();
    }
}
