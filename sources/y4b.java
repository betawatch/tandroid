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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y4b extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new y4b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // aec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        cr5 cr5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        z4b z4bVar = (z4b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) becVar.H;
        boolean z6 = becVar.r;
        int i4 = z4bVar.a;
        SpannableString spannableString2 = z4bVar.w;
        SpannableString spannableString3 = z4bVar.x;
        af0 af0Var = z4bVar.d;
        oc0 oc0Var = z4bVar.b;
        TextView textView = z4bVar.r;
        TextView textView2 = z4bVar.s;
        af0 af0Var2 = z4bVar.c;
        TextView textView3 = z4bVar.f;
        Integer num = 0;
        ma6 ma6Var = z4bVar.n;
        long n = uh3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        z4bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = z4bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = ol.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        ma6Var.setVisibility(z4bVar.y ? 0 : 8);
        textView.setTextSize(1, z4bVar.y ? 13.0f : 14.0f);
        textView.setText(of6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", of6.M0(2131744673, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", of6.M0(2131744753, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", of6.M0(2131744696, null)));
        }
        af0Var2.setTranslationX(0.0f);
        af0Var2.setTranslationY(0.0f);
        af0Var.setVisibility(8);
        af0Var2.setRoundRadius(ol.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            af0Var2.setImageDrawable(new d0b(af0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(of6.M0(2131749861, null));
            ma6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            af0Var2.setImageDrawable(new d0b(af0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(of6.M0(2131749863, null));
            ma6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (lhc.C(n)) {
                        str = of6.M0(2131744568, null);
                        af0Var2.setImageDrawable(z4b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        oc0Var.q(X1);
                        af0Var2.g(X1, oc0Var);
                        str = lhc.r(X1);
                    } else {
                        TLRPC.Chat M0 = yg7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        oc0Var.p(M0);
                        af0Var2.g(M0, oc0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        kr5 kr5Var = new kr5(16.0f, i4, ma6Var);
                        kr5Var.a(4.0f);
                        kr5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(kr5Var, 0, 1, 33);
                        e5b.f1(kr5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new om(starsTransaction.stargift.getDocument(), ma6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) of6.M0(z11 ? 2131744856 : 2131744861, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) of6.M0(z11 ? 2131744860 : 2131744857, null));
                            }
                            ma6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new om(starsTransaction.stargift.getDocument(), ma6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) of6.M0(z12 ? 2131744856 : 2131744859, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) of6.M0(z12 ? 2131744858 : 2131744857, null));
                            }
                            ma6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            ma6Var.setText(TextUtils.concat(spannableString4, " ", of6.M0(2131749868, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                ma6Var.setText(of6.M0(z14 ? 2131744854 : 2131744855, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    ma6Var.setText(TextUtils.concat(spannableString4, " ", of6.M0(z15 ? 2131749867 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749870;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749869;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749861;
                                        ma6Var.setText(TextUtils.concat(spannableString4, " ", of6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749862;
                                    }
                                    str2 = null;
                                    ma6Var.setText(TextUtils.concat(spannableString4, " ", of6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            ma6Var.setVisibility(0);
                            ma6Var.setText(of6.M0(2131744573, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            ma6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            ma6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        ma6Var.setVisibility(z3 ? 8 : 0);
                        ma6Var.setText(of6.M0(starsTransaction.reaction ? 2131744587 : 2131744588, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        ma6Var.setVisibility(z3 ? 8 : 0);
                        ma6Var.setText(of6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        ma6Var.setVisibility(z3 ? 8 : 0);
                        ma6Var.setText(of6.M0(2131744578, null));
                    } else if (z8) {
                        textView3.setText(str);
                        ma6Var.setVisibility(z3 ? 8 : 0);
                        ma6Var.setText(of6.a0(null, null, 2131744804, cc.J0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        ma6Var.setVisibility(z3 ? 8 : 0);
                        ma6Var.setText(of6.M0(2131744745, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        ma6Var.setVisibility(z3 ? 8 : 0);
                        ma6Var.setText(of6.M0(2131744736, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        ma6Var.setVisibility(z3 ? 8 : 0);
                        ma6Var.setText(of6.M0(2131744674, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            kr5 kr5Var2 = new kr5(14.0f, i4, ma6Var);
                            kr5Var2.a(4.0f);
                            kr5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(kr5Var2, 0, 1, 33);
                            kr5Var2.b.d0(cr5.p(a4d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            ma6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            ma6Var.setText(sx3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), ma6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            ma6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            ma6Var.setText(sx3.m(str5 != null ? str5 : "", ma6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            ma6Var.setVisibility(0);
                            ma6Var.setText(of6.M0(2131744847, null));
                        } else {
                            textView3.setText(of6.M0(2131744847, null));
                            ma6Var.setVisibility(z3 ? 8 : 0);
                            ma6Var.setText(str);
                        }
                        z4bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            af0 af0Var3 = i7 == 0 ? af0Var2 : af0Var;
                            af0Var3.setRoundRadius(ol.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                cr5 i9 = cr5.i(pe4.x(messageMedia.photo.sizes, ol.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                cr5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    cr5Var = cr5.c(pe4.x(messageMedia.document.thumbs, ol.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    cr5Var = null;
                                }
                            }
                            af0Var3.setVisibility(i2);
                            Integer num2 = num;
                            af0Var3.k(cr5Var, "46_46", null, null, null, num2);
                            z4bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < z4bVar.e) {
                            af0 af0Var4 = i10 == 0 ? af0Var2 : af0Var;
                            float f = i10;
                            af0Var4.setTranslationX(((f - (z4bVar.e / 2.0f)) * ol.M(4.33f)) + ol.M(2.0f));
                            af0Var4.setTranslationY((f - (z4bVar.e / 2.0f)) * ol.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(of6.M0(2131744602, null));
                        ma6Var.setText(of6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        af0Var2.setImageDrawable(z4b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(of6.M0(2131744589, null));
                            af0Var2.setImageDrawable(z4b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(of6.M0(2131744589, null));
                            af0Var2.setImageDrawable(z4b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(of6.M0(2131744745, null));
                                ma6Var.setText(of6.M0(z2 ? 2131744571 : 2131744568, null));
                                ma6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744594;
                                        textView3.setText(of6.M0(i, null));
                                    }
                                }
                                i = 2131744564;
                                textView3.setText(of6.M0(i, null));
                            }
                            af0Var2.setImageDrawable(z4b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(of6.M0(2131744604, null));
                            af0Var2.setImageDrawable(z4b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(of6.M0(2131744566, null));
                            af0Var2.setImageDrawable(z4b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(of6.M0(2131744605, null));
                            af0Var2.setImageDrawable(z4b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            af0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    uub.X(textView2, wtb.lk, null);
                    textView2.setText(TextUtils.concat("+", e5b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        uub.X(textView2, wtb.nk, null);
                        textView2.setText(TextUtils.concat(e5b.G0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                z4bVar.E = z5;
                z4bVar.setWillNotDraw(!z5);
            }
            af0Var2.setImageDrawable(z4b.a(44, "search"));
            textView3.setText(of6.M0(2131744579, null));
            ma6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        uub.X(textView2, wtb.lk, null);
        textView2.setText(TextUtils.concat("+", e5b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        z4bVar.E = z5;
        z4bVar.setWillNotDraw(!z5);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new z4b(i, rtbVar, context);
    }
}
