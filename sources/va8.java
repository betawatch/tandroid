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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class va8 extends View implements bwb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final ewb d;
    public final Drawable e;
    public final ysb f;
    public final rc h;
    public final Paint n;
    public ysb r;
    public int s;
    public boolean w;
    public mb8 x;
    public mb8 y;

    public va8(int i, long j, ewb ewbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        li7 s1 = li7.s1(i);
        fs fsVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !ve2.V(M0);
        this.c = z2;
        this.d = ewbVar;
        Drawable e = j10.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        hxb.x(this, e, jwb.q6, ewbVar, PorterDuff.Mode.SRC_IN);
        String M02 = jh6.M0(z ? z2 ? 2131752521 : 2131752526 : 2131752505, null);
        if (z && !z2 && li7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            bi7 bi7Var = s1.H3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (bi7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, bi7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            gu2 gu2Var = fsVar.f2;
            gu2 gu2Var2 = fsVar.q2;
            gu2 gu2Var3 = fsVar.p2;
            gu2 gu2Var4 = fsVar.h2;
            gu2 gu2Var5 = fsVar.g2;
            int min3 = Math.min(i3, gu2Var.f());
            int min4 = Math.min(i2, fsVar.f2.f());
            bi7 bi7Var2 = s1.I3;
            if (bi7Var2 != null) {
                int min5 = Math.min(min3, bi7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
            }
            int min6 = Math.min(min3, gu2Var5.f());
            int max4 = Math.max(min4, gu2Var5.f());
            int min7 = Math.min(min6, gu2Var4.f());
            int max5 = Math.max(max4, gu2Var4.f());
            int min8 = Math.min(min7, gu2Var3.f());
            int max6 = Math.max(max5, gu2Var3.f());
            int min9 = Math.min(min8, gu2Var2.f());
            int max7 = Math.max(max6, gu2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new rc(Math.max(i4, min9), ewbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new ysb(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = am.M(64.0f) / 2;
        if (jh6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        kt3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - am.M(171.0f);
        rc rcVar = this.h;
        int M2 = rcVar != null ? am.M(8.0f) + rcVar.getIntrinsicWidth() : 0;
        ysb ysbVar = this.f;
        ysbVar.p = measuredWidth - M2;
        float measuredWidth2 = jh6.a0 ? (getMeasuredWidth() - ysbVar.j()) - am.M(71.0f) : am.M(71.0f);
        ysbVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (rcVar != null) {
            int j = (int) (ysbVar.j() + measuredWidth2 + am.M(6.0f));
            rcVar.setBounds(j, 0, j, getHeight());
            rcVar.draw(canvas);
        }
        ewb ewbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = jh6.a0 ? am.M(58.0f) : getMeasuredWidth() - am.M(24.0f);
            this.y.setBounds(M3 - am.M(11.0f), zr8.E(11.0f, getMeasuredHeight(), 2), M3, (am.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(am.O(3.0f), jwb.w0(jwb.d6, ewbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = jh6.a0 ? am.M(58.0f) : getMeasuredWidth() - am.M(24.0f);
            this.y.setBounds(M4 - am.M(11.0f), zr8.E(11.0f, getMeasuredHeight(), 2), M4, (am.M(11.0f) + getMeasuredHeight()) / 2);
            mb8 mb8Var = this.y;
            float O = am.O(3.0f);
            int i = jwb.d6;
            mb8Var.f(O, jwb.w0(i, ewbVar));
            this.y.draw(canvas);
            int M5 = M4 - am.M(18.0f);
            this.x.setBounds(M5 - am.M(11.0f), zr8.E(11.0f, getMeasuredHeight(), 2), M5, (am.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(am.O(3.0f), jwb.w0(i, ewbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - am.M(116.0f)) - Math.min(ysbVar.j() + (rcVar == null ? 0 : am.M(12.0f) + rcVar.getIntrinsicWidth()), getMeasuredWidth() - am.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = am.P;
            rectF.set(jh6.a0 ? am.M(15.0f) : xz6.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - am.M(22.0f)) / 2.0f, jh6.a0 ? am.M(33.0f) + min : getMeasuredWidth() - am.M(15.0f), (am.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, am.M(12.0f), am.M(12.0f), this.n);
            ysb ysbVar2 = this.r;
            ysbVar2.p = measuredWidth3;
            ysbVar2.e(canvas, jh6.a0 ? am.M(24.0f) : xz6.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint e = ewbVar != null ? ewbVar.e("paintDivider") : null;
            if (e == null) {
                e = jwb.j0;
            }
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(71.0f) : 0), getMeasuredHeight() - 1, e);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        mb8 mb8Var;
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
        this.r = new ysb(ay3.m(trim, jwb.o2.getFontMetricsInt(), false, null, 0), 13.0f, am.o());
        mb8 mb8Var2 = this.x;
        if (mb8Var2 != null) {
            mb8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = mb8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            mb8Var = new mb8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = mb8Var;
        } else {
            if (rjc.n(user) >= 0) {
                mb8 c = mb8.c(i, rjc.n(user));
                c.a = am.M(11.0f);
                c.d();
                mb8Var = c;
            } else {
                mb8Var = null;
            }
            this.x = mb8Var;
        }
        if (mb8Var != null) {
            mb8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        ewb ewbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
            int i4 = (!b || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!b || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(jwb.r1(0.1f, i4));
            mb8 mb8Var3 = new mb8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            mb8Var3.a = am.M(11.0f);
            mb8Var3.d();
            this.y = mb8Var3;
            mb8Var3.e(this);
            return;
        }
        int f = rjc.f(user);
        if (f < 7) {
            int i5 = jwb.r8[f];
            this.s = i5;
            w0 = jwb.w0(i5, ewbVar);
        } else {
            bi7 bi7Var = li7.s1(djc.t0).H3;
            ai7 d = bi7Var != null ? bi7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                w0 = d.f();
            } else {
                int i6 = jwb.r8[0];
                this.s = i6;
                w0 = jwb.w0(i6, ewbVar);
            }
        }
        this.r.m(w0);
        paint.setColor(jwb.r1(0.1f, w0));
        mb8 a = mb8.a(i, f);
        a.a = am.M(11.0f);
        a.d();
        this.y = a;
    }

    @Override // bwb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? jwb.m6 : jwb.q6;
        ewb ewbVar = this.d;
        int w0 = jwb.w0(i2, ewbVar);
        if (!this.E || this.F != w0) {
            this.E = true;
            this.F = w0;
            this.e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(jwb.w0(z ? jwb.G6 : jwb.q6, ewbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int w02 = jwb.w0(i, ewbVar);
        this.r.m(w02);
        paint.setColor(jwb.r1(0.1f, w02));
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
