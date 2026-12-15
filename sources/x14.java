// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class x14 extends z3a {
    public static final int[] e0 = {R.drawable.msg_emoji_smiles, R.drawable.msg_emoji_cat, R.drawable.msg_emoji_food, R.drawable.msg_emoji_activities, R.drawable.msg_emoji_travel, R.drawable.msg_emoji_objects, R.drawable.msg_emoji_other, R.drawable.msg_emoji_flags};
    public static final int[] f0 = {R.raw.msg_emoji_smiles, R.raw.msg_emoji_cat, R.raw.msg_emoji_food, R.raw.msg_emoji_activities, R.raw.msg_emoji_travel, R.raw.msg_emoji_objects, R.raw.msg_emoji_other, R.raw.msg_emoji_flags};
    public final u14 E;
    public final u14 F;
    public final w14 G;
    public final HashMap H;
    public final int I;
    public ValueAnimator J;
    public float K;
    public float L;
    public int M;
    public int N;
    public boolean O;
    public final boolean P;
    public final int Q;
    public final Runnable R;
    public int S;
    public final int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public float d0;
    public final boolean h;
    public boolean n;
    public gn r;
    public final yxb s;
    public final boolean w;
    public final u14 x;
    public final u14 y;

    public x14(Context context, yxb yxbVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        this.h = !dlc.h(dlc.t0).p();
        this.n = true;
        this.H = new HashMap();
        this.K = 0.0f;
        this.L = 0.0f;
        this.M = 0;
        this.N = 0;
        this.O = true;
        this.S = 6;
        this.U = true;
        this.V = true;
        this.W = true;
        this.a0 = true;
        this.b0 = false;
        this.c0 = true;
        this.d0 = 11.0f;
        this.w = z4;
        this.s = yxbVar;
        this.R = runnable;
        this.T = i;
        this.Q = i2;
        this.P = z5;
        q14 q14Var = new q14(this, context, z4, z5);
        this.b = q14Var;
        q14Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            u14 u14Var = new u14(this, context, R.drawable.msg_emoji_stickers, false);
            this.x = u14Var;
            linearLayout.addView(u14Var);
            u14Var.setContentDescription(hi6.M0(2131754751, null));
        }
        int i3 = i == 6 ? R.drawable.emoji_love : i == 3 ? R.drawable.msg_emoji_smiles : R.drawable.msg_emoji_recent;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            u14 u14Var2 = new u14(this, context, i3, false);
            this.y = u14Var2;
            linearLayout2.addView(u14Var2);
            u14Var2.setContentDescription(hi6.M0(2131746003, null));
            u14Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            u14 u14Var3 = new u14(this, context, R.drawable.msg_emoji_gem, false);
            this.E = u14Var3;
            linearLayout3.addView(u14Var3);
            u14Var3.setContentDescription(hi6.M0(2131751134, null));
            u14Var3.setAlpha(0.0f);
            u14Var3.a = 98352451L;
        }
        if (!z4) {
            int i4 = 0;
            while (i4 < 8) {
                u14 u14Var4 = new u14(this, context, e0[i4], i4 == 0);
                u14Var4.setContentDescription(f(i4));
                this.b.addView(u14Var4);
                i4++;
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            w14 w14Var = new w14(this, context);
            this.G = w14Var;
            linearLayout4.addView(w14Var);
            w14Var.h = 3552126;
        }
        this.I = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            u14 u14Var5 = new u14(this, context, R.drawable.smiles_tab_settings, true);
            this.F = u14Var5;
            linearLayout5.addView(u14Var5);
            u14Var5.setContentDescription(hi6.M0(2131745129, null));
            u14Var5.a = 1434631203L;
            u14Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return hi6.M0(2131751154, null);
            case 1:
                return hi6.M0(2131751153, null);
            case 2:
                return hi6.M0(2131751152, null);
            case 3:
                return hi6.M0(2131751151, null);
            case 4:
                return hi6.M0(2131751150, null);
            case 5:
                return hi6.M0(2131751149, null);
            case 6:
                return hi6.M0(2131751148, null);
            case 7:
                return hi6.M0(2131751147, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(c44 c44Var) {
        return c44Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return cyb.l0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        int i2;
        boolean z2 = z && !this.c0;
        u14 u14Var = this.x;
        if (u14Var != null) {
            i++;
        }
        if (!this.W || u14Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.M;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof w14) {
                w14 w14Var = (w14) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < w14Var.b.getChildCount()) {
                    View childAt2 = w14Var.b.getChildAt(i6);
                    if (childAt2 instanceof u14) {
                        ((u14) childAt2).g(i == i7, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof u14) {
                    ((u14) childAt).g(i == i5, z2);
                }
                i2 = i5;
            }
            if (i >= i5 && i <= i2) {
                this.M = i4;
            }
            i4++;
            i5 = i2 + 1;
        }
        int i8 = this.M;
        w14 w14Var2 = this.G;
        if (i3 != i8) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = this.K;
            float f2 = this.M;
            byte b = 2;
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.J = ofFloat;
                ofFloat.addUpdateListener(new nz1(this, f, f2, b));
                this.J.setDuration(350L);
                this.J.setInterpolator(f73.h);
                this.J.start();
            } else {
                this.L = 1.0f;
                this.K = bm.U1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (w14Var2 != null) {
                boolean z3 = this.M == 1 || this.h;
                if (z3 != w14Var2.n) {
                    w14Var2.n = z3;
                    if (!z3) {
                        w14Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = w14Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(w14Var2.r, z3 ? 1.0f : 0.0f);
                        w14Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new h02(w14Var2, (byte) 25));
                        w14Var2.c.setDuration(475L);
                        w14Var2.c.setInterpolator(f73.h);
                        w14Var2.c.start();
                    } else {
                        w14Var2.r = z3 ? 1.0f : 0.0f;
                        w14Var2.invalidate();
                        w14Var2.requestLayout();
                        w14Var2.c();
                        w14Var2.s.b.invalidate();
                    }
                }
            }
            View childAt3 = this.b.getChildAt(this.M);
            if (this.M >= 2) {
                b(childAt3.getLeft(), childAt3.getRight());
            } else {
                a(0);
            }
        }
        if (this.N != i) {
            if (w14Var2 != null && this.M == 1 && i >= 1 && i <= w14Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                w14Var2.b(bm.M(i9 - 6), bm.M(i9 + 24));
            }
            this.N = i;
        }
    }

    public final int k() {
        boolean z = this.P;
        yxb yxbVar = this.s;
        if (z) {
            return hp2.o(cyb.u0(cyb.Fl, yxbVar), 12);
        }
        int i = this.T;
        return (i == 5 || i == 7) ? cyb.p1(0.09f, this.Q) : cyb.p1(0.18f, cyb.u0(cyb.yf, yxbVar));
    }

    public final void l(boolean z) {
        u14 u14Var = this.E;
        if (u14Var != null) {
            boolean z2 = this.a0;
            if (z2 || this.b0 != z) {
                this.b0 = z;
                if (z2) {
                    u14Var.setVisibility(z ? 0 : 8);
                    u14Var.setAlpha(z ? 1.0f : 0.0f);
                } else {
                    u14Var.setVisibility(0);
                    u14Var.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).setInterpolator(f73.h).withEndAction(new clc((byte) 16, this, z)).start();
                }
                this.b.requestLayout();
                this.a0 = false;
            }
        }
    }

    public final void m(boolean z) {
        u14 u14Var = this.y;
        if (u14Var == null) {
            return;
        }
        if (z) {
            u14Var.setBackground(new em3(k()));
        } else {
            u14Var.setBackground(null);
        }
    }

    public final void n(boolean z) {
        this.n = z;
        this.b.invalidate();
    }

    public final void o() {
        final byte b = 0;
        int i = 0;
        final int i2 = 0;
        while (i < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i);
            final byte b2 = 1;
            if (childAt instanceof w14) {
                w14 w14Var = (w14) childAt;
                int i3 = 0;
                while (i3 < w14Var.b.getChildCount()) {
                    w14Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) { // from class: p14
                        public final /* synthetic */ x14 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            int i4 = i2;
                            x14 x14Var = this.b;
                            switch (b3) {
                                case 0:
                                    x14Var.h(i4);
                                    break;
                                default:
                                    x14Var.h(i4);
                                    break;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) { // from class: p14
                    public final /* synthetic */ x14 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        int i4 = i2;
                        x14 x14Var = this.b;
                        switch (b3) {
                            case 0:
                                x14Var.h(i4);
                                break;
                            default:
                                x14Var.h(i4);
                                break;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        u14 u14Var = this.F;
        if (u14Var != null) {
            u14Var.setOnClickListener(new vh3(this, (byte) 7));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(bm.M(this.d0), 0, bm.M(11.0f), 0);
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(ArrayList arrayList) {
        int i;
        int i2;
        u14 u14Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        if (this.w) {
            if (!this.c0 || py6.d0(dlc.t0).X[5]) {
                this.c0 = false;
                if (arrayList == null) {
                    return;
                }
                int childCount = this.b.getChildCount();
                int i3 = this.I;
                int i4 = childCount - i3;
                u14 u14Var2 = this.F;
                int i5 = i4 - (u14Var2 != null ? 1 : 0);
                if (i5 == 0 && arrayList.size() > 0) {
                    arrayList.size();
                }
                arrayList.size();
                e();
                boolean z3 = dlc.h(dlc.t0).p() || d();
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (i6 < Math.max(arrayList.size(), i5)) {
                    u14 u14Var3 = i6 < i5 ? (u14) this.b.getChildAt(i6 + i3) : null;
                    c44 c44Var = i6 < arrayList.size() ? (c44) arrayList.get(i6) : null;
                    if (c44Var == null) {
                        if (u14Var3 != null) {
                            this.b.removeView(u14Var3);
                        }
                    } else if (c44Var.j == 0) {
                        boolean z4 = c44Var.e;
                        Long l = c44Var.a;
                        if (l != null) {
                            if (u14Var3 == null) {
                                i = i5;
                                u14Var3 = new u14(this, getContext(), c44Var.a.longValue());
                                i(u14Var3);
                                this.b.addView(u14Var3, i3 + i6);
                            } else {
                                i = i5;
                                u14Var3.setAnimatedEmojiDocumentId(l.longValue());
                            }
                            i2 = i3;
                            u14Var = u14Var2;
                            z = z3;
                            z2 = true;
                        } else {
                            i = i5;
                            TLRPC.StickerSet stickerSet = c44Var.b;
                            ArrayList arrayList3 = c44Var.c;
                            if (stickerSet == null) {
                                i2 = i3;
                                u14Var = u14Var2;
                                z = z3;
                            } else {
                                if (arrayList3 != null) {
                                    int i7 = 0;
                                    while (i7 < arrayList3.size()) {
                                        document = (TLRPC.Document) arrayList3.get(i7);
                                        z = z3;
                                        i2 = i3;
                                        u14Var = u14Var2;
                                        if (document.id == stickerSet.thumb_document_id) {
                                            z2 = true;
                                            break;
                                        }
                                        i7++;
                                        z3 = z;
                                        i3 = i2;
                                        u14Var2 = u14Var;
                                    }
                                }
                                i2 = i3;
                                u14Var = u14Var2;
                                z = z3;
                                if (arrayList3 != null) {
                                    z2 = true;
                                    if (arrayList3.size() >= 1) {
                                        document = (TLRPC.Document) arrayList3.get(0);
                                        if (u14Var3 == null) {
                                            u14 u14Var4 = new u14(this, getContext(), document);
                                            i(u14Var4);
                                            this.b.addView(u14Var4, i2 + i6);
                                            u14Var3 = u14Var4;
                                        } else {
                                            u14Var3.setAnimatedEmojiDocument(document);
                                        }
                                        if (document == null) {
                                            u14Var3.setStickerThumb(c44Var);
                                        }
                                    }
                                    document = null;
                                    if (u14Var3 == null) {
                                    }
                                    if (document == null) {
                                    }
                                }
                            }
                            z2 = true;
                            document = null;
                            if (u14Var3 == null) {
                            }
                            if (document == null) {
                            }
                        }
                        u14Var3.a = c44Var.i ? 439488310L : null;
                        u14Var3.g(this.M == i6 ? z2 : false, false);
                        int i8 = this.T;
                        if (i8 == 4) {
                            u14Var3.a((z || z4) ? null : Boolean.TRUE);
                        } else if (i8 == 6 || i8 == 5 || i8 == 7) {
                            u14Var3.a(null);
                        } else if (!z && !z4) {
                            u14Var3.a(Boolean.TRUE);
                        } else if (g(c44Var)) {
                            u14Var3.a(null);
                        } else {
                            u14Var3.a(Boolean.FALSE);
                        }
                        i6++;
                        i5 = i;
                        z3 = z;
                        i3 = i2;
                        u14Var2 = u14Var;
                    } else if (u14Var3 == null) {
                        u14 u14Var5 = new u14(this, getContext(), c44Var.j, false);
                        i(u14Var5);
                        this.b.addView(u14Var5, i3 + i6);
                    } else {
                        u14Var3.setDrawable(getResources().getDrawable(c44Var.j).mutate());
                        u14Var3.d();
                        u14Var3.a(null);
                    }
                    i = i5;
                    i2 = i3;
                    u14Var = u14Var2;
                    z = z3;
                    i6++;
                    i5 = i;
                    z3 = z;
                    i3 = i2;
                    u14Var2 = u14Var;
                }
                u14 u14Var6 = u14Var2;
                if (u14Var6 != null) {
                    u14Var6.bringToFront();
                    if (u14Var6.getAlpha() < 1.0f) {
                        u14Var6.animate().alpha(1.0f).setDuration(ap5.d() ? 0L : 200L).setInterpolator(f73.f).start();
                    }
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    ((u14) arrayList2.get(i9)).getClass();
                    ((u14) arrayList2.get(i9)).c();
                }
                o();
            }
        }
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.S = i;
    }

    public void setPaddingLeft(float f) {
        this.d0 = f;
    }

    public void e() {
    }

    public void i(u14 u14Var) {
    }
}
