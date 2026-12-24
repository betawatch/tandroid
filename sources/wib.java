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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class wib extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new wib());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // gtc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        xz5 xz5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        xib xibVar = (xib) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) htcVar.H;
        boolean z6 = htcVar.r;
        int i4 = xibVar.a;
        SpannableString spannableString2 = xibVar.w;
        SpannableString spannableString3 = xibVar.x;
        yg0 yg0Var = xibVar.d;
        le0 le0Var = xibVar.b;
        TextView textView = xibVar.r;
        TextView textView2 = xibVar.s;
        yg0 yg0Var2 = xibVar.c;
        TextView textView3 = xibVar.f;
        Integer num = 0;
        vj6 vj6Var = xibVar.n;
        long n = km3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        xibVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = xibVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = cn.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        vj6Var.setVisibility(xibVar.y ? 0 : 8);
        textView.setTextSize(1, xibVar.y ? 13.0f : 14.0f);
        textView.setText(xo6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", xo6.M0(2131744480, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", xo6.M0(2131744560, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", xo6.M0(2131744503, null)));
        }
        yg0Var2.setTranslationX(0.0f);
        yg0Var2.setTranslationY(0.0f);
        yg0Var.setVisibility(8);
        yg0Var2.setRoundRadius(cn.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            yg0Var2.setImageDrawable(new aeb(yg0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(xo6.M0(2131749790, null));
            vj6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            yg0Var2.setImageDrawable(new aeb(yg0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(xo6.M0(2131749792, null));
            vj6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (uwc.C(n)) {
                        str = xo6.M0(2131744375, null);
                        yg0Var2.setImageDrawable(xib.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User a2 = pq7.v1(i4).a2(Long.valueOf(n));
                        z3 = a2 == null;
                        le0Var.q(a2);
                        yg0Var2.g(a2, le0Var);
                        str = uwc.r(a2);
                    } else {
                        TLRPC.Chat N0 = pq7.v1(i4).N0(Long.valueOf(-n));
                        z3 = N0 == null;
                        le0Var.p(N0);
                        yg0Var2.g(N0, le0Var);
                        str = N0 == null ? "" : N0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        e06 e06Var = new e06(16.0f, i4, vj6Var);
                        e06Var.a(4.0f);
                        e06Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(e06Var, 0, 1, 33);
                        djb.n1(e06Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new co(starsTransaction.stargift.getDocument(), vj6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) xo6.M0(z11 ? 2131744663 : 2131744668, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) xo6.M0(z11 ? 2131744667 : 2131744664, null));
                            }
                            vj6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new co(starsTransaction.stargift.getDocument(), vj6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) xo6.M0(z12 ? 2131744663 : 2131744666, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) xo6.M0(z12 ? 2131744665 : 2131744664, null));
                            }
                            vj6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            vj6Var.setText(TextUtils.concat(spannableString4, " ", xo6.M0(2131749797, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                vj6Var.setText(xo6.M0(z14 ? 2131744661 : 2131744662, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    vj6Var.setText(TextUtils.concat(spannableString4, " ", xo6.M0(z15 ? 2131749796 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749793 : 2131749794 : 2131749795, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749799;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749798;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749790;
                                        vj6Var.setText(TextUtils.concat(spannableString4, " ", xo6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749791;
                                    }
                                    str2 = null;
                                    vj6Var.setText(TextUtils.concat(spannableString4, " ", xo6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            vj6Var.setVisibility(0);
                            vj6Var.setText(xo6.M0(2131744380, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            vj6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            vj6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        vj6Var.setVisibility(z3 ? 8 : 0);
                        vj6Var.setText(xo6.M0(starsTransaction.reaction ? 2131744394 : 2131744395, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        vj6Var.setVisibility(z3 ? 8 : 0);
                        vj6Var.setText(xo6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        vj6Var.setVisibility(z3 ? 8 : 0);
                        vj6Var.setText(xo6.M0(2131744385, null));
                    } else if (z8) {
                        textView3.setText(str);
                        vj6Var.setVisibility(z3 ? 8 : 0);
                        vj6Var.setText(xo6.a0(null, null, 2131744611, fc.R0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        vj6Var.setVisibility(z3 ? 8 : 0);
                        vj6Var.setText(xo6.M0(2131744552, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        vj6Var.setVisibility(z3 ? 8 : 0);
                        vj6Var.setText(xo6.M0(2131744543, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        vj6Var.setVisibility(z3 ? 8 : 0);
                        vj6Var.setText(xo6.M0(2131744481, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            e06 e06Var2 = new e06(14.0f, i4, vj6Var);
                            e06Var2.a(4.0f);
                            e06Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(e06Var2, 0, 1, 33);
                            e06Var2.b.c0(xz5.p(kld.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            vj6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            vj6Var.setText(u24.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), vj6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            vj6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            vj6Var.setText(u24.m(str5 != null ? str5 : "", vj6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            vj6Var.setVisibility(0);
                            vj6Var.setText(xo6.M0(2131744654, null));
                        } else {
                            textView3.setText(xo6.M0(2131744654, null));
                            vj6Var.setVisibility(z3 ? 8 : 0);
                            vj6Var.setText(str);
                        }
                        xibVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            yg0 yg0Var3 = i7 == 0 ? yg0Var2 : yg0Var;
                            yg0Var3.setRoundRadius(cn.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                xz5 i9 = xz5.i(ok4.y(messageMedia.photo.sizes, cn.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                xz5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    xz5Var = xz5.c(ok4.y(messageMedia.document.thumbs, cn.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    xz5Var = null;
                                }
                            }
                            yg0Var3.setVisibility(i2);
                            Integer num2 = num;
                            yg0Var3.k(xz5Var, "46_46", null, null, null, num2);
                            xibVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < xibVar.e) {
                            yg0 yg0Var4 = i10 == 0 ? yg0Var2 : yg0Var;
                            float f = i10;
                            yg0Var4.setTranslationX(((f - (xibVar.e / 2.0f)) * cn.M(4.33f)) + cn.M(2.0f));
                            yg0Var4.setTranslationY((f - (xibVar.e / 2.0f)) * cn.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(xo6.M0(2131744409, null));
                        vj6Var.setText(xo6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        yg0Var2.setImageDrawable(xib.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(xo6.M0(2131744396, null));
                            yg0Var2.setImageDrawable(xib.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(xo6.M0(2131744396, null));
                            yg0Var2.setImageDrawable(xib.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(xo6.M0(2131744552, null));
                                vj6Var.setText(xo6.M0(z2 ? 2131744378 : 2131744375, null));
                                vj6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744401;
                                        textView3.setText(xo6.M0(i, null));
                                    }
                                }
                                i = 2131744371;
                                textView3.setText(xo6.M0(i, null));
                            }
                            yg0Var2.setImageDrawable(xib.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(xo6.M0(2131744411, null));
                            yg0Var2.setImageDrawable(xib.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(xo6.M0(2131744373, null));
                            yg0Var2.setImageDrawable(xib.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(xo6.M0(2131744412, null));
                            yg0Var2.setImageDrawable(xib.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            yg0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    n9c.X(textView2, l8c.dk, null);
                    textView2.setText(TextUtils.concat("+", djb.O0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        n9c.X(textView2, l8c.fk, null);
                        textView2.setText(TextUtils.concat(djb.O0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                xibVar.H = z5;
                xibVar.setWillNotDraw(!z5);
            }
            yg0Var2.setImageDrawable(xib.a(44, "search"));
            textView3.setText(xo6.M0(2131744386, null));
            vj6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        n9c.X(textView2, l8c.dk, null);
        textView2.setText(TextUtils.concat("+", djb.O0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        xibVar.H = z5;
        xibVar.setWillNotDraw(!z5);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new xib(i, h8cVar, context);
    }
}
