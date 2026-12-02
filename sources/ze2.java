// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ze2 extends FrameLayout {
    public final int[] E;
    public final ov1 a;
    public ye2 b;
    public List c;
    public boolean d;
    public z77 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public ze2(ov1 ov1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = ov1Var;
        setClipToPadding(false);
        setClipChildren(false);
        ov1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new xe2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new ts1(this, (byte) 12));
        duration.addListener(new n81((Object) this, (byte) 25));
        duration.start();
    }

    public final z77 b() {
        u77 T6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        z77 z77Var = (z77) this.c.get(0);
        if (z77Var.c1() != 0 && (T6 = this.a.T6(z77Var.c1())) != null) {
            ArrayList arrayList2 = T6.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                z77 z77Var2 = (z77) obj;
                TLRPC.Message message = z77Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return z77Var2;
                }
            }
        }
        return z77Var;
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
            gl.d3(new xe2(this, b));
        }
        ov1 ov1Var = this.a;
        jr1 jr1Var = ov1Var.A0;
        int[] iArr = this.E;
        jr1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - ov1Var.ma;
        for (int i = 0; i < jr1Var.getChildCount(); i++) {
            View childAt = jr1Var.getChildAt(i);
            if (childAt instanceof yc2) {
                yc2 yc2Var = (yc2) childAt;
                z77 messageObject = yc2Var.getMessageObject();
                if (messageObject.e1() == this.e.e1()) {
                    boolean O3 = messageObject.O3();
                    ye2 ye2Var = this.b;
                    if (ye2Var != null) {
                        ye2Var.setMirrorX(O3);
                        ye2 ye2Var2 = this.b;
                        int M = gl.M(4.0f);
                        boolean z4 = ue6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || O3) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = gl.M(f6);
                        int M3 = gl.M(4.0f);
                        if (!ue6.a0 && !O3) {
                            b3 = 0;
                        }
                        ye2Var2.setPadding(i2, M2, M3 + b3, gl.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : jr1Var.getHeight();
                    if (yc2Var.getCurrentMessagesGroup() != null) {
                        t77 t77Var = yc2Var.getCurrentMessagesGroup().m;
                        height = t77Var.d - t77Var.b;
                    } else {
                        height = yc2Var.getHeight();
                    }
                    float y = (yc2Var.getY() + f5) - gl.M(74.0f);
                    float M4 = gl.M(14.0f);
                    float M5 = height2 - gl.M(218.0f);
                    ur1 ur1Var = ov1Var.m2;
                    if (ur1Var != null && ur1Var.getVisibility() == 0) {
                        M4 += ur1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - gl.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = gl.M(56.0f) + height;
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
                    float interpolation = (q53.f.getInterpolation(this.n) * this.s) + y;
                    ye2 ye2Var3 = this.b;
                    if (ye2Var3 != null) {
                        if (z2 != ye2Var3.O) {
                            ye2Var3.setFlippedVertically(z2);
                            gl.d3(new xe2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, ov1Var.s8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(bze.a(interpolation, M4, M5));
                        this.b.setTranslationX(yc2Var.U1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = m00.d(32.0f, yc2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = m00.d(32.0f, yc2Var.getWidth() - yc2Var.getBackgroundDrawableRight(), (int) yc2Var.U1(true));
                        int M6 = gl.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (O3) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = O3 ? 5 : 3;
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
        ye2 ye2Var4 = this.b;
        if (ye2Var4 == null || !ye2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<z77> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        ov1 ov1Var = this.a;
        int i = ov1Var.g4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !ov1Var.b8() && !ov1Var.y() && (((chatFull = ov1Var.s8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (z77 z77Var : list) {
                if ((z77Var != null && (message = z77Var.k) != null && message.rich_message != null) || (z77Var != null && !z77Var.l5() && ((z77.R3(z77Var.k) && z77.n1(z77Var.k).webpage == null) || (z77Var.F0() != null && (z77.J4(z77Var.F0()) || z77.s3(z77Var.F0(), false)))))) {
                    if (!z2) {
                        j = z77Var.c1();
                        z2 = true;
                    } else if (j == z77Var.c1() && j != 0) {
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
