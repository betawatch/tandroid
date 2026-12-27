// default package

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wib extends bd5 implements a38 {
    public static DecimalFormat A0;
    public static DecimalFormat z0;
    public FrameLayout V;
    public k25 W;
    public vib X;
    public k3b Y;
    public u79 Z;
    public View a0;
    public bp0 b0;
    public bp0 c0;
    public bp0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public u79 k0;
    public hs4 l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public ip o0;
    public TextView p0;
    public z71 q0;
    public af6 r0;
    public z71 s0;
    public csd t0;
    public z71 u0;
    public z71 v0;
    public boolean w0;
    public boolean x0;
    public zb y0;
    public int e0 = -1;
    public final tcb j0 = new tcb((Object) this, (byte) 6);

    public wib() {
        this.Q = true;
    }

    public static CharSequence B1(CharSequence charSequence, boolean z) {
        sie c;
        if (z && (charSequence instanceof Spanned)) {
            for (hr2 hr2Var : (hr2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), hr2.class)) {
                Drawable drawable = hr2Var.c;
                if (drawable != null && !(drawable instanceof sie) && (c = sie.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(hr2Var.c.getBounds());
                    hr2Var.c = c;
                    hr2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public static void K0(wmd wmdVar, int i, TL_stars.StarGift starGift, krd krdVar) {
        TextView textView = (TextView) ((tmd) wmdVar.g(qo6.M0(2131750180, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        zn6 zn6Var = new zn6(textView, an.M(90.0f), 0, krdVar);
        zn6Var.a(ord.q1(0.21f, textView.getPaint().getColor()), ord.q1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(zn6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? qo6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : qo6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(qo6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? qo6.H(',', "Gift2Availability2ValueNone", i3) : qo6.K("Gift2Availability4Value", i2, ',', qo6.E(i3, ',')));
                return;
            }
        }
        final sgb v = sgb.v(i, false);
        final long j = starGift.id;
        final rx9 rx9Var = new rx9(textView, (byte) 16);
        final boolean[] zArr = {false};
        final a38[] a38VarArr = new a38[1];
        a38VarArr[0] = new a38() { // from class: egb
            @Override // a38
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                sgb sgbVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = e38.L3) || (G = (sgbVar = sgb.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                e38.f(sgbVar.a).n(a38VarArr[0], i6);
                rx9Var.a(G);
            }
        };
        int i4 = v.a;
        e38 f = e38.f(i4);
        a38 a38Var = a38VarArr[0];
        int i5 = e38.L3;
        f.a(a38Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            e38.f(i4).n(a38VarArr[0], i5);
            rx9Var.a(G);
        }
    }

    public static void L0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new aib(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder O0(TL_stars.StarsAmount starsAmount) {
        return P0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder P0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 == 0) {
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(qo6.E(Math.abs(starsAmount.amount / 1000000000), c)));
                return spannableStringBuilder;
            }
            String format = A0.format(j / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        } else {
            long j2 = starsAmount.amount;
            int i2 = starsAmount.nanos;
            boolean z = false;
            if (i2 < 0 && j2 > 0) {
                i = -1;
                d = 1.0E9d;
            } else if (i2 <= 0 || j2 >= 0) {
                d = 1.0E9d;
                i = 0;
            } else {
                d = 1.0E9d;
                i = 1;
            }
            long j3 = i + j2;
            if (j2 != 0 ? j2 < 0 : i2 < 0) {
                z = true;
            }
            if (i2 == 0) {
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(qo6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(qo6.E(Math.abs(j3), c)));
            DecimalFormat decimalFormat = A0;
            int i3 = starsAmount.nanos;
            double d2 = i3;
            if (i3 < 0) {
                d2 += d;
            }
            String format2 = decimalFormat.format(d2 / d);
            int indexOf2 = format2.indexOf(".");
            if (indexOf2 >= 0) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) format2.substring(indexOf2));
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), length + 1, spannableStringBuilder.length(), 33);
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Q0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (A0 == null) {
            A0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            String format = A0.format(starsAmount.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(f), indexOf, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
        } else {
            long j = starsAmount.amount;
            int i2 = starsAmount.nanos;
            if (i2 < 0 && j > 0) {
                i = -1;
                d = 1.0E9d;
            } else if (i2 <= 0 || j >= 0) {
                d = 1.0E9d;
                i = 0;
            } else {
                d = 1.0E9d;
                i = 1;
            }
            long j2 = i + j;
            boolean z = j != 0 ? j < 0 : i2 < 0;
            if (Math.abs(j2) > 1000 || starsAmount.nanos == 0) {
                if (starsAmount.amount <= 1000) {
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(qo6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + an.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(qo6.E(Math.abs(j2), c)));
            DecimalFormat decimalFormat = A0;
            int i3 = starsAmount.nanos;
            double d2 = i3;
            if (i3 < 0) {
                d2 += d;
            }
            String format2 = decimalFormat.format(d2 / d);
            int indexOf2 = format2.indexOf(".");
            if (indexOf2 >= 0) {
                int length = spannableStringBuilder.length();
                String substring = format2.substring(indexOf2);
                if (substring.length() > 1) {
                    spannableStringBuilder.append((CharSequence) substring.substring(0, Math.min(substring.length(), 3)));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(f), length + 1, spannableStringBuilder.length(), 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder R0(TL_stars.StarsAmount starsAmount) {
        double d;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            DecimalFormat decimalFormat = A0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                A0 = decimalFormat;
            }
            String format = decimalFormat.format(starsAmount.amount / 1.0E9d);
            spannableStringBuilder.append((CharSequence) format);
            int indexOf = format.indexOf(".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), indexOf, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
        long j = starsAmount.amount;
        int i2 = starsAmount.nanos;
        boolean z = false;
        if (i2 < 0 && j > 0) {
            i = -1;
            d = 1.0E9d;
        } else if (i2 <= 0 || j >= 0) {
            d = 1.0E9d;
            i = 0;
        } else {
            d = 1.0E9d;
            i = 1;
        }
        long j2 = i + j;
        if (j != 0 ? j < 0 : i2 < 0) {
            z = true;
        }
        if (i2 == 0) {
            spannableStringBuilder.append((CharSequence) qo6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(qo6.E(Math.abs(j2), ',')));
        DecimalFormat decimalFormat2 = A0;
        if (decimalFormat2 == null) {
            decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
            A0 = decimalFormat2;
        }
        int i3 = starsAmount.nanos;
        double d2 = i3;
        if (i3 < 0) {
            d2 += d;
        }
        String format2 = decimalFormat2.format(d2 / d);
        int indexOf2 = format2.indexOf(".");
        if (indexOf2 >= 0) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) format2.substring(indexOf2));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.777f), length + 1, spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.M0(2131744537, null));
        return spannableStringBuilder;
    }

    public static String S0(long j) {
        DecimalFormat decimalFormat = z0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            z0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        return (j < 0 ? "-" : "").concat(qo6.E(Math.abs(j / 1000000000), ','));
    }

    public static String T0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return qo6.M0(2131744385, null);
        }
        if (starsTransaction.posts_search) {
            return qo6.M0(2131744389, null);
        }
        if (starsTransaction.premium_gift) {
            return qo6.M0(2131744388, null);
        }
        if (starsTransaction.phonegroup_message) {
            return qo6.M0(starsTransaction.reaction ? 2131744397 : 2131744398, null);
        }
        if (starsTransaction.paid_message) {
            return qo6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return qo6.M0(2131744412, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return qo6.M0(2131744657, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return qo6.a0(null, null, 2131744614, fc.R0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return qo6.M0(2131749796, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return qo6.M0(z3 ? 2131749795 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749792 : 2131749793 : 2131749794, null);
            }
            return qo6.M0(z3 ? 2131749798 : starsAmount.amount > 0 ? 2131749797 : starsTransaction.stargift_upgrade ? 2131749789 : 2131749790, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return qo6.M0(2131744616, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return qo6.M0(2131744546, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return qo6.M0(zfe.D(kq7.w1(i).b2(Long.valueOf(dm3.n(starsTransaction.sent_by)))) ? 2131744554 : 2131744555, null);
            }
            return qo6.M0(2131744555, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = dm3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = mfe.w0;
            if (n >= 0) {
                return zfe.r(kq7.w1(i5).b2(Long.valueOf(n)));
            }
            TLRPC.Chat O0 = kq7.w1(i5).O0(Long.valueOf(-n));
            return O0 == null ? "" : O0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? qo6.M0(2131744414, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? qo6.M0(2131744415, null) : qo6.M0(2131744376, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744404;
                return qo6.M0(i2, null);
            }
        }
        i2 = 2131744374;
        return qo6.M0(i2, null);
    }

    public static SpannableStringBuilder Z0(CharSequence charSequence, float f) {
        return a1(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder a1(CharSequence charSequence, float f, float f2, float f3) {
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString("💎 ");
        hr2 hr2Var = new hr2(R.drawable.diamond, 0);
        hr2Var.d = false;
        hr2Var.r = 0.0f;
        hr2Var.s = f2;
        hr2Var.K = f3;
        hr2Var.L = f;
        hr2Var.M = f;
        spannableString.setSpan(hr2Var, 0, spannableString.length() - 1, 33);
        an.N2(spannableStringBuilder, "💎", "💎️");
        an.N2(spannableStringBuilder, "💎", "💎 ");
        an.N2(spannableStringBuilder, spannableString, "💎");
        an.N2(spannableStringBuilder, "XTR", "XTR ");
        an.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b1(CharSequence charSequence) {
        return c1(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder c1(CharSequence charSequence, float f, hr2[] hr2VarArr) {
        return g1(false, charSequence, f, hr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder d1(CharSequence charSequence, boolean z) {
        return f1(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder e1(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return f1(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder f1(boolean z, CharSequence charSequence, float f, hr2[] hr2VarArr) {
        return g1(z, charSequence, f, hr2VarArr, 0.0f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder g1(boolean z, CharSequence charSequence, float f, hr2[] hr2VarArr, float f2, float f3, float f4) {
        hr2 hr2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (hr2VarArr == null || (hr2Var = hr2VarArr[0]) == null) {
            hr2Var = new hr2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (hr2VarArr != null) {
                hr2VarArr[0] = hr2Var;
            }
        }
        hr2Var.r = f2;
        hr2Var.s = f3;
        hr2Var.K = f4;
        if (z) {
            hr2Var.d = false;
            float f5 = f * 0.2f;
            hr2Var.L = f5;
            hr2Var.M = f5;
        } else {
            hr2Var.L = f;
            hr2Var.M = f;
        }
        spannableString.setSpan(hr2Var, 0, spannableString.length() - 1, 33);
        an.N2(spannableStringBuilder, "⭐", "⭐️");
        an.N2(spannableStringBuilder, "⭐", "⭐ ");
        an.N2(spannableStringBuilder, spannableString, "⭐");
        an.N2(spannableStringBuilder, "XTR", "XTR ");
        an.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder h1(boolean z, String str, hr2[] hr2VarArr) {
        hr2 hr2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (hr2VarArr == null || (hr2Var = hr2VarArr[0]) == null) {
            hr2Var = new hr2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            hr2Var.L = f;
            hr2Var.M = f;
        }
        if (z) {
            hr2Var.d = false;
        }
        if (hr2VarArr != null) {
            hr2VarArr[0] = hr2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(hr2Var, 0, spannableString.length() - 1, 33);
        an.N2(spannableStringBuilder, "⭐", "⭐️");
        an.N2(spannableStringBuilder, "⭐", "⭐ ");
        an.N2(spannableStringBuilder, spannableString, "⭐");
        an.N2(spannableStringBuilder, "XTR", "XTR ");
        an.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder i1(TL_stars.StarsAmount starsAmount, String str, hr2[] hr2VarArr) {
        return j1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, hr2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder j1(boolean z, CharSequence charSequence, float f, hr2[] hr2VarArr) {
        int i;
        String str;
        hr2 hr2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        if (z) {
            str = "TON";
            i = R.drawable.mini_gram_72;
        } else {
            i = R.drawable.star_small_inner;
            str = "⭐";
        }
        SpannableString spannableString = new SpannableString(str.concat(" "));
        if (hr2VarArr != null) {
            hr2Var = hr2VarArr[0];
            if (hr2Var == null) {
                if (hr2VarArr.length > 0) {
                    hr2Var = new hr2(i, 0);
                    hr2VarArr[0] = hr2Var;
                }
            }
            hr2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            hr2Var.L = f;
            hr2Var.M = f;
            spannableString.setSpan(hr2Var, 0, spannableString.length() - 1, 33);
            an.N2(spannableStringBuilder, "⭐", "⭐️");
            an.N2(spannableStringBuilder, "⭐", "⭐ ");
            an.N2(spannableStringBuilder, spannableString, "⭐");
            an.N2(spannableStringBuilder, "XTR", "XTR ");
            an.N2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        hr2Var = new hr2(i, 0);
        hr2Var.d = false;
        if (z) {
        }
        hr2Var.L = f;
        hr2Var.M = f;
        spannableString.setSpan(hr2Var, 0, spannableString.length() - 1, 33);
        an.N2(spannableStringBuilder, "⭐", "⭐️");
        an.N2(spannableStringBuilder, "⭐", "⭐ ");
        an.N2(spannableStringBuilder, spannableString, "⭐");
        an.N2(spannableStringBuilder, "XTR", "XTR ");
        an.N2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static ohb k1(vg0 vg0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final mq3 mq3Var = new mq3(z, i, str, imageReceiver, new boolean[1]);
        mq3Var.run();
        final byte b2 = 0;
        return new ohb(e38.f(i).h(vg0Var, z ? e38.a3 : e38.Z2, new qhe() { // from class: nhb
            @Override // qhe
            public final void a(Object obj) {
                byte b3 = b2;
                mq3 mq3Var2 = mq3Var;
                switch (b3) {
                    case 0:
                        mq3Var2.run();
                        break;
                    default:
                        mq3Var2.run();
                        break;
                }
            }
        }), e38.f(i).h(vg0Var, e38.A0, new qhe() { // from class: nhb
            @Override // qhe
            public final void a(Object obj) {
                byte b3 = b;
                mq3 mq3Var2 = mq3Var;
                switch (b3) {
                    case 0:
                        mq3Var2.run();
                        break;
                    default:
                        mq3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void l1(vg0 vg0Var, ImageReceiver imageReceiver, long j) {
        k1(vg0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void m1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = hk4.y(document.thumbs, i, false, null, false);
        imageReceiver.Y(oz5.b(document), kl4.o(i, i, "_"), oz5.c(y, document), kl4.o(i, i, "_"), bw3.d(document.thumbs, ord.U6, 0.35f, false), 0L, null, null, 0);
    }

    public static void n1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        m1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static ohb o1(vg0 vg0Var, ImageReceiver imageReceiver, int i) {
        return k1(vg0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void p1(vg0 vg0Var, ImageReceiver imageReceiver, long j) {
        k1(vg0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void q1(Context context, int i, long j, TL_stories.Boost boost, krd krdVar) {
        int i2;
        if (context == null) {
            return;
        }
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout j2 = de9.j(context, 1);
        j2.setPadding(0, an.M(20.0f), 0, an.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, tzg.t(-1, e38.f2, 7, 0, 0, 0, 10));
        cib cibVar = new cib(context, 70, 0);
        frameLayout.addView(cibVar, tzg.c(-1.0f, -1));
        k25 k25Var = new k25(context, 1, 2);
        a25 a25Var = k25Var.b;
        a25Var.z = ord.Ok;
        a25Var.A = ord.Pk;
        a25Var.b();
        k25Var.setStarParticlesView(cibVar);
        frameLayout.addView(k25Var, tzg.d(e38.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        k25Var.setPaused(false);
        TextView textView = new TextView(context);
        kl4.w(textView, ord.d5, krdVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        d01[] d01VarArr = new d01[1];
        textView.setText(qo6.H(' ', "BoostStars", (int) boost.stars));
        TextView l = de9.l(j2, textView, tzg.t(-1, -2, 17, 20, 0, 20, 4), context);
        l.setBackground(ord.Z(an.M(20.0f), -6915073));
        l.setTextColor(-1);
        l.setTextSize(1, 11.33f);
        l.setPadding(an.M(4.0f), 0, an.M(8.33f), 0);
        l.setGravity(17);
        l.setTypeface(an.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(qo6.H(' ', "BoostingBoostsCount", i3)));
        hr2 hr2Var = new hr2(R.drawable.mini_boost_badge, 2);
        float M = an.M(0.66f);
        hr2Var.r = 0.0f;
        hr2Var.s = M;
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
        l.setText(spannableStringBuilder);
        j2.addView(l, tzg.t(-2, 20, 17, 20, 4, 20, 4));
        wmd wmdVar = new wmd(context, krdVar);
        wmdVar.o(qo6.M0(2131753582, null), i, j, new ahb(d01VarArr, j, (byte) 6));
        wmdVar.g(qo6.M0(2131753581, null), qo6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = qo6.M0(2131753570, null);
            String M02 = qo6.M0(2131753569, null);
            i2 = 1;
            nya nyaVar = new nya((Object) d01VarArr, j, (Object) boost, (byte) 3);
            d01VarArr = d01VarArr;
            wmdVar.j(M0, M02, nyaVar);
        } else {
            i2 = 1;
        }
        String M03 = qo6.M0(2131753617, null);
        String format = qo6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = qo6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        wmdVar.g(M03, qo6.a0(null, null, 2131742129, objArr), null, null);
        String M04 = qo6.M0(2131753562, null);
        String format3 = qo6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = qo6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        wmdVar.g(M04, qo6.a0(null, null, 2131742129, objArr2), null, null);
        j2.addView(wmdVar, tzg.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        pj6 pj6Var = new pj6(context, krdVar);
        qsd.X(pj6Var, ord.t6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        pj6Var.setTextSize(i2, 14.0f);
        pj6Var.setText(an.S2(qo6.M0(2131744379, null), -1, 0, new cj1(context, b), null));
        pj6Var.setGravity(17);
        j2.addView(pj6Var, tzg.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.i(qo6.M0(2131747396, null), false, true);
        z71Var.setOnClickListener(new g5(d01VarArr, (byte) 5));
        j2.addView(z71Var, tzg.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.Q = j2;
        d01VarArr[0] = h;
        h.U0 = false;
        h.D();
        e T = LaunchActivity.T();
        if (!an.S1() && !an.w1(T)) {
            d01VarArr[0].U(T);
        }
        k25Var.setPaused(false);
        d01VarArr[0].show();
        d01VarArr[0].m(new tcb((Object) k25Var, (byte) 7));
    }

    public static mma r1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, jhe jheVar, krd krdVar) {
        il ilVar = il.a;
        mma mmaVar = new mma(context, krdVar, i, tL_starGiftUnique == null ? hl.h(kq7.w1(i).r4.o.f(), ilVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(il.b) : tL_starGiftUnique.getResellAmount(ilVar), new pu9(jheVar, r8, (byte) 21));
        mma[] mmaVarArr = {mmaVar};
        mmaVar.show();
        return mmaVarArr[0];
    }

    public static void s1(Context context, long j, boolean z, final jhe jheVar, krd krdVar) {
        d01[] d01VarArr;
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        z71 z71Var = null;
        textView.setText(qo6.M0(2131747297, null));
        textView.setTextSize(1, 20.0f);
        int i = ord.A6;
        qsd.X(textView, i, krdVar);
        linearLayout.addView(textView, tzg.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        wa8 wa8Var = new wa8(context, krdVar);
        wa8Var.setForceForceUseCenter(true);
        wa8Var.setText(qo6.M0(2131747298, null));
        wa8Var.setLeftPadding(an.M(36.0f));
        qsd.X(editTextBoldCursor, i, krdVar);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = an.M(16.0f);
        editTextBoldCursor.setPadding(an.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        qsd.C(editTextBoldCursor, ord.fg, krdVar);
        qsd.l(editTextBoldCursor, 36, ord.gg, krdVar);
        editTextBoldCursor.setGravity(qo6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new iw0(wa8Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, tzg.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, tzg.p(-1, -2, 1.0f, e38.D1));
        wa8Var.e(editTextBoldCursor);
        wa8Var.addView(linearLayout2, tzg.e(-1, -2, 48));
        linearLayout.addView(wa8Var, tzg.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        qsd.X(textView2, ord.u6, null);
        wa8Var.addView(textView2, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        pj6 pj6Var = new pj6(context, null);
        pj6Var.setText(an.I2(an.S2(qo6.M0(2131747300, null), -1, 0, new cj1(context, (byte) 18), null), true));
        pj6Var.setTextSize(1, 12.0f);
        qsd.X(pj6Var, ord.t6, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        linearLayout.addView(pj6Var, tzg.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final z71 g = ayb.g(24, krdVar, context, true);
        g.i(qo6.M0(j > 0 ? 2131747296 : 2131747302, null), false, true);
        linearLayout.addView(g, tzg.o(-1, 48));
        if (j > 0 && z) {
            z71 g2 = ayb.g(24, krdVar, context, false);
            g2.i(qo6.M0(2131747301, null), false, false);
            linearLayout.addView(g2, tzg.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            z71Var = g2;
        }
        h.Q = linearLayout;
        final d01[] d01VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new bib(editTextBoldCursor, wa8Var, j, z, g, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ghb
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                if (i2 != 5) {
                    return false;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return true;
                }
                zArr2[0] = true;
                g.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                jheVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new jhb(editTextBoldCursor2, d01VarArr2, (byte) 1));
                return true;
            }
        });
        hhb hhbVar = new hhb(zArr, jheVar, editTextBoldCursor, g, d01VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        g.setOnClickListener(hhbVar);
        if (z71Var != null) {
            z71 z71Var2 = z71Var;
            hhb hhbVar2 = new hhb(zArr, jheVar, z71Var2, editTextBoldCursor2, d01VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            d01VarArr = d01VarArr2;
            z71Var2.setOnClickListener(hhbVar2);
        } else {
            d01VarArr = d01VarArr2;
        }
        d01VarArr[0].D();
        d01VarArr[0].setOnDismissListener(new sm4(editTextBoldCursor2, (byte) 3));
        d01VarArr[0].show();
        e R = LaunchActivity.R();
        an.i3(new jhb(d01VarArr, editTextBoldCursor2), R instanceof rx1 ? ((rx1) R).pa() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0f4c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0fae  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0fe4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x1029  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x107c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x10b4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x10da  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x10c1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x1088  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x106a  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0ab0  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0db3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0dc1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0dd2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0f28 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0f3b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0f3e  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v91 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d01 t1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final krd krdVar) {
        d01 d01Var;
        d01[] d01VarArr;
        boolean z2;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        long j2;
        krd krdVar2;
        TLRPC.Peer peer;
        boolean z6;
        long j3;
        oz5 oz5Var;
        oz5 c;
        int i3;
        d01[] d01VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        krd krdVar3;
        ViewGroup viewGroup;
        CharSequence charSequence;
        d01[] d01VarArr3;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        boolean z7;
        wmd wmdVar;
        wmd wmdVar2;
        wmd wmdVar3;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z8;
        byte b;
        TL_stars.StarGift starGift2;
        Context context4;
        ?? r3;
        e T;
        TLRPC.Chat O0;
        int i6;
        oz5 c2;
        wmd wmdVar4;
        d01[] d01VarArr4;
        final int i7;
        final d01[] d01VarArr5;
        int i8;
        long j4;
        wmd wmdVar5;
        final d01[] d01VarArr6;
        int i9;
        long j5;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsTransaction starsTransaction4;
        ViewGroup viewGroup2;
        if (starsTransaction == null || context == null) {
            return null;
        }
        TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
        boolean z9 = starsAmount2 instanceof TL_stars.TL_starsTonAmount;
        int i10 = starsTransaction.flags;
        boolean z10 = (i10 & TLObject.FLAG_13) != 0;
        boolean z11 = ((131072 & i10) == 0 || starsTransaction.paid_message) ? false : true;
        boolean z12 = (z11 || (i10 & 65536) == 0 || starsTransaction.paid_message) ? false : true;
        boolean positive = starsAmount2.positive();
        boolean negative = starsTransaction.amount.negative();
        d01 d01Var2 = new d01(krdVar, context, false, false);
        d01Var2.D();
        d01[] d01VarArr7 = new d01[1];
        final LinearLayout j6 = de9.j(context, 1);
        j6.setPadding(0, an.M((z10 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, an.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z13 = z11;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                nn nnVar = new nn(an.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, an.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z10;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                d01VarArr = d01VarArr7;
                d01Var = d01Var2;
                thb thbVar = new thb(context, matrix, radialGradient, paint, nnVar);
                nnVar.l(thbVar);
                nnVar.i(stargiftattributepattern.document, false);
                thbVar.setOrientation(1);
                vg0 vg0Var = new vg0(context);
                n1(vg0Var.getImageReceiver(), starsTransaction.stargift, e38.p2);
                thbVar.addView(vg0Var, tzg.t(e38.p2, e38.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    m6h.a(vg0Var);
                    vg0Var.setOnClickListener(new vf((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b2 = c9h.b(context, 20.0f, 0, true, null);
                b2.setTextColor(-1);
                b2.setText(tL_starGiftUnique.title);
                thbVar.addView(b2, tzg.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b3 = c9h.b(context, 13.0f, 0, false, null);
                b3.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b3.setText(qo6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                thbVar.addView(b3, tzg.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b4 = c9h.b(context, 18.0f, 0, true, null);
                b4.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b4.setText(e1(starsAmount3, TextUtils.concat(positive ? "+" : "", O0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b4.getText());
                if (starsTransaction.refund) {
                    L0(spannableStringBuilder, b4, qo6.L0(2131744483));
                } else if (starsTransaction.failed) {
                    L0(spannableStringBuilder, b4, qo6.L0(2131744563));
                } else if (starsTransaction.pending) {
                    L0(spannableStringBuilder, b4, qo6.L0(2131744506));
                }
                b4.setText(spannableStringBuilder);
                thbVar.addView(b4, tzg.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(thbVar, tzg.o(-1, -2));
                krdVar2 = krdVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                z3 = z9;
                z4 = z12;
                d01VarArr2 = d01VarArr;
                wmd wmdVar6 = new wmd(context2, krdVar2);
                starGift = starsTransaction2.stargift;
                if (starGift != null) {
                    TL_stars.StarsTransaction starsTransaction5 = starsTransaction2;
                    krdVar3 = krdVar2;
                    viewGroup = linearLayout;
                    final d01[] d01VarArr8 = d01VarArr2;
                    TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                    if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer)) {
                        charSequence = " ";
                        d01VarArr3 = d01VarArr8;
                        wmd wmdVar7 = wmdVar6;
                        starsTransaction3 = starsTransaction5;
                        context3 = context;
                        i5 = i;
                        if (!(starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerFragment)) {
                            z7 = z3;
                            if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                                wmdVar7.e(qo6.L0(2131754184), qo6.L0(2131744384));
                                wmdVar3 = wmdVar7;
                            } else if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                                wmdVar7.e(qo6.L0(2131746783), qo6.L0(2131744384));
                                wmdVar3 = wmdVar7;
                            } else {
                                wmdVar3 = wmdVar7;
                                if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                    wmdVar7.e(qo6.L0(2131744414), qo6.L0(2131744384));
                                    wmdVar3 = wmdVar7;
                                }
                            }
                        } else if (starsTransaction3.gift) {
                            pj6 pj6Var = new pj6(context3, krdVar3);
                            pj6Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
                            pj6Var.setEllipsize(TextUtils.TruncateAt.END);
                            int i11 = ord.Rc;
                            qsd.X(pj6Var, i11, krdVar3);
                            qsd.G(pj6Var, i11, krdVar3);
                            pj6Var.setTextSize(1, 14.0f);
                            pj6Var.setSingleLine(true);
                            pj6Var.setDisablePaddingsOffsetY(true);
                            ye0 ye0Var = new ye0(24.0f, i5, pj6Var);
                            String L02 = qo6.L0(z3 ? 2131744381 : 2131744378);
                            kr2 a = qib.a(24, "fragment");
                            int M = an.M(16.0f);
                            int M2 = an.M(16.0f);
                            a.e = M;
                            a.f = M2;
                            ye0Var.b.f0(a);
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L02));
                            spannableStringBuilder2.setSpan(ye0Var, 0, 1, 33);
                            z7 = z3;
                            spannableStringBuilder2.setSpan(new vhb(d01VarArr3, context3, z7), 3, spannableStringBuilder2.length(), 33);
                            pj6Var.setText(spannableStringBuilder2);
                            wmdVar7.m(pj6Var, qo6.L0(2131744386));
                            wmdVar3 = wmdVar7;
                        } else {
                            z7 = z3;
                            wmdVar7.e(qo6.L0(2131750439), qo6.L0(2131744384));
                            wmdVar3 = wmdVar7;
                        }
                        starsTransactionPeer = starsTransaction3.peer;
                        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                        }
                        z8 = z7;
                        b = 16;
                        if (!TextUtils.isEmpty(starsTransaction3.id)) {
                        }
                        if (starsTransaction3.floodskip) {
                        }
                        wmdVar3.e(qo6.Z(2131742129, qo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), qo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), qo6.L0(2131744413));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(wmdVar3, tzg.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        if (z8) {
                        }
                        z71 z71Var = new z71(context4, krdVar3);
                        z71Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        viewGroup3.addView(z71Var, tzg.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        d01 d01Var3 = d01Var;
                        d01Var3.Q = viewGroup3;
                        d01VarArr3[r3] = d01Var3;
                        d01Var3.U0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                        }
                        d01VarArr3[0].D();
                        T = LaunchActivity.T();
                        if (!an.S1()) {
                        }
                        d01VarArr3[0].show();
                        return d01VarArr3[0];
                    }
                    final long n = dm3.n(starsTransactionPeer2.peer);
                    if (starsTransaction5.paid_message) {
                        wmdVar6.o(qo6.L0(positive ? 2131750071 : 2131749802), i, n, new ahb(d01VarArr8, n, (byte) 0));
                        if (starsTransaction5.starref_amount != null && starsTransaction5.starref_commission_permille > 0) {
                            wmdVar6.e(j1(starsTransaction5.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(qo6.E(Math.abs(Math.round(starsTransaction5.starref_amount.toDouble() + starsTransaction5.amount.toDouble())), ',')), 0.8f, null), qo6.L0(2131744403));
                        }
                        charSequence = " ";
                        d01VarArr3 = d01VarArr8;
                    } else {
                        if (!z13) {
                            final byte b5 = 2;
                            if (z4) {
                                krdVar3 = krdVar;
                                wmd wmdVar8 = wmdVar6;
                                charSequence = " ";
                                wmdVar8.j(qo6.L0(2131744683), qo6.L0(2131744682), new jg2(i, context, j, n, d01VarArr8, krdVar3, (byte) 7));
                                wmdVar8.o(qo6.L0(2131744684), i, n, new ahb(d01VarArr8, n, (byte) 4));
                                context3 = context;
                                d01VarArr3 = d01VarArr8;
                                i5 = i;
                                starsTransaction3 = starsTransaction;
                                wmdVar2 = wmdVar8;
                            } else {
                                krdVar3 = krdVar;
                                charSequence = " ";
                                if (z2) {
                                    wmdVar6.o(qo6.L0(2131744661), i, n, new zgb(d01VarArr8, starsTransaction, n, (byte) 1));
                                    wmdVar6.o(qo6.L0(2131744660), i, mfe.h(i).e(), new Runnable() { // from class: ygb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b5;
                                            int i12 = i;
                                            d01[] d01VarArr9 = d01VarArr8;
                                            switch (b6) {
                                                case 0:
                                                    d01VarArr9[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", mfe.h(i12).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    d01VarArr9[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", mfe.h(i12).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    d01VarArr9[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", mfe.h(i12).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    starsTransaction3 = starsTransaction;
                                    wmdVar6.j(qo6.L0(2131744659), qo6.L0(2131744658), new zgb(d01VarArr8, starsTransaction, n, (byte) 2));
                                    wmdVar6.e(R0(starsTransaction3.amount), qo6.L0(2131744662));
                                    i5 = i;
                                    d01VarArr3 = d01VarArr8;
                                    wmdVar2 = wmdVar6;
                                    context3 = context;
                                } else {
                                    starsTransaction3 = starsTransaction;
                                    if (!starsTransaction3.subscription || z) {
                                        wmd wmdVar9 = wmdVar6;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b6 = 1;
                                            wmdVar9.o(qo6.L0(2131749802), i, n, new Runnable() { // from class: chb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b7 = b6;
                                                    Context context5 = context;
                                                    long j7 = n;
                                                    d01[] d01VarArr9 = d01VarArr8;
                                                    switch (b7) {
                                                        case 0:
                                                            d01VarArr9[0].dismiss();
                                                            if (!zfe.C(j7)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(rx1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                g31.u(context5, qo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            d01VarArr9[0].dismiss();
                                                            if (!zfe.C(j7)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(rx1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                g31.u(context5, qo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            d01VarArr9[0].dismiss();
                                                            if (!zfe.C(j7)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(rx1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                g31.u(context5, qo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            wmdVar9.e(qo6.I(starsTransaction3.premium_gift_months, "Months"), qo6.L0(2131744387));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b7 = 2;
                                            d01VarArr3 = d01VarArr8;
                                            context3 = context;
                                            wmdVar9.o(qo6.L0(2131744386), i, n, new Runnable() { // from class: chb
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b72 = b7;
                                                    Context context5 = context;
                                                    long j7 = n;
                                                    d01[] d01VarArr9 = d01VarArr8;
                                                    switch (b72) {
                                                        case 0:
                                                            d01VarArr9[0].dismiss();
                                                            if (!zfe.C(j7)) {
                                                                e T2 = LaunchActivity.T();
                                                                if (T2 != null) {
                                                                    T2.presentFragment(rx1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                g31.u(context5, qo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            d01VarArr9[0].dismiss();
                                                            if (!zfe.C(j7)) {
                                                                e T3 = LaunchActivity.T();
                                                                if (T3 != null) {
                                                                    T3.presentFragment(rx1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                g31.u(context5, qo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            d01VarArr9[0].dismiss();
                                                            if (!zfe.C(j7)) {
                                                                e T4 = LaunchActivity.T();
                                                                if (T4 != null) {
                                                                    T4.presentFragment(rx1.ra(j7));
                                                                    break;
                                                                }
                                                            } else {
                                                                g31.u(context5, qo6.M0(2131744377, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            wmdVar2 = wmdVar9;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        d01VarArr3 = d01VarArr8;
                                        wmdVar2 = wmdVar9;
                                    } else {
                                        final byte b8 = 0;
                                        wmdVar6.o(qo6.L0(2131744615), i, n, new Runnable() { // from class: chb
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b72 = b8;
                                                Context context5 = context;
                                                long j7 = n;
                                                d01[] d01VarArr9 = d01VarArr8;
                                                switch (b72) {
                                                    case 0:
                                                        d01VarArr9[0].dismiss();
                                                        if (!zfe.C(j7)) {
                                                            e T2 = LaunchActivity.T();
                                                            if (T2 != null) {
                                                                T2.presentFragment(rx1.ra(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            g31.u(context5, qo6.M0(2131744377, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        d01VarArr9[0].dismiss();
                                                        if (!zfe.C(j7)) {
                                                            e T3 = LaunchActivity.T();
                                                            if (T3 != null) {
                                                                T3.presentFragment(rx1.ra(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            g31.u(context5, qo6.M0(2131744377, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        d01VarArr9[0].dismiss();
                                                        if (!zfe.C(j7)) {
                                                            e T4 = LaunchActivity.T();
                                                            if (T4 != null) {
                                                                T4.presentFragment(rx1.ra(j7));
                                                                break;
                                                            }
                                                        } else {
                                                            g31.u(context5, qo6.M0(2131744377, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        wmdVar = wmdVar6;
                                        d01VarArr3 = d01VarArr8;
                                        i5 = i;
                                        wmdVar2 = wmdVar;
                                    }
                                }
                            }
                            z7 = z3;
                            wmdVar3 = wmdVar2;
                            starsTransactionPeer = starsTransaction3.peer;
                            if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                                long n2 = dm3.n(starsTransactionPeer.peer);
                                if (z) {
                                }
                                O0 = kq7.w1(i5).O0(Long.valueOf(-n2));
                                if (O0 != null) {
                                }
                            }
                            z8 = z7;
                            b = 16;
                            if (!TextUtils.isEmpty(starsTransaction3.id)) {
                            }
                            if (starsTransaction3.floodskip) {
                            }
                            wmdVar3.e(qo6.Z(2131742129, qo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), qo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), qo6.L0(2131744413));
                            starGift2 = starsTransaction3.stargift;
                            if (starGift2 != null) {
                            }
                            ViewGroup viewGroup32 = viewGroup;
                            viewGroup32.addView(wmdVar3, tzg.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            if (z8) {
                            }
                            z71 z71Var2 = new z71(context4, krdVar3);
                            z71Var2.f();
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            viewGroup32.addView(z71Var2, tzg.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                            d01 d01Var32 = d01Var;
                            d01Var32.Q = viewGroup32;
                            d01VarArr3[r3] = d01Var32;
                            d01Var32.U0 = r3;
                            if ((starsTransaction3.flags & 32) != 0) {
                            }
                            d01VarArr3[0].D();
                            T = LaunchActivity.T();
                            if (!an.S1()) {
                            }
                            d01VarArr3[0].show();
                            return d01VarArr3[0];
                        }
                        long n3 = dm3.n(starsTransaction5.starref_peer);
                        wmdVar6.j(qo6.L0(2131744683), qo6.L0(2131744682), new ahb(d01VarArr8, j, (byte) 1));
                        wmdVar6.o(qo6.L0(2131744686), i, n3, new ahb(d01VarArr8, n3, (byte) 2));
                        wmdVar6.o(qo6.L0(2131744681), i, n, new ahb(d01VarArr8, n, (byte) 3));
                        wmdVar6.e(fc.R0(starsTransaction5.starref_commission_permille), qo6.L0(2131744685));
                        charSequence = " ";
                        d01VarArr3 = d01VarArr8;
                        krdVar3 = krdVar;
                    }
                    wmdVar = wmdVar6;
                    starsTransaction3 = starsTransaction5;
                    context3 = context;
                    i5 = i;
                    wmdVar2 = wmdVar;
                    z7 = z3;
                    wmdVar3 = wmdVar2;
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z8 = z7;
                    b = 16;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    wmdVar3.e(qo6.Z(2131742129, qo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), qo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), qo6.L0(2131744413));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(wmdVar3, tzg.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (z8) {
                    }
                    z71 z71Var22 = new z71(context4, krdVar3);
                    z71Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(z71Var22, tzg.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    d01 d01Var322 = d01Var;
                    d01Var322.Q = viewGroup322;
                    d01VarArr3[r3] = d01Var322;
                    d01Var322.U0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    d01VarArr3[0].D();
                    T = LaunchActivity.T();
                    if (!an.S1()) {
                    }
                    d01VarArr3[0].show();
                    return d01VarArr3[0];
                }
                if (starsTransaction2.stargift_upgrade) {
                    if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                        starsTransaction4 = starsTransaction2;
                        viewGroup2 = linearLayout;
                    } else {
                        v71 v71Var = (v71) ((tmd) wmdVar6.e(qo6.L0(2131744673), qo6.L0(2131744680)).getChildAt(1)).getChildAt(0);
                        w4c w4cVar = new w4c();
                        w4cVar.msg_id = starsTransaction2.msg_id;
                        viewGroup2 = linearLayout;
                        Context context5 = context2;
                        starsTransaction4 = starsTransaction;
                        sgb.t(i).J(w4cVar, new kt2((Object) v71Var, i, (Object) context5, (Object) krdVar2, (byte) 9));
                    }
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction4.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        long n4 = dm3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer3).peer);
                        wmdVar6.o(qo6.L0(2131744663), i, n4, new ahb(d01VarArr2, n4, (byte) 5));
                        d01VarArr3 = d01VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        krdVar3 = krdVar;
                        wmdVar2 = wmdVar6;
                        i5 = i;
                        context3 = context;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        wmdVar3 = wmdVar2;
                    } else {
                        d01VarArr3 = d01VarArr2;
                        starsTransaction3 = starsTransaction4;
                        charSequence = " ";
                        i5 = i;
                        krdVar3 = krdVar;
                        wmdVar3 = wmdVar6;
                        viewGroup = viewGroup2;
                        z7 = z3;
                        context3 = context;
                    }
                } else {
                    final Context context6 = context2;
                    TL_stars.StarsTransaction starsTransaction6 = starsTransaction2;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        String str = starGift.slug;
                        if (TextUtils.isEmpty(str)) {
                            i8 = 2131750071;
                        } else {
                            String L03 = qo6.L0(2131750070);
                            StringBuilder sb = new StringBuilder();
                            i8 = 2131750071;
                            sb.append(starsTransaction6.stargift.title);
                            sb.append(" #");
                            sb.append(starsTransaction6.stargift.num);
                            wmdVar6.j(L03, sb.toString(), new p89((Object) context6, i, (Object) str, (byte) 20));
                        }
                        final long e = mfe.h(i).e();
                        long n5 = dm3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                        if (!starsTransaction6.offer) {
                            if (starsTransaction6.stargift_resale) {
                                if (negative) {
                                    wmdVar6.e(qo6.L0(starsTransaction6.refund ? 2131744675 : 2131744677), qo6.L0(2131744680));
                                } else {
                                    wmdVar6.e(qo6.L0(starsTransaction6.refund ? 2131744677 : 2131744675), qo6.L0(2131744680));
                                    j4 = e;
                                }
                            } else if (starsTransaction6.stargift_drop_original_details) {
                                wmdVar6.e(qo6.L0(2131744676), qo6.L0(2131744680));
                                j4 = e;
                                n5 = j4;
                            } else {
                                wmdVar6.e(qo6.L0(2131744674), qo6.L0(2131744680));
                            }
                            j4 = n5;
                            n5 = e;
                        } else if (negative) {
                            wmdVar6.e(qo6.L0(starsTransaction6.refund ? 2131744675 : 2131744679), qo6.L0(2131744680));
                            j4 = n5;
                            n5 = e;
                        } else {
                            wmdVar6.e(qo6.L0(starsTransaction6.refund ? 2131744678 : 2131744675), qo6.L0(2131744680));
                            j4 = e;
                        }
                        int i12 = (n5 > e ? 1 : (n5 == e ? 0 : -1));
                        if (i12 != 0) {
                            d01VarArr6 = d01VarArr2;
                            final byte b9 = 0;
                            krdVar3 = krdVar;
                            wmdVar5 = wmdVar6;
                            viewGroup = linearLayout;
                            i9 = i12;
                            final long j7 = n5;
                            j5 = e;
                            wmdVar5.o(qo6.L0(i8), i, j7, new Runnable() { // from class: fhb
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b10 = b9;
                                    long j8 = e;
                                    long j9 = j7;
                                    d01[] d01VarArr9 = d01VarArr6;
                                    switch (b10) {
                                        case 0:
                                            d01VarArr9[0].dismiss();
                                            e T2 = LaunchActivity.T();
                                            if (T2 != null) {
                                                Bundle j10 = qz6.j(j9, "user_id");
                                                if (j9 == j8) {
                                                    j10.putBoolean("my_profile", true);
                                                }
                                                j10.putBoolean("open_gifts", true);
                                                T2.presentFragment(new ProfileActivity(j10, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            d01VarArr9[0].dismiss();
                                            e T3 = LaunchActivity.T();
                                            if (T3 != null) {
                                                Bundle j11 = qz6.j(j9, "user_id");
                                                if (j9 == j8) {
                                                    j11.putBoolean("my_profile", true);
                                                }
                                                j11.putBoolean("open_gifts", true);
                                                T3.presentFragment(new ProfileActivity(j11, null));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        } else {
                            krdVar3 = krdVar;
                            wmdVar5 = wmdVar6;
                            viewGroup = linearLayout;
                            d01VarArr6 = d01VarArr2;
                            i9 = i12;
                            j5 = e;
                        }
                        if (j4 != j5) {
                            final long j8 = j5;
                            final byte b10 = 1;
                            final long j9 = j4;
                            final d01[] d01VarArr9 = d01VarArr6;
                            wmdVar5.o(qo6.L0(2131749802), i, j9, new Runnable() { // from class: fhb
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    long j82 = j8;
                                    long j92 = j9;
                                    d01[] d01VarArr92 = d01VarArr9;
                                    switch (b102) {
                                        case 0:
                                            d01VarArr92[0].dismiss();
                                            e T2 = LaunchActivity.T();
                                            if (T2 != null) {
                                                Bundle j10 = qz6.j(j92, "user_id");
                                                if (j92 == j82) {
                                                    j10.putBoolean("my_profile", true);
                                                }
                                                j10.putBoolean("open_gifts", true);
                                                T2.presentFragment(new ProfileActivity(j10, null));
                                                break;
                                            }
                                            break;
                                        default:
                                            d01VarArr92[0].dismiss();
                                            e T3 = LaunchActivity.T();
                                            if (T3 != null) {
                                                Bundle j11 = qz6.j(j92, "user_id");
                                                if (j92 == j82) {
                                                    j11.putBoolean("my_profile", true);
                                                }
                                                j11.putBoolean("open_gifts", true);
                                                T3.presentFragment(new ProfileActivity(j11, null));
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        wmd wmdVar10 = wmdVar5;
                        if ((i9 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                            TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                            if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                hr2[] hr2VarArr = new hr2[1];
                                wmdVar10.e(i1(starsTransaction6.amount, "⭐️ " + ((Object) O0(tL_starsTonAmount)), hr2VarArr), qo6.L0(2131744403));
                                hr2 hr2Var = hr2VarArr[0];
                                if (hr2Var != null) {
                                    hr2Var.y = ord.u0(ord.xi, krdVar3);
                                }
                            } else {
                                wmdVar10.e(j1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(qo6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), qo6.L0(2131744403));
                            }
                        }
                        i5 = i;
                        wmdVar3 = wmdVar10;
                        context3 = context6;
                        starsTransaction3 = starsTransaction6;
                        z7 = z3;
                        charSequence = " ";
                        d01VarArr3 = d01VarArr6;
                    } else {
                        krdVar3 = krdVar;
                        viewGroup = linearLayout;
                        final d01[] d01VarArr10 = d01VarArr2;
                        if (starsTransaction6.refund) {
                            context3 = context;
                            i5 = i;
                            wmdVar3 = wmdVar6;
                            charSequence = " ";
                            z7 = z3;
                            d01VarArr3 = d01VarArr10;
                            starsTransaction3 = starsTransaction;
                        } else {
                            long e2 = j == 0 ? mfe.h(i).e() : j;
                            final long n6 = dm3.n(starsTransaction6.peer.peer);
                            TLRPC.User b22 = kq7.w1(i).b2(Long.valueOf(n6));
                            if (positive) {
                                if (n6 != e2) {
                                    String L04 = qo6.L0(2131744661);
                                    Runnable zgbVar = new zgb(d01VarArr10, starsTransaction6, n6, (byte) 4);
                                    String L05 = (b22 == null || zfe.z(b22) || zfe.b(n6)) ? null : qo6.L0(2131750162);
                                    final byte b11 = 0;
                                    i7 = i;
                                    Runnable runnable = new Runnable() { // from class: xgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            d01[] d01VarArr11 = d01VarArr10;
                                            switch (b12) {
                                                case 0:
                                                    d01 d01Var4 = d01VarArr11[0];
                                                    Objects.requireNonNull(d01Var4);
                                                    new x85(context6, i7, n6, null, new rx9(d01Var4, (byte) 15)).show();
                                                    break;
                                                default:
                                                    d01 d01Var5 = d01VarArr11[0];
                                                    Objects.requireNonNull(d01Var5);
                                                    new x85(context6, i7, n6, null, new rx9(d01Var5, (byte) 15)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    wmdVar4 = wmdVar6;
                                    d01VarArr5 = d01VarArr10;
                                    wmdVar4.n(L04, i7, n6, zgbVar, L05, runnable);
                                } else {
                                    i7 = i;
                                    wmdVar4 = wmdVar6;
                                    d01VarArr5 = d01VarArr10;
                                }
                                final byte b12 = 0;
                                wmdVar4.o(qo6.L0(2131744660), i7, e2, new Runnable() { // from class: ygb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b12;
                                        int i122 = i7;
                                        d01[] d01VarArr92 = d01VarArr5;
                                        switch (b62) {
                                            case 0:
                                                d01VarArr92[0].dismiss();
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    Bundle bundle = new Bundle();
                                                    bundle.putLong("user_id", mfe.h(i122).e());
                                                    bundle.putBoolean("my_profile", true);
                                                    bundle.putBoolean("open_gifts", true);
                                                    T2.presentFragment(new ProfileActivity(bundle, null));
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                d01VarArr92[0].dismiss();
                                                e T3 = LaunchActivity.T();
                                                if (T3 != null) {
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putLong("user_id", mfe.h(i122).e());
                                                    bundle2.putBoolean("my_profile", true);
                                                    bundle2.putBoolean("open_gifts", true);
                                                    T3.presentFragment(new ProfileActivity(bundle2, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                d01VarArr92[0].dismiss();
                                                e T4 = LaunchActivity.T();
                                                if (T4 != null) {
                                                    Bundle bundle3 = new Bundle();
                                                    bundle3.putLong("user_id", mfe.h(i122).e());
                                                    bundle3.putBoolean("my_profile", true);
                                                    T4.presentFragment(new ProfileActivity(bundle3, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                d01VarArr4 = d01VarArr5;
                            } else {
                                long j10 = e2;
                                if (n6 != j10) {
                                    final byte b13 = 1;
                                    wmdVar6.o(qo6.L0(2131744661), i, j10, new Runnable() { // from class: ygb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b13;
                                            int i122 = i;
                                            d01[] d01VarArr92 = d01VarArr10;
                                            switch (b62) {
                                                case 0:
                                                    d01VarArr92[0].dismiss();
                                                    e T2 = LaunchActivity.T();
                                                    if (T2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", mfe.h(i122).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        T2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    d01VarArr92[0].dismiss();
                                                    e T3 = LaunchActivity.T();
                                                    if (T3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", mfe.h(i122).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        T3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    d01VarArr92[0].dismiss();
                                                    e T4 = LaunchActivity.T();
                                                    if (T4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", mfe.h(i122).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        T4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                                String L06 = qo6.L0(2131744660);
                                Runnable zgbVar2 = new zgb(d01VarArr10, starsTransaction, n6, (byte) 0);
                                String L07 = (b22 == null || zfe.z(b22) || zfe.b(n6)) ? null : qo6.L0(2131750162);
                                final byte b14 = 1;
                                Runnable runnable2 = new Runnable() { // from class: xgb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b122 = b14;
                                        d01[] d01VarArr11 = d01VarArr10;
                                        switch (b122) {
                                            case 0:
                                                d01 d01Var4 = d01VarArr11[0];
                                                Objects.requireNonNull(d01Var4);
                                                new x85(context, i, n6, null, new rx9(d01Var4, (byte) 15)).show();
                                                break;
                                            default:
                                                d01 d01Var5 = d01VarArr11[0];
                                                Objects.requireNonNull(d01Var5);
                                                new x85(context, i, n6, null, new rx9(d01Var5, (byte) 15)).show();
                                                break;
                                        }
                                    }
                                };
                                wmdVar4 = wmdVar6;
                                d01VarArr4 = d01VarArr10;
                                wmdVar4.n(L06, i, n6, zgbVar2, L07, runnable2);
                            }
                            d01[] d01VarArr11 = d01VarArr4;
                            charSequence = " ";
                            d01VarArr3 = d01VarArr11;
                            context3 = context;
                            starsTransaction3 = starsTransaction;
                            wmdVar3 = wmdVar4;
                            z7 = z3;
                            i5 = i;
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n22 = dm3.n(starsTransactionPeer.peer);
                    if (z) {
                        n22 = j;
                    }
                    O0 = kq7.w1(i5).O0(Long.valueOf(-n22));
                    if (O0 != null) {
                        pj6 pj6Var2 = new pj6(context3, krdVar3);
                        z8 = z7;
                        pj6Var2.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
                        pj6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i13 = ord.Rc;
                        qsd.X(pj6Var2, i13, krdVar3);
                        qsd.G(pj6Var2, i13, krdVar3);
                        pj6Var2.setTextSize(1, 14.0f);
                        pj6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("");
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i14 = 0;
                            int i15 = 0;
                            while (i15 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i15);
                                int i16 = i15 + 1;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                int i17 = size;
                                int i18 = i14;
                                wz5 wz5Var = new wz5(24.0f, i5, pj6Var2);
                                if (messageMedia2 instanceof TLRPC.TL_messageMediaPhoto) {
                                    i6 = i16;
                                    c2 = oz5.i(hk4.x(an.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                } else {
                                    i6 = i16;
                                    c2 = messageMedia2 instanceof TLRPC.TL_messageMediaDocument ? oz5.c(hk4.x(an.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document) : null;
                                }
                                if (c2 != null) {
                                    wz5Var.a(6.0f);
                                    wz5Var.b.c0(c2, "24_24", null, null, null, 0);
                                    SpannableString spannableString = new SpannableString("x");
                                    spannableString.setSpan(wz5Var, 0, spannableString.length(), 33);
                                    spannableStringBuilder3.append((CharSequence) spannableString);
                                    spannableStringBuilder3.append(charSequence);
                                    i14 = i18 + 1;
                                } else {
                                    i14 = i18;
                                }
                                if (i14 >= 3) {
                                    break;
                                }
                                size = i17;
                                i15 = i6;
                                arrayList = arrayList2;
                            }
                        }
                        spannableStringBuilder3.append(charSequence);
                        int length = spannableStringBuilder3.length();
                        String K = yg2.K(O0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) O0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            qz6.w(sb2, kq7.w1(i5).S2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        zgb zgbVar3 = new zgb(d01VarArr3, n22, starsTransaction3);
                        spannableStringBuilder3.setSpan(new whb(zgbVar3), length, spannableStringBuilder3.length(), 33);
                        pj6Var2.setSingleLine(true);
                        pj6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        pj6Var2.setText(spannableStringBuilder3);
                        pj6Var2.setOnClickListener(new nta(zgbVar3, (byte) 13));
                        wmdVar3.m(pj6Var2, qo6.L0(starsTransaction3.reaction ? 2131744395 : 2131744396));
                        b = 16;
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = qo6.L0(2131744401);
                            String str2 = starsTransaction3.id;
                            wmdVar3.l(L08, str2, str2.length() <= 25 ? 9 : 10, new jbb(d01VarArr3, krdVar3, b));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            wmdVar3.e(qo6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), qo6.L0(2131744407));
                        }
                        wmdVar3.e(qo6.Z(2131742129, qo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), qo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), qo6.L0(2131744413));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                K0(wmdVar3, i5, starGift2, krdVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                wmdVar3.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3222 = viewGroup;
                        viewGroup3222.addView(wmdVar3, tzg.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            wmdVar3.e(qo6.Z(2131742129, qo6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), qo6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), qo6.L0(2131744382));
                        }
                        if (z8) {
                            context4 = context;
                        } else {
                            context4 = context;
                            pj6 pj6Var3 = new pj6(context4, krdVar3);
                            qsd.X(pj6Var3, ord.t6, krdVar3);
                            qsd.G(pj6Var3, ord.Rc, krdVar3);
                            pj6Var3.setTextSize(1, 14.0f);
                            pj6Var3.setText(an.U2(qo6.L0(2131744379), new cj1(context4, b)));
                            pj6Var3.setGravity(17);
                            viewGroup3222.addView(pj6Var3, tzg.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        z71 z71Var222 = new z71(context4, krdVar3);
                        z71Var222.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            z71Var222.h(qo6.L0(2131744375), false);
                        } else {
                            r3 = 0;
                            z71Var222.h(qo6.L0(2131747396), false);
                        }
                        viewGroup3222.addView(z71Var222, tzg.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        d01 d01Var3222 = d01Var;
                        d01Var3222.Q = viewGroup3222;
                        d01VarArr3[r3] = d01Var3222;
                        d01Var3222.U0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            z71Var222.setOnClickListener(new n69(context4, starsTransaction3, (byte) 23));
                        } else {
                            z71Var222.setOnClickListener(new g5(d01VarArr3, (byte) 4));
                        }
                        d01VarArr3[0].D();
                        T = LaunchActivity.T();
                        if (!an.S1() && !an.w1(T)) {
                            d01VarArr3[0].U(T);
                        }
                        d01VarArr3[0].show();
                        return d01VarArr3[0];
                    }
                }
                z8 = z7;
                b = 16;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = qo6.L0(2131744401);
                    String str22 = starsTransaction3.id;
                    wmdVar3.l(L082, str22, str22.length() <= 25 ? 9 : 10, new jbb(d01VarArr3, krdVar3, b));
                }
                if (starsTransaction3.floodskip) {
                    wmdVar3.e(qo6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), qo6.L0(2131744407));
                }
                wmdVar3.e(qo6.Z(2131742129, qo6.D0().r0().format(new Date(starsTransaction3.date * 1000)), qo6.D0().o0().format(new Date(starsTransaction3.date * 1000))), qo6.L0(2131744413));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32222 = viewGroup;
                viewGroup32222.addView(wmdVar3, tzg.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (z8) {
                }
                z71 z71Var2222 = new z71(context4, krdVar3);
                z71Var2222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32222.addView(z71Var2222, tzg.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                d01 d01Var32222 = d01Var;
                d01Var32222.Q = viewGroup32222;
                d01VarArr3[r3] = d01Var32222;
                d01Var32222.U0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                d01VarArr3[0].D();
                T = LaunchActivity.T();
                if (!an.S1()) {
                    d01VarArr3[0].U(T);
                }
                d01VarArr3[0].show();
                return d01VarArr3[0];
            }
        }
        d01Var = d01Var2;
        d01VarArr = d01VarArr7;
        z2 = z10;
        final vg0 vg0Var2 = new vg0(context);
        if (starsTransaction.premium_gift) {
            o1(vg0Var2, vg0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(vg0Var2, tzg.t(e38.p2, e38.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            kr2 a2 = ura.a(100, "search");
            int M3 = an.M(40.0f);
            int M4 = an.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            vg0Var2.setImageDrawable(a2);
        } else {
            TL_stars.StarGift starGift4 = starsTransaction.stargift;
            if (starGift4 == null) {
                if (z2 || starsTransaction.gift) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z3 = z9;
                    z4 = z12;
                    z5 = z;
                    j2 = j;
                    krdVar2 = krdVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        p1(vg0Var2, vg0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        l1(vg0Var2, vg0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(vg0Var2, tzg.t(e38.p2, e38.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z5 = z;
                    j2 = j;
                    krdVar2 = krdVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            vg0Var2.setRoundRadius(an.M(50.0f));
                            z4 = z12;
                            vg0Var2.q(oz5.p(r4f.c(starsTransaction2.photo)), "100_100", null, null);
                            z3 = z9;
                        } else {
                            z4 = z12;
                            vg0Var2.setRoundRadius(an.M(50.0f));
                            if (z4) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z5) {
                                z6 = z9;
                                j3 = j2;
                                je0 je0Var = new je0();
                                z3 = z6;
                                if (j3 < 0) {
                                    TLRPC.User b23 = kq7.w1(i2).b2(Long.valueOf(j3));
                                    je0Var.n(b23);
                                    vg0Var2.g(b23, je0Var);
                                } else {
                                    TLRPC.Chat O02 = kq7.w1(i2).O0(Long.valueOf(-j3));
                                    je0Var.l(O02);
                                    vg0Var2.g(O02, je0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            z6 = z9;
                            j3 = dm3.n(peer);
                            je0 je0Var2 = new je0();
                            z3 = z6;
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(vg0Var2, tzg.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        z3 = z9;
                        z4 = z12;
                        kr2 a3 = ura.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = an.M(40.0f);
                        int M6 = an.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        vg0Var2.setImageDrawable(a3);
                    }
                } else {
                    vg0Var2.setRoundRadius(an.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = oz5.i(hk4.x(an.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = oz5.c(hk4.x(an.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        oz5Var = null;
                        vg0Var2.k(oz5Var, "100_100", null, null, null, 0);
                        j6.addView(vg0Var2, tzg.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: bhb
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z14 = z;
                                TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                                long n7 = z14 ? j : dm3.n(starsTransaction7.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i19 = 0; i19 < starsTransaction7.extended_media.size(); i19++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i19);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction7.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j11 = -n7;
                                    tL_peerChannel.channel_id = j11;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j11;
                                    tL_message.date = starsTransaction7.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new vh7(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.s0().U1(null, LaunchActivity.R(), krdVar);
                                PhotoViewer.s0().o1(arrayList3, 0, n7, 0L, 0L, new uhb(vg0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z5 = z;
                        krdVar2 = krdVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        vg0Var2.setOnClickListener(onClickListener);
                        z3 = z9;
                        z4 = z12;
                    }
                    oz5Var = c;
                    vg0Var2.k(oz5Var, "100_100", null, null, null, 0);
                    j6.addView(vg0Var2, tzg.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: bhb
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z14 = z;
                            TL_stars.StarsTransaction starsTransaction7 = starsTransaction;
                            long n7 = z14 ? j : dm3.n(starsTransaction7.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i19 = 0; i19 < starsTransaction7.extended_media.size(); i19++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction7.extended_media.get(i19);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction7.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j11 = -n7;
                                tL_peerChannel.channel_id = j11;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j11;
                                tL_message.date = starsTransaction7.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new vh7(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.s0().U1(null, LaunchActivity.R(), krdVar);
                            PhotoViewer.s0().o1(arrayList3, 0, n7, 0L, 0L, new uhb(vg0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z5 = z;
                    krdVar2 = krdVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    vg0Var2.setOnClickListener(onClickListener2);
                    z3 = z9;
                    z4 = z12;
                }
                TextView textView = new TextView(context2);
                i3 = ord.d5;
                kl4.w(textView, i3, krdVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(T0(i2, z5, starsTransaction2));
                TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 17, 36, 0, 36, 4), context2);
                l.setTextSize(1, 18.0f);
                l.setTypeface(an.o());
                l.setGravity(17);
                qsd.X(l, !positive ? ord.dk : ord.fk, krdVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                l.setText(j1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", O0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(l.getText());
                if (!starsTransaction2.refund) {
                    L0(spannableStringBuilder4, l, qo6.L0(2131744483));
                } else if (starsTransaction2.failed) {
                    qsd.X(l, ord.fk, krdVar2);
                    L0(spannableStringBuilder4, l, qo6.L0(2131744563));
                } else if (starsTransaction2.pending) {
                    qsd.X(l, ord.hk, krdVar2);
                    L0(spannableStringBuilder4, l, qo6.L0(2131744506));
                }
                l.setText(spannableStringBuilder4);
                linearLayout.addView(l, tzg.t(-1, -2, 17, 36, 0, 36, 4));
                if (starsTransaction2.paid_message || starsTransaction2.starref_commission_permille <= 0 || !positive) {
                    if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                        TLRPC.User b24 = starsTransaction2.sent_by == null ? null : kq7.w1(i2).b2(Long.valueOf(dm3.n(starsTransaction2.sent_by)));
                        TLRPC.User b25 = starsTransaction2.sent_by == null ? null : kq7.w1(i2).b2(Long.valueOf(dm3.n(starsTransaction2.received_by)));
                        boolean D = zfe.D(b24);
                        if (D) {
                            qsd.X(l, ord.A6, krdVar2);
                            TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                            i4 = 1;
                            l.setText(j1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(O0(starsAmount6), " ⭐️"), 0.8f, null));
                        } else {
                            i4 = 1;
                        }
                        pj6 pj6Var4 = new pj6(context2);
                        qsd.X(pj6Var4, i3, krdVar2);
                        pj6Var4.setTextSize(i4, 16.0f);
                        pj6Var4.setGravity(17);
                        qsd.G(pj6Var4, ord.Rc, krdVar2);
                        pj6Var4.setDisablePaddingsOffsetY(i4);
                        if (D) {
                            Object[] objArr = new Object[i4];
                            objArr[0] = zfe.l(b25);
                            L0 = qo6.Z(2131754624, objArr);
                        } else {
                            L0 = qo6.L0(2131754623);
                        }
                        d01VarArr2 = d01VarArr;
                        pj6Var4.setText(TextUtils.concat(an.X2(L0), " ", an.I2(an.U2(qo6.L0(2131749279).replace(' ', (char) 160), new ehb(context2, d01VarArr2)), true)));
                        linearLayout.addView(pj6Var4, tzg.t(-1, -2, 17, 36, 0, 36, 4));
                    } else {
                        d01VarArr2 = d01VarArr;
                        if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                            TextView textView2 = new TextView(context2);
                            qsd.X(textView2, i3, krdVar2);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity(17);
                            textView2.setText(starsTransaction2.description);
                            linearLayout.addView(textView2, tzg.t(-1, -2, 17, 36, 0, 36, 4));
                        }
                    }
                    wmd wmdVar62 = new wmd(context2, krdVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                } else {
                    pj6 pj6Var5 = new pj6(context2);
                    qsd.X(pj6Var5, i3, krdVar2);
                    pj6Var5.setTextSize(1, 14.0f);
                    pj6Var5.setGravity(17);
                    qsd.G(pj6Var5, ord.Rc, krdVar2);
                    pj6Var5.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) an.X2(qo6.Z(2131744393, fc.R0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == mfe.h(i2).e() || yg2.w(2, kq7.w1(i2).O0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) an.I2(an.U2(qo6.L0(2131744392).replace(' ', (char) 160), new xo0(j2, i2, (byte) 3)), true));
                    }
                    pj6Var5.setText(spannableStringBuilder5);
                    linearLayout.addView(pj6Var5, tzg.t(-1, -2, 17, 36, 0, 36, 4));
                    d01VarArr2 = d01VarArr;
                    wmd wmdVar622 = new wmd(context2, krdVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift != null) {
                    }
                }
            } else if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                vg0Var2.setImageDrawable(new udb(vg0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(vg0Var2, tzg.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                n1(vg0Var2.getImageReceiver(), starsTransaction.stargift, e38.p2);
                j6.addView(vg0Var2, tzg.t(e38.p2, e38.p2, 17, 0, -8, 0, 10));
            }
        }
        krdVar2 = krdVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        z3 = z9;
        z4 = z12;
        z5 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = ord.d5;
        kl4.w(textView3, i3, krdVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(T0(i2, z5, starsTransaction2));
        TextView l2 = de9.l(linearLayout, textView3, tzg.t(-1, -2, 17, 36, 0, 36, 4), context2);
        l2.setTextSize(1, 18.0f);
        l2.setTypeface(an.o());
        l2.setGravity(17);
        qsd.X(l2, !positive ? ord.dk : ord.fk, krdVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        l2.setText(j1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : "", O0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(l2.getText());
        if (!starsTransaction2.refund) {
        }
        l2.setText(spannableStringBuilder42);
        linearLayout.addView(l2, tzg.t(-1, -2, 17, 36, 0, 36, 4));
        if (starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        d01VarArr2 = d01VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            qsd.X(textView22, i3, krdVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, tzg.t(-1, -2, 17, 36, 0, 36, 4));
        }
        wmd wmdVar6222 = new wmd(context2, krdVar2);
        starGift = starsTransaction2.stargift;
        if (starGift != null) {
        }
    }

    public static void u1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, krd krdVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = null;
        starsTransaction.description = null;
        starsTransaction.photo = null;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = tL_messageActionPaymentRefunded.peer;
        starsTransaction.date = i2;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(tL_messageActionPaymentRefunded.total_amount);
        starsTransaction.id = tL_messageActionPaymentRefunded.charge.id;
        starsTransaction.refund = true;
        t1(activity, false, 0L, i, starsTransaction, krdVar);
    }

    public static void v1(Context context, int i, foc focVar, krd krdVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = focVar.title;
        starsTransaction.description = focVar.description;
        starsTransaction.photo = focVar.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = kq7.w1(i).C1(focVar.bot_id);
        starsTransaction.date = focVar.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-focVar.total_amount);
        starsTransaction.id = focVar.transaction_id;
        t1(context, false, 0L, i, starsTransaction, krdVar);
    }

    @Override // bd5
    public final void A0(boolean z) {
        bp0 bp0Var = this.d0;
        if (bp0Var == null || bp0Var.f == z) {
            return;
        }
        bp0Var.a(z, true);
    }

    public final void A1() {
        View view = this.a0;
        if (view == null) {
            return;
        }
        bp0 bp0Var = this.b0;
        float f = bp0Var == null ? 0.0f : bp0Var.e;
        bp0 bp0Var2 = this.c0;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (bp0Var2 != null ? bp0Var2.e : 0.0f)) * an.M(44.0f)));
    }

    @Override // bd5
    public final void C0() {
        w1("SAVE_BEFORE");
        super.C0();
        k3b k3bVar = this.Y;
        this.i0 = k3bVar != null && k3bVar.i0;
        oo9 oo9Var = this.c;
        if (oo9Var != null && this.T >= 0) {
            this.U -= oo9Var.getPaddingTop();
        }
        w1("SAVE_AFTER");
    }

    public final void M0() {
        z1();
        oo9 oo9Var = this.c;
        if (oo9Var == null || this.Y == null || oo9Var.getLayoutParams() == null) {
            return;
        }
        int z = w50.z(48.0f, this.f0, -an.M(8.0f));
        int z2 = w50.z(48.0f, this.g0, -an.M(8.0f));
        an.A3(this.c, 0, z, 0, z2);
        oo9 oo9Var2 = this.c;
        int i = -z;
        oo9Var2.setPadding(oo9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void N0(ArrayList arrayList, wde wdeVar) {
        oo9 oo9Var;
        w1("FILL_BEFORE");
        k3b k3bVar = this.Y;
        boolean z = k3bVar != null && k3bVar.i0;
        this.e0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        sgb v = sgb.v(this.currentAccount, false);
        wb wbVar = (wb) super.w0(getParentActivity());
        lce lceVar = new lce(-2);
        lceVar.c = wbVar;
        arrayList.add(lceVar);
        arrayList.add(lce.k(this.m0));
        z71 z71Var = this.v0;
        if (z71Var != null) {
            z71Var.setVisibility(getMessagesController().r4.N2.f ? 0 : 8);
        }
        arrayList.add(lce.E(null));
        if (getMessagesController().r4.T2.f) {
            arrayList.add(bc.i(-4, getThemedColor(ord.dk), cd2.j0(qo6.M0(2131743215, null)), qo6.M0(2131743216, null)));
            arrayList.add(lce.E(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(lce.v(qo6.M0(2131744656, null)));
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = nib.b;
                lce M = lce.M(nib.class);
                M.H = starsSubscription;
                arrayList.add(M);
            }
            if (v.x) {
                arrayList.add(lce.q(arrayList.size(), 33));
            } else if (!v.y) {
                lce c = lce.c(-3, R.drawable.arrow_more, qo6.M0(2131744655, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(lce.E(null));
        }
        boolean K = v.K(0);
        this.w0 = K;
        if (K) {
            this.e0 = arrayList.size();
            arrayList.add(lce.n(this.Z, -2));
            if (z && (oo9Var = this.c) != null) {
                oo9Var.removeCallbacks(this.j0);
                this.c.post(this.j0);
            }
        } else {
            arrayList.add(lce.m(this.k0));
        }
        w1("FILL_AFTER");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04f9  */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U0(int i) {
        lce G;
        int i2;
        boolean[] zArr;
        String str;
        final boolean z;
        final boolean z2;
        TLRPC.Chat chat;
        boolean[] zArr2;
        TLRPC.Chat chat2;
        String str2;
        int i3;
        Activity activity;
        boolean z3;
        String str3;
        long currentTime;
        long j;
        int i4;
        final xhb xhbVar;
        final d01[] d01VarArr;
        final int i5;
        ?? r5;
        e T;
        zb zbVar = this.y0;
        if (zbVar == null || (G = zbVar.G(i)) == null) {
            return;
        }
        int i6 = G.d;
        if (i6 == -1) {
            this.y0.O(true);
            return;
        }
        if (i6 == -2) {
            sgb.v(this.currentAccount, false).r();
            b85.c1(true, hm0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            sgb.v(this.currentAccount, false).V();
            this.y0.O(true);
            return;
        }
        if (i6 == -4) {
            if (kq7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new lj1(getUserConfig().e()));
                return;
            }
        }
        if (G.J(iib.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                sgb.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new en7(this, G, (byte) 15), null);
                return;
            }
            return;
        }
        if (G.J(nib.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            krd resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            d01 j2 = g19.j(parentActivity, false, 1, resourceProvider);
            d01[] d01VarArr2 = new d01[1];
            LinearLayout m = kl4.m(parentActivity, 1);
            m.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(4.0f));
            m.setClipChildren(false);
            m.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            m.addView(frameLayout, tzg.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            xhb xhbVar2 = new xhb(zArr3, d01VarArr2);
            e38.f(i7).a(xhbVar2, e38.G3);
            long n = dm3.n(starsSubscription.peer);
            vg0 vg0Var = new vg0(parentActivity);
            int i8 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i8 >= 0) {
                TLRPC.User b2 = kq7.w1(i7).b2(Long.valueOf(n));
                String r = zfe.r(b2);
                boolean v = zfe.v(b2);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i8;
                chat = b2;
            } else {
                i2 = i8;
                zArr = zArr3;
                TLRPC.Chat O0 = kq7.w1(i7).O0(Long.valueOf(-n));
                str = O0 == null ? "" : O0.title;
                z = false;
                z2 = false;
                chat = O0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                vg0Var.setRoundRadius(an.M(21.0f));
                zArr2 = zArr;
                vg0Var.q(oz5.p(r4f.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                vg0Var.setRoundRadius(an.M(50.0f));
                je0 je0Var = new je0((krd) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat O02 = kq7.w1(i7).O0(Long.valueOf(-n));
                    je0Var.p(O02);
                    vg0Var.g(O02, je0Var);
                    frameLayout.addView(vg0Var, tzg.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    qsd.x(frameLayout, drawable, ord.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, tzg.e(28, 28, 17));
                        imageView.setTranslationX(an.M(34.0f));
                        imageView.setTranslationY(an.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, tzg.e(28, 28, 17));
                        imageView2.setTranslationX(an.M(34.0f));
                        imageView2.setTranslationY(an.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    kl4.w(textView, ord.d5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(qo6.M0(2131744424, null));
                    }
                    m.addView(textView, tzg.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    qsd.X(textView2, ord.v6, resourceProvider);
                    i9c i9cVar = starsSubscription.pricing;
                    i3 = i9cVar.period;
                    if (i3 != 2592000) {
                        textView2.setText(j1(false, qo6.a0(null, null, 2131744436, Long.valueOf(i9cVar.amount)), 0.8f, null));
                    } else {
                        textView2.setText(j1(false, qo6.a0(null, null, 2131744436, Long.valueOf(i9cVar.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    m.addView(textView2, tzg.t(-1, -2, 17, 20, 0, 20, 4));
                    wmd wmdVar = new wmd(parentActivity, resourceProvider);
                    pj6 pj6Var = new pj6(parentActivity, resourceProvider);
                    pj6Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
                    pj6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i9 = ord.Rc;
                    qsd.X(pj6Var, i9, resourceProvider);
                    qsd.G(pj6Var, i9, resourceProvider);
                    pj6Var.setTextSize(1, 14.0f);
                    pj6Var.setSingleLine(true);
                    pj6Var.setDisablePaddingsOffsetY(true);
                    ye0 ye0Var = new ye0(24.0f, i7, pj6Var);
                    if (i2 < 0) {
                        TLRPC.User b22 = kq7.w1(i7).b2(Long.valueOf(n));
                        z3 = b22 == null || zfe.z(b22);
                        str4 = zfe.r(b22);
                        ye0Var.e(b22);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat O03 = kq7.w1(i7).O0(Long.valueOf(-n));
                        if (O03 == null) {
                            z3 = true;
                        } else {
                            str4 = O03.title;
                            z3 = false;
                        }
                        ye0Var.b(O03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(ye0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new yhb(d01VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    pj6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        wmdVar.m(pj6Var, qo6.M0(i2 < 0 ? 2131744448 : z ? 2131744458 : 2131744463, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        wmdVar.g(qo6.M0(z ? 2131744456 : 2131744461, null), starsSubscription.title, null, null);
                    }
                    wmdVar.g(qo6.M0(2131744429, str3), qo6.a0(null, null, 2131742129, qo6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), qo6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744422;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744423 : 2131744421;
                    }
                    wmdVar.g(qo6.M0(i4, null), qo6.a0(null, null, 2131742129, qo6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), qo6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    m.addView(wmdVar, tzg.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    pj6 pj6Var2 = new pj6(activity2, resourceProvider);
                    int i10 = ord.t6;
                    qsd.X(pj6Var2, i10, resourceProvider);
                    qsd.G(pj6Var2, i9, resourceProvider);
                    pj6Var2.setTextSize(1, 14.0f);
                    pj6Var2.setText(an.S2(qo6.M0(2131744379, null), -1, 0, new p9(activity2, (byte) 5), null));
                    pj6Var2.setGravity(17);
                    m.addView(pj6Var2, tzg.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        xhbVar = xhbVar2;
                        d01VarArr = d01VarArr2;
                        i5 = i7;
                        pj6 pj6Var3 = new pj6(activity2, resourceProvider);
                        qsd.X(pj6Var3, i10, resourceProvider);
                        qsd.G(pj6Var3, i9, resourceProvider);
                        pj6Var3.setTextSize(1, 14.0f);
                        pj6Var3.setText(qo6.a0(null, null, 2131744438, qo6.u(starsSubscription.until_date, false)));
                        pj6Var3.setSingleLine(false);
                        pj6Var3.setMaxLines(4);
                        pj6Var3.setGravity(17);
                        m.addView(pj6Var3, tzg.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            z71 z71Var = new z71(resourceProvider, activity2, true);
                            z71Var.setRoundRadius(24);
                            r5 = 0;
                            z71Var.i(qo6.M0(2131744464, null), false, true);
                            m.addView(z71Var, tzg.o(-1, 48));
                            z71Var.setOnClickListener(new ib3(z71Var, starsSubscription, i5, d01VarArr, resourceProvider, zArr2, activity2));
                            j2.Q = m;
                            d01VarArr[r5] = j2;
                            j2.U0 = r5;
                            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: mhb
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    e38.f(i5).n(xhbVar, e38.G3);
                                }
                            });
                            d01VarArr[r5].D();
                            T = LaunchActivity.T();
                            if (!an.S1() && !an.w1(T)) {
                                d01VarArr[r5].U(T);
                            }
                            d01VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        pj6 pj6Var4 = new pj6(activity2, resourceProvider);
                        qsd.X(pj6Var4, i10, resourceProvider);
                        qsd.G(pj6Var4, i9, resourceProvider);
                        pj6Var4.setTextSize(1, 14.0f);
                        pj6Var4.setText(qo6.a0(null, null, z2 ? 2131744459 : 2131744434, qo6.u(starsSubscription.until_date, false)));
                        pj6Var4.setSingleLine(false);
                        pj6Var4.setMaxLines(4);
                        pj6Var4.setGravity(17);
                        m.addView(pj6Var4, tzg.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        z71 z71Var2 = new z71(resourceProvider, activity2, true);
                        z71Var2.i(qo6.M0(z2 ? 2131744460 : 2131744435, null), false, true);
                        m.addView(z71Var2, tzg.o(-1, 48));
                        xhbVar = xhbVar2;
                        d01VarArr = d01VarArr2;
                        khb khbVar = new khb(z71Var2, i7, starsSubscription, d01VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        z71Var2.setOnClickListener(khbVar);
                    } else {
                        xhbVar = xhbVar2;
                        d01VarArr = d01VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            pj6 pj6Var5 = new pj6(activity2, resourceProvider);
                            qsd.X(pj6Var5, ord.fk, resourceProvider);
                            qsd.G(pj6Var5, i9, resourceProvider);
                            pj6Var5.setTextSize(1, 14.0f);
                            pj6Var5.setText(qo6.M0(z ? 2131744457 : 2131744462, null));
                            pj6Var5.setSingleLine(false);
                            pj6Var5.setMaxLines(4);
                            pj6Var5.setGravity(17);
                            m.addView(pj6Var5, tzg.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            pj6 pj6Var6 = new pj6(activity2, resourceProvider);
                            qsd.X(pj6Var6, ord.fk, resourceProvider);
                            qsd.G(pj6Var6, i9, resourceProvider);
                            pj6Var6.setTextSize(1, 14.0f);
                            pj6Var6.setText(qo6.M0(2131744451, null));
                            pj6Var6.setSingleLine(false);
                            pj6Var6.setMaxLines(4);
                            pj6Var6.setGravity(17);
                            m.addView(pj6Var6, tzg.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                z71 z71Var3 = new z71(resourceProvider, activity2, true);
                                z71Var3.i(qo6.M0(2131744433, null), false, true);
                                m.addView(z71Var3, tzg.o(-1, 48));
                                z71Var3.setOnClickListener(new wf(z71Var3, starsSubscription, i5, d01VarArr, chat4, str2));
                            }
                        } else {
                            pj6 pj6Var7 = new pj6(activity2, resourceProvider);
                            qsd.X(pj6Var7, i10, resourceProvider);
                            qsd.G(pj6Var7, i9, resourceProvider);
                            pj6Var7.setTextSize(1, 14.0f);
                            pj6Var7.setText(qo6.a0(null, null, 2131744454, qo6.u(starsSubscription.until_date, false)));
                            pj6Var7.setSingleLine(false);
                            pj6Var7.setMaxLines(4);
                            pj6Var7.setGravity(17);
                            m.addView(pj6Var7, tzg.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final z71 z71Var4 = new z71(resourceProvider, activity2, false);
                            z71Var4.i(qo6.M0(2131744455, null), false, true);
                            z71Var4.setTextColorKey(ord.fk);
                            m.addView(z71Var4, tzg.o(-1, 48));
                            z71Var4.setOnClickListener(new View.OnClickListener() { // from class: lhb
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final z71 z71Var5 = z71Var4;
                                    if (z71Var5.U) {
                                        return;
                                    }
                                    z71Var5.setLoading(true);
                                    wcd wcdVar = new wcd();
                                    wcdVar.canceled = Boolean.TRUE;
                                    wcdVar.peer = new TLRPC.TL_inputPeerSelf();
                                    final TL_stars.StarsSubscription starsSubscription2 = starsSubscription;
                                    wcdVar.subscription_id = starsSubscription2.id;
                                    final int i11 = i5;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i11);
                                    final TLObject tLObject = chat4;
                                    final boolean z4 = z;
                                    final boolean z5 = z2;
                                    final d01[] d01VarArr3 = d01VarArr;
                                    connectionsManager.sendRequest(wcdVar, new RequestDelegate() { // from class: qhb
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            an.h3(new a08(i11, z71Var5, tLObject, starsSubscription2, z4, z5, d01VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    j2.Q = m;
                    d01VarArr[r5] = j2;
                    j2.U0 = r5;
                    j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: mhb
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            e38.f(i5).n(xhbVar, e38.G3);
                        }
                    });
                    d01VarArr[r5].D();
                    T = LaunchActivity.T();
                    if (!an.S1()) {
                        d01VarArr[r5].U(T);
                    }
                    d01VarArr[r5].show();
                }
                TLRPC.User b23 = kq7.w1(i7).b2(Long.valueOf(n));
                je0Var.q(b23);
                vg0Var.g(b23, je0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(vg0Var, tzg.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            qsd.x(frameLayout, drawable3, ord.b5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            kl4.w(textView3, ord.d5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            m.addView(textView3, tzg.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            qsd.X(textView22, ord.v6, resourceProvider);
            i9c i9cVar2 = starsSubscription.pricing;
            i3 = i9cVar2.period;
            if (i3 != 2592000) {
            }
            m.addView(textView22, tzg.t(-1, -2, 17, 20, 0, 20, 4));
            wmd wmdVar2 = new wmd(parentActivity, resourceProvider);
            pj6 pj6Var8 = new pj6(parentActivity, resourceProvider);
            pj6Var8.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
            pj6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i92 = ord.Rc;
            qsd.X(pj6Var8, i92, resourceProvider);
            qsd.G(pj6Var8, i92, resourceProvider);
            pj6Var8.setTextSize(1, 14.0f);
            pj6Var8.setSingleLine(true);
            pj6Var8.setDisablePaddingsOffsetY(true);
            ye0 ye0Var2 = new ye0(24.0f, i7, pj6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(ye0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new yhb(d01VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            pj6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            wmdVar2.g(qo6.M0(2131744429, str3), qo6.a0(null, null, 2131742129, qo6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), qo6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744422;
            wmdVar2.g(qo6.M0(i4, null), qo6.a0(null, null, 2131742129, qo6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), qo6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            m.addView(wmdVar2, tzg.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            pj6 pj6Var22 = new pj6(activity22, resourceProvider);
            int i102 = ord.t6;
            qsd.X(pj6Var22, i102, resourceProvider);
            qsd.G(pj6Var22, i92, resourceProvider);
            pj6Var22.setTextSize(1, 14.0f);
            pj6Var22.setText(an.S2(qo6.M0(2131744379, null), -1, 0, new p9(activity22, (byte) 5), null));
            pj6Var22.setGravity(17);
            m.addView(pj6Var22, tzg.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            j2.Q = m;
            d01VarArr[r5] = j2;
            j2.U0 = r5;
            j2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: mhb
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    e38.f(i5).n(xhbVar, e38.G3);
                }
            });
            d01VarArr[r5].D();
            T = LaunchActivity.T();
            if (!an.S1()) {
            }
            d01VarArr[r5].show();
        }
    }

    public final /* synthetic */ void V0(Context context) {
        if (kq7.w1(this.currentAccount).B2()) {
            i5.b(this.currentAccount);
        } else {
            new mib(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void W0(Context context) {
        new mib(context, this.resourceProvider).show();
    }

    public final void X0() {
        sgb.v(this.currentAccount, false).r();
        b85.c1(true, hm0.a(this.currentAccount).b());
    }

    public final void Y0(lce lceVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                x51.b0(this).I(R.raw.stars_topup, qo6.M0(2131744612, null), an.X2(qo6.G((int) lceVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.l0.c(true);
                sgb.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                x51.b0(this).Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, str)).j();
            }
        }
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.K = false;
        this.I = an.M(238.0f);
        k3b k3bVar = new k3b(context);
        this.Y = k3bVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        k3bVar.setDebugLoggingEnabled(true);
        this.Y.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            yw5 yw5Var = this.parentLayout;
            this.f0 = (yw5Var == null || !((ActionBarLayout) yw5Var).W0) ? an.m : 0;
            this.g0 = an.n;
        }
        this.Y.setGeometry(new g9a((Object) this, (byte) 8));
        this.Y.A(-w50.z(48.0f, this.f0, -an.M(8.0f)), -w50.z(48.0f, this.g0, -an.M(8.0f)));
        k3b k3bVar2 = this.Y;
        k3bVar2.getClass();
        byte b2 = 9;
        this.Z = new u79(b2, context, k3bVar2);
        this.X = new vib(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new u79((byte) 10, context, this);
        super.createView(context);
        ad5 ad5Var = this.s;
        getBaseSimpleGlass().j(ad5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new vi0(this, new shb(ad5Var, b), b2);
        View view = this.X.d;
        View view2 = new View(getParentActivity());
        this.a0 = view2;
        view2.setAlpha(0.0f);
        k3b k3bVar3 = this.Y;
        k3bVar3.addView(this.a0, k3bVar3.indexOfChild(view), tzg.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        wgb wgbVar = new wgb(this, b);
        d93 d93Var = d93.h;
        bp0 bp0Var = new bp0(0, wgbVar, d93Var, 380L, false);
        this.b0 = bp0Var;
        this.c0 = new bp0(1, new wgb(this, c4 == true ? 1 : 0), d93Var, 380L, false);
        this.d0 = new bp0(2, new wgb(this, (byte) 2), d93Var, 380L, false);
        bp0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new ncb(this, c3 == true ? 1 : 0));
        z1();
        eo0 c5 = getBaseSimpleGlass().c.c(view, null, false);
        c5.q(r1g.m(this.resourceProvider));
        c5.r(an.M(9.66f));
        c5.s(an.M(18.0f));
        view.setBackground(c5);
        yw5 yw5Var2 = this.parentLayout;
        if (yw5Var2 != null && ((ActionBarLayout) yw5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        k25 k25Var = new k25(context, 1, 2);
        this.W = k25Var;
        a25 a25Var = k25Var.b;
        a25Var.z = ord.Ok;
        a25Var.A = ord.Pk;
        a25Var.b();
        this.W.setStarParticlesView(this.e);
        this.V.addView(this.W, tzg.d(e38.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        r0(qo6.M0(2131743664, null), an.I2(an.S2(qo6.M0(2131743661, null), -1, 0, new cj1(context, (byte) 15), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93Var);
        lh3Var.n(350L);
        this.c.setItemAnimator(lh3Var);
        this.c.setOnItemClickListener(new ig9(this, (byte) 13));
        hs4 hs4Var = new hs4(getParentActivity());
        this.l0 = hs4Var;
        this.s.addView(hs4Var, tzg.c(-1.0f, -1));
        sgb v = sgb.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, an.M(24.0f), 0, an.M(10.0f));
        ip ipVar = new ip(getParentActivity(), false, true, false);
        this.o0 = ipVar;
        ipVar.setTypeface(an.o());
        this.o0.setTextSize(an.M(32.0f));
        this.o0.setGravity(17);
        qsd.U(this.o0, ord.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        wz5 wz5Var = new wz5(42.0f, this.currentAccount, this.o0);
        qj9 qj9Var = new qj9(R.raw.star_reaction, an.M(42.0f), an.M(42.0f));
        ImageReceiver imageReceiver = wz5Var.b;
        imageReceiver.f0(qj9Var);
        imageReceiver.L(2);
        wz5Var.f = false;
        wz5Var.h = -an.M(3.0f);
        this.n0.setSpan(wz5Var, 0, 1, 33);
        this.m0.addView(this.o0, tzg.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.p0 = textView;
        textView.setTextSize(1, 14.0f);
        this.p0.setGravity(17);
        this.p0.setText(qo6.M0(2131742136, null));
        qsd.X(this.p0, ord.t6, this.resourceProvider);
        this.m0.addView(this.p0, tzg.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        af6 af6Var = new af6((byte) 27, getParentActivity(), this);
        this.r0 = af6Var;
        frameLayout2.addView(af6Var);
        z71 z71Var = new z71(this.resourceProvider, getParentActivity(), true);
        this.s0 = z71Var;
        z71Var.f();
        this.s0.i("", false, true);
        this.s0.setOnClickListener(new View.OnClickListener(this) { // from class: dhb
            public final /* synthetic */ wib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                Context context2 = context;
                wib wibVar = this.b;
                switch (b3) {
                    case 0:
                        wibVar.V0(context2);
                        break;
                    default:
                        wibVar.W0(context2);
                        break;
                }
            }
        });
        this.r0.addView(this.s0, tzg.e(-1, 48, e38.D1));
        csd csdVar = new csd((byte) 19, getParentActivity(), this);
        this.t0 = csdVar;
        frameLayout2.addView(csdVar);
        z71 z71Var2 = new z71(this.resourceProvider, getParentActivity(), true);
        this.u0 = z71Var2;
        z71Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new hr2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) qo6.M0(2131744418, null));
        this.u0.i(spannableStringBuilder, false, true);
        z71 z71Var3 = this.u0;
        final char c6 = c2 == true ? 1 : 0;
        z71Var3.setOnClickListener(new View.OnClickListener(this) { // from class: dhb
            public final /* synthetic */ wib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c6;
                Context context2 = context;
                wib wibVar = this.b;
                switch (b3) {
                    case 0:
                        wibVar.V0(context2);
                        break;
                    default:
                        wibVar.W0(context2);
                        break;
                }
            }
        });
        this.t0.addView(this.u0, tzg.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        z71 z71Var4 = new z71(this.resourceProvider, getParentActivity(), true);
        this.q0 = z71Var4;
        z71Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new hr2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) qo6.M0(2131744475, null));
        this.q0.i(spannableStringBuilder2, false, true);
        this.q0.setOnClickListener(new View.OnClickListener(this) { // from class: ihb
            public final /* synthetic */ wib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = b;
                wib wibVar = this.b;
                switch (b3) {
                    case 0:
                        wibVar.presentFragment(new rv0(0, wibVar.getUserConfig().e()));
                        break;
                    default:
                        wibVar.X0();
                        break;
                }
            }
        });
        this.t0.addView(this.q0, tzg.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.m0.addView(frameLayout2, tzg.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        z71 z71Var5 = new z71(this.resourceProvider, getParentActivity(), false);
        this.v0 = z71Var5;
        z71Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new hr2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) qo6.M0(2131743662, null));
        this.v0.i(spannableStringBuilder3, false, true);
        z71 z71Var6 = this.v0;
        final char c7 = c == true ? 1 : 0;
        z71Var6.setOnClickListener(new View.OnClickListener(this) { // from class: ihb
            public final /* synthetic */ wib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b3 = c7;
                wib wibVar = this.b;
                switch (b3) {
                    case 0:
                        wibVar.presentFragment(new rv0(0, wibVar.getUserConfig().e()));
                        break;
                    default:
                        wibVar.X0();
                        break;
                }
            }
        });
        this.m0.addView(this.v0, tzg.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        x1();
        zb zbVar = this.y0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        bw0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = bw0.g(this.currentAccount).h(getUserConfig().e(), false);
        y1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.B3;
        int i4 = e38.G3;
        int i5 = e38.F3;
        if (i == i5 || i == i4 || i == i3) {
            w1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            C0();
            zb zbVar = this.y0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            p0();
            return;
        }
        if (i == i5) {
            sgb v = sgb.v(this.currentAccount, false);
            if (this.w0 != v.K(0)) {
                this.w0 = v.K(0);
                C0();
                zb zbVar2 = this.y0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                p0();
                return;
            }
            return;
        }
        if (i == i4) {
            zb zbVar3 = this.y0;
            if (zbVar3 != null) {
                zbVar3.O(true);
                return;
            }
            return;
        }
        if (i == e38.E3) {
            x1();
        } else if (i == e38.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            x1();
        }
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        k3b k3bVar = this.Y;
        return k3bVar == null || motionEvent == null || k3bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.b.b == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.B3);
        e38.f(this.currentAccount).b(this, e38.E3);
        e38.f(this.currentAccount).b(this, e38.F3);
        e38.f(this.currentAccount).b(this, e38.G3);
        e38.f(this.currentAccount).b(this, e38.I3);
        sgb.v(this.currentAccount, false).Q(true);
        sgb.v(this.currentAccount, false).P();
        sgb.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        oo9 oo9Var = this.c;
        if (oo9Var != null) {
            oo9Var.removeCallbacks(this.j0);
        }
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.B3);
        e38.f(this.currentAccount).n(this, e38.E3);
        e38.f(this.currentAccount).n(this, e38.F3);
        e38.f(this.currentAccount).n(this, e38.G3);
        e38.f(this.currentAccount).n(this, e38.I3);
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        M0();
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        k25 k25Var = this.W;
        if (k25Var != null) {
            k25Var.setPaused(true);
            this.W.setDialogVisible(true);
        }
    }

    @Override // bd5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        k25 k25Var = this.W;
        if (k25Var != null) {
            k25Var.setPaused(false);
            this.W.setDialogVisible(false);
        }
    }

    @Override // bd5
    public final void p0() {
        k3b k3bVar;
        w1("RESTORE_BEFORE");
        super.p0();
        if (this.i0 && (k3bVar = this.Y) != null && this.e0 != -1) {
            k3bVar.a();
        }
        this.i0 = false;
        w1("RESTORE_AFTER");
    }

    @Override // bd5
    public final void q0() {
        this.s.addView(this.Y, tzg.c(-1.0f, -1));
        this.Y.v(this.c, new wgb(this, (byte) 3));
        k3b k3bVar = this.Y;
        vib vibVar = this.X;
        k3bVar.y(vibVar, vibVar.b, new oga((byte) 22));
        this.Y.z(this.X.d);
        this.X.d.setLayoutParams(tzg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        M0();
    }

    @Override // bd5
    public final to9 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new hz8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.y0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // bd5
    public final xh6 t0(Context context) {
        k3b k3bVar = this.Y;
        k3bVar.getClass();
        return new uj2((Object) k3bVar, (byte) 5);
    }

    @Override // bd5
    public final neb u0() {
        return new cib(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // bd5
    public final View w0(Context context) {
        throw null;
    }

    public final void w1(String str) {
        if (this.Y != null) {
            StringBuilder p = g19.p("Stars event=", str, " row=");
            p.append(this.e0);
            p.append(" hasTransactions=");
            p.append(this.w0);
            p.append(" savedPosition=");
            p.append(this.T);
            p.append(" savedOffset=");
            p.append(this.U);
            p.append(" savedPinned=");
            p.append(this.i0);
            p.append(" boundaryAttached=");
            u79 u79Var = this.Z;
            p.append((u79Var == null || u79Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            u79 u79Var2 = this.Z;
            p.append(u79Var2 == null ? 0 : u79Var2.getTop());
            p.append(" boundaryHeight=");
            u79 u79Var3 = this.Z;
            p.append(u79Var3 != null ? u79Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            k3b k3bVar = this.Y;
            if (k3bVar.a) {
                k3bVar.b = Math.max(k3bVar.b, 30);
                k3bVar.f(str, null, 0, 0, true);
            }
        }
    }

    public final void x1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        sgb v = sgb.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) P0(v.m(), 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        this.s0.i(qo6.M0(v.m().amount > 0 ? 2131744603 : 2131744604, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = bw0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        y1(z, true);
    }

    @Override // bd5
    public final float y0() {
        oo9 oo9Var = this.c;
        if (oo9Var == null) {
            return 0.0f;
        }
        return oo9Var.getY();
    }

    public final void y1(final boolean z, boolean z2) {
        this.x0 = z;
        af6 af6Var = this.r0;
        if (z2) {
            af6Var.setVisibility(0);
            this.t0.setVisibility(0);
            final byte b = 0;
            this.r0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: phb
                public final /* synthetic */ wib b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    wib wibVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                wibVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                wibVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.t0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: phb
                public final /* synthetic */ wib b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    wib wibVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                wibVar.r0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                wibVar.t0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        af6Var.animate().cancel();
        this.t0.animate().cancel();
        this.t0.setAlpha(z ? 1.0f : 0.0f);
        this.r0.setAlpha(z ? 0.0f : 1.0f);
        this.t0.setVisibility(z ? 0 : 8);
        this.r0.setVisibility(z ? 8 : 0);
    }

    @Override // bd5
    public final View z0() {
        return this.Y;
    }

    public final void z1() {
        if (this.a0 == null) {
            return;
        }
        int M = an.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        A1();
    }
}
