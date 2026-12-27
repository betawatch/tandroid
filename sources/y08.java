// default package

import android.app.Activity;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y08 {
    public final k08 a;
    public final bqd b;
    public final as6 c;
    public pv1 d;

    public y08(k08 k08Var, bqd bqdVar, as6 as6Var) {
        this.a = k08Var;
        this.b = bqdVar;
        this.c = as6Var;
    }

    public final wp7 a() {
        return wp7.w1(this.a.getCurrentAccount());
    }

    public final void b(hh7 hh7Var, cbe cbeVar) {
        if (hh7Var != null) {
            TLRPC.Message message = hh7Var.k;
            if (message != null && message.noforwards) {
                return;
            }
            wp7 a = a();
            if (a.q2(a.O0(Long.valueOf(-hh7.E0(hh7Var.k))))) {
                return;
            }
        }
        cbeVar.a();
        w51.b0(this.a).i(oo6.M0(2131743643, null)).j();
    }

    public final boolean c(hh7 hh7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            return ((f08) this.c.b).Z1(hh7Var, (ClickableSpan) characterStyle);
        }
        return false;
    }

    public final pv1 d(nj6 nj6Var, CharacterStyle characterStyle) {
        pv1 pv1Var = this.d;
        if (pv1Var != null) {
            pv1Var.a(true);
            this.d = null;
        }
        if (nj6Var == null || characterStyle == null) {
            return null;
        }
        pv1 pv1Var2 = new pv1(nj6Var, characterStyle);
        this.d = pv1Var2;
        return pv1Var2;
    }

    public final jba e(w66 w66Var) {
        jba jbaVar = new jba(this.a.getParentActivity(), this.b);
        w66Var.p = new yo1(jbaVar, (byte) 0);
        return jbaVar;
    }

    public final void f(nj6 nj6Var, hh7 hh7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof cbe) {
                    b(hh7Var, (cbe) characterStyle);
                    return;
                }
                if (characterStyle instanceof gbe) {
                    TLRPC.User b2 = a().b2(Utilities.A(((gbe) characterStyle).getURL()));
                    if (b2 != null) {
                        a().P3(b2, null, eVar, 0);
                        return;
                    }
                    return;
                }
                if (characterStyle instanceof ex4) {
                    ex4 ex4Var = (ex4) characterStyle;
                    j(nj6Var, hh7Var, arrayList, ex4Var, ex4Var.b);
                    return;
                }
                if (!(characterStyle instanceof dbe)) {
                    if (!(characterStyle instanceof URLSpan)) {
                        if (characterStyle instanceof ClickableSpan) {
                            ((ClickableSpan) characterStyle).onClick(nj6Var);
                            return;
                        }
                        return;
                    }
                    String url = ((URLSpan) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(nj6Var, characterStyle, url.substring(4));
                            return;
                        }
                        if (!url.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            g(url, characterStyle, nj6Var, f31.A(url) ? false : !z && (((characterStyle instanceof fbe) && !url.startsWith("mailto:")) || an.I3(url)));
                            return;
                        }
                        Activity parentActivity = eVar.getParentActivity();
                        if (!url.contains("://")) {
                            url = "https://".concat(url);
                        }
                        f31.u(parentActivity, url);
                        return;
                    }
                    return;
                }
                String url2 = ((dbe) characterStyle).getURL();
                if (url2 != null) {
                    if (url2.startsWith("tel:")) {
                        l(nj6Var, characterStyle, url2.substring(4));
                        return;
                    }
                    if (url2.startsWith("tonaddress:")) {
                        m(nj6Var, characterStyle, url2.substring(11));
                        return;
                    }
                    if (url2.startsWith("card:")) {
                        i(nj6Var, characterStyle, url2.substring(5));
                        return;
                    }
                    if (url2.startsWith("/") || url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) || url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                        return;
                    }
                    String c = f31.c(url2);
                    if (c != null) {
                        String lowerCase = c.toLowerCase();
                        if (url2.startsWith("@")) {
                            a().O3(lowerCase, eVar, 0, d(nj6Var, characterStyle));
                            return;
                        } else {
                            g(url2, characterStyle, nj6Var, false);
                            return;
                        }
                    }
                    if (url2.startsWith("#") || url2.startsWith("$")) {
                        eVar.presentFragment(new uq5(url2, this.b));
                    } else {
                        g(url2, characterStyle, nj6Var, false);
                    }
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, nj6 nj6Var, boolean z) {
        xod xodVar;
        k08 k08Var = this.a;
        if (z || an.I3(str)) {
            dl.o0(k08Var, str, true, true, true, (!(characterStyle instanceof fbe) || (xodVar = ((fbe) characterStyle).a) == null || (xodVar.a & 1024) == 0) ? false : true, d(nj6Var, characterStyle), null, this.b);
        } else {
            f31.s(k08Var.getParentActivity(), Uri.parse(str), true, true, d(nj6Var, characterStyle));
        }
    }

    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    public final void h(jba jbaVar, w66 w66Var, nj6 nj6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        Layout layout2;
        ?? r13;
        jbaVar.e(w66Var);
        int u0 = fqd.u0(fqd.X5, this.b);
        if (characterStyle != null && (layout = nj6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = nj6Var.getTotalPaddingLeft() - nj6Var.getScrollX();
                float totalPaddingTop = nj6Var.getTotalPaddingTop() - nj6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    dj6 dj6Var = new dj6(true);
                    dj6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, dj6Var);
                    RectF rectF2 = new RectF();
                    dj6Var.computeBounds(rectF2, true);
                    Layout u5 = hh7.u5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = u5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < u5.getLineCount(); i++) {
                        width = Math.min(width, u5.getLineLeft(i));
                        f = Math.max(f, u5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    layout2 = u5;
                } else {
                    rectF = null;
                    layout2 = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(u0);
                paint.setPathEffect(new CornerPathEffect(an.M(5.0f)));
                dj6 dj6Var2 = new dj6(true);
                dj6Var2.c = true;
                dj6Var2.d(layout2, spanStart, 0.0f);
                layout2.getSelectionPath(spanStart, spanEnd, dj6Var2);
                dj6Var2.a();
                RectF rectF3 = new RectF();
                dj6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(layout2.getPaint());
                textPaint.set(layout2.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ao.cloneSpans(layout2.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    r13 = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    r13 = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan((int) r13), spanEnd, spannableStringBuilder.length(), 33);
                }
                StaticLayout u52 = spannableString != null ? hh7.u5(spannableStringBuilder, textPaint, layout2.getWidth(), 0.0f, r13) : StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, layout2.getWidth())).setAlignment(layout2.getAlignment()).setLineSpacing(nj6Var.getLineSpacingExtra(), nj6Var.getLineSpacingMultiplier()).setIncludePad(nj6Var.getIncludeFontPadding()).setBreakStrategy(nj6Var.getBreakStrategy()).setHyphenationFrequency(nj6Var.getHyphenationFrequency()).build();
                int[] iArr = new int[2];
                nj6Var.getLocationOnScreen(iArr);
                jbaVar.I = new hba(dj6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, u52);
                int M = (int) ((an.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                jbaVar.I.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    float width2 = rectF3.width() + f2;
                    Point point = an.q;
                    if (width2 > point.x - an.M(8.0f)) {
                        jbaVar.L -= (rectF3.width() + f2) - (point.x - an.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - an.m) - an.n) - an.M(8.0f)) {
                        jbaVar.M -= (rectF3.height() + f3) - (((point.y - an.m) - an.n) - an.M(8.0f));
                    }
                    if (rectF != null) {
                        jbaVar.N = rectF.width() / rectF3.width();
                        jbaVar.O = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(jbaVar);
    }

    public final void i(nj6 nj6Var, CharacterStyle characterStyle, String str) {
        pv1 d = d(nj6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        ccd ccdVar = new ccd();
        ccdVar.number = str;
        d.b = new px2(connectionsManager, connectionsManager.sendRequest(ccdVar, new dq0((Object) this, (Object) d, (Object) nj6Var, (Object) str, (Object) characterStyle, (byte) 11), null, null, 0, a().x3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(nj6 nj6Var, hh7 hh7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        if (tL_messageEntityFormattedDate == null || hh7Var == null) {
            return;
        }
        ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? new ArrayList(Collections.singletonList(hh7Var)) : arrayList;
        k08 k08Var = this.a;
        long e = aee.h(k08Var.getCurrentAccount()).e();
        String A = oo6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
        w66 L = w66.L(k08Var, nj6Var);
        jba e2 = e(L);
        L.b(R.drawable.msg_copy, oo6.M0(2131745896, null), new v08(this, e2, A, (byte) 3), false);
        L.b(R.drawable.msg_calendar2, oo6.M0(2131745897, null), new fl7((Object) this, (Object) L, (Object) hh7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 24), false);
        L.b(R.drawable.msg_notifications, oo6.M0(2131745895, null), new hp1((Object) this, (Object) L, e, (Object) tL_messageEntityFormattedDate, (Object) arrayList2, (Object) e2, (byte) 3), false);
        SpannableString spannableString = new SpannableString(A);
        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
        h(e2, L, nj6Var, characterStyle, spannableString);
    }

    public final void k(nj6 nj6Var, hh7 hh7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        cn7 cn7Var;
        boolean z;
        CharacterStyle characterStyle2;
        boolean z2;
        final cn7 cn7Var2;
        final Activity activity;
        k08 k08Var;
        int i;
        SpannableString spannableString;
        nj6 nj6Var2;
        y08 y08Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        w66 w66Var;
        jba jbaVar;
        SpannableString spannableString3;
        k08 k08Var2 = this.a;
        Activity parentActivity = k08Var2.getParentActivity();
        cn7 cn7Var3 = new cn7(this, hh7Var, characterStyle, (byte) 22);
        w66 L = w66.L(k08Var2, nj6Var);
        jba e = e(L);
        boolean g = f31.g(Uri.parse(str), false, null);
        boolean X2 = a().X2(str);
        if (!X2 || g) {
            cn7Var = cn7Var3;
            z = false;
        } else {
            cn7Var = cn7Var3;
            z = true;
        }
        boolean z3 = str.startsWith("#") || str.startsWith("$");
        boolean startsWith = str.startsWith("mailto:");
        if (startsWith) {
            characterStyle2 = characterStyle;
            z2 = z;
            cn7Var2 = cn7Var;
            activity = parentActivity;
            k08Var = k08Var2;
            i = R.drawable.msg_openin;
        } else {
            int i2 = (!z || z3) ? R.drawable.msg_openin : R.drawable.menu_website;
            String M0 = oo6.M0((!z || z3) ? 2131747382 : 2131747356, null);
            boolean z4 = z3;
            characterStyle2 = characterStyle;
            k08Var = k08Var2;
            i = R.drawable.msg_openin;
            wl7 wl7Var = new wl7(this, z, z4, cn7Var, parentActivity, str, hh7Var, characterStyle2, nj6Var, arrayList);
            z2 = z;
            z3 = z4;
            cn7Var2 = cn7Var;
            activity = parentActivity;
            L.b(i2, M0, wl7Var, false);
        }
        if ((z2 && !z3) || startsWith) {
            final byte b = 0;
            L.b(i, oo6.M0(2131747358, null), new Runnable(this) { // from class: x08
                public final /* synthetic */ y08 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b) {
                        case 0:
                            y08 y08Var2 = this.b;
                            boolean V2 = y08Var2.a().V2(true);
                            cn7 cn7Var4 = cn7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!V2) {
                                dl.l0(activity2, y08Var2.b, str2, true, new ex0((Object) y08Var2, str2, (Object) cn7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                cn7Var4.run();
                                f31.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            y08 y08Var3 = this.b;
                            boolean V22 = y08Var3.a().V2(false);
                            cn7 cn7Var5 = cn7Var2;
                            String str3 = str;
                            if (!V22) {
                                bqd bqdVar = y08Var3.b;
                                Activity activity3 = activity;
                                dl.l0(activity3, bqdVar, str3, false, new o(y08Var3, str3, cn7Var5, activity3));
                                break;
                            } else {
                                cn7Var5.run();
                                f31.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        } else if (!startsWith && !z3 && !g && !X2) {
            final byte b2 = 1;
            L.b(R.drawable.menu_website, oo6.M0(2131747356, null), new Runnable(this) { // from class: x08
                public final /* synthetic */ y08 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (b2) {
                        case 0:
                            y08 y08Var2 = this.b;
                            boolean V2 = y08Var2.a().V2(true);
                            cn7 cn7Var4 = cn7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (!V2) {
                                dl.l0(activity2, y08Var2.b, str2, true, new ex0((Object) y08Var2, str2, (Object) cn7Var4, (Object) activity2, (byte) 13));
                                break;
                            } else {
                                cn7Var4.run();
                                f31.o(activity2, str2, false, null);
                                break;
                            }
                        default:
                            y08 y08Var3 = this.b;
                            boolean V22 = y08Var3.a().V2(false);
                            cn7 cn7Var5 = cn7Var2;
                            String str3 = str;
                            if (!V22) {
                                bqd bqdVar = y08Var3.b;
                                Activity activity3 = activity;
                                dl.l0(activity3, bqdVar, str3, false, new o(y08Var3, str3, cn7Var5, activity3));
                                break;
                            } else {
                                cn7Var5.run();
                                f31.p(str3);
                                break;
                            }
                    }
                }
            }, false);
        }
        boolean z5 = z3;
        L.b(R.drawable.msg_copy, oo6.M0(z3 ? 2131751686 : startsWith ? 2131751684 : 2131751685, null), new yc1((Object) this, startsWith, str, z5, (byte) 4), false);
        byte b3 = 7;
        if (!X2 || z5 || startsWith || str.startsWith("tg:") || !(k08Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
        } else {
            spannableString = null;
            L.b(R.drawable.outline_saved_24, oo6.M0(2131742287, null), new u08(this, str, b3), false);
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            if (!(characterStyle2 instanceof fbe)) {
                nj6Var2 = nj6Var;
                y08Var = this;
                spannableString2 = spannableString;
                characterStyle3 = characterStyle2;
                w66Var = L;
                jbaVar = e;
                y08Var.h(jbaVar, w66Var, nj6Var2, characterStyle3, spannableString2);
            }
            String d = f31.d(((fbe) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, q28.h3).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        }
        nj6Var2 = nj6Var;
        y08Var = this;
        characterStyle3 = characterStyle2;
        w66Var = L;
        jbaVar = e;
        spannableString2 = spannableString3;
        y08Var.h(jbaVar, w66Var, nj6Var2, characterStyle3, spannableString2);
    }

    public final void l(nj6 nj6Var, CharacterStyle characterStyle, String str) {
        pv1 d = d(nj6Var, characterStyle);
        k08 k08Var = this.a;
        a03 r = a03.r(k08Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.o0.get(wm8.i(str, false));
        jg5 jg5Var = new jg5(this, nj6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User b2 = a().b2(Long.valueOf(tL_contact.user_id));
            if (b2 != null) {
                jg5Var.a(b2);
                return;
            } else {
                k08Var.getMessagesStorage().a.b(new cn7(this, tL_contact, jg5Var, (byte) 23));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(k08Var.getCurrentAccount());
        e0d e0dVar = new e0d();
        e0dVar.phone = wm8.i(str, false);
        d.b = new px2(connectionsManager, connectionsManager.sendRequest(e0dVar, new oi5(this, d, jg5Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(nj6 nj6Var, CharacterStyle characterStyle, String str) {
        c F = c.F(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        sna snaVar = new sna(this, nj6Var, isValidAddress, str, userArr, characterStyle);
        if (!isValidAddress) {
            snaVar.run();
            return;
        }
        pv1 d = d(nj6Var, characterStyle);
        boolean[] zArr = {false};
        if (d != null) {
            d.b = new ip1(zArr, (byte) 7);
            d.d();
        }
        F.p0(new jp1(this, zArr, d, userArr, snaVar, (byte) 8), str);
    }
}
