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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xb8 extends View implements oxb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final rxb d;
    public final Drawable e;
    public final mub f;
    public final sc h;
    public final Paint n;
    public mub r;
    public int s;
    public boolean w;
    public oc8 x;
    public oc8 y;

    public xb8(int i, long j, rxb rxbVar, Context context) {
        super(context);
        int i2;
        this.n = new Paint(1);
        this.s = -1;
        ij7 s1 = ij7.s1(i);
        gs gsVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        boolean z = j < 0;
        this.b = z;
        boolean z2 = z && !bf2.V(M0);
        this.c = z2;
        this.d = rxbVar;
        Drawable e = o40.e(context, R.drawable.menu_edit_appearance);
        this.e = e;
        xyb.x(this, e, vxb.k6, rxbVar, PorterDuff.Mode.SRC_IN);
        String M02 = fi6.M0(z ? z2 ? 2131752521 : 2131752526 : 2131752505, null);
        if (z && !z2 && ij7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            yi7 yi7Var = s1.H3;
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            if (yi7Var != null) {
                int min = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, yi7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i3 = min2;
                i2 = max2;
            } else {
                i2 = 0;
            }
            su2 su2Var = gsVar.e2;
            su2 su2Var2 = gsVar.p2;
            su2 su2Var3 = gsVar.o2;
            su2 su2Var4 = gsVar.g2;
            su2 su2Var5 = gsVar.f2;
            int min3 = Math.min(i3, su2Var.f());
            int min4 = Math.min(i2, gsVar.e2.f());
            yi7 yi7Var2 = s1.I3;
            if (yi7Var2 != null) {
                int min5 = Math.min(min3, yi7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
            }
            int min6 = Math.min(min3, su2Var5.f());
            int max4 = Math.max(min4, su2Var5.f());
            int min7 = Math.min(min6, su2Var4.f());
            int max5 = Math.max(max4, su2Var4.f());
            int min8 = Math.min(min7, su2Var3.f());
            int max6 = Math.max(max5, su2Var3.f());
            int min9 = Math.min(min8, su2Var2.f());
            int max7 = Math.max(max6, su2Var2.f());
            int i4 = M0 != null ? M0.level : 0;
            if (i4 < max7) {
                this.h = new sc(Math.max(i4, min9), rxbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new mub(M02, 16.0f, null);
        updateColors();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = bm.M(64.0f) / 2;
        if (fi6.a0) {
            M = getMeasuredWidth() - M;
        }
        Drawable drawable = this.e;
        yt3.d(drawable, M, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth = getMeasuredWidth() - bm.M(171.0f);
        sc scVar = this.h;
        int M2 = scVar != null ? bm.M(8.0f) + scVar.getIntrinsicWidth() : 0;
        mub mubVar = this.f;
        mubVar.p = measuredWidth - M2;
        float measuredWidth2 = fi6.a0 ? (getMeasuredWidth() - mubVar.j()) - bm.M(71.0f) : bm.M(71.0f);
        mubVar.e(canvas, measuredWidth2, getMeasuredHeight() / 2.0f);
        if (scVar != null) {
            int j = (int) (mubVar.j() + measuredWidth2 + bm.M(6.0f));
            scVar.setBounds(j, 0, j, getHeight());
            scVar.draw(canvas);
        }
        rxb rxbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            int M3 = fi6.a0 ? bm.M(58.0f) : getMeasuredWidth() - bm.M(24.0f);
            this.y.setBounds(M3 - bm.M(11.0f), zs8.E(11.0f, getMeasuredHeight(), 2), M3, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(bm.O(3.0f), vxb.u0(vxb.X5, rxbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            int M4 = fi6.a0 ? bm.M(58.0f) : getMeasuredWidth() - bm.M(24.0f);
            this.y.setBounds(M4 - bm.M(11.0f), zs8.E(11.0f, getMeasuredHeight(), 2), M4, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            oc8 oc8Var = this.y;
            float O = bm.O(3.0f);
            int i = vxb.X5;
            oc8Var.f(O, vxb.u0(i, rxbVar));
            this.y.draw(canvas);
            int M5 = M4 - bm.M(18.0f);
            this.x.setBounds(M5 - bm.M(11.0f), zs8.E(11.0f, getMeasuredHeight(), 2), M5, (bm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(bm.O(3.0f), vxb.u0(i, rxbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth3 = (int) ((getMeasuredWidth() - bm.M(116.0f)) - Math.min(mubVar.j() + (scVar == null ? 0 : bm.M(12.0f) + scVar.getIntrinsicWidth()), getMeasuredWidth() - bm.M(164.0f)));
            int min = (int) Math.min(this.r.j(), measuredWidth3);
            RectF rectF = bm.P;
            rectF.set(fi6.a0 ? bm.M(15.0f) : a37.x(33.0f, getMeasuredWidth(), min), (getMeasuredHeight() - bm.M(22.0f)) / 2.0f, fi6.a0 ? bm.M(33.0f) + min : getMeasuredWidth() - bm.M(15.0f), (bm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.n);
            mub mubVar2 = this.r;
            mubVar2.p = measuredWidth3;
            mubVar2.e(canvas, fi6.a0 ? bm.M(24.0f) : a37.x(24.0f, getMeasuredWidth(), min), getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            Paint c = rxbVar != null ? rxbVar.c("paintDivider") : null;
            if (c == null) {
                c = vxb.h0;
            }
            canvas.drawLine(fi6.a0 ? 0.0f : bm.M(71.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(71.0f) : 0), getMeasuredHeight() - 1, c);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(50.0f) + (this.w ? 1 : 0), TLObject.FLAG_30));
    }

    public void set(TLRPC.User user) {
        oc8 oc8Var;
        int u0;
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
        this.r = new mub(oy3.m(trim, vxb.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
        oc8 oc8Var2 = this.x;
        if (oc8Var2 != null) {
            oc8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i2 = oc8.j;
            int i3 = tL_emojiStatusCollectible.center_color | (-16777216);
            oc8Var = new oc8(i3, i3, i3, tL_emojiStatusCollectible.document_id);
            this.x = oc8Var;
        } else {
            if (klc.n(user) >= 0) {
                oc8 c = oc8.c(i, klc.n(user));
                c.a = bm.M(11.0f);
                c.d();
                oc8Var = c;
            } else {
                oc8Var = null;
            }
            this.x = oc8Var;
        }
        if (oc8Var != null) {
            oc8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        rxb rxbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
            int i4 = (!a || (tL_peerColorCollectible.flags & 1) == 0) ? tL_peerColorCollectible.accent_color : tL_peerColorCollectible.dark_accent_color;
            if (!a || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            int intValue2 = arrayList.size() >= 2 ? arrayList.get(1).intValue() | (-16777216) : intValue;
            int intValue3 = arrayList.size() >= 3 ? arrayList.get(2).intValue() | (-16777216) : intValue;
            this.r.m(i4);
            paint.setColor(vxb.p1(0.1f, i4));
            oc8 oc8Var3 = new oc8(intValue, intValue2, intValue3, tL_peerColorCollectible.gift_emoji_id);
            oc8Var3.a = bm.M(11.0f);
            oc8Var3.d();
            this.y = oc8Var3;
            oc8Var3.e(this);
            return;
        }
        int f = klc.f(user);
        if (f < 7) {
            int i5 = vxb.l8[f];
            this.s = i5;
            u0 = vxb.u0(i5, rxbVar);
        } else {
            yi7 yi7Var = ij7.s1(wkc.t0).H3;
            xi7 d = yi7Var != null ? yi7Var.d(f) : null;
            if (d != null) {
                this.s = -1;
                u0 = d.f();
            } else {
                int i6 = vxb.l8[0];
                this.s = i6;
                u0 = vxb.u0(i6, rxbVar);
            }
        }
        this.r.m(u0);
        paint.setColor(vxb.p1(0.1f, u0));
        oc8 a2 = oc8.a(i, f);
        a2.a = bm.M(11.0f);
        a2.d();
        this.y = a2;
    }

    @Override // oxb
    public final void updateColors() {
        Paint paint;
        int i;
        boolean z = this.b;
        int i2 = z ? vxb.g6 : vxb.k6;
        rxb rxbVar = this.d;
        int u0 = vxb.u0(i2, rxbVar);
        if (!this.E || this.F != u0) {
            this.E = true;
            this.F = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        this.f.m(vxb.u0(z ? vxb.A6 : vxb.k6, rxbVar));
        if (this.r == null || (paint = this.n) == null || (i = this.s) == -1) {
            return;
        }
        int u02 = vxb.u0(i, rxbVar);
        this.r.m(u02);
        paint.setColor(vxb.p1(0.1f, u02));
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
