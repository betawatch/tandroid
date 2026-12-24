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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class yab extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new yab());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        gu5 gu5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        zab zabVar = (zab) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) ykcVar.H;
        boolean z6 = ykcVar.r;
        int i4 = zabVar.a;
        SpannableString spannableString2 = zabVar.w;
        SpannableString spannableString3 = zabVar.x;
        mf0 mf0Var = zabVar.d;
        ad0 ad0Var = zabVar.b;
        TextView textView = zabVar.r;
        TextView textView2 = zabVar.s;
        mf0 mf0Var2 = zabVar.c;
        TextView textView3 = zabVar.f;
        Integer num = 0;
        ud6 ud6Var = zabVar.n;
        long n = qi3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        zabVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = zabVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = bm.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        ud6Var.setVisibility(zabVar.y ? 0 : 8);
        textView.setTextSize(1, zabVar.y ? 13.0f : 14.0f);
        textView.setText(wi6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", wi6.M0(2131744511, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", wi6.M0(2131744591, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", wi6.M0(2131744534, null)));
        }
        mf0Var2.setTranslationX(0.0f);
        mf0Var2.setTranslationY(0.0f);
        mf0Var.setVisibility(8);
        mf0Var2.setRoundRadius(bm.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            mf0Var2.setImageDrawable(new c6b(mf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(wi6.M0(2131749823, null));
            ud6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            mf0Var2.setImageDrawable(new c6b(mf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(wi6.M0(2131749825, null));
            ud6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (moc.C(n)) {
                        str = wi6.M0(2131744406, null);
                        mf0Var2.setImageDrawable(zab.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User Z1 = pk7.u1(i4).Z1(Long.valueOf(n));
                        z3 = Z1 == null;
                        ad0Var.q(Z1);
                        mf0Var2.g(Z1, ad0Var);
                        str = moc.r(Z1);
                    } else {
                        TLRPC.Chat M0 = pk7.u1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        ad0Var.p(M0);
                        mf0Var2.g(M0, ad0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        nu5 nu5Var = new nu5(16.0f, i4, ud6Var);
                        nu5Var.a(4.0f);
                        nu5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(nu5Var, 0, 1, 33);
                        fbb.g1(nu5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new bn(starsTransaction.stargift.getDocument(), ud6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) wi6.M0(z11 ? 2131744694 : 2131744699, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) wi6.M0(z11 ? 2131744698 : 2131744695, null));
                            }
                            ud6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new bn(starsTransaction.stargift.getDocument(), ud6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) wi6.M0(z12 ? 2131744694 : 2131744697, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) wi6.M0(z12 ? 2131744696 : 2131744695, null));
                            }
                            ud6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            ud6Var.setText(TextUtils.concat(spannableString4, " ", wi6.M0(2131749830, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                ud6Var.setText(wi6.M0(z14 ? 2131744692 : 2131744693, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    ud6Var.setText(TextUtils.concat(spannableString4, " ", wi6.M0(z15 ? 2131749829 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749826 : 2131749827 : 2131749828, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749832;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749831;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749823;
                                        ud6Var.setText(TextUtils.concat(spannableString4, " ", wi6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749824;
                                    }
                                    str2 = null;
                                    ud6Var.setText(TextUtils.concat(spannableString4, " ", wi6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            ud6Var.setVisibility(0);
                            ud6Var.setText(wi6.M0(2131744411, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            ud6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            ud6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        ud6Var.setVisibility(z3 ? 8 : 0);
                        ud6Var.setText(wi6.M0(starsTransaction.reaction ? 2131744425 : 2131744426, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        ud6Var.setVisibility(z3 ? 8 : 0);
                        ud6Var.setText(wi6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        ud6Var.setVisibility(z3 ? 8 : 0);
                        ud6Var.setText(wi6.M0(2131744416, null));
                    } else if (z8) {
                        textView3.setText(str);
                        ud6Var.setVisibility(z3 ? 8 : 0);
                        ud6Var.setText(wi6.a0(null, null, 2131744642, fc.K0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        ud6Var.setVisibility(z3 ? 8 : 0);
                        ud6Var.setText(wi6.M0(2131744583, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        ud6Var.setVisibility(z3 ? 8 : 0);
                        ud6Var.setText(wi6.M0(2131744574, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        ud6Var.setVisibility(z3 ? 8 : 0);
                        ud6Var.setText(wi6.M0(2131744512, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            nu5 nu5Var2 = new nu5(14.0f, i4, ud6Var);
                            nu5Var2.a(4.0f);
                            nu5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(nu5Var2, 0, 1, 33);
                            nu5Var2.b.b0(gu5.p(vbd.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            ud6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            ud6Var.setText(sy3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), ud6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            ud6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            ud6Var.setText(sy3.m(str5 != null ? str5 : "", ud6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            ud6Var.setVisibility(0);
                            ud6Var.setText(wi6.M0(2131744685, null));
                        } else {
                            textView3.setText(wi6.M0(2131744685, null));
                            ud6Var.setVisibility(z3 ? 8 : 0);
                            ud6Var.setText(str);
                        }
                        zabVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            mf0 mf0Var3 = i7 == 0 ? mf0Var2 : mf0Var;
                            mf0Var3.setRoundRadius(bm.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                gu5 i9 = gu5.i(uf4.y(messageMedia.photo.sizes, bm.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                gu5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    gu5Var = gu5.c(uf4.y(messageMedia.document.thumbs, bm.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    gu5Var = null;
                                }
                            }
                            mf0Var3.setVisibility(i2);
                            Integer num2 = num;
                            mf0Var3.k(gu5Var, "46_46", null, null, null, num2);
                            zabVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < zabVar.e) {
                            mf0 mf0Var4 = i10 == 0 ? mf0Var2 : mf0Var;
                            float f = i10;
                            mf0Var4.setTranslationX(((f - (zabVar.e / 2.0f)) * bm.M(4.33f)) + bm.M(2.0f));
                            mf0Var4.setTranslationY((f - (zabVar.e / 2.0f)) * bm.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(wi6.M0(2131744440, null));
                        ud6Var.setText(wi6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        mf0Var2.setImageDrawable(zab.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(wi6.M0(2131744427, null));
                            mf0Var2.setImageDrawable(zab.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(wi6.M0(2131744427, null));
                            mf0Var2.setImageDrawable(zab.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(wi6.M0(2131744583, null));
                                ud6Var.setText(wi6.M0(z2 ? 2131744409 : 2131744406, null));
                                ud6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744432;
                                        textView3.setText(wi6.M0(i, null));
                                    }
                                }
                                i = 2131744402;
                                textView3.setText(wi6.M0(i, null));
                            }
                            mf0Var2.setImageDrawable(zab.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(wi6.M0(2131744442, null));
                            mf0Var2.setImageDrawable(zab.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(wi6.M0(2131744404, null));
                            mf0Var2.setImageDrawable(zab.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(wi6.M0(2131744443, null));
                            mf0Var2.setImageDrawable(zab.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            mf0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    r1c.X(textView2, p0c.dk, null);
                    textView2.setText(TextUtils.concat("+", fbb.H0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        r1c.X(textView2, p0c.fk, null);
                        textView2.setText(TextUtils.concat(fbb.H0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                zabVar.E = z5;
                zabVar.setWillNotDraw(!z5);
            }
            mf0Var2.setImageDrawable(zab.a(44, "search"));
            textView3.setText(wi6.M0(2131744417, null));
            ud6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        r1c.X(textView2, p0c.dk, null);
        textView2.setText(TextUtils.concat("+", fbb.H0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        zabVar.E = z5;
        zabVar.setWillNotDraw(!z5);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new zab(i, k0cVar, context);
    }
}
