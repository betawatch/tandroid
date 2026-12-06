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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z98 extends View implements kvb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final nvb d;
    public final Drawable e;
    public final hsb f;
    public final rc h;
    public final Paint n;
    public hsb r;
    public int s;
    public boolean w;
    public qa8 x;
    public qa8 y;

    public z98(int i, long j, nvb nvbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        qh7 s1 = qh7.s1(i);
        yr yrVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !se2.V(M0);
        this.c = z2;
        this.d = nvbVar;
        Drawable e = f10.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        qwb.x(this, e, svb.q6, nvbVar, PorterDuff.Mode.SRC_IN);
        String M02 = fg6.M0(z ? z2 ? 2131752520 : 2131752525 : 2131752504, null);
        if (z && !z2 && qh7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            hh7 hh7Var = s1.H3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (hh7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, hh7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            cu2 cu2Var = yrVar.g2;
            cu2 cu2Var2 = yrVar.r2;
            cu2 cu2Var3 = yrVar.q2;
            cu2 cu2Var4 = yrVar.i2;
            cu2 cu2Var5 = yrVar.h2;
            int min3 = Math.min(i3, cu2Var.f());
            int min4 = Math.min(i2, yrVar.g2.f());
            hh7 hh7Var2 = s1.I3;
            if (hh7Var2 != null) {
                int min5 = Math.min(min3, hh7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
            }
            int min6 = Math.min(min3, cu2Var5.f());
            int max4 = Math.max(min4, cu2Var5.f());
            int min7 = Math.min(min6, cu2Var4.f());
            int max5 = Math.max(max4, cu2Var4.f());
            int min8 = Math.min(min7, cu2Var3.f());
            int max6 = Math.max(max5, cu2Var3.f());
            int min9 = Math.min(min8, cu2Var2.f());
            int max7 = Math.max(max6, cu2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new rc(Math.max(i4, min9), nvbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new hsb(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = ul.M(64.0f) / 2;
        if (fg6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        it3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - ul.M(171.0f);
        rc rcVar = this.h;
        int M2 = rcVar != null ? ul.M(8.0f) + rcVar.getIntrinsicWidth() : 0;
        hsb hsbVar = this.f;
        hsbVar.p = measuredWidth - M2;
        float measuredWidth2 = fg6.a0 ? (getMeasuredWidth() - hsbVar.j()) - ul.M(71.0f) : ul.M(71.0f);
        hsbVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (rcVar != null) {
            int j = (int) (hsbVar.j() + measuredWidth2 + ul.M(6.0f));
            rcVar.setBounds(j, 0, j, getHeight());
            rcVar.draw(canvas);
        }
        nvb nvbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = fg6.a0 ? ul.M(58.0f) : getMeasuredWidth() - ul.M(24.0f);
            this.y.setBounds(M3 - ul.M(11.0f), er8.E(11.0f, getMeasuredHeight(), 2), M3, (ul.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(ul.O(3.0f), svb.w0(svb.d6, nvbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = fg6.a0 ? ul.M(58.0f) : getMeasuredWidth() - ul.M(24.0f);
            this.y.setBounds(M4 - ul.M(11.0f), er8.E(11.0f, getMeasuredHeight(), 2), M4, (ul.M(11.0f) + getMeasuredHeight()) / 2);
            qa8 qa8Var = this.y;
            float O = ul.O(3.0f);
            int i = svb.d6;
            qa8Var.f(O, svb.w0(i, nvbVar));
            this.y.draw(canvas);
            int M5 = M4 - ul.M(18.0f);
            this.x.setBounds(M5 - ul.M(11.0f), er8.E(11.0f, getMeasuredHeight(), 2), M5, (ul.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(ul.O(3.0f), svb.w0(i, nvbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - ul.M(116.0f)) - Math.min(hsbVar.j() + (rcVar == null ? 0 : ul.M(12.0f) + rcVar.getIntrinsicWidth()), getMeasuredWidth() - ul.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = ul.P;
            rectF.set(fg6.a0 ? ul.M(15.0f) : ez6.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - ul.M(22.0f)) / 2.0f, fg6.a0 ? ul.M(33.0f) + min : getMeasuredWidth() - ul.M(15.0f), (ul.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), this.n);
            hsb hsbVar2 = this.r;
            hsbVar2.p = measuredWidth3;
            hsbVar2.e(canvas, fg6.a0 ? ul.M(24.0f) : ez6.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint e = nvbVar != null ? nvbVar.e("paintDivider") : null;
            if (e == null) {
                e = svb.j0;
            }
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(71.0f) : 0), getMeasuredHeight() - 1, e);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        qa8 qa8Var;
        int w0;
        ArrayList<Integer> arrayList;
        if (user == null) {
            return;
        }
        String str = user.first_name;
        String trim = str == null ? "" : str.trim();
        int indexOf = trim.indexOf(" ");
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        this.r = new hsb(yx3.m(trim, svb.o2.getFontMetricsInt(), false, null, 0), 13.0f, ul.o());
        qa8 qa8Var2 = this.x;
        if (qa8Var2 != null) {
            qa8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = qa8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            qa8Var = new qa8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = qa8Var;
        } else {
            if (ijc.n(user) >= 0) {
                qa8 c = qa8.c(i, ijc.n(user));
                c.a = ul.M(11.0f);
                c.d();
                qa8Var = c;
            } else {
                qa8Var = null;
            }
            this.x = qa8Var;
        }
        if (qa8Var != null) {
            qa8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        nvb nvbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
            int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(svb.r1(0.1f, i4));
            qa8 qa8Var3 = new qa8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            qa8Var3.a = ul.M(11.0f);
            qa8Var3.d();
            this.y = qa8Var3;
            qa8Var3.e(this);
            return;
        }
        int f = ijc.f(user);
        if (f < 7) {
            int i5 = svb.r8[f];
            this.s = i5;
            w0 = svb.w0(i5, nvbVar);
        } else {
            hh7 hh7Var = qh7.s1(uic.t0).H3;
            gh7 d = hh7Var != null ? hh7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                w0 = d.f();
            } else {
                int i6 = svb.r8[0];
                this.s = i6;
                w0 = svb.w0(i6, nvbVar);
            }
        }
        this.r.m(w0);
        paint.setColor(svb.r1(0.1f, w0));
        qa8 a = qa8.a(i, f);
        a.a = ul.M(11.0f);
        a.d();
        this.y = a;
    }

    @Override // kvb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? svb.m6 : svb.q6;
        nvb nvbVar = this.d;
        int w0 = svb.w0(i2, nvbVar);
        if (!this.E || this.F != w0) {
            this.E = true;
            this.F = w0;
            this.e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(svb.w0(z ? svb.G6 : svb.q6, nvbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int w02 = svb.w0(i, nvbVar);
        this.r.m(w02);
        paint.setColor(svb.r1(0.1f, w02));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
