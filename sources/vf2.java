// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vf2 extends FrameLayout {
    public final int[] E;
    public final kw1 a;
    public uf2 b;
    public List c;
    public boolean d;
    public pa7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public vf2(kw1 kw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = kw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        kw1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new tf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new eq1(this, (byte) 13));
        duration.addListener(new l91((Object) this, (byte) 25));
        duration.start();
    }

    public final pa7 b() {
        ka7 T6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (!this.d || this.c.isEmpty()) {
            return null;
        }
        int i = 0;
        pa7 pa7Var = (pa7) this.c.get(0);
        if (pa7Var.d1() != 0 && (T6 = this.a.T6(pa7Var.d1())) != null) {
            ArrayList arrayList2 = T6.d;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                pa7 pa7Var2 = (pa7) obj;
                TLRPC.Message message = pa7Var2.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                    return pa7Var2;
                }
            }
        }
        return pa7Var;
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
            bm.f3(new tf2(this, b));
        }
        kw1 kw1Var = this.a;
        hs1 hs1Var = kw1Var.A0;
        int[] iArr = this.E;
        hs1Var.getLocationInWindow(iArr);
        byte b2 = 1;
        float f4 = iArr[1];
        getLocationInWindow(iArr);
        float f5 = (f4 - iArr[1]) - kw1Var.ma;
        for (int i = 0; i < hs1Var.getChildCount(); i++) {
            View childAt = hs1Var.getChildAt(i);
            if (childAt instanceof vd2) {
                vd2 vd2Var = (vd2) childAt;
                pa7 messageObject = vd2Var.getMessageObject();
                if (messageObject.f1() == this.e.f1()) {
                    boolean P3 = messageObject.P3();
                    uf2 uf2Var = this.b;
                    if (uf2Var != null) {
                        uf2Var.setMirrorX(P3);
                        uf2 uf2Var2 = this.b;
                        int M = bm.M(4.0f);
                        boolean z4 = kh6.a0;
                        byte b3 = this.h;
                        int i2 = M + ((z4 || P3) ? (byte) 0 : b3);
                        float f6 = this.f;
                        int M2 = bm.M(f6);
                        int M3 = bm.M(4.0f);
                        if (!kh6.a0 && !P3) {
                            b3 = 0;
                        }
                        uf2Var2.setPadding(i2, M2, M3 + b3, bm.M(f6));
                    }
                    int height2 = getHeight() != 0 ? getHeight() : hs1Var.getHeight();
                    if (vd2Var.getCurrentMessagesGroup() != null) {
                        ja7 ja7Var = vd2Var.getCurrentMessagesGroup().m;
                        height = ja7Var.d - ja7Var.b;
                    } else {
                        height = vd2Var.getHeight();
                    }
                    float y = (vd2Var.getY() + f5) - bm.M(74.0f);
                    float M4 = bm.M(14.0f);
                    float M5 = height2 - bm.M(218.0f);
                    ss1 ss1Var = kw1Var.m2;
                    if (ss1Var != null && ss1Var.getVisibility() == 0) {
                        M4 += ss1Var.getHeight();
                    }
                    float f7 = height;
                    if (y <= M4 - (f7 / 2.0f) || y >= M5) {
                        if (y < (M4 - f7) - bm.M(92.0f) || y > M5) {
                            z2 = false;
                        } else {
                            this.s = bm.M(56.0f) + height;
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
                    float interpolation = (t63.f.getInterpolation(this.n) * this.s) + y;
                    uf2 uf2Var3 = this.b;
                    if (uf2Var3 != null) {
                        if (z2 != uf2Var3.O) {
                            uf2Var3.setFlippedVertically(z2);
                            bm.f3(new tf2(this, b));
                        }
                        if (z3 != this.b.isEnabled()) {
                            this.b.setEnabled(z3);
                            this.b.invalidate();
                            if (z3) {
                                this.b.setVisibility(0);
                                if (!this.y) {
                                    this.y = true;
                                    this.b.m(this.e, kw1Var.s8, true);
                                }
                            }
                        }
                        this.b.setTranslationY(r2f.a(interpolation, M4, M5));
                        this.b.setTranslationX(vd2Var.T1(true));
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                        int d = k10.d(32.0f, vd2Var.getBackgroundDrawableLeft(), 0);
                        int d2 = k10.d(32.0f, vd2Var.getWidth() - vd2Var.getBackgroundDrawableRight(), (int) vd2Var.T1(true));
                        int M6 = bm.M(40.0f) << 3;
                        if ((getWidth() - d2) - d < M6) {
                            if (P3) {
                                d = Math.min(d, getWidth() - M6);
                                d2 = 0;
                            } else {
                                d2 = Math.min(d2, getWidth() - M6);
                                d = 0;
                            }
                        }
                        int i3 = P3 ? 5 : 3;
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
        uf2 uf2Var4 = this.b;
        if (uf2Var4 == null || !uf2Var4.isEnabled()) {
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
    public void setSelectedMessages(List<pa7> list) {
        TLRPC.ChatFull chatFull;
        TLRPC.Message message;
        this.c = list;
        kw1 kw1Var = this.a;
        int i = kw1Var.g4;
        boolean z = true;
        if (i != 1 && i != 5 && i != 6 && !kw1Var.b8() && !kw1Var.z() && (((chatFull = kw1Var.s8) == null || !(chatFull.available_reactions instanceof TLRPC.TL_chatReactionsNone)) && !list.isEmpty())) {
            long j = 0;
            boolean z2 = false;
            for (pa7 pa7Var : list) {
                if ((pa7Var != null && (message = pa7Var.k) != null && message.rich_message != null) || (pa7Var != null && !pa7Var.n5() && ((pa7.S3(pa7Var.k) && pa7.o1(pa7Var.k).webpage == null) || (pa7Var.F0() != null && (pa7.K4(pa7Var.F0()) || pa7.t3(pa7Var.F0(), false)))))) {
                    if (!z2) {
                        j = pa7Var.d1();
                        z2 = true;
                    } else if (j == pa7Var.d1() && j != 0) {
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
