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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class x04 extends dz9 {
    public static final int[] h0 = {R.drawable.msg_emoji_smiles, R.drawable.msg_emoji_cat, R.drawable.msg_emoji_food, R.drawable.msg_emoji_activities, R.drawable.msg_emoji_travel, R.drawable.msg_emoji_objects, R.drawable.msg_emoji_other, R.drawable.msg_emoji_flags};
    public static final int[] i0 = {R.raw.msg_emoji_smiles, R.raw.msg_emoji_cat, R.raw.msg_emoji_food, R.raw.msg_emoji_activities, R.raw.msg_emoji_travel, R.raw.msg_emoji_objects, R.raw.msg_emoji_other, R.raw.msg_emoji_flags};
    public final u04 H;
    public final u04 I;
    public final w04 J;
    public final HashMap K;
    public final int L;
    public ValueAnimator M;
    public float N;
    public float O;
    public int P;
    public int Q;
    public boolean R;
    public final boolean S;
    public final int T;
    public final Runnable U;
    public int V;
    public final int W;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public float g0;
    public final boolean h;
    public boolean n;
    public un r;
    public final wue s;
    public final boolean w;
    public final u04 x;
    public final u04 y;

    public x04(Context context, wue wueVar, boolean z, boolean z2, boolean z3, boolean z4, int i, Runnable runnable, int i2, boolean z5) {
        super(context);
        this.h = !zhf.h(zhf.w0).p();
        this.n = true;
        this.K = new HashMap();
        this.N = 0.0f;
        this.O = 0.0f;
        this.P = 0;
        this.Q = 0;
        this.R = true;
        this.V = 6;
        this.a0 = true;
        this.b0 = true;
        this.c0 = true;
        this.d0 = true;
        this.e0 = false;
        this.f0 = true;
        this.g0 = 11.0f;
        this.w = z4;
        this.s = wueVar;
        this.U = runnable;
        this.W = i;
        this.T = i2;
        this.S = z5;
        q04 q04Var = new q04(this, context, z4, z5);
        this.b = q04Var;
        q04Var.setClipToPadding(false);
        this.b.setOrientation(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        addView(this.b);
        if (i == 4) {
            LinearLayout linearLayout = this.b;
            u04 u04Var = new u04(this, context, R.drawable.msg_emoji_stickers, false);
            this.x = u04Var;
            linearLayout.addView(u04Var);
            u04Var.setContentDescription(rf6.M0(2131754751, null));
        }
        int i3 = i == 6 ? R.drawable.emoji_love : i == 3 ? R.drawable.msg_emoji_smiles : R.drawable.msg_emoji_recent;
        if (z) {
            LinearLayout linearLayout2 = this.b;
            u04 u04Var2 = new u04(this, context, i3, false);
            this.y = u04Var2;
            linearLayout2.addView(u04Var2);
            u04Var2.setContentDescription(rf6.M0(2131745892, null));
            u04Var2.a = -934918565L;
        }
        if (z2) {
            LinearLayout linearLayout3 = this.b;
            u04 u04Var3 = new u04(this, context, R.drawable.msg_emoji_gem, false);
            this.H = u04Var3;
            linearLayout3.addView(u04Var3);
            u04Var3.setContentDescription(rf6.M0(2131751098, null));
            u04Var3.setAlpha(0.0f);
            u04Var3.a = 98352451L;
        }
        if (!z4) {
            int i4 = 0;
            while (i4 < 8) {
                u04 u04Var4 = new u04(this, context, h0[i4], i4 == 0);
                u04Var4.setContentDescription(f(i4));
                this.b.addView(u04Var4);
                i4++;
            }
            o();
            return;
        }
        if (z3) {
            LinearLayout linearLayout4 = this.b;
            w04 w04Var = new w04(this, context);
            this.J = w04Var;
            linearLayout4.addView(w04Var);
            w04Var.h = 3552126;
        }
        this.L = this.b.getChildCount();
        if (runnable != null) {
            LinearLayout linearLayout5 = this.b;
            u04 u04Var5 = new u04(this, context, R.drawable.smiles_tab_settings, true);
            this.I = u04Var5;
            linearLayout5.addView(u04Var5);
            u04Var5.setContentDescription(rf6.M0(2131745018, null));
            u04Var5.a = 1434631203L;
            u04Var5.setAlpha(0.0f);
        }
        o();
    }

    public static String f(int i) {
        switch (i) {
            case 0:
                return rf6.M0(2131751118, null);
            case 1:
                return rf6.M0(2131751117, null);
            case 2:
                return rf6.M0(2131751116, null);
            case 3:
                return rf6.M0(2131751115, null);
            case 4:
                return rf6.M0(2131751114, null);
            case 5:
                return rf6.M0(2131751113, null);
            case 6:
                return rf6.M0(2131751112, null);
            case 7:
                return rf6.M0(2131751111, null);
            default:
                return null;
        }
    }

    public boolean d() {
        return false;
    }

    public boolean g(o24 o24Var) {
        return o24Var.f;
    }

    public ColorFilter getEmojiColorFilter() {
        return ave.m0(this.s);
    }

    public abstract boolean h(int i);

    public final void j(int i, boolean z) {
        int i2;
        boolean z2 = z && !this.f0;
        u04 u04Var = this.x;
        if (u04Var != null) {
            i++;
        }
        if (!this.c0 || u04Var != null) {
            i = Math.max(1, i);
        }
        int i3 = this.P;
        int i4 = 0;
        int i5 = 0;
        while (i4 < this.b.getChildCount()) {
            View childAt = this.b.getChildAt(i4);
            if (childAt instanceof w04) {
                w04 w04Var = (w04) childAt;
                int i6 = 0;
                int i7 = i5;
                while (i6 < w04Var.b.getChildCount()) {
                    View childAt2 = w04Var.b.getChildAt(i6);
                    if (childAt2 instanceof u04) {
                        ((u04) childAt2).g(i == i7, z2);
                    }
                    i6++;
                    i7++;
                }
                i2 = i7 - 1;
            } else {
                if (childAt instanceof u04) {
                    ((u04) childAt).g(i == i5, z2);
                }
                i2 = i5;
            }
            if (i >= i5 && i <= i2) {
                this.P = i4;
            }
            i4++;
            i5 = i2 + 1;
        }
        int i8 = this.P;
        w04 w04Var2 = this.J;
        if (i3 != i8) {
            ValueAnimator valueAnimator = this.M;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = this.N;
            float f2 = this.P;
            byte b = 2;
            if (z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.M = ofFloat;
                ofFloat.addUpdateListener(new hy1(this, f, f2, b));
                this.M.setDuration(350L);
                this.M.setInterpolator(t43.h);
                this.M.start();
            } else {
                this.O = 1.0f;
                this.N = pm.V1(f, f2, 1.0f);
                this.b.invalidate();
            }
            if (w04Var2 != null) {
                boolean z3 = this.P == 1 || this.h;
                if (z3 != w04Var2.n) {
                    w04Var2.n = z3;
                    if (!z3) {
                        w04Var2.a(0);
                    }
                    ValueAnimator valueAnimator2 = w04Var2.c;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    if (z2) {
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(w04Var2.r, z3 ? 1.0f : 0.0f);
                        w04Var2.c = ofFloat2;
                        ofFloat2.addUpdateListener(new ls1(w04Var2, (byte) 27));
                        w04Var2.c.setDuration(475L);
                        w04Var2.c.setInterpolator(t43.h);
                        w04Var2.c.start();
                    } else {
                        w04Var2.r = z3 ? 1.0f : 0.0f;
                        w04Var2.invalidate();
                        w04Var2.requestLayout();
                        w04Var2.c();
                        w04Var2.s.b.invalidate();
                    }
                }
            }
            View childAt3 = this.b.getChildAt(this.P);
            if (this.P >= 2) {
                b(childAt3.getLeft(), childAt3.getRight());
            } else {
                a(0);
            }
        }
        if (this.Q != i) {
            if (w04Var2 != null && this.P == 1 && i >= 1 && i <= w04Var2.b.getChildCount() + 1) {
                int i9 = (i - 1) * 36;
                w04Var2.b(pm.M(i9 - 6), pm.M(i9 + 24));
            }
            this.Q = i;
        }
    }

    public final int k() {
        boolean z = this.S;
        wue wueVar = this.s;
        if (z) {
            return en2.p(ave.u0(ave.Fl, wueVar), 12);
        }
        int i = this.W;
        return (i == 5 || i == 7) ? ave.q1(0.09f, this.T) : ave.q1(0.18f, ave.u0(ave.yf, wueVar));
    }

    public final void l(boolean z) {
        u04 u04Var = this.H;
        if (u04Var != null) {
            boolean z2 = this.d0;
            if (z2 || this.e0 != z) {
                this.e0 = z;
                if (z2) {
                    u04Var.setVisibility(z ? 0 : 8);
                    u04Var.setAlpha(z ? 1.0f : 0.0f);
                } else {
                    u04Var.setVisibility(0);
                    u04Var.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).setInterpolator(t43.h).withEndAction(new yhf(this, z, (byte) 16)).start();
                }
                this.b.requestLayout();
                this.d0 = false;
            }
        }
    }

    public final void m(boolean z) {
        u04 u04Var = this.y;
        if (u04Var == null) {
            return;
        }
        if (z) {
            u04Var.setBackground(new al3(k()));
        } else {
            u04Var.setBackground(null);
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
            if (childAt instanceof w04) {
                w04 w04Var = (w04) childAt;
                int i3 = 0;
                while (i3 < w04Var.b.getChildCount()) {
                    w04Var.b.getChildAt(i3).setOnClickListener(new View.OnClickListener(this) { // from class: p04
                        public final /* synthetic */ x04 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b3 = b;
                            int i4 = i2;
                            x04 x04Var = this.b;
                            switch (b3) {
                                case 0:
                                    x04Var.h(i4);
                                    break;
                                default:
                                    x04Var.h(i4);
                                    break;
                            }
                        }
                    });
                    i3++;
                    i2++;
                }
                i2--;
            } else if (childAt != null) {
                childAt.setOnClickListener(new View.OnClickListener(this) { // from class: p04
                    public final /* synthetic */ x04 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        int i4 = i2;
                        x04 x04Var = this.b;
                        switch (b3) {
                            case 0:
                                x04Var.h(i4);
                                break;
                            default:
                                x04Var.h(i4);
                                break;
                        }
                    }
                });
            }
            i++;
            i2++;
        }
        u04 u04Var = this.I;
        if (u04Var != null) {
            u04Var.setOnClickListener(new dg3(this, (byte) 8));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b.setPadding(pm.M(this.g0), 0, pm.M(11.0f), 0);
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
        u04 u04Var;
        boolean z;
        boolean z2;
        TLRPC.Document document;
        if (this.w) {
            if (!this.f0 || cw6.e0(zhf.w0).a0[5]) {
                this.f0 = false;
                if (arrayList == null) {
                    return;
                }
                int childCount = this.b.getChildCount();
                int i3 = this.L;
                int i4 = childCount - i3;
                u04 u04Var2 = this.I;
                int i5 = i4 - (u04Var2 != null ? 1 : 0);
                if (i5 == 0 && arrayList.size() > 0) {
                    arrayList.size();
                }
                arrayList.size();
                e();
                boolean z3 = zhf.h(zhf.w0).p() || d();
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                while (i6 < Math.max(arrayList.size(), i5)) {
                    u04 u04Var3 = i6 < i5 ? (u04) this.b.getChildAt(i6 + i3) : null;
                    o24 o24Var = i6 < arrayList.size() ? (o24) arrayList.get(i6) : null;
                    if (o24Var == null) {
                        if (u04Var3 != null) {
                            this.b.removeView(u04Var3);
                        }
                    } else if (o24Var.j == 0) {
                        boolean z4 = o24Var.e;
                        Long l = o24Var.a;
                        if (l != null) {
                            if (u04Var3 == null) {
                                i = i5;
                                u04Var3 = new u04(this, getContext(), o24Var.a.longValue());
                                i(u04Var3);
                                this.b.addView(u04Var3, i3 + i6);
                            } else {
                                i = i5;
                                u04Var3.setAnimatedEmojiDocumentId(l.longValue());
                            }
                            i2 = i3;
                            u04Var = u04Var2;
                            z = z3;
                            z2 = true;
                        } else {
                            i = i5;
                            rzc rzcVar = o24Var.b;
                            ArrayList arrayList3 = o24Var.c;
                            if (rzcVar == null) {
                                i2 = i3;
                                u04Var = u04Var2;
                                z = z3;
                            } else {
                                if (arrayList3 != null) {
                                    int i7 = 0;
                                    while (i7 < arrayList3.size()) {
                                        document = (TLRPC.Document) arrayList3.get(i7);
                                        z = z3;
                                        i2 = i3;
                                        u04Var = u04Var2;
                                        if (document.id == rzcVar.thumb_document_id) {
                                            z2 = true;
                                            break;
                                        }
                                        i7++;
                                        z3 = z;
                                        i3 = i2;
                                        u04Var2 = u04Var;
                                    }
                                }
                                i2 = i3;
                                u04Var = u04Var2;
                                z = z3;
                                if (arrayList3 != null) {
                                    z2 = true;
                                    if (arrayList3.size() >= 1) {
                                        document = (TLRPC.Document) arrayList3.get(0);
                                        if (u04Var3 == null) {
                                            u04 u04Var4 = new u04(this, getContext(), document);
                                            i(u04Var4);
                                            this.b.addView(u04Var4, i2 + i6);
                                            u04Var3 = u04Var4;
                                        } else {
                                            u04Var3.setAnimatedEmojiDocument(document);
                                        }
                                        if (document == null) {
                                            u04Var3.setStickerThumb(o24Var);
                                        }
                                    }
                                    document = null;
                                    if (u04Var3 == null) {
                                    }
                                    if (document == null) {
                                    }
                                }
                            }
                            z2 = true;
                            document = null;
                            if (u04Var3 == null) {
                            }
                            if (document == null) {
                            }
                        }
                        u04Var3.a = o24Var.i ? 439488310L : null;
                        u04Var3.g(this.P == i6 ? z2 : false, false);
                        int i8 = this.W;
                        if (i8 == 4) {
                            u04Var3.a((z || z4) ? null : Boolean.TRUE);
                        } else if (i8 == 6 || i8 == 5 || i8 == 7) {
                            u04Var3.a(null);
                        } else if (!z && !z4) {
                            u04Var3.a(Boolean.TRUE);
                        } else if (g(o24Var)) {
                            u04Var3.a(null);
                        } else {
                            u04Var3.a(Boolean.FALSE);
                        }
                        i6++;
                        i5 = i;
                        z3 = z;
                        i3 = i2;
                        u04Var2 = u04Var;
                    } else if (u04Var3 == null) {
                        u04 u04Var5 = new u04(this, getContext(), o24Var.j, false);
                        i(u04Var5);
                        this.b.addView(u04Var5, i3 + i6);
                    } else {
                        u04Var3.setDrawable(getResources().getDrawable(o24Var.j).mutate());
                        u04Var3.d();
                        u04Var3.a(null);
                    }
                    i = i5;
                    i2 = i3;
                    u04Var = u04Var2;
                    z = z3;
                    i6++;
                    i5 = i;
                    z3 = z;
                    i3 = i2;
                    u04Var2 = u04Var;
                }
                u04 u04Var6 = u04Var2;
                if (u04Var6 != null) {
                    u04Var6.bringToFront();
                    if (u04Var6.getAlpha() < 1.0f) {
                        u04Var6.animate().alpha(1.0f).setDuration(cm5.d() ? 0L : 200L).setInterpolator(t43.f).start();
                    }
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    ((u04) arrayList2.get(i9)).getClass();
                    ((u04) arrayList2.get(i9)).c();
                }
                o();
            }
        }
    }

    public void setAnimatedEmojiCacheType(int i) {
        this.V = i;
    }

    public void setPaddingLeft(float f) {
        this.g0 = f;
    }

    public void e() {
    }

    public void i(u04 u04Var) {
    }
}
