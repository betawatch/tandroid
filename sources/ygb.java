// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ygb extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ygb());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // yqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        qy5 qy5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        zgb zgbVar = (zgb) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) zqcVar.H;
        boolean z6 = zqcVar.r;
        int i4 = zgbVar.a;
        SpannableString spannableString2 = zgbVar.w;
        SpannableString spannableString3 = zgbVar.x;
        xf0 xf0Var = zgbVar.d;
        ld0 ld0Var = zgbVar.b;
        TextView textView = zgbVar.r;
        TextView textView2 = zgbVar.s;
        xf0 xf0Var2 = zgbVar.c;
        TextView textView3 = zgbVar.f;
        Integer num = 0;
        mi6 mi6Var = zgbVar.n;
        long n = gl3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        zgbVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = zgbVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = cm.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        mi6Var.setVisibility(zgbVar.y ? 0 : 8);
        textView.setTextSize(1, zgbVar.y ? 13.0f : 14.0f);
        textView.setText(on6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", on6.M0(2131744554, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", on6.M0(2131744634, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", on6.M0(2131744577, null)));
        }
        xf0Var2.setTranslationX(0.0f);
        xf0Var2.setTranslationY(0.0f);
        xf0Var.setVisibility(8);
        xf0Var2.setRoundRadius(cm.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            xf0Var2.setImageDrawable(new dcb(xf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(on6.M0(2131749836, null));
            mi6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            xf0Var2.setImageDrawable(new dcb(xf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(on6.M0(2131749838, null));
            mi6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (muc.C(n)) {
                        str = on6.M0(2131744449, null);
                        xf0Var2.setImageDrawable(zgb.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = ep7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        ld0Var.q(X1);
                        xf0Var2.g(X1, ld0Var);
                        str = muc.r(X1);
                    } else {
                        TLRPC.Chat M0 = ep7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        ld0Var.p(M0);
                        xf0Var2.g(M0, ld0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        xy5 xy5Var = new xy5(16.0f, i4, mi6Var);
                        xy5Var.a(4.0f);
                        xy5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(xy5Var, 0, 1, 33);
                        fhb.n1(xy5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new cn(starsTransaction.stargift.getDocument(), mi6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) on6.M0(z11 ? 2131744737 : 2131744742, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) on6.M0(z11 ? 2131744741 : 2131744738, null));
                            }
                            mi6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new cn(starsTransaction.stargift.getDocument(), mi6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) on6.M0(z12 ? 2131744737 : 2131744740, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) on6.M0(z12 ? 2131744739 : 2131744738, null));
                            }
                            mi6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            mi6Var.setText(TextUtils.concat(spannableString4, " ", on6.M0(2131749843, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                mi6Var.setText(on6.M0(z14 ? 2131744735 : 2131744736, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    mi6Var.setText(TextUtils.concat(spannableString4, " ", on6.M0(z15 ? 2131749842 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749839 : 2131749840 : 2131749841, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749845;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749844;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749836;
                                        mi6Var.setText(TextUtils.concat(spannableString4, " ", on6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749837;
                                    }
                                    str2 = null;
                                    mi6Var.setText(TextUtils.concat(spannableString4, " ", on6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            mi6Var.setVisibility(0);
                            mi6Var.setText(on6.M0(2131744454, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            mi6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            mi6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        mi6Var.setVisibility(z3 ? 8 : 0);
                        mi6Var.setText(on6.M0(starsTransaction.reaction ? 2131744468 : 2131744469, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        mi6Var.setVisibility(z3 ? 8 : 0);
                        mi6Var.setText(on6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        mi6Var.setVisibility(z3 ? 8 : 0);
                        mi6Var.setText(on6.M0(2131744459, null));
                    } else if (z8) {
                        textView3.setText(str);
                        mi6Var.setVisibility(z3 ? 8 : 0);
                        mi6Var.setText(on6.a0(null, null, 2131744685, fc.R0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        mi6Var.setVisibility(z3 ? 8 : 0);
                        mi6Var.setText(on6.M0(2131744626, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        mi6Var.setVisibility(z3 ? 8 : 0);
                        mi6Var.setText(on6.M0(2131744617, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        mi6Var.setVisibility(z3 ? 8 : 0);
                        mi6Var.setText(on6.M0(2131744555, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            xy5 xy5Var2 = new xy5(14.0f, i4, mi6Var);
                            xy5Var2.a(4.0f);
                            xy5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(xy5Var2, 0, 1, 33);
                            xy5Var2.b.c0(qy5.p(vid.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            mi6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            mi6Var.setText(m14.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), mi6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            mi6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            mi6Var.setText(m14.m(str5 != null ? str5 : "", mi6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            mi6Var.setVisibility(0);
                            mi6Var.setText(on6.M0(2131744728, null));
                        } else {
                            textView3.setText(on6.M0(2131744728, null));
                            mi6Var.setVisibility(z3 ? 8 : 0);
                            mi6Var.setText(str);
                        }
                        zgbVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            xf0 xf0Var3 = i7 == 0 ? xf0Var2 : xf0Var;
                            xf0Var3.setRoundRadius(cm.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                qy5 i9 = qy5.i(kj4.x(messageMedia.photo.sizes, cm.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                qy5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    qy5Var = qy5.c(kj4.x(messageMedia.document.thumbs, cm.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    qy5Var = null;
                                }
                            }
                            xf0Var3.setVisibility(i2);
                            Integer num2 = num;
                            xf0Var3.k(qy5Var, "46_46", null, null, null, num2);
                            zgbVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < zgbVar.e) {
                            xf0 xf0Var4 = i10 == 0 ? xf0Var2 : xf0Var;
                            float f = i10;
                            xf0Var4.setTranslationX(((f - (zgbVar.e / 2.0f)) * cm.M(4.33f)) + cm.M(2.0f));
                            xf0Var4.setTranslationY((f - (zgbVar.e / 2.0f)) * cm.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(on6.M0(2131744483, null));
                        mi6Var.setText(on6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        xf0Var2.setImageDrawable(zgb.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(on6.M0(2131744470, null));
                            xf0Var2.setImageDrawable(zgb.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(on6.M0(2131744470, null));
                            xf0Var2.setImageDrawable(zgb.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(on6.M0(2131744626, null));
                                mi6Var.setText(on6.M0(z2 ? 2131744452 : 2131744449, null));
                                mi6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744475;
                                        textView3.setText(on6.M0(i, null));
                                    }
                                }
                                i = 2131744445;
                                textView3.setText(on6.M0(i, null));
                            }
                            xf0Var2.setImageDrawable(zgb.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(on6.M0(2131744485, null));
                            xf0Var2.setImageDrawable(zgb.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(on6.M0(2131744447, null));
                            xf0Var2.setImageDrawable(zgb.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(on6.M0(2131744486, null));
                            xf0Var2.setImageDrawable(zgb.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            xf0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    m7c.X(textView2, j6c.dk, null);
                    textView2.setText(TextUtils.concat("+", fhb.O0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        m7c.X(textView2, j6c.fk, null);
                        textView2.setText(TextUtils.concat(fhb.O0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                zgbVar.H = z5;
                zgbVar.setWillNotDraw(!z5);
            }
            xf0Var2.setImageDrawable(zgb.a(44, "search"));
            textView3.setText(on6.M0(2131744460, null));
            mi6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        m7c.X(textView2, j6c.dk, null);
        textView2.setText(TextUtils.concat("+", fhb.O0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        zgbVar.H = z5;
        zgbVar.setWillNotDraw(!z5);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new zgb(i, f6cVar, context);
    }
}
