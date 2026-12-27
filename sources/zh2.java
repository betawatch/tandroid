// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zh2 extends FrameLayout {
    public final int[] H;
    public final qx1 a;
    public yh2 b;
    public List c;
    public boolean d;
    public hh7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public zh2(qx1 qx1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = qx1Var;
        setClipToPadding(false);
        setClipChildren(false);
        qx1Var.E0.l(new x(this, (byte) 27));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new xh2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new uu1(this, (byte) 13));
        duration.addListener(new k01(this, (byte) 28));
        duration.start();
    }

    public final hh7 b() {
        ch7 d7;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        hh7 hh7Var = (hh7) this.c.get(0);
        if (hh7Var.g1() != 0 && (d7 = this.a.d7(hh7Var.g1())) != null) {
            ArrayList arrayList2 = d7.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hh7 hh7Var2 = (hh7) obj;
                TLRPC.Message message = hh7Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return hh7Var2;
                }
            }
        }
        return hh7Var;
    }

    public final void c(boolean z) {
        int height;
        boolean z2;
        boolean z3;
        if (!this.d || this.e == null || this.b == null) {
            return;
        }
        long min = Math.min(16L, System.currentTimeMillis() - this.w);
        this.w = System.currentTimeMillis();
        float f = this.n;
        float f2 = this.r;
        byte b = 0;
        if (f != f2) {
            float f3 = min / 220.0f;
            if (f2 > f) {
                this.n = Math.min(f + f3, f2);
            } else if (f2 < f) {
                this.n = Math.max(f - f3, f2);
            }
            an.h3(new xh2(this, b));
        }
        qx1 qx1Var = this.a;
        ot1 ot1Var = qx1Var.E0;
        int[] iArr = this.H;
        ot1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - qx1Var.wa;
        for (int i = 0; i < ot1Var.getChildCount(); i++) {
            View childAt = ot1Var.getChildAt(i);
            if (childAt instanceof vf2) {
                vf2 vf2Var = (vf2) childAt;
                hh7 messageObject = vf2Var.getMessageObject();
                if (messageObject.i1() == this.e.i1()) {
                    boolean a4 = messageObject.a4();
                    yh2 yh2Var = this.b;
                    if (yh2Var != null) {
                        yh2Var.setMirrorX(a4);
                        yh2 yh2Var2 = this.b;
                        int M = an.M(4.0f);
                        boolean z4 = oo6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || a4) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = an.M(f6);
                        int M3 = an.M(4.0f);
                        if (!oo6.a0 && !a4) {
                            b3 = 0;
                        }
                        yh2Var2.setPadding(i2, M2, M3 + b3, an.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : ot1Var.getHeight();
                    if (vf2Var.getCurrentMessagesGroup() != null) {
                        bh7 bh7Var = vf2Var.getCurrentMessagesGroup().m;
                        height = bh7Var.d - bh7Var.b;
                    } else {
                        height = vf2Var.getHeight();
                    }
                    float y = (vf2Var.getY() + f5) - an.M(74.0f);
                    float M4 = an.M(14.0f);
                    float M5 = height2 - an.M(218.0f);
                    xt1 xt1Var = qx1Var.q2;
                    if (xt1Var != null && xt1Var.getVisibility() == 0) {
                        M4 += xt1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - an.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = an.M(56.0f) + height;
                            this.r = 1.0f;
                            z2 = true;
                        }
                        z3 = z2;
                    } else {
                        this.r = 0.0f;
                        z3 = true;
                        z2 = false;
                    }
                    if (!z) {
                        this.n = this.r;
                    }
                    float interpolation = (c93.f.getInterpolation(this.n) * this.s) + y;
                    yh2 yh2Var3 = this.b;
                    if (yh2Var3 != null) {
                        if (z2 != yh2Var3.R) {
                            yh2Var3.setFlippedVertically(z2);
                            an.h3(new xh2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, qx1Var.y8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(lzg.a(interpolation, M4, M5));
                        this.b.setTranslationX(vf2Var.Y1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = w50.d(32.0f, vf2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = w50.d(32.0f, vf2Var.getWidth() - vf2Var.getBackgroundDrawableRight(), (int) vf2Var.Y1(true));
                        int M6 = an.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (a4) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = a4 ? 5 : 3;
                        if (i3 != layoutParams.gravity) {
                            layoutParams.gravity = i3;
                            b = 1;
                        }
                        if (d != layoutParams.leftMargin) {
                            layoutParams.leftMargin = d;
                            b = 1;
                        }
                        if (d2 != layoutParams.rightMargin) {
                            layoutParams.rightMargin = d2;
                        } else {
                            b2 = b;
                        }
                        if (b2 != 0) {
                            this.b.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        yh2 yh2Var4 = this.b;
        if (yh2Var4 == null || !yh2Var4.isEnabled()) {
            return;
        }
        this.b.setEnabled(false);
    }

    public final boolean d() {
        return this.d && !this.x;
    }

    public void setHiddenByScroll(boolean z) {
        this.x = z;
        if (z) {
            a(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSelectedMessages(List<hh7> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        qx1 qx1Var = this.a;
        int i = qx1Var.k4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !qx1Var.m8() && !qx1Var.B() && (((chatFull = qx1Var.y8) == null || !(chatFull.available_reactions instanceof z0c)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (hh7 hh7Var : list) {
                if ((hh7Var != null && (message = hh7Var.k) != null && message.rich_message != null) || (hh7Var != null && !hh7Var.A5() && ((hh7.d4(hh7Var.k) && hh7.r1(hh7Var.k).webpage == null) || (hh7Var.I0() != null && (hh7.W4(hh7Var.I0()) || hh7.E3(hh7Var.I0(), false)))))) {
                    if (!z2) {
                        j = hh7Var.g1();
                        z2 = true;
                    } else if (j == hh7Var.g1() && j != 0) {
                    }
                }
            }
            if (z == this.d) {
                this.d = z;
                this.x = false;
                a(z);
                return;
            } else {
                if (z) {
                    this.e = b();
                    return;
                }
                return;
            }
        }
        z = false;
        if (z == this.d) {
        }
    }
}
