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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class z4b extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new z4b());
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x078d  */
    @Override // bec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        SpannableString spannableString;
        int M;
        boolean z2;
        int i;
        boolean z3;
        String str;
        int i2;
        boolean z4;
        er5 er5Var;
        int i3;
        String str2;
        long j;
        boolean z5;
        a5b a5bVar = (a5b) view;
        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) cecVar.H;
        boolean z6 = cecVar.r;
        int i4 = a5bVar.a;
        SpannableString spannableString2 = a5bVar.w;
        SpannableString spannableString3 = a5bVar.x;
        bf0 bf0Var = a5bVar.d;
        pc0 pc0Var = a5bVar.b;
        TextView textView = a5bVar.r;
        TextView textView2 = a5bVar.s;
        bf0 bf0Var2 = a5bVar.c;
        TextView textView3 = a5bVar.f;
        Integer num = 0;
        oa6 oa6Var = a5bVar.n;
        long n = vh3.n(starsTransaction.peer.peer);
        boolean z7 = starsTransaction.amount instanceof TL_stars.TL_starsTonAmount;
        int i5 = starsTransaction.flags;
        boolean z8 = (i5 & 131072) == 0 && (i5 & 65536) != 0;
        boolean z9 = !(n == 0 || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details || starsTransaction.posts_search) || starsTransaction.subscription || starsTransaction.floodskip || !(starsTransaction.stargift == null || starsTransaction.stargift_upgrade || starsTransaction.stargift_drop_original_details) || (starsTransaction.gift && (starsTransaction.peer instanceof TL_stars.TL_starsTransactionPeerFragment));
        a5bVar.y = z9;
        boolean z10 = z9;
        LinearLayout.LayoutParams layoutParams = a5bVar.h;
        if (z10) {
            spannableString = spannableString2;
            M = 0;
        } else {
            spannableString = spannableString2;
            M = pl.M(4.33f);
        }
        layoutParams.bottomMargin = M;
        oa6Var.setVisibility(a5bVar.y ? 0 : 8);
        textView.setTextSize(1, a5bVar.y ? 13.0f : 14.0f);
        textView.setText(qf6.Q(starsTransaction.date));
        if (starsTransaction.refund) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", qf6.M0(2131744671, null)));
        } else if (starsTransaction.failed) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", qf6.M0(2131744751, null)));
        } else if (starsTransaction.pending) {
            textView.setText(TextUtils.concat(textView.getText(), " — ", qf6.M0(2131744694, null)));
        }
        bf0Var2.setTranslationX(0.0f);
        bf0Var2.setTranslationY(0.0f);
        bf0Var.setVisibility(8);
        bf0Var2.setRoundRadius(pl.M(46.0f));
        if (starsTransaction.stargift_upgrade && starsTransaction.stargift != null) {
            bf0Var2.setImageDrawable(new e0b(bf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(qf6.M0(2131749861, null));
            oa6Var.setVisibility(8);
        } else if (starsTransaction.stargift_drop_original_details && starsTransaction.stargift != null) {
            bf0Var2.setImageDrawable(new e0b(bf0Var2, starsTransaction.stargift, 46, 0.25f));
            textView3.setText(qf6.M0(2131749863, null));
            oa6Var.setVisibility(8);
        } else {
            if (!starsTransaction.posts_search) {
                if (n != 0) {
                    if (mhc.C(n)) {
                        str = qf6.M0(2131744566, null);
                        bf0Var2.setImageDrawable(a5b.a(44, "fragment"));
                        z3 = false;
                    } else if (n >= 0) {
                        TLRPC.User X1 = ah7.s1(i4).X1(Long.valueOf(n));
                        z3 = X1 == null;
                        pc0Var.q(X1);
                        bf0Var2.g(X1, pc0Var);
                        str = mhc.r(X1);
                    } else {
                        TLRPC.Chat M0 = ah7.s1(i4).M0(Long.valueOf(-n));
                        z3 = M0 == null;
                        pc0Var.p(M0);
                        bf0Var2.g(M0, pc0Var);
                        str = M0 == null ? "" : M0.title;
                    }
                    if (starsTransaction.stargift != null) {
                        mr5 mr5Var = new mr5(16.0f, i4, oa6Var);
                        mr5Var.a(4.0f);
                        mr5Var.f = false;
                        SpannableString spannableString4 = new SpannableString("x");
                        spannableString4.setSpan(mr5Var, 0, 1, 33);
                        f5b.f1(mr5Var.b, starsTransaction.stargift, 16);
                        textView3.setText(str);
                        if (starsTransaction.offer) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            spannableStringBuilder.setSpan(new pm(starsTransaction.stargift.getDocument(), oa6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative = starsTransaction.amount.negative();
                            boolean z11 = starsTransaction.refund;
                            if (negative) {
                                spannableStringBuilder.append((CharSequence) qf6.M0(z11 ? 2131744854 : 2131744859, null));
                            } else {
                                spannableStringBuilder.append((CharSequence) qf6.M0(z11 ? 2131744858 : 2131744855, null));
                            }
                            oa6Var.setText(spannableStringBuilder);
                        } else if (starsTransaction.stargift_resale) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                            spannableStringBuilder2.setSpan(new pm(starsTransaction.stargift.getDocument(), oa6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
                            boolean negative2 = starsTransaction.amount.negative();
                            boolean z12 = starsTransaction.refund;
                            if (negative2) {
                                spannableStringBuilder2.append((CharSequence) qf6.M0(z12 ? 2131744854 : 2131744857, null));
                            } else {
                                spannableStringBuilder2.append((CharSequence) qf6.M0(z12 ? 2131744856 : 2131744855, null));
                            }
                            oa6Var.setText(spannableStringBuilder2);
                        } else if (starsTransaction.stargift_prepaid_upgrade) {
                            oa6Var.setText(TextUtils.concat(spannableString4, " ", qf6.M0(2131749868, null)));
                        } else {
                            boolean z13 = starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique;
                            boolean z14 = starsTransaction.refund;
                            if (z13) {
                                oa6Var.setText(qf6.M0(z14 ? 2131744852 : 2131744853, null));
                            } else {
                                boolean z15 = starsTransaction.stargift_auction_bid;
                                if (z14) {
                                    oa6Var.setText(TextUtils.concat(spannableString4, " ", qf6.M0(z15 ? 2131749867 : starsTransaction.amount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749864 : 2131749865 : 2131749866, null)));
                                } else {
                                    if (z15) {
                                        i3 = 2131749870;
                                    } else if (starsTransaction.amount.amount > 0) {
                                        i3 = 2131749869;
                                    } else if (starsTransaction.stargift_upgrade) {
                                        str2 = null;
                                        i3 = 2131749861;
                                        oa6Var.setText(TextUtils.concat(spannableString4, " ", qf6.M0(i3, str2)));
                                    } else {
                                        i3 = 2131749862;
                                    }
                                    str2 = null;
                                    oa6Var.setText(TextUtils.concat(spannableString4, " ", qf6.M0(i3, str2)));
                                }
                            }
                        }
                    } else if (starsTransaction.subscription) {
                        textView3.setText(str);
                        int i6 = starsTransaction.subscription_period;
                        if (i6 == 2592000) {
                            oa6Var.setVisibility(0);
                            oa6Var.setText(qf6.M0(2131744571, null));
                        } else {
                            String str3 = i6 == 300 ? "5 minutes" : "Minute";
                            oa6Var.setVisibility(0);
                            Locale locale = Locale.US;
                            oa6Var.setText(str3.concat(" subscription fee"));
                        }
                    } else if (starsTransaction.phonegroup_message) {
                        textView3.setText(str);
                        oa6Var.setVisibility(z3 ? 8 : 0);
                        oa6Var.setText(qf6.M0(starsTransaction.reaction ? 2131744585 : 2131744586, null));
                    } else if (starsTransaction.paid_message) {
                        textView3.setText(str);
                        oa6Var.setVisibility(z3 ? 8 : 0);
                        oa6Var.setText(qf6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages));
                    } else if (starsTransaction.premium_gift) {
                        textView3.setText(str);
                        oa6Var.setVisibility(z3 ? 8 : 0);
                        oa6Var.setText(qf6.M0(2131744576, null));
                    } else if (z8) {
                        textView3.setText(str);
                        oa6Var.setVisibility(z3 ? 8 : 0);
                        oa6Var.setText(qf6.a0(null, null, 2131744802, cc.J0(starsTransaction.starref_commission_permille)));
                    } else if (starsTransaction.gift) {
                        textView3.setText(str);
                        oa6Var.setVisibility(z3 ? 8 : 0);
                        oa6Var.setText(qf6.M0(2131744743, null));
                    } else if ((starsTransaction.flags & TLObject.FLAG_13) != 0) {
                        textView3.setText(str);
                        oa6Var.setVisibility(z3 ? 8 : 0);
                        oa6Var.setText(qf6.M0(2131744734, null));
                    } else if (starsTransaction.reaction) {
                        textView3.setText(str);
                        oa6Var.setVisibility(z3 ? 8 : 0);
                        oa6Var.setText(qf6.M0(2131744672, null));
                    } else if (starsTransaction.extended_media.isEmpty()) {
                        z2 = z7;
                        if (starsTransaction.photo != null) {
                            mr5 mr5Var2 = new mr5(14.0f, i4, oa6Var);
                            mr5Var2.a(4.0f);
                            mr5Var2.f = false;
                            SpannableString spannableString5 = new SpannableString("x");
                            spannableString5.setSpan(mr5Var2, 0, 1, 33);
                            mr5Var2.b.d0(er5.p(b4d.c(starsTransaction.photo)), "14_14", null, null, num, 0);
                            textView3.setText(str);
                            oa6Var.setVisibility(z3 ? 8 : 0);
                            String str4 = starsTransaction.title;
                            oa6Var.setText(tx3.m(TextUtils.concat(spannableString5, " ", str4 != null ? str4 : ""), oa6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        } else {
                            textView3.setText(str);
                            oa6Var.setVisibility(z3 ? 8 : 0);
                            String str5 = starsTransaction.title;
                            oa6Var.setText(tx3.m(str5 != null ? str5 : "", oa6Var.getPaint().getFontMetricsInt(), false, null, 0));
                        }
                    } else {
                        if (z6) {
                            textView3.setText(str);
                            oa6Var.setVisibility(0);
                            oa6Var.setText(qf6.M0(2131744845, null));
                        } else {
                            textView3.setText(qf6.M0(2131744845, null));
                            oa6Var.setVisibility(z3 ? 8 : 0);
                            oa6Var.setText(str);
                        }
                        a5bVar.e = 0;
                        int i7 = 0;
                        for (int i8 = 2; i7 < Math.min(i8, starsTransaction.extended_media.size()); i8 = 2) {
                            TLRPC.MessageMedia messageMedia = starsTransaction.extended_media.get(i7);
                            bf0 bf0Var3 = i7 == 0 ? bf0Var2 : bf0Var;
                            bf0Var3.setRoundRadius(pl.M(12.0f));
                            if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                                i2 = 0;
                                er5 i9 = er5.i(qe4.x(messageMedia.photo.sizes, pl.M(46.0f), true, null, false), messageMedia.photo);
                                z4 = z7;
                                er5Var = i9;
                            } else {
                                i2 = 0;
                                if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                                    boolean z16 = z7;
                                    er5Var = er5.c(qe4.x(messageMedia.document.thumbs, pl.M(46.0f), true, null, false), messageMedia.document);
                                    z4 = z16;
                                } else {
                                    z4 = z7;
                                    er5Var = null;
                                }
                            }
                            bf0Var3.setVisibility(i2);
                            Integer num2 = num;
                            bf0Var3.k(er5Var, "46_46", null, null, null, num2);
                            a5bVar.e++;
                            i7++;
                            z7 = z4;
                            num = num2;
                        }
                        z2 = z7;
                        int i10 = 0;
                        while (i10 < a5bVar.e) {
                            bf0 bf0Var4 = i10 == 0 ? bf0Var2 : bf0Var;
                            float f = i10;
                            bf0Var4.setTranslationX(((f - (a5bVar.e / 2.0f)) * pl.M(4.33f)) + pl.M(2.0f));
                            bf0Var4.setTranslationY((f - (a5bVar.e / 2.0f)) * pl.M(4.33f));
                            i10++;
                        }
                    }
                } else {
                    z2 = z7;
                    if (starsTransaction.floodskip) {
                        textView3.setText(qf6.M0(2131744600, null));
                        oa6Var.setText(qf6.H(',', "StarsTransactionFloodskipMessages", starsTransaction.floodskip_number));
                        bf0Var2.setImageDrawable(a5b.a(44, "api"));
                    } else {
                        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            textView3.setText(qf6.M0(2131744587, null));
                            bf0Var2.setImageDrawable(a5b.a(44, "ios"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            textView3.setText(qf6.M0(2131744587, null));
                            bf0Var2.setImageDrawable(a5b.a(44, "android"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction.gift) {
                                textView3.setText(qf6.M0(2131744743, null));
                                oa6Var.setText(qf6.M0(z2 ? 2131744569 : 2131744566, null));
                                oa6Var.setVisibility(0);
                            } else {
                                if (!z6) {
                                    boolean z17 = starsTransaction.refund;
                                    TL_stars.StarsAmount starsAmount = starsTransaction.amount;
                                    if (!z17 ? !starsAmount.negative() : !starsAmount.positive()) {
                                        i = 2131744592;
                                        textView3.setText(qf6.M0(i, null));
                                    }
                                }
                                i = 2131744562;
                                textView3.setText(qf6.M0(i, null));
                            }
                            bf0Var2.setImageDrawable(a5b.a(44, "fragment"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                            textView3.setText(qf6.M0(2131744602, null));
                            bf0Var2.setImageDrawable(a5b.a(44, "premiumbot"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerUnsupported) {
                            textView3.setText(qf6.M0(2131744564, null));
                            bf0Var2.setImageDrawable(a5b.a(44, "?"));
                        } else if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds) {
                            textView3.setText(qf6.M0(2131744603, null));
                            bf0Var2.setImageDrawable(a5b.a(44, "ads"));
                        } else {
                            textView3.setText("");
                            bf0Var2.setImageDrawable(null);
                        }
                    }
                }
                TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
                j = starsAmount2.amount;
                if (j <= 0 || (j == 0 && starsAmount2.nanos > 0)) {
                    textView2.setVisibility(0);
                    uub.X(textView2, wtb.lk, null);
                    textView2.setText(TextUtils.concat("+", f5b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
                    z5 = z;
                } else {
                    if (j < 0 || (j == 0 && starsAmount2.nanos < 0)) {
                        textView2.setVisibility(0);
                        uub.X(textView2, wtb.nk, null);
                        textView2.setText(TextUtils.concat(f5b.G0(starsTransaction.amount), " ", z2 ? spannableString3 : spannableString));
                    } else {
                        textView2.setVisibility(8);
                    }
                    z5 = z;
                }
                a5bVar.E = z5;
                a5bVar.setWillNotDraw(!z5);
            }
            bf0Var2.setImageDrawable(a5b.a(44, "search"));
            textView3.setText(qf6.M0(2131744577, null));
            oa6Var.setVisibility(8);
        }
        z2 = z7;
        TL_stars.StarsAmount starsAmount22 = starsTransaction.amount;
        j = starsAmount22.amount;
        if (j <= 0) {
        }
        textView2.setVisibility(0);
        uub.X(textView2, wtb.lk, null);
        textView2.setText(TextUtils.concat("+", f5b.G0(starsTransaction.amount), " ", !z2 ? spannableString3 : spannableString));
        z5 = z;
        a5bVar.E = z5;
        a5bVar.setWillNotDraw(!z5);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new a5b(i, stbVar, context);
    }
}
