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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zu extends View implements kub, zw {
    public final jo5 a;
    public final zx b;
    public xw c;
    public xw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public zu(Activity activity, jo5 jo5Var, zx zxVar) {
        super(activity);
        this.a = jo5Var;
        this.b = zxVar;
    }

    @Override // zw
    public int getBoundLeft() {
        int i;
        jo5 jo5Var = this.a;
        jo5Var.getClass();
        int M = am.M(18.0f);
        xw xwVar = this.c;
        if (xwVar != null) {
            i = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (xwVar.m() + xwVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            i = Math.min(i, (xwVar2.m() + xwVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return zr8.h(jo5Var, 18.0f, i);
    }

    @Override // zw
    public int getBoundRight() {
        int i;
        jo5 jo5Var = this.a;
        jo5Var.getClass();
        int M = am.M(18.0f);
        xw xwVar = this.c;
        if (xwVar != null) {
            i = Math.max(TLObject.FLAG_31, xwVar.n() + xwVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            i = Math.max(i, xwVar2.n() + xwVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return zr8.C(jo5Var, 18.0f, i);
    }

    @Override // zw
    public int getLastLineBoundRight() {
        xw xwVar = this.d;
        jo5 jo5Var = this.a;
        if (xwVar != null) {
            int o = xwVar.o() + xwVar.s;
            jo5Var.getClass();
            return am.M(18.0f) + o;
        }
        xw xwVar2 = this.c;
        if (xwVar2 == null) {
            return -1;
        }
        int o2 = xwVar2.o() + xwVar2.s;
        jo5Var.getClass();
        return am.M(18.0f) + o2;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return zr8.a(this);
    }

    @Override // kub
    public final void j(ArrayList arrayList) {
        xw xwVar = this.c;
        if (xwVar != null) {
            arrayList.add(xwVar);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            arrayList.add(xwVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.k(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw xwVar = this.c;
        if (xwVar != null) {
            xwVar.h(this);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null) {
            xwVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        xw xwVar = this.c;
        jo5 jo5Var = this.a;
        int i = 0;
        if (xwVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(jo5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(jo5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        zx zxVar = this.b;
        if (zxVar == null || !zxVar.H) {
            jo5Var.getClass();
            float M = am.M((this.n.level * 14) + 18);
            float M2 = am.M(6.0f);
            jo5Var.getClass();
            canvas.drawRect(M, M2, am.M((this.n.level * 14) + 20), getMeasuredHeight() - am.M(6.0f), o.s1);
        } else {
            canvas.drawRect(getMeasuredWidth() - am.M(20.0f), am.M(6.0f), am.M(2.0f) + r3, getMeasuredHeight() - am.M(6.0f), o.s1);
        }
        o.r(canvas, jo5Var, this.n, getMeasuredHeight());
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
        xw xwVar = this.c;
        zx zxVar = this.b;
        jo5 jo5Var = this.a;
        if (xwVar != null && (g2 = o.g(jo5Var, zxVar, xwVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        xw xwVar2 = this.d;
        if (xwVar2 != null && (g = o.g(jo5Var, zxVar, xwVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) jh6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        zu zuVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        jo5 jo5Var = this.a;
        jo5Var.getClass();
        this.h = am.M(8.0f);
        if (this.n != null) {
            int h = zr8.h(jo5Var, 50.0f, size);
            if (this.n.level > 0) {
                h -= am.M(r2 * 14);
            }
            int i4 = h;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            zuVar = this;
            xw m = o.m(this.a, zuVar, null, pageblockblockquote.text, i4, this.h, pageblockblockquote, this.b);
            zuVar.c = m;
            if (m != null) {
                jo5Var.getClass();
                i3 = zuVar.c.d.getHeight() + am.M(8.0f);
            } else {
                i3 = 0;
            }
            int i5 = zuVar.n.level;
            zx zxVar = zuVar.b;
            if (i5 > 0) {
                if (zxVar == null || !zxVar.H) {
                    zuVar.f = zr8.C(jo5Var, 32.0f, am.M(i5 * 14));
                } else {
                    zuVar.f = am.M((i5 * 14) + 14);
                }
            } else if (zxVar == null || !zxVar.H) {
                jo5Var.getClass();
                zuVar.f = am.M(32.0f);
            } else {
                zuVar.f = am.M(14.0f);
            }
            int C = zr8.C(jo5Var, 8.0f, i3);
            zuVar.e = C;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = zuVar.n;
            xw m2 = o.m(zuVar.a, zuVar, null, pageblockblockquote2.caption, i4, C, pageblockblockquote2, zuVar.b);
            zuVar.d = m2;
            if (m2 != null) {
                jo5Var.getClass();
                i3 += zuVar.d.d.getHeight() + am.M(8.0f);
            }
            if (i3 != 0) {
                i3 = zr8.C(jo5Var, 8.0f, i3);
            }
            xw xwVar = zuVar.c;
            if (xwVar != null) {
                xwVar.s = zuVar.f;
                xwVar.w = zuVar.h;
            }
            xw xwVar2 = zuVar.d;
            if (xwVar2 != null) {
                xwVar2.s = zuVar.f;
                xwVar2.w = zuVar.e;
            }
        } else {
            zuVar = this;
            i3 = 1;
        }
        zuVar.setMeasuredDimension(size, i3);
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
