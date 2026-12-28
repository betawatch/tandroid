// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wb8 extends View implements tie {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final wie d;
    public final Drawable e;
    public final qfe f;
    public final qd h;
    public final Paint n;
    public qfe r;
    public int s;
    public boolean w;
    public nc8 x;
    public nc8 y;

    public wb8(int i, long j, wie wieVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        gj7 w1 = gj7.w1(i);
        ss ssVar = w1.r4;
        tub O0 = w1.O0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !pe2.V(O0);
        this.c = z2;
        this.d = wieVar;
        Drawable e = h50.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        cke.x(this, e, aje.k6, wieVar, PorterDuff.Mode.SRC_IN);
        String M0 = ki6.M0(z ? z2 ? 2131752489 : 2131752494 : 2131752473, null);
        if (z && !z2 && gj7.w1(i).d4.getInt("boostingappearance", 0) < 3) {
            l01 l01Var = w1.K3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (l01Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, l01Var.i(false));
                int max = Math.max(0, w1.K3.i(false));
                int min2 = Math.min(min, w1.K3.j());
                int max2 = Math.max(max, w1.K3.j());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            int min3 = Math.min(i3, ssVar.l2.f());
            int min4 = Math.min(i2, ssVar.l2.f());
            l01 l01Var2 = w1.L3;
            if (l01Var2 != null) {
                int min5 = Math.min(min3, l01Var2.i(false));
                int max3 = Math.max(min4, w1.L3.i(false));
                min3 = Math.min(min5, w1.L3.j());
                min4 = Math.max(max3, w1.L3.j());
            }
            int min6 = Math.min(min3, ssVar.m2.f());
            int max4 = Math.max(min4, ssVar.m2.f());
            int min7 = Math.min(min6, ssVar.n2.f());
            int max5 = Math.max(max4, ssVar.n2.f());
            int min8 = Math.min(min7, ssVar.v2.f());
            int max6 = Math.max(max5, ssVar.v2.f());
            int min9 = Math.min(min8, ssVar.w2.f());
            int max7 = Math.max(max6, ssVar.w2.f());
            int i4 = O0 != null ? O0.level : 0;
            if (i4 < max7) {
                this.h = new qd(Math.max(i4, min9), wieVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new qfe(M0, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = nm.M(64.0f) / 2;
        if (ki6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        ru3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - nm.M(171.0f);
        qd qdVar = this.h;
        int M2 = qdVar != null ? nm.M(8.0f) + qdVar.getIntrinsicWidth() : 0;
        qfe qfeVar = this.f;
        qfeVar.p = measuredWidth - M2;
        float measuredWidth2 = ki6.a0 ? (getMeasuredWidth() - qfeVar.j()) - nm.M(71.0f) : nm.M(71.0f);
        qfeVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (qdVar != null) {
            int j = (int) (qfeVar.j() + measuredWidth2 + nm.M(6.0f));
            qdVar.setBounds(j, 0, j, getHeight());
            qdVar.draw(canvas);
        }
        wie wieVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = ki6.a0 ? nm.M(58.0f) : getMeasuredWidth() - nm.M(24.0f);
            this.y.setBounds(M3 - nm.M(11.0f), vs8.E(11.0f, getMeasuredHeight(), 2), M3, (nm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(nm.O(3.0f), aje.u0(aje.X5, wieVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = ki6.a0 ? nm.M(58.0f) : getMeasuredWidth() - nm.M(24.0f);
            this.y.setBounds(M4 - nm.M(11.0f), vs8.E(11.0f, getMeasuredHeight(), 2), M4, (nm.M(11.0f) + getMeasuredHeight()) / 2);
            nc8 nc8Var = this.y;
            float O = nm.O(3.0f);
            int i = aje.X5;
            nc8Var.f(O, aje.u0(i, wieVar));
            this.y.draw(canvas);
            int M5 = M4 - nm.M(18.0f);
            this.x.setBounds(M5 - nm.M(11.0f), vs8.E(11.0f, getMeasuredHeight(), 2), M5, (nm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(nm.O(3.0f), aje.u0(i, wieVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - nm.M(116.0f)) - Math.min(qfeVar.j() + (qdVar == null ? 0 : nm.M(12.0f) + qdVar.getIntrinsicWidth()), getMeasuredWidth() - nm.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = nm.P;
            rectF.set(ki6.a0 ? nm.M(15.0f) : ss6.A(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - nm.M(22.0f)) / 2.0f, ki6.a0 ? nm.M(33.0f) + min : getMeasuredWidth() - nm.M(15.0f), (nm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), this.n);
            qfe qfeVar2 = this.r;
            qfeVar2.p = measuredWidth3;
            qfeVar2.e(canvas, ki6.a0 ? nm.M(24.0f) : ss6.A(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = wieVar != null ? wieVar.c("paintDivider") : null;
            if (c == null) {
                c = aje.h0;
            }
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(qzc qzcVar) {
        nc8 nc8Var;
        int u0;
        ArrayList<Integer> arrayList;
        if (qzcVar == null) {
            return;
        }
        String str = qzcVar.first_name;
        String trim = str == null ? "" : str.trim();
        int indexOf = trim.indexOf(" ");
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        this.r = new qfe(nz3.m(trim, aje.i2.getFontMetricsInt(), false, null, 0), 13.0f, nm.o());
        nc8 nc8Var2 = this.x;
        if (nc8Var2 != null) {
            nc8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = qzcVar.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = nc8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            nc8Var = new nc8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = nc8Var;
        } else {
            if (n6f.n(qzcVar) >= 0) {
                nc8 c = nc8.c(i, n6f.n(qzcVar));
                c.a = nm.M(11.0f);
                c.d();
                nc8Var = c;
            } else {
                nc8Var = null;
            }
            this.x = nc8Var;
        }
        if (nc8Var != null) {
            nc8Var.e(this);
        }
        TLRPC.PeerColor peerColor = qzcVar.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        wie wieVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = wieVar != null ? wieVar.a() : aje.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(aje.q1(0.1f, i4));
            nc8 nc8Var3 = new nc8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            nc8Var3.a = nm.M(11.0f);
            nc8Var3.d();
            this.y = nc8Var3;
            nc8Var3.e(this);
            return;
        }
        int f = n6f.f(qzcVar);
        if (f < 7) {
            int i5 = aje.l8[f];
            this.s = i5;
            u0 = aje.u0(i5, wieVar);
        } else {
            l01 l01Var = gj7.w1(b6f.w0).K3;
            xi7 g = l01Var != null ? l01Var.g(f) : null;
            if (g != null) {
                this.s = -1;
                u0 = g.f();
            } else {
                int i6 = aje.l8[0];
                this.s = i6;
                u0 = aje.u0(i6, wieVar);
            }
        }
        this.r.m(u0);
        paint.setColor(aje.q1(0.1f, u0));
        nc8 a2 = nc8.a(i, f);
        a2.a = nm.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // tie
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? aje.g6 : aje.k6;
        wie wieVar = this.d;
        int u0 = aje.u0(i2, wieVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(aje.u0(z ? aje.A6 : aje.k6, wieVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = aje.u0(i, wieVar);
        this.r.m(u02);
        paint.setColor(aje.q1(0.1f, u02));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
