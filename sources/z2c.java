// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z2c extends k99 {
    public final ArrayList c = new ArrayList();
    public String d;
    public final /* synthetic */ e3c e;

    public z2c(e3c e3cVar) {
        this.e = e3cVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    public final void E(ArrayList arrayList, boolean z) {
        l99 l99Var = this.e.r;
        if (!z) {
            f();
            return;
        }
        boolean canScrollVertically = l99Var.canScrollVertically(-1);
        zz7.a(new jk3(this, arrayList, (byte) 5), true).c(this);
        if (canScrollVertically) {
            return;
        }
        l99Var.y0(0);
    }

    @Override // r99
    public final int b() {
        return this.c.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0361  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        TextPaint textPaint;
        TextPaint textPaint2;
        String str;
        TLRPC.Message message;
        int i2;
        TLRPC.Message message2;
        long j;
        CharSequence replace;
        CharSequence m;
        TLRPC.Chat M0;
        String str2;
        ArrayList arrayList = this.c;
        a3c a3cVar = (a3c) arrayList.get(i);
        d3c d3cVar = (d3c) na9Var.a;
        boolean z = i < arrayList.size() - 1;
        d3cVar.getClass();
        TLRPC.TL_forumTopic tL_forumTopic = a3cVar.a;
        d3cVar.c = z;
        e3c e3cVar = d3cVar.y;
        int i3 = e3cVar.a;
        TextPaint textPaint3 = e3cVar.o0;
        boolean z2 = e3cVar.c;
        boolean z3 = e3cVar.d;
        TextPaint textPaint4 = e3cVar.p0;
        long j2 = e3cVar.b;
        TextPaint textPaint5 = e3cVar.n0;
        kqb kqbVar = e3cVar.e;
        ce7 s1 = ce7.s1(i3);
        de0 de0Var = d3cVar.a;
        de0Var.setAnimatedEmojiDrawable(null);
        de0Var.b();
        de0Var.setScaleX(1.0f);
        de0Var.setScaleY(1.0f);
        de0Var.setRoundRadius(0);
        int v0 = pqb.v0(pqb.y6, kqbVar);
        de0Var.setColorFilter(null);
        vv9 vv9Var = a3cVar.b;
        if (vv9Var != null) {
            String f = e3cVar.f(vv9Var.a);
            y57 y57Var = vv9Var.d;
            TLRPC.Message message3 = y57Var != null ? y57Var.k : null;
            i2 = (int) vv9Var.f;
            d3cVar.n = false;
            d3cVar.r = vv9Var.b;
            rb0 rb0Var = new rb0((kqb) null);
            de0Var.setRoundRadius(gl.M(10.0f));
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (vv9Var.a == pdc.h(i3).e()) {
                rb0Var.f(22);
                rb0Var.p = 0.38f;
                de0Var.setImageDrawable(rb0Var);
            } else {
                long j3 = vv9Var.a;
                if (j3 == 2666000) {
                    rb0Var.f(21);
                    rb0Var.p = 0.38f;
                    de0Var.setImageDrawable(rb0Var);
                } else {
                    TLObject X1 = j3 > 0 ? s1.X1(Long.valueOf(j3)) : s1.M0(Long.valueOf(-j3));
                    rb0Var.o(X1);
                    de0Var.g(X1, rb0Var);
                }
            }
            str = f;
            message2 = message3;
        } else {
            textPaint = textPaint4;
            textPaint2 = textPaint3;
            if (tL_forumTopic == null) {
                String M02 = sc6.M0(2131743631, null);
                if (z3) {
                    rb0 rb0Var2 = new rb0((kqb) null);
                    rb0Var2.f(1);
                    rb0Var2.p = 0.38f;
                    de0Var.setRoundRadius(gl.M(10.0f));
                    de0Var.setImageDrawable(rb0Var2);
                } else {
                    de0Var.setImageResource(R.drawable.other_chats);
                    de0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                ArrayList arrayList2 = (ArrayList) s1.S.f(j2);
                message2 = (arrayList2 == null || arrayList2.isEmpty()) ? null : ((y57) arrayList2.get(0)).k;
                TLRPC.Dialog dialog = (TLRPC.Dialog) s1.R.f(j2);
                int i4 = dialog != null ? dialog.unread_count : 0;
                d3cVar.n = s1.p2(e3cVar.b, 0L, null);
                d3cVar.r = false;
                str = M02;
                i2 = i4;
            } else {
                String str3 = tL_forumTopic.title;
                TLRPC.Message message4 = tL_forumTopic.topMessage;
                int i5 = tL_forumTopic.unread_count;
                str = str3;
                d3cVar.n = s1.p2(e3cVar.b, tL_forumTopic.id, null);
                d3cVar.r = tL_forumTopic.pinned;
                if (z2) {
                    long n = fg3.n(tL_forumTopic.from_id);
                    TLObject X12 = n > 0 ? s1.X1(Long.valueOf(n)) : s1.M0(Long.valueOf(-n));
                    rb0 rb0Var3 = new rb0((kqb) null);
                    rb0Var3.o(X12);
                    de0Var.setRoundRadius(gl.M(10.0f));
                    de0Var.g(X12, rb0Var3);
                    str = X12 instanceof TLRPC.User ? cec.r((TLRPC.User) X12) : X12 instanceof TLRPC.Chat ? ((TLRPC.Chat) X12).title : str;
                    message2 = message4;
                    i2 = i5;
                } else {
                    if (tL_forumTopic.id == 1) {
                        de0Var.setImageResource(R.drawable.msg_filled_general);
                        de0Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                        message = message4;
                    } else {
                        long j4 = tL_forumTopic.icon_emoji_id;
                        if (j4 != 0) {
                            message = message4;
                            de0Var.setAnimatedEmojiDrawable(vl.m(pdc.t0, j4, null, 3));
                        } else {
                            message = message4;
                            de0Var.setImageDrawable(pp4.f(tL_forumTopic));
                        }
                    }
                    i2 = i5;
                    message2 = message;
                }
            }
        }
        d3cVar.s = a3cVar.a() == e3cVar.L;
        d3cVar.h = i2 > 0 ? i2 > 999 ? "999+" : String.valueOf(i2) : null;
        int i6 = pqb.G6;
        textPaint5.setColor(pqb.v0(i6, kqbVar));
        textPaint2.setColor(v0);
        TextPaint textPaint6 = textPaint;
        textPaint6.setColor(pqb.p1(0.6f, pqb.v0(i6, kqbVar)));
        int M = e3cVar.J - gl.M(40.0f);
        String e1 = message2 != null ? sc6.e1(message2.date) : "";
        int ceil = (int) Math.ceil(textPaint2.measureText(e1));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        d3cVar.f = new StaticLayout(e1, textPaint2, ceil, alignment, 1.0f, 0.0f, false);
        int M2 = ((((M - gl.M(26.0f)) - d3cVar.f.getWidth()) - gl.M(6.0f)) - (d3cVar.n ? gl.M(18.0f) : 0)) - (d3cVar.r ? gl.M(19.0f) : 0);
        CharSequence replace2 = str == null ? "" : str.toString().replace('\n', ' ');
        int i7 = (z2 || z3) ? 0 : 1;
        HashMap hashMap = e3cVar.m0;
        if (message2 == null) {
            m = "";
        } else {
            long j5 = ((message2.id << 1) ^ (message2.dialog_id * 31)) ^ i7;
            CharSequence charSequence = (CharSequence) hashMap.get(Long.valueOf(j5));
            if (charSequence != null) {
                m = charSequence;
            } else {
                y57 y57Var2 = new y57(i3, message2, false, false);
                CharSequence charSequence2 = y57Var2.z;
                if (charSequence2 == null) {
                    charSequence2 = y57Var2.v;
                }
                if (charSequence2 == null) {
                    j = j2;
                    replace = "";
                } else {
                    j = j2;
                    replace = charSequence2.toString().replace('\n', ' ');
                }
                if (i7 != 0 && !y57Var2.k.out) {
                    long B1 = y57.B1(message2.from_id);
                    if (B1 > 0) {
                        TLRPC.User X13 = ce7.s1(i3).X1(Long.valueOf(B1));
                        if (X13 != null) {
                            str2 = cec.k(X13, true);
                            if (!TextUtils.isEmpty(str2)) {
                                replace = TextUtils.concat(str2, ": ", replace);
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    } else {
                        if (B1 < 0 && B1 != j && (M0 = ce7.s1(i3).M0(Long.valueOf(-B1))) != null) {
                            str2 = M0.title;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        }
                        str2 = null;
                        if (!TextUtils.isEmpty(str2)) {
                        }
                    }
                }
                m = yv3.m(replace, textPaint6.getFontMetricsInt(), false, null, 0);
                hashMap.put(Long.valueOf(j5), m);
            }
        }
        if (!TextUtils.isEmpty(e3cVar.M)) {
            if (e3cVar.m(a3cVar)) {
                CharSequence v1 = gl.v1(replace2, e3cVar.M, kqbVar);
                if (v1 != null) {
                    replace2 = v1;
                }
            } else {
                TLObject e = e3cVar.e(a3cVar);
                String p = e instanceof TLRPC.User ? cec.p((TLRPC.User) e) : e instanceof TLRPC.Chat ? fd2.K((TLRPC.Chat) e, false) : null;
                if (p != null && p.toLowerCase().contains(e3cVar.M)) {
                    StringBuilder sb = new StringBuilder("@");
                    TLObject e2 = e3cVar.e(a3cVar);
                    sb.append(e2 instanceof TLRPC.User ? cec.p((TLRPC.User) e2) : e2 instanceof TLRPC.Chat ? fd2.K((TLRPC.Chat) e2, false) : null);
                    SpannableStringBuilder v12 = gl.v1(sb.toString(), e3cVar.M, kqbVar);
                    if (v12 != null) {
                        m = v12;
                    }
                }
            }
        }
        CharSequence m2 = yv3.m(replace2, textPaint5.getFontMetricsInt(), false, null, 0);
        float max = Math.max(0, M2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        d3cVar.d = new StaticLayout(TextUtils.ellipsize(m2, textPaint5, max, truncateAt), textPaint5, Math.max(1, M2), alignment, 1.0f, 0.0f, false);
        String str4 = d3cVar.h;
        int measureText = M - (str4 != null ? ((int) e3cVar.q0.measureText(str4)) + gl.M(22.0f) : 0);
        d3cVar.e = c3b.c(m, textPaint6, Math.max(1, measureText), alignment, gl.M(1.0f), truncateAt, Math.max(1, measureText), 2, true);
        if (d3cVar.n && d3cVar.w == null) {
            d3cVar.w = d3cVar.getContext().getDrawable(R.drawable.list_mute).mutate();
        }
        if (d3cVar.r && d3cVar.x == null) {
            d3cVar.x = d3cVar.getContext().getDrawable(R.drawable.list_pin).mutate();
        }
        d3cVar.requestLayout();
        d3cVar.invalidate();
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        d3c d3cVar = new d3c(this.e, viewGroup.getContext());
        d3cVar.setLayoutParams(new z99(-1, -2));
        return new v89(d3cVar);
    }
}
