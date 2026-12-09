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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y7b extends p65 implements zu7 {
    public static DecimalFormat w0;
    public static DecimalFormat x0;
    public FrameLayout S;
    public tw4 T;
    public x7b U;
    public cta V;
    public uy8 W;
    public View X;
    public nn0 Y;
    public nn0 Z;
    public nn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public uy8 h0;
    public bn4 i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public io l0;
    public TextView m0;
    public l61 n0;
    public i46 o0;
    public l61 p0;
    public bxb q0;
    public l61 r0;
    public l61 s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int b0 = -1;
    public final jea g0 = new jea(this, 26);

    public y7b() {
        this.N = true;
    }

    public static void C0(urb urbVar, int i, TL_stars.StarGift starGift, iwb iwbVar) {
        TextView textView = (TextView) ((rrb) urbVar.g(kh6.M0(2131750254, null), "", null, null).getChildAt(1)).getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
        tg6 tg6Var = new tg6(textView, bm.M(90.0f), 0, iwbVar);
        tg6Var.a(nwb.r1(0.21f, textView.getPaint().getColor()), nwb.r1(0.08f, textView.getPaint().getColor()));
        spannableStringBuilder.setSpan(tg6Var, 0, 1, 33);
        textView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        if (starGift.sold_out) {
            boolean z = starGift instanceof TL_stars.TL_starGiftUnique;
            int i2 = starGift.availability_remains;
            if (z) {
                textView.setText(i2 <= 0 ? kh6.H(',', "Gift2QuantityIssuedNone", starGift.availability_total) : kh6.H(',', "Gift2QuantityIssued1", starGift.availability_issued).concat(kh6.H(',', "Gift2QuantityIssued2", starGift.availability_total)));
                return;
            } else {
                int i3 = starGift.availability_total;
                textView.setText(i2 <= 0 ? kh6.H(',', "Gift2Availability2ValueNone", i3) : kh6.K("Gift2Availability4Value", i2, ',', kh6.E(i3, ',')));
                return;
            }
        }
        final s5b v = s5b.v(i, false);
        final long j = starGift.id;
        final xx9 xx9Var = new xx9(textView, (byte) 12);
        final boolean[] zArr = {false};
        final zu7[] zu7VarArr = new zu7[1];
        zu7VarArr[0] = new zu7() { // from class: e5b
            @Override // zu7
            public final void didReceivedNotification(int i4, int i5, Object[] objArr) {
                int i6;
                s5b s5bVar;
                TL_stars.StarGift G;
                boolean[] zArr2 = zArr;
                if (zArr2[0] || i4 != (i6 = dv7.I3) || (G = (s5bVar = s5b.this).G(j)) == null) {
                    return;
                }
                zArr2[0] = true;
                dv7.f(s5bVar.a).n(zu7VarArr[0], i6);
                xx9Var.a(G);
            }
        };
        int i4 = v.a;
        dv7 f = dv7.f(i4);
        zu7 zu7Var = zu7VarArr[0];
        int i5 = dv7.I3;
        f.a(zu7Var, i5);
        TL_stars.StarGift G = v.G(j);
        if (G != null) {
            zArr[0] = true;
            dv7.f(i4).n(zu7VarArr[0], i5);
            xx9Var.a(G);
        }
    }

    public static void D0(SpannableStringBuilder spannableStringBuilder, TextView textView, String str) {
        spannableStringBuilder.append(" ");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new a7b(textView.getCurrentTextColor(), str), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static SpannableStringBuilder G0(TL_stars.StarsAmount starsAmount) {
        return H0(starsAmount, 0.777f, ',');
    }

    public static SpannableStringBuilder H0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (x0 == null) {
            x0 = new DecimalFormat("0.###", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            long j = starsAmount.amount;
            if (j % 1000000000 == 0) {
                spannableStringBuilder.append((CharSequence) (starsAmount.negative() ? "-" : "").concat(kh6.E(Math.abs(starsAmount.amount / 1000000000), c)));
                return spannableStringBuilder;
            }
            String format = x0.format(j / 1.0E9d);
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
                spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(kh6.E(Math.abs(j3), c)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(kh6.E(Math.abs(j3), c)));
            DecimalFormat decimalFormat = x0;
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

    public static SpannableStringBuilder I0(TL_stars.StarsAmount starsAmount, float f, char c) {
        double d;
        int i;
        if (x0 == null) {
            x0 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            String format = x0.format(starsAmount.amount / 1.0E9d);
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
                    spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(kh6.E(Math.abs(j2), c)));
                    return spannableStringBuilder;
                }
                spannableStringBuilder.append((CharSequence) ((z ? "-" : "") + bm.p0((int) Math.abs(j2), 0)));
                return spannableStringBuilder;
            }
            spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(kh6.E(Math.abs(j2), c)));
            DecimalFormat decimalFormat = x0;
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

    public static SpannableStringBuilder J0(TL_stars.StarsAmount starsAmount) {
        double d;
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (starsAmount instanceof TL_stars.TL_starsTonAmount) {
            DecimalFormat decimalFormat = x0;
            if (decimalFormat == null) {
                decimalFormat = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
                x0 = decimalFormat;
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
            spannableStringBuilder.append((CharSequence) kh6.H(',', "Stars", (int) j));
            return spannableStringBuilder;
        }
        spannableStringBuilder.append((CharSequence) (z ? "-" : "").concat(kh6.E(Math.abs(j2), ',')));
        DecimalFormat decimalFormat2 = x0;
        if (decimalFormat2 == null) {
            decimalFormat2 = new DecimalFormat("0.################", new DecimalFormatSymbols(Locale.US));
            x0 = decimalFormat2;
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
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.M0(2131744674, null));
        return spannableStringBuilder;
    }

    public static String K0(long j) {
        DecimalFormat decimalFormat = w0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("0.####", new DecimalFormatSymbols(Locale.US));
            w0 = decimalFormat;
        }
        if (j % 1000000000 != 0) {
            return decimalFormat.format(j / 1.0E9d);
        }
        return (j < 0 ? "-" : "").concat(kh6.E(Math.abs(j / 1000000000), ','));
    }

    public static String L0(int i, boolean z, TL_stars.StarsTransaction starsTransaction) {
        int i2;
        if (starsTransaction.stargift_drop_original_details) {
            return kh6.M0(2131744522, null);
        }
        if (starsTransaction.posts_search) {
            return kh6.M0(2131744526, null);
        }
        if (starsTransaction.premium_gift) {
            return kh6.M0(2131744525, null);
        }
        if (starsTransaction.phonegroup_message) {
            return kh6.M0(starsTransaction.reaction ? 2131744534 : 2131744535, null);
        }
        if (starsTransaction.paid_message) {
            return kh6.H(',', "StarsTransactionMessageFee", starsTransaction.paid_messages);
        }
        if (starsTransaction.floodskip) {
            return kh6.M0(2131744549, null);
        }
        if (!starsTransaction.extended_media.isEmpty()) {
            return kh6.M0(2131744794, null);
        }
        TL_stars.StarsAmount starsAmount = starsTransaction.amount;
        int i3 = starsTransaction.flags;
        if ((131072 & i3) == 0 && (65536 & i3) != 0) {
            return kh6.a0(null, null, 2131744751, fc.J0(starsTransaction.starref_commission_permille));
        }
        if (starsTransaction.stargift != null) {
            if (starsTransaction.stargift_prepaid_upgrade) {
                return kh6.M0(2131749870, null);
            }
            boolean z2 = starsTransaction.refund;
            boolean z3 = starsTransaction.stargift_auction_bid;
            if (z2) {
                return kh6.M0(z3 ? 2131749869 : starsAmount.amount > 0 ? starsTransaction.stargift_upgrade ? 2131749866 : 2131749867 : 2131749868, null);
            }
            return kh6.M0(z3 ? 2131749872 : starsAmount.amount > 0 ? 2131749871 : starsTransaction.stargift_upgrade ? 2131749863 : 2131749864, null);
        }
        if (starsTransaction.subscription) {
            int i4 = starsTransaction.subscription_period;
            if (i4 == 2592000) {
                return kh6.M0(2131744753, null);
            }
            if (i4 == 300) {
                return "5-minute subscription fee";
            }
            if (i4 == 60) {
                return "Minute subscription fee";
            }
        }
        if ((i3 & TLObject.FLAG_13) != 0) {
            return kh6.M0(2131744683, null);
        }
        if (starsTransaction.gift) {
            if (starsTransaction.sent_by != null) {
                return kh6.M0(bkc.D(xi7.s1(i).X1(Long.valueOf(gi3.n(starsTransaction.sent_by)))) ? 2131744691 : 2131744692, null);
            }
            return kh6.M0(2131744692, null);
        }
        String str = starsTransaction.title;
        if (str != null) {
            return str;
        }
        long n = gi3.n(starsTransaction.peer.peer);
        if (n != 0) {
            int i5 = njc.t0;
            if (n >= 0) {
                return bkc.r(xi7.s1(i5).X1(Long.valueOf(n)));
            }
            TLRPC.Chat M0 = xi7.s1(i5).M0(Long.valueOf(-n));
            return M0 == null ? "" : M0.title;
        }
        TL_stars.StarsTransactionPeer starsTransactionPeer = starsTransaction.peer;
        if (!(starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerFragment)) {
            return starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? kh6.M0(2131744551, null) : starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeerAds ? kh6.M0(2131744552, null) : kh6.M0(2131744513, null);
        }
        if (!z) {
            boolean z4 = starsTransaction.refund;
            TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
            if (!z4 ? !starsAmount2.negative() : !starsAmount2.positive()) {
                i2 = 2131744541;
                return kh6.M0(i2, null);
            }
        }
        i2 = 2131744511;
        return kh6.M0(i2, null);
    }

    public static SpannableStringBuilder R0(CharSequence charSequence, float f) {
        return S0(charSequence, f, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder S0(CharSequence charSequence, float f, float f2, float f3) {
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString("💎 ");
        wo2 wo2Var = new wo2(R.drawable.diamond, 0);
        wo2Var.d = false;
        wo2Var.r = 0.0f;
        wo2Var.s = f2;
        wo2Var.H = f3;
        wo2Var.I = f;
        wo2Var.J = f;
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "💎", "💎️");
        bm.L2(spannableStringBuilder, "💎", "💎 ");
        bm.L2(spannableStringBuilder, spannableString, "💎");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder T0(CharSequence charSequence) {
        return U0(charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder U0(CharSequence charSequence, float f, wo2[] wo2VarArr) {
        return Y0(false, charSequence, f, wo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder V0(CharSequence charSequence, boolean z) {
        return X0(z, charSequence, 1.13f, null);
    }

    public static SpannableStringBuilder W0(TL_stars.StarsAmount starsAmount, CharSequence charSequence) {
        return X0(starsAmount instanceof TL_stars.TL_starsTonAmount, charSequence, 1.25f, null);
    }

    public static SpannableStringBuilder X0(boolean z, CharSequence charSequence, float f, wo2[] wo2VarArr) {
        return Y0(z, charSequence, f, wo2VarArr, 0.0f, 1.0f);
    }

    public static SpannableStringBuilder Y0(boolean z, CharSequence charSequence, float f, wo2[] wo2VarArr, float f2, float f3) {
        wo2 wo2Var;
        if (charSequence == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = !(charSequence instanceof SpannableStringBuilder) ? new SpannableStringBuilder(charSequence) : (SpannableStringBuilder) charSequence;
        SpannableString spannableString = new SpannableString((z ? "TON" : "⭐").concat(" "));
        if (wo2VarArr == null || (wo2Var = wo2VarArr[0]) == null) {
            wo2Var = new wo2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            if (wo2VarArr != null) {
                wo2VarArr[0] = wo2Var;
            }
        }
        wo2Var.r = 0.0f;
        wo2Var.s = f2;
        wo2Var.H = f3;
        if (z) {
            wo2Var.d = false;
            float f4 = f * 0.2f;
            wo2Var.I = f4;
            wo2Var.J = f4;
        } else {
            wo2Var.I = f;
            wo2Var.J = f;
        }
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "⭐", "⭐️");
        bm.L2(spannableStringBuilder, "⭐", "⭐ ");
        bm.L2(spannableStringBuilder, spannableString, "⭐");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder Z0(boolean z, String str, wo2[] wo2VarArr) {
        wo2 wo2Var;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (wo2VarArr == null || (wo2Var = wo2VarArr[0]) == null) {
            wo2Var = new wo2(z ? R.drawable.mini_gram_72 : R.drawable.msg_premium_liststar, 0);
            float f = z ? 0.222f : 1.13f;
            wo2Var.I = f;
            wo2Var.J = f;
        }
        if (z) {
            wo2Var.d = false;
        }
        if (wo2VarArr != null) {
            wo2VarArr[0] = wo2Var;
        }
        SpannableString spannableString = new SpannableString("⭐ ");
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "⭐", "⭐️");
        bm.L2(spannableStringBuilder, "⭐", "⭐ ");
        bm.L2(spannableStringBuilder, spannableString, "⭐");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder a1(TL_stars.StarsAmount starsAmount, String str, wo2[] wo2VarArr) {
        return b1(starsAmount instanceof TL_stars.TL_starsTonAmount, str, 0.8f, wo2VarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static SpannableStringBuilder b1(boolean z, CharSequence charSequence, float f, wo2[] wo2VarArr) {
        int i;
        String str;
        wo2 wo2Var;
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
        if (wo2VarArr != null) {
            wo2Var = wo2VarArr[0];
            if (wo2Var == null) {
                if (wo2VarArr.length > 0) {
                    wo2Var = new wo2(i, 0);
                    wo2VarArr[0] = wo2Var;
                }
            }
            wo2Var.d = false;
            if (z) {
                f *= 0.33f;
            }
            wo2Var.I = f;
            wo2Var.J = f;
            spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
            bm.L2(spannableStringBuilder, "⭐", "⭐️");
            bm.L2(spannableStringBuilder, "⭐", "⭐ ");
            bm.L2(spannableStringBuilder, spannableString, "⭐");
            bm.L2(spannableStringBuilder, "XTR", "XTR ");
            bm.L2(spannableStringBuilder, spannableString, "XTR");
            return spannableStringBuilder;
        }
        wo2Var = new wo2(i, 0);
        wo2Var.d = false;
        if (z) {
        }
        wo2Var.I = f;
        wo2Var.J = f;
        spannableString.setSpan(wo2Var, 0, spannableString.length() - 1, 33);
        bm.L2(spannableStringBuilder, "⭐", "⭐️");
        bm.L2(spannableStringBuilder, "⭐", "⭐ ");
        bm.L2(spannableStringBuilder, spannableString, "⭐");
        bm.L2(spannableStringBuilder, "XTR", "XTR ");
        bm.L2(spannableStringBuilder, spannableString, "XTR");
        return spannableStringBuilder;
    }

    public static o6b c1(lf0 lf0Var, ImageReceiver imageReceiver, String str, boolean z) {
        final byte b = 1;
        int i = imageReceiver.d;
        final nm3 nm3Var = new nm3(z, i, str, imageReceiver, new boolean[1]);
        nm3Var.run();
        final byte b2 = 0;
        return new o6b(dv7.f(i).h(lf0Var, z ? dv7.a3 : dv7.Z2, new glc() { // from class: n6b
            @Override // glc
            public final void a(Object obj) {
                byte b3 = b2;
                nm3 nm3Var2 = nm3Var;
                switch (b3) {
                    case 0:
                        nm3Var2.run();
                        break;
                    default:
                        nm3Var2.run();
                        break;
                }
            }
        }), dv7.f(i).h(lf0Var, dv7.A0, new glc() { // from class: n6b
            @Override // glc
            public final void a(Object obj) {
                byte b3 = b;
                nm3 nm3Var2 = nm3Var;
                switch (b3) {
                    case 0:
                        nm3Var2.run();
                        break;
                    default:
                        nm3Var2.run();
                        break;
                }
            }
        }), b2);
    }

    public static void d1(lf0 lf0Var, ImageReceiver imageReceiver, long j) {
        c1(lf0Var, imageReceiver, j <= 1000 ? "2⃣" : j < 2500 ? "3⃣" : "4⃣", false);
    }

    public static void e1(ImageReceiver imageReceiver, TLRPC.Document document, int i) {
        if (document == null) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = hf4.x(document.thumbs, i, false, null, false);
        imageReceiver.Z(ws5.b(document), bh4.m(i, i, "_"), ws5.c(x, document), bh4.m(i, i, "_"), vr3.d(document.thumbs, nwb.a7, 0.35f, false), 0L, null, null, 0);
    }

    public static void f1(ImageReceiver imageReceiver, TL_stars.StarGift starGift, int i) {
        e1(imageReceiver, starGift == null ? null : starGift.getDocument(), i);
    }

    public static o6b g1(lf0 lf0Var, ImageReceiver imageReceiver, int i) {
        return c1(lf0Var, imageReceiver, i != 3 ? i != 6 ? i != 12 ? i != 24 ? "1⃣" : "5⃣" : "4⃣" : "3⃣" : "2⃣", false);
    }

    public static void h1(lf0 lf0Var, ImageReceiver imageReceiver, long j) {
        c1(lf0Var, imageReceiver, j <= 10000000000L ? "2⃣" : j <= 50000000000L ? "1⃣" : "3⃣", true);
    }

    public static void i1(Context context, int i, long j, TL_stories.Boost boost, iwb iwbVar) {
        int i2;
        if (context == null) {
            return;
        }
        vy0 h = op9.h(1, iwbVar, context, false);
        LinearLayout j2 = op9.j(context, 1);
        j2.setPadding(0, bm.M(20.0f), 0, bm.M(4.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j2.addView(frameLayout, k1f.t(-1, dv7.f2, 7, 0, 0, 0, 10));
        d7b d7bVar = new d7b(context, 70, 0);
        frameLayout.addView(d7bVar, k1f.c(-1.0f, -1));
        tw4 tw4Var = new tw4(context, 1, 2);
        jw4 jw4Var = tw4Var.b;
        jw4Var.z = nwb.Uk;
        jw4Var.A = nwb.Vk;
        jw4Var.b();
        tw4Var.setStarParticlesView(d7bVar);
        frameLayout.addView(tw4Var, k1f.d(dv7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        tw4Var.setPaused(false);
        TextView textView = new TextView(context);
        bh4.w(textView, nwb.j5, iwbVar, 1, 20.0f);
        byte b = 17;
        textView.setGravity(17);
        vy0[] vy0VarArr = new vy0[1];
        textView.setText(kh6.H(' ', "BoostStars", (int) boost.stars));
        TextView m = js8.m(j2, textView, k1f.t(-1, -2, 17, 20, 0, 20, 4), context);
        m.setBackground(nwb.b0(bm.M(20.0f), -6915073));
        m.setTextColor(-1);
        m.setTextSize(1, 11.33f);
        m.setPadding(bm.M(4.0f), 0, bm.M(8.33f), 0);
        m.setGravity(17);
        m.setTypeface(bm.o());
        int i3 = boost.multiplier;
        if (i3 == 0) {
            i3 = 1;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x".concat(kh6.H(' ', "BoostingBoostsCount", i3)));
        wo2 wo2Var = new wo2(R.drawable.mini_boost_badge, 2);
        float M = bm.M(0.66f);
        wo2Var.r = 0.0f;
        wo2Var.s = M;
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        m.setText(spannableStringBuilder);
        j2.addView(m, k1f.t(-2, 20, 17, 20, 4, 20, 4));
        urb urbVar = new urb(context, iwbVar);
        urbVar.o(kh6.M0(2131753613, null), i, j, new a6b(vy0VarArr, j, (byte) 6));
        urbVar.g(kh6.M0(2131753612, null), kh6.G((int) boost.stars, "BoostStars", new Object[0]), null, null);
        if (boost.giveaway_msg_id != 0) {
            String M0 = kh6.M0(2131753601, null);
            String M02 = kh6.M0(2131753600, null);
            i2 = 1;
            vv6 vv6Var = new vv6((Object) vy0VarArr, j, (Object) boost, (byte) 28);
            vy0VarArr = vy0VarArr;
            urbVar.j(M0, M02, vv6Var);
        } else {
            i2 = 1;
        }
        String M03 = kh6.M0(2131753648, null);
        String format = kh6.D0().r0().format(new Date(boost.date * 1000));
        String format2 = kh6.D0().o0().format(new Date(boost.date * 1000));
        Object[] objArr = new Object[2];
        objArr[0] = format;
        objArr[i2] = format2;
        urbVar.g(M03, kh6.a0(null, null, 2131742274, objArr), null, null);
        String M04 = kh6.M0(2131753593, null);
        String format3 = kh6.D0().r0().format(new Date(boost.expires * 1000));
        String format4 = kh6.D0().o0().format(new Date(boost.expires * 1000));
        Object[] objArr2 = new Object[2];
        objArr2[0] = format3;
        objArr2[i2] = format4;
        urbVar.g(M04, kh6.a0(null, null, 2131742274, objArr2), null, null);
        j2.addView(urbVar, k1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        ic6 ic6Var = new ic6(context, iwbVar);
        lxb.X(ic6Var, nwb.z6, iwbVar);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        ic6Var.setTextSize(i2, 14.0f);
        ic6Var.setText(bm.Q2(kh6.M0(2131744516, null), -1, 0, new ih1(context, b), null));
        ic6Var.setGravity(17);
        j2.addView(ic6Var, k1f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
        l61 l61Var = new l61(iwbVar, context, true);
        l61Var.i(kh6.M0(2131747497, null), false, true);
        l61Var.setOnClickListener(new g5(vy0VarArr, (byte) 5));
        j2.addView(l61Var, k1f.k(16.0f, 8.0f, 16.0f, 0.0f, -1, 48));
        h.N = j2;
        vy0VarArr[0] = h;
        h.R0 = false;
        h.G();
        e S = LaunchActivity.S();
        if (!bm.R1() && !bm.v1(S)) {
            vy0VarArr[0].U(S);
        }
        tw4Var.setPaused(false);
        vy0VarArr[0].show();
        vy0VarArr[0].n(new jea(tw4Var, (byte) 27));
    }

    public static fca j1(Context context, int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, zkc zkcVar, iwb iwbVar) {
        jk jkVar = jk.a;
        fca fcaVar = new fca(context, iwbVar, i, tL_starGiftUnique == null ? ik.h(xi7.s1(i).n4.o.f(), jkVar) : tL_starGiftUnique.resale_ton_only ? tL_starGiftUnique.getResellAmount(jk.b) : tL_starGiftUnique.getResellAmount(jkVar), new jp9(zkcVar, r8, (byte) 14));
        fca[] fcaVarArr = {fcaVar};
        fcaVar.show();
        return fcaVarArr[0];
    }

    public static void k1(Context context, long j, boolean z, final zkc zkcVar, iwb iwbVar) {
        vy0[] vy0VarArr;
        vy0 h = op9.h(1, iwbVar, context, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(8.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        l61 l61Var = null;
        textView.setText(kh6.M0(2131747398, null));
        textView.setTextSize(1, 20.0f);
        int i = nwb.G6;
        lxb.X(textView, i, iwbVar);
        linearLayout.addView(textView, k1f.k(4.0f, 0.0f, 4.0f, 18.0f, -1, -2));
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        c28 c28Var = new c28(context, iwbVar);
        c28Var.setForceForceUseCenter(true);
        c28Var.setText(kh6.M0(2131747399, null));
        c28Var.setLeftPadding(bm.M(36.0f));
        lxb.X(editTextBoldCursor, i, iwbVar);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(1);
        int M = bm.M(16.0f);
        editTextBoldCursor.setPadding(bm.M(6.0f), M, M, M);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        lxb.C(editTextBoldCursor, nwb.lg, iwbVar);
        lxb.l(editTextBoldCursor, 36, nwb.mg, iwbVar);
        editTextBoldCursor.setGravity(kh6.a0 ? 5 : 3);
        editTextBoldCursor.setOnFocusChangeListener(new av0(c28Var, editTextBoldCursor, b));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout2.addView(imageView, k1f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout2.addView(editTextBoldCursor, k1f.p(-1, -2, 1.0f, dv7.D1));
        c28Var.e(editTextBoldCursor);
        c28Var.addView(linearLayout2, k1f.e(-1, -2, 48));
        linearLayout.addView(c28Var, k1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 16.0f);
        lxb.X(textView2, nwb.A6, null);
        c28Var.addView(textView2, k1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        ic6 ic6Var = new ic6(context, null);
        ic6Var.setText(bm.G2(bm.Q2(kh6.M0(2131747401, null), -1, 0, new ih1(context, (byte) 18), null), true));
        ic6Var.setTextSize(1, 12.0f);
        lxb.X(ic6Var, nwb.z6, iwbVar);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        linearLayout.addView(ic6Var, k1f.k(14.0f, 3.0f, 14.0f, 24.0f, -1, -2));
        final l61 i2 = kwb.i(24, iwbVar, context, true);
        i2.i(kh6.M0(j > 0 ? 2131747397 : 2131747403, null), false, true);
        linearLayout.addView(i2, k1f.o(-1, 48));
        if (j > 0 && z) {
            l61 i3 = kwb.i(24, iwbVar, context, false);
            i3.i(kh6.M0(2131747402, null), false, false);
            linearLayout.addView(i3, k1f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, 48));
            l61Var = i3;
        }
        h.N = linearLayout;
        final vy0[] vy0VarArr2 = {h};
        editTextBoldCursor.setText(j <= 0 ? "" : Long.toString(j));
        editTextBoldCursor.addTextChangedListener(new b7b(editTextBoldCursor, c28Var, j, z, i2, textView2));
        final boolean[] zArr = {false};
        editTextBoldCursor.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: g6b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i4, KeyEvent keyEvent) {
                if (i4 != 5) {
                    return false;
                }
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return true;
                }
                zArr2[0] = true;
                i2.setLoading(true);
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                zkcVar.a(Long.valueOf(Long.parseLong(editTextBoldCursor2.getText().toString())), new j6b(editTextBoldCursor2, vy0VarArr2, (byte) 1));
                return true;
            }
        });
        h6b h6bVar = new h6b(zArr, zkcVar, editTextBoldCursor, i2, vy0VarArr2);
        EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
        i2.setOnClickListener(h6bVar);
        if (l61Var != null) {
            l61 l61Var2 = l61Var;
            h6b h6bVar2 = new h6b(zArr, zkcVar, l61Var2, editTextBoldCursor2, vy0VarArr2);
            editTextBoldCursor2 = editTextBoldCursor2;
            vy0VarArr = vy0VarArr2;
            l61Var2.setOnClickListener(h6bVar2);
        } else {
            vy0VarArr = vy0VarArr2;
        }
        vy0VarArr[0].G();
        vy0VarArr[0].setOnDismissListener(new rh4(editTextBoldCursor2, (byte) 3));
        vy0VarArr[0].show();
        e Q = LaunchActivity.Q();
        bm.g3(new j6b(vy0VarArr, editTextBoldCursor2), Q instanceof kw1 ? ((kw1) Q).ea() : false ? 200L : 80L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0fcf  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x1014  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x1066  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x109e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x10c2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x10a9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x1072  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0e80  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0aa8  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0d90  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0d9e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0daf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0e4d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0e87 A[LOOP:0: B:66:0x0df4->B:75:0x0e87, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0e97 A[EDGE_INSN: B:76:0x0e97->B:77:0x0e97 BREAK  A[LOOP:0: B:66:0x0df4->B:75:0x0e87], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0f13 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0f24  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0f27  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0f37  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0f99  */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v90 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vy0 l1(final Context context, final boolean z, final long j, final int i, final TL_stars.StarsTransaction starsTransaction, final iwb iwbVar) {
        boolean z2;
        vy0 vy0Var;
        vy0[] vy0VarArr;
        Context context2;
        int i2;
        TL_stars.StarsTransaction starsTransaction2;
        LinearLayout linearLayout;
        String str;
        boolean z3;
        boolean z4;
        long j2;
        iwb iwbVar2;
        TLRPC.Peer peer;
        long j3;
        ws5 ws5Var;
        ws5 c;
        int i3;
        final vy0[] vy0VarArr2;
        int i4;
        String L0;
        TL_stars.StarGift starGift;
        iwb iwbVar3;
        ViewGroup viewGroup;
        vy0[] vy0VarArr3;
        CharSequence charSequence;
        TL_stars.StarsTransaction starsTransaction3;
        Context context3;
        int i5;
        final vy0[] vy0VarArr4;
        urb urbVar;
        urb urbVar2;
        urb urbVar3;
        urb urbVar4;
        urb urbVar5;
        urb urbVar6;
        TL_stars.StarsTransactionPeer starsTransactionPeer;
        boolean z5;
        TL_stars.StarGift starGift2;
        ?? r3;
        e S;
        TLRPC.Chat M0;
        CharSequence charSequence2;
        int i6;
        int i7;
        ws5 ws5Var2;
        ws5 c2;
        TL_stars.StarsTransaction starsTransaction4;
        urb urbVar7;
        vy0[] vy0VarArr5;
        final int i8;
        final vy0[] vy0VarArr6;
        int i9;
        long j4;
        urb urbVar8;
        int i10;
        long j5;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsTransaction starsTransaction5;
        ViewGroup viewGroup2;
        if (starsTransaction == null || context == null) {
            return null;
        }
        TL_stars.StarsAmount starsAmount2 = starsTransaction.amount;
        boolean z6 = starsAmount2 instanceof TL_stars.TL_starsTonAmount;
        int i11 = starsTransaction.flags;
        boolean z7 = (i11 & TLObject.FLAG_13) != 0;
        boolean z8 = ((131072 & i11) == 0 || starsTransaction.paid_message) ? false : true;
        boolean z9 = (z8 || (i11 & 65536) == 0 || starsTransaction.paid_message) ? false : true;
        boolean positive = starsAmount2.positive();
        boolean negative = starsTransaction.amount.negative();
        vy0 vy0Var2 = new vy0(iwbVar, context, false, false);
        vy0Var2.G();
        vy0[] vy0VarArr7 = new vy0[1];
        final LinearLayout j6 = op9.j(context, 1);
        j6.setPadding(0, bm.M((z7 || starsTransaction.gift || (starsTransaction.stargift_resale && (starsTransaction.stargift instanceof TL_stars.TL_starGiftUnique))) ? 0.0f : 20.0f), 0, bm.M(8.0f));
        j6.setClipChildren(false);
        j6.setClipToPadding(false);
        boolean z10 = z8;
        if (starsTransaction.stargift_resale) {
            TL_stars.StarGift starGift3 = starsTransaction.stargift;
            if (starGift3 instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
                om omVar = new om(bm.M(20.0f), null);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(200.0f), new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                z2 = z7;
                Paint paint = new Paint(1);
                Matrix matrix = new Matrix();
                paint.setShader(radialGradient);
                vy0VarArr = vy0VarArr7;
                vy0Var = vy0Var2;
                t6b t6bVar = new t6b(context, matrix, radialGradient, paint, omVar);
                omVar.l(t6bVar);
                omVar.i(stargiftattributepattern.document, false);
                t6bVar.setOrientation(1);
                lf0 lf0Var = new lf0(context);
                f1(lf0Var.getImageReceiver(), starsTransaction.stargift, dv7.p2);
                t6bVar.addView(lf0Var, k1f.t(dv7.p2, dv7.p2, 17, 0, 20, 0, 0));
                if (!TextUtils.isEmpty(tL_starGiftUnique.slug)) {
                    w7f.a(lf0Var);
                    lf0Var.setOnClickListener(new ue((Object) context, i, (Object) tL_starGiftUnique, (byte) 18));
                }
                TextView b = n9f.b(context, 20.0f, 0, true, null);
                b.setTextColor(-1);
                b.setText(tL_starGiftUnique.title);
                t6bVar.addView(b, k1f.t(-2, -2, 17, 0, 1, 0, 0));
                TextView b2 = n9f.b(context, 13.0f, 0, false, null);
                b2.setTextColor(stargiftattributebackdrop.text_color | (-16777216));
                b2.setText(kh6.I(tL_starGiftUnique.num, "Gift2CollectionNumber"));
                t6bVar.addView(b2, k1f.t(-2, -2, 17, 0, 5, 0, 0));
                TextView b3 = n9f.b(context, 18.0f, 0, true, null);
                b3.setTextColor(-1);
                TL_stars.StarsAmount starsAmount3 = starsTransaction.amount;
                b3.setText(W0(starsAmount3, TextUtils.concat(positive ? "+" : "", G0(starsAmount3), " ⭐️")));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b3.getText());
                if (starsTransaction.refund) {
                    D0(spannableStringBuilder, b3, kh6.L0(2131744620));
                } else if (starsTransaction.failed) {
                    D0(spannableStringBuilder, b3, kh6.L0(2131744700));
                } else if (starsTransaction.pending) {
                    D0(spannableStringBuilder, b3, kh6.L0(2131744643));
                }
                b3.setText(spannableStringBuilder);
                t6bVar.addView(b3, k1f.t(-2, -2, 17, 0, 11, 0, 17));
                j6.addView(t6bVar, k1f.o(-1, -2));
                iwbVar2 = iwbVar;
                context2 = context;
                starsTransaction2 = starsTransaction;
                linearLayout = j6;
                str = "";
                z3 = z9;
                vy0VarArr2 = vy0VarArr;
                urb urbVar9 = new urb(context2, iwbVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                    if (starsTransaction2.stargift_upgrade) {
                        if ((starsTransaction2.flags & 256) == 0 || starsTransaction2.msg_id <= 0) {
                            starsTransaction5 = starsTransaction2;
                            viewGroup2 = linearLayout;
                        } else {
                            h61 h61Var = (h61) ((rrb) urbVar9.e(kh6.L0(2131744810), kh6.L0(2131744817)).getChildAt(1)).getChildAt(0);
                            TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
                            tL_inputSavedStarGiftUser.msg_id = starsTransaction2.msg_id;
                            viewGroup2 = linearLayout;
                            Context context4 = context2;
                            starsTransaction5 = starsTransaction;
                            s5b.t(i).J(tL_inputSavedStarGiftUser, new zq2((Object) h61Var, i, (Object) context4, (Object) iwbVar2, (byte) 7));
                        }
                        TL_stars.StarsTransactionPeer starsTransactionPeer2 = starsTransaction5.peer;
                        if (starsTransactionPeer2 instanceof TL_stars.TL_starsTransactionPeer) {
                            long n = gi3.n(((TL_stars.TL_starsTransactionPeer) starsTransactionPeer2).peer);
                            urbVar9.o(kh6.L0(2131744800), i, n, new a6b(vy0VarArr2, n, (byte) 5));
                            iwbVar3 = iwbVar;
                            urbVar2 = urbVar9;
                            i5 = i;
                            vy0VarArr3 = vy0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction5;
                            context3 = context;
                            viewGroup = viewGroup2;
                        } else {
                            i5 = i;
                            iwbVar3 = iwbVar;
                            urbVar6 = urbVar9;
                            vy0VarArr3 = vy0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction5;
                            viewGroup = viewGroup2;
                        }
                    } else {
                        final Context context5 = context2;
                        TL_stars.StarsTransaction starsTransaction6 = starsTransaction2;
                        if (starGift instanceof TL_stars.TL_starGiftUnique) {
                            String str2 = starGift.slug;
                            if (TextUtils.isEmpty(str2)) {
                                i9 = 2131750145;
                            } else {
                                String L02 = kh6.L0(2131750144);
                                StringBuilder sb = new StringBuilder();
                                i9 = 2131750145;
                                sb.append(starsTransaction6.stargift.title);
                                sb.append(" #");
                                sb.append(starsTransaction6.stargift.num);
                                urbVar9.j(L02, sb.toString(), new qz8((Object) context5, i, (Object) str2, (byte) 18));
                            }
                            final long e = njc.h(i).e();
                            long n2 = gi3.n(((TL_stars.TL_starsTransactionPeer) starsTransaction6.peer).peer);
                            if (!starsTransaction6.offer) {
                                if (starsTransaction6.stargift_resale) {
                                    if (negative) {
                                        urbVar9.e(kh6.L0(starsTransaction6.refund ? 2131744812 : 2131744814), kh6.L0(2131744817));
                                    } else {
                                        urbVar9.e(kh6.L0(starsTransaction6.refund ? 2131744814 : 2131744812), kh6.L0(2131744817));
                                        j4 = e;
                                    }
                                } else if (starsTransaction6.stargift_drop_original_details) {
                                    urbVar9.e(kh6.L0(2131744813), kh6.L0(2131744817));
                                    j4 = e;
                                    n2 = j4;
                                } else {
                                    urbVar9.e(kh6.L0(2131744811), kh6.L0(2131744817));
                                }
                                j4 = n2;
                                n2 = e;
                            } else if (negative) {
                                urbVar9.e(kh6.L0(starsTransaction6.refund ? 2131744812 : 2131744816), kh6.L0(2131744817));
                                j4 = n2;
                                n2 = e;
                            } else {
                                urbVar9.e(kh6.L0(starsTransaction6.refund ? 2131744815 : 2131744812), kh6.L0(2131744817));
                                j4 = e;
                            }
                            int i12 = (n2 > e ? 1 : (n2 == e ? 0 : -1));
                            if (i12 != 0) {
                                vy0VarArr4 = vy0VarArr2;
                                final byte b4 = 0;
                                iwbVar3 = iwbVar;
                                urbVar8 = urbVar9;
                                viewGroup = linearLayout;
                                i10 = i12;
                                final long j7 = n2;
                                j5 = e;
                                urbVar8.o(kh6.L0(i9), i, j7, new Runnable() { // from class: f6b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b4;
                                        long j8 = e;
                                        long j9 = j7;
                                        vy0[] vy0VarArr8 = vy0VarArr4;
                                        switch (b5) {
                                            case 0:
                                                vy0VarArr8[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle k = j07.k(j9, "user_id");
                                                    if (j9 == j8) {
                                                        k.putBoolean("my_profile", true);
                                                    }
                                                    k.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(k, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                vy0VarArr8[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle k2 = j07.k(j9, "user_id");
                                                    if (j9 == j8) {
                                                        k2.putBoolean("my_profile", true);
                                                    }
                                                    k2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(k2, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                            } else {
                                iwbVar3 = iwbVar;
                                urbVar8 = urbVar9;
                                viewGroup = linearLayout;
                                vy0VarArr4 = vy0VarArr2;
                                i10 = i12;
                                j5 = e;
                            }
                            if (j4 != j5) {
                                final long j8 = j5;
                                final byte b5 = 1;
                                final long j9 = j4;
                                final vy0[] vy0VarArr8 = vy0VarArr4;
                                urbVar8.o(kh6.L0(2131749876), i, j9, new Runnable() { // from class: f6b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b52 = b5;
                                        long j82 = j8;
                                        long j92 = j9;
                                        vy0[] vy0VarArr82 = vy0VarArr8;
                                        switch (b52) {
                                            case 0:
                                                vy0VarArr82[0].dismiss();
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    Bundle k = j07.k(j92, "user_id");
                                                    if (j92 == j82) {
                                                        k.putBoolean("my_profile", true);
                                                    }
                                                    k.putBoolean("open_gifts", true);
                                                    S2.presentFragment(new ProfileActivity(k, null));
                                                    break;
                                                }
                                                break;
                                            default:
                                                vy0VarArr82[0].dismiss();
                                                e S3 = LaunchActivity.S();
                                                if (S3 != null) {
                                                    Bundle k2 = j07.k(j92, "user_id");
                                                    if (j92 == j82) {
                                                        k2.putBoolean("my_profile", true);
                                                    }
                                                    k2.putBoolean("open_gifts", true);
                                                    S3.presentFragment(new ProfileActivity(k2, null));
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                            }
                            urb urbVar10 = urbVar8;
                            if ((i10 == 0 || starsTransaction6.stargift_resale) && (starsAmount = starsTransaction6.starref_amount) != null && starsTransaction6.starref_commission_permille > 0) {
                                TL_stars.StarsAmount starsAmount4 = starsTransaction6.amount;
                                if ((starsAmount4 instanceof TL_stars.TL_starsTonAmount) && (starsAmount instanceof TL_stars.TL_starsTonAmount)) {
                                    TL_stars.TL_starsTonAmount tL_starsTonAmount = new TL_stars.TL_starsTonAmount();
                                    tL_starsTonAmount.amount = starsTransaction6.amount.amount + starsTransaction6.starref_amount.amount;
                                    wo2[] wo2VarArr = new wo2[1];
                                    urbVar10.e(a1(starsTransaction6.amount, "⭐️ " + ((Object) G0(tL_starsTonAmount)), wo2VarArr), kh6.L0(2131744540));
                                    wo2 wo2Var = wo2VarArr[0];
                                    if (wo2Var != null) {
                                        wo2Var.y = nwb.w0(nwb.Di, iwbVar3);
                                    }
                                } else {
                                    urbVar10.e(b1(starsTransaction6.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(kh6.E(Math.abs(Math.round(starsTransaction6.starref_amount.toDouble() + starsAmount4.toDouble())), ',')), 0.8f, null), kh6.L0(2131744540));
                                }
                            }
                            i5 = i;
                            urbVar5 = urbVar10;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction6;
                            context3 = context5;
                            vy0VarArr3 = vy0VarArr4;
                            urbVar2 = urbVar5;
                        } else {
                            iwbVar3 = iwbVar;
                            viewGroup = linearLayout;
                            final vy0[] vy0VarArr9 = vy0VarArr2;
                            if (starsTransaction6.refund) {
                                i5 = i;
                                urbVar6 = urbVar9;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction6;
                                vy0VarArr3 = vy0VarArr9;
                            } else {
                                long e2 = j == 0 ? njc.h(i).e() : j;
                                final long n3 = gi3.n(starsTransaction6.peer.peer);
                                TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(n3));
                                if (positive) {
                                    if (n3 != e2) {
                                        String L03 = kh6.L0(2131744798);
                                        Runnable z5bVar = new z5b(vy0VarArr9, starsTransaction6, n3, (byte) 4);
                                        String L04 = (X1 == null || bkc.z(X1) || bkc.b(n3)) ? null : kh6.L0(2131750236);
                                        final byte b6 = 0;
                                        i8 = i;
                                        Runnable runnable = new Runnable() { // from class: x5b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b7 = b6;
                                                vy0[] vy0VarArr10 = vy0VarArr9;
                                                switch (b7) {
                                                    case 0:
                                                        vy0 vy0Var3 = vy0VarArr10[0];
                                                        Objects.requireNonNull(vy0Var3);
                                                        new a35(context5, i8, n3, null, new xx9(vy0Var3, (byte) 11)).show();
                                                        break;
                                                    default:
                                                        vy0 vy0Var4 = vy0VarArr10[0];
                                                        Objects.requireNonNull(vy0Var4);
                                                        new a35(context5, i8, n3, null, new xx9(vy0Var4, (byte) 11)).show();
                                                        break;
                                                }
                                            }
                                        };
                                        urbVar7 = urbVar9;
                                        vy0VarArr6 = vy0VarArr9;
                                        urbVar7.n(L03, i8, n3, z5bVar, L04, runnable);
                                    } else {
                                        i8 = i;
                                        urbVar7 = urbVar9;
                                        vy0VarArr6 = vy0VarArr9;
                                    }
                                    final byte b7 = 0;
                                    urbVar7.o(kh6.L0(2131744797), i8, e2, new Runnable() { // from class: y5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            int i13 = i8;
                                            vy0[] vy0VarArr10 = vy0VarArr6;
                                            switch (b8) {
                                                case 0:
                                                    vy0VarArr10[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", njc.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    vy0VarArr10[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", njc.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    vy0VarArr10[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", njc.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    vy0VarArr5 = vy0VarArr6;
                                    starsTransaction4 = starsTransaction;
                                } else {
                                    long j10 = e2;
                                    if (n3 != j10) {
                                        final byte b8 = 1;
                                        urbVar9.o(kh6.L0(2131744798), i, j10, new Runnable() { // from class: y5b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b82 = b8;
                                                int i13 = i;
                                                vy0[] vy0VarArr10 = vy0VarArr9;
                                                switch (b82) {
                                                    case 0:
                                                        vy0VarArr10[0].dismiss();
                                                        e S2 = LaunchActivity.S();
                                                        if (S2 != null) {
                                                            Bundle bundle = new Bundle();
                                                            bundle.putLong("user_id", njc.h(i13).e());
                                                            bundle.putBoolean("my_profile", true);
                                                            bundle.putBoolean("open_gifts", true);
                                                            S2.presentFragment(new ProfileActivity(bundle, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        vy0VarArr10[0].dismiss();
                                                        e S3 = LaunchActivity.S();
                                                        if (S3 != null) {
                                                            Bundle bundle2 = new Bundle();
                                                            bundle2.putLong("user_id", njc.h(i13).e());
                                                            bundle2.putBoolean("my_profile", true);
                                                            bundle2.putBoolean("open_gifts", true);
                                                            S3.presentFragment(new ProfileActivity(bundle2, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vy0VarArr10[0].dismiss();
                                                        e S4 = LaunchActivity.S();
                                                        if (S4 != null) {
                                                            Bundle bundle3 = new Bundle();
                                                            bundle3.putLong("user_id", njc.h(i13).e());
                                                            bundle3.putBoolean("my_profile", true);
                                                            S4.presentFragment(new ProfileActivity(bundle3, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    String L05 = kh6.L0(2131744797);
                                    Runnable z5bVar2 = new z5b(vy0VarArr9, starsTransaction, n3, (byte) 0);
                                    starsTransaction4 = starsTransaction;
                                    String L06 = (X1 == null || bkc.z(X1) || bkc.b(n3)) ? null : kh6.L0(2131750236);
                                    final byte b9 = 1;
                                    Runnable runnable2 = new Runnable() { // from class: x5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b9;
                                            vy0[] vy0VarArr10 = vy0VarArr9;
                                            switch (b72) {
                                                case 0:
                                                    vy0 vy0Var3 = vy0VarArr10[0];
                                                    Objects.requireNonNull(vy0Var3);
                                                    new a35(context, i, n3, null, new xx9(vy0Var3, (byte) 11)).show();
                                                    break;
                                                default:
                                                    vy0 vy0Var4 = vy0VarArr10[0];
                                                    Objects.requireNonNull(vy0Var4);
                                                    new a35(context, i, n3, null, new xx9(vy0Var4, (byte) 11)).show();
                                                    break;
                                            }
                                        }
                                    };
                                    urbVar7 = urbVar9;
                                    vy0VarArr5 = vy0VarArr9;
                                    urbVar7.n(L05, i, n3, z5bVar2, L06, runnable2);
                                }
                                urbVar4 = urbVar7;
                                charSequence = " ";
                                starsTransaction3 = starsTransaction4;
                                vy0VarArr3 = vy0VarArr5;
                                context3 = context;
                                urbVar = urbVar4;
                                i5 = i;
                                urbVar2 = urbVar;
                            }
                        }
                    }
                    context3 = context;
                    urbVar2 = urbVar6;
                } else {
                    TL_stars.StarsTransaction starsTransaction7 = starsTransaction2;
                    iwbVar3 = iwbVar2;
                    viewGroup = linearLayout;
                    TL_stars.StarsTransactionPeer starsTransactionPeer3 = starsTransaction7.peer;
                    if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeer) {
                        final long n4 = gi3.n(starsTransactionPeer3.peer);
                        if (starsTransaction7.paid_message) {
                            urbVar9.o(kh6.L0(positive ? 2131750145 : 2131749876), i, n4, new a6b(vy0VarArr2, n4, (byte) 0));
                            if (starsTransaction7.starref_amount != null && starsTransaction7.starref_commission_permille > 0) {
                                urbVar9.e(b1(starsTransaction7.amount instanceof TL_stars.TL_starsTonAmount, "⭐️ ".concat(kh6.E(Math.abs(Math.round(starsTransaction7.starref_amount.toDouble() + starsTransaction7.amount.toDouble())), ',')), 0.8f, null), kh6.L0(2131744540));
                            }
                            urbVar3 = urbVar9;
                            vy0VarArr3 = vy0VarArr2;
                            charSequence = " ";
                        } else if (z10) {
                            long n5 = gi3.n(starsTransaction7.starref_peer);
                            urbVar9.j(kh6.L0(2131744820), kh6.L0(2131744819), new a6b(vy0VarArr2, j, (byte) 1));
                            urbVar9.o(kh6.L0(2131744823), i, n5, new a6b(vy0VarArr2, n5, (byte) 2));
                            urbVar9.o(kh6.L0(2131744818), i, n4, new a6b(vy0VarArr2, n4, (byte) 3));
                            urb urbVar11 = urbVar9;
                            urbVar11.e(fc.J0(starsTransaction7.starref_commission_permille), kh6.L0(2131744822));
                            i5 = i;
                            vy0VarArr3 = vy0VarArr2;
                            charSequence = " ";
                            starsTransaction3 = starsTransaction7;
                            urbVar6 = urbVar11;
                            context3 = context;
                            urbVar2 = urbVar6;
                        } else {
                            urb urbVar12 = urbVar9;
                            final byte b10 = 2;
                            if (z3) {
                                charSequence = " ";
                                urbVar12.j(kh6.L0(2131744820), kh6.L0(2131744819), new he2(i, context, j, n4, vy0VarArr2, iwbVar3, (byte) 7));
                                urbVar12.o(kh6.L0(2131744821), i, n4, new a6b(vy0VarArr2, n4, (byte) 4));
                                vy0VarArr3 = vy0VarArr2;
                                urbVar3 = urbVar12;
                            } else {
                                charSequence = " ";
                                if (z2) {
                                    urbVar12.o(kh6.L0(2131744798), i, n4, new z5b(vy0VarArr2, starsTransaction7, n4, (byte) 1));
                                    urbVar12.o(kh6.L0(2131744797), i, njc.h(i).e(), new Runnable() { // from class: y5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b10;
                                            int i13 = i;
                                            vy0[] vy0VarArr10 = vy0VarArr2;
                                            switch (b82) {
                                                case 0:
                                                    vy0VarArr10[0].dismiss();
                                                    e S2 = LaunchActivity.S();
                                                    if (S2 != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putLong("user_id", njc.h(i13).e());
                                                        bundle.putBoolean("my_profile", true);
                                                        bundle.putBoolean("open_gifts", true);
                                                        S2.presentFragment(new ProfileActivity(bundle, null));
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    vy0VarArr10[0].dismiss();
                                                    e S3 = LaunchActivity.S();
                                                    if (S3 != null) {
                                                        Bundle bundle2 = new Bundle();
                                                        bundle2.putLong("user_id", njc.h(i13).e());
                                                        bundle2.putBoolean("my_profile", true);
                                                        bundle2.putBoolean("open_gifts", true);
                                                        S3.presentFragment(new ProfileActivity(bundle2, null));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    vy0VarArr10[0].dismiss();
                                                    e S4 = LaunchActivity.S();
                                                    if (S4 != null) {
                                                        Bundle bundle3 = new Bundle();
                                                        bundle3.putLong("user_id", njc.h(i13).e());
                                                        bundle3.putBoolean("my_profile", true);
                                                        S4.presentFragment(new ProfileActivity(bundle3, null));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    vy0[] vy0VarArr10 = vy0VarArr2;
                                    starsTransaction3 = starsTransaction;
                                    urbVar12.j(kh6.L0(2131744796), kh6.L0(2131744795), new z5b(vy0VarArr10, starsTransaction, n4, (byte) 2));
                                    urbVar12.e(J0(starsTransaction3.amount), kh6.L0(2131744799));
                                    context3 = context;
                                    i5 = i;
                                    urbVar2 = urbVar12;
                                    vy0VarArr3 = vy0VarArr10;
                                } else {
                                    final vy0[] vy0VarArr11 = vy0VarArr2;
                                    starsTransaction3 = starsTransaction7;
                                    if (!starsTransaction3.subscription || z) {
                                        vy0VarArr4 = vy0VarArr11;
                                        urb urbVar13 = urbVar12;
                                        if (starsTransaction3.premium_gift) {
                                            final byte b11 = 1;
                                            urbVar13.o(kh6.L0(2131749876), i, n4, new Runnable() { // from class: c6b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b12 = b11;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    vy0[] vy0VarArr12 = vy0VarArr4;
                                                    switch (b12) {
                                                        case 0:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!bkc.C(j11)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(kw1.ga(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, kh6.M0(2131744514, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!bkc.C(j11)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(kw1.ga(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, kh6.M0(2131744514, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!bkc.C(j11)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(kw1.ga(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, kh6.M0(2131744514, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            urbVar13.e(kh6.I(starsTransaction3.premium_gift_months, "Months"), kh6.L0(2131744524));
                                        } else if (!starsTransaction3.posts_search) {
                                            final byte b12 = 2;
                                            vy0VarArr3 = vy0VarArr4;
                                            context3 = context;
                                            urbVar13.o(kh6.L0(2131744523), i, n4, new Runnable() { // from class: c6b
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b122 = b12;
                                                    Context context6 = context;
                                                    long j11 = n4;
                                                    vy0[] vy0VarArr12 = vy0VarArr4;
                                                    switch (b122) {
                                                        case 0:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!bkc.C(j11)) {
                                                                e S2 = LaunchActivity.S();
                                                                if (S2 != null) {
                                                                    S2.presentFragment(kw1.ga(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, kh6.M0(2131744514, null));
                                                                break;
                                                            }
                                                            break;
                                                        case 1:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!bkc.C(j11)) {
                                                                e S3 = LaunchActivity.S();
                                                                if (S3 != null) {
                                                                    S3.presentFragment(kw1.ga(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, kh6.M0(2131744514, null));
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            vy0VarArr12[0].dismiss();
                                                            if (!bkc.C(j11)) {
                                                                e S4 = LaunchActivity.S();
                                                                if (S4 != null) {
                                                                    S4.presentFragment(kw1.ga(j11));
                                                                    break;
                                                                }
                                                            } else {
                                                                v11.u(context6, kh6.M0(2131744514, null));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                            i5 = i;
                                            urbVar2 = urbVar13;
                                        }
                                        context3 = context;
                                        i5 = i;
                                        urbVar5 = urbVar13;
                                        vy0VarArr3 = vy0VarArr4;
                                        urbVar2 = urbVar5;
                                    } else {
                                        final byte b13 = 0;
                                        urbVar12.o(kh6.L0(2131744752), i, n4, new Runnable() { // from class: c6b
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b122 = b13;
                                                Context context6 = context;
                                                long j11 = n4;
                                                vy0[] vy0VarArr12 = vy0VarArr11;
                                                switch (b122) {
                                                    case 0:
                                                        vy0VarArr12[0].dismiss();
                                                        if (!bkc.C(j11)) {
                                                            e S2 = LaunchActivity.S();
                                                            if (S2 != null) {
                                                                S2.presentFragment(kw1.ga(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context6, kh6.M0(2131744514, null));
                                                            break;
                                                        }
                                                        break;
                                                    case 1:
                                                        vy0VarArr12[0].dismiss();
                                                        if (!bkc.C(j11)) {
                                                            e S3 = LaunchActivity.S();
                                                            if (S3 != null) {
                                                                S3.presentFragment(kw1.ga(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context6, kh6.M0(2131744514, null));
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        vy0VarArr12[0].dismiss();
                                                        if (!bkc.C(j11)) {
                                                            e S4 = LaunchActivity.S();
                                                            if (S4 != null) {
                                                                S4.presentFragment(kw1.ga(j11));
                                                                break;
                                                            }
                                                        } else {
                                                            v11.u(context6, kh6.M0(2131744514, null));
                                                            break;
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        context3 = context;
                                        urbVar = urbVar12;
                                        vy0VarArr3 = vy0VarArr11;
                                        i5 = i;
                                        urbVar2 = urbVar;
                                    }
                                }
                            }
                        }
                        starsTransaction3 = starsTransaction7;
                        urbVar4 = urbVar3;
                        context3 = context;
                        urbVar = urbVar4;
                        i5 = i;
                        urbVar2 = urbVar;
                    } else {
                        urb urbVar14 = urbVar9;
                        vy0VarArr3 = vy0VarArr2;
                        charSequence = " ";
                        starsTransaction3 = starsTransaction7;
                        context3 = context;
                        i5 = i;
                        if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerFragment) {
                            if (starsTransaction3.gift) {
                                ic6 ic6Var = new ic6(context3, iwbVar3);
                                ic6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                                ic6Var.setEllipsize(TextUtils.TruncateAt.END);
                                int i13 = nwb.Xc;
                                lxb.X(ic6Var, i13, iwbVar3);
                                lxb.G(ic6Var, i13, iwbVar3);
                                ic6Var.setTextSize(1, 14.0f);
                                ic6Var.setSingleLine(true);
                                ic6Var.setDisablePaddingsOffsetY(true);
                                od0 od0Var = new od0(24.0f, i5, ic6Var);
                                String L07 = kh6.L0(z6 ? 2131744518 : 2131744515);
                                zo2 a = s7b.a(24, "fragment");
                                int M = bm.M(16.0f);
                                int M2 = bm.M(16.0f);
                                a.e = M;
                                a.f = M2;
                                od0Var.b.g0(a);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) L07));
                                spannableStringBuilder2.setSpan(od0Var, 0, 1, 33);
                                spannableStringBuilder2.setSpan(new v6b(vy0VarArr3, context3, z6), 3, spannableStringBuilder2.length(), 33);
                                ic6Var.setText(spannableStringBuilder2);
                                urbVar14.m(ic6Var, kh6.L0(2131744523));
                                urbVar2 = urbVar14;
                            } else {
                                urbVar14.e(kh6.L0(2131750474), kh6.L0(2131744521));
                                urbVar2 = urbVar14;
                            }
                        } else if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerAppStore) {
                            urbVar14.e(kh6.L0(2131754216), kh6.L0(2131744521));
                            urbVar2 = urbVar14;
                        } else if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerPlayMarket) {
                            urbVar14.e(kh6.L0(2131746885), kh6.L0(2131744521));
                            urbVar2 = urbVar14;
                        } else {
                            urbVar2 = urbVar14;
                            if (starsTransactionPeer3 instanceof TL_stars.TL_starsTransactionPeerPremiumBot) {
                                urbVar14.e(kh6.L0(2131744551), kh6.L0(2131744521));
                                urbVar2 = urbVar14;
                            }
                        }
                    }
                }
                starsTransactionPeer = starsTransaction3.peer;
                if ((starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) && (starsTransaction3.flags & 256) != 0) {
                    long n6 = gi3.n(starsTransactionPeer.peer);
                    if (z) {
                        n6 = j;
                    }
                    M0 = xi7.s1(i5).M0(Long.valueOf(-n6));
                    if (M0 != null) {
                        ic6 ic6Var2 = new ic6(context3, iwbVar3);
                        ic6Var2.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                        ic6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        int i14 = nwb.Xc;
                        lxb.X(ic6Var2, i14, iwbVar3);
                        lxb.G(ic6Var2, i14, iwbVar3);
                        ic6Var2.setTextSize(1, 14.0f);
                        ic6Var2.setDisablePaddingsOffsetY(true);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                        if (!starsTransaction3.extended_media.isEmpty()) {
                            ArrayList<TLRPC.MessageMedia> arrayList = starsTransaction3.extended_media;
                            int size = arrayList.size();
                            int i15 = 0;
                            int i16 = 0;
                            while (i16 < size) {
                                TLRPC.MessageMedia messageMedia = arrayList.get(i16);
                                int i17 = i16 + 1;
                                ArrayList<TLRPC.MessageMedia> arrayList2 = arrayList;
                                TLRPC.MessageMedia messageMedia2 = messageMedia;
                                z5 = z6;
                                int i18 = size;
                                et5 et5Var = new et5(24.0f, i5, ic6Var2);
                                if (!(messageMedia2 instanceof TLRPC.TL_messageMediaPhoto)) {
                                    i6 = i15;
                                    i7 = i17;
                                    if (!(messageMedia2 instanceof TLRPC.TL_messageMediaDocument)) {
                                        ws5Var2 = null;
                                        if (ws5Var2 == null) {
                                            et5Var.a(6.0f);
                                            et5Var.b.d0(ws5Var2, "24_24", null, null, null, 0);
                                            SpannableString spannableString = new SpannableString("x");
                                            spannableString.setSpan(et5Var, 0, spannableString.length(), 33);
                                            spannableStringBuilder3.append((CharSequence) spannableString);
                                            charSequence2 = charSequence;
                                            spannableStringBuilder3.append(charSequence2);
                                            i15 = i6 + 1;
                                        } else {
                                            charSequence2 = charSequence;
                                            i15 = i6;
                                        }
                                        if (i15 < 3) {
                                            break;
                                        }
                                        size = i18;
                                        i16 = i7;
                                        charSequence = charSequence2;
                                        z6 = z5;
                                        arrayList = arrayList2;
                                    } else {
                                        c2 = ws5.c(hf4.w(bm.M(24.0f), messageMedia2.document.thumbs, true), messageMedia2.document);
                                    }
                                } else {
                                    i6 = i15;
                                    i7 = i17;
                                    c2 = ws5.i(hf4.w(bm.M(24.0f), messageMedia2.photo.sizes, true), messageMedia2.photo);
                                }
                                ws5Var2 = c2;
                                if (ws5Var2 == null) {
                                }
                                if (i15 < 3) {
                                }
                            }
                        }
                        z5 = z6;
                        charSequence2 = charSequence;
                        spannableStringBuilder3.append(charSequence2);
                        int length = spannableStringBuilder3.length();
                        String K = we2.K(M0, false);
                        if (TextUtils.isEmpty(K)) {
                            spannableStringBuilder3.append((CharSequence) M0.title);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            j07.u(sb2, xi7.s1(i5).P2, "/", K, "/");
                            sb2.append(starsTransaction3.msg_id);
                            spannableStringBuilder3.append((CharSequence) sb2.toString());
                        }
                        z5b z5bVar3 = new z5b(vy0VarArr3, n6, starsTransaction3);
                        spannableStringBuilder3.setSpan(new w6b(z5bVar3), length, spannableStringBuilder3.length(), 33);
                        ic6Var2.setSingleLine(true);
                        ic6Var2.setEllipsize(TextUtils.TruncateAt.END);
                        ic6Var2.setText(spannableStringBuilder3);
                        ic6Var2.setOnClickListener(new lra(z5bVar3, (byte) 8));
                        urbVar2.m(ic6Var2, kh6.L0(starsTransaction3.reaction ? 2131744532 : 2131744533));
                        byte b14 = 25;
                        if (!TextUtils.isEmpty(starsTransaction3.id) && !z2) {
                            String L08 = kh6.L0(2131744538);
                            String str3 = starsTransaction3.id;
                            urbVar2.l(L08, str3, str3.length() <= 25 ? 9 : 10, new fqa((Object) vy0VarArr3, (Object) iwbVar3, (byte) 23));
                        }
                        if (starsTransaction3.floodskip && starsTransaction3.floodskip_number > 0) {
                            urbVar2.e(kh6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), kh6.L0(2131744544));
                        }
                        urbVar2.e(kh6.Z(2131742274, kh6.D0().r0().format(new Date(starsTransaction3.date * 1000)), kh6.D0().o0().format(new Date(starsTransaction3.date * 1000))), kh6.L0(2131744550));
                        starGift2 = starsTransaction3.stargift;
                        if (starGift2 != null) {
                            if (starGift2.limited) {
                                C0(urbVar2, i5, starGift2, iwbVar3);
                            }
                            if (!TextUtils.isEmpty(starsTransaction3.description)) {
                                urbVar2.b(new SpannableStringBuilder(starsTransaction3.description));
                            }
                        }
                        ViewGroup viewGroup3 = viewGroup;
                        viewGroup3.addView(urbVar2, k1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                        if ((starsTransaction3.flags & 32) != 0) {
                            urbVar2.e(kh6.Z(2131742274, kh6.D0().r0().format(new Date(starsTransaction3.transaction_date * 1000)), kh6.D0().o0().format(new Date(starsTransaction3.transaction_date * 1000))), kh6.L0(2131744519));
                        }
                        if (!z5) {
                            ic6 ic6Var3 = new ic6(context3, iwbVar3);
                            lxb.X(ic6Var3, nwb.z6, iwbVar3);
                            lxb.G(ic6Var3, nwb.Xc, iwbVar3);
                            ic6Var3.setTextSize(1, 14.0f);
                            ic6Var3.setText(bm.S2(kh6.L0(2131744516), new ih1(context3, (byte) 16)));
                            ic6Var3.setGravity(17);
                            viewGroup3.addView(ic6Var3, k1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, -2));
                        }
                        l61 l61Var = new l61(context3, iwbVar3);
                        l61Var.f();
                        if ((starsTransaction3.flags & 32) != 0) {
                            r3 = 0;
                            l61Var.h(kh6.L0(2131744512), false);
                        } else {
                            r3 = 0;
                            l61Var.h(kh6.L0(2131747497), false);
                        }
                        viewGroup3.addView(l61Var, k1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                        vy0 vy0Var3 = vy0Var;
                        vy0Var3.N = viewGroup3;
                        vy0VarArr3[r3] = vy0Var3;
                        vy0Var3.R0 = r3;
                        if ((starsTransaction3.flags & 32) != 0) {
                            l61Var.setOnClickListener(new px8(context3, starsTransaction3, b14));
                        } else {
                            l61Var.setOnClickListener(new g5(vy0VarArr3, (byte) 4));
                        }
                        vy0VarArr3[0].G();
                        S = LaunchActivity.S();
                        if (!bm.R1() && !bm.v1(S)) {
                            vy0VarArr3[0].U(S);
                        }
                        vy0VarArr3[0].show();
                        return vy0VarArr3[0];
                    }
                }
                z5 = z6;
                byte b142 = 25;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    String L082 = kh6.L0(2131744538);
                    String str32 = starsTransaction3.id;
                    urbVar2.l(L082, str32, str32.length() <= 25 ? 9 : 10, new fqa((Object) vy0VarArr3, (Object) iwbVar3, (byte) 23));
                }
                if (starsTransaction3.floodskip) {
                    urbVar2.e(kh6.I(starsTransaction3.floodskip_number, "StarsTransactionFloodskipNumber"), kh6.L0(2131744544));
                }
                urbVar2.e(kh6.Z(2131742274, kh6.D0().r0().format(new Date(starsTransaction3.date * 1000)), kh6.D0().o0().format(new Date(starsTransaction3.date * 1000))), kh6.L0(2131744550));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup32 = viewGroup;
                viewGroup32.addView(urbVar2, k1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                l61 l61Var2 = new l61(context3, iwbVar3);
                l61Var2.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup32.addView(l61Var2, k1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                vy0 vy0Var32 = vy0Var;
                vy0Var32.N = viewGroup32;
                vy0VarArr3[r3] = vy0Var32;
                vy0Var32.R0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                vy0VarArr3[0].G();
                S = LaunchActivity.S();
                if (!bm.R1()) {
                    vy0VarArr3[0].U(S);
                }
                vy0VarArr3[0].show();
                return vy0VarArr3[0];
            }
        }
        z2 = z7;
        vy0Var = vy0Var2;
        vy0VarArr = vy0VarArr7;
        final lf0 lf0Var2 = new lf0(context);
        if (starsTransaction.premium_gift) {
            g1(lf0Var2, lf0Var2.getImageReceiver(), starsTransaction.premium_gift_months);
            j6.addView(lf0Var2, k1f.t(dv7.p2, dv7.p2, 17, 0, -8, 0, 10));
        } else if (starsTransaction.posts_search) {
            zo2 a2 = gha.a(100, "search");
            int M3 = bm.M(40.0f);
            int M4 = bm.M(40.0f);
            a2.e = M3;
            a2.f = M4;
            lf0Var2.setImageDrawable(a2);
        } else {
            TL_stars.StarGift starGift4 = starsTransaction.stargift;
            if (starGift4 == null) {
                if (z2 || starsTransaction.gift) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    str = "";
                    z3 = z9;
                    z4 = z;
                    j2 = j;
                    iwbVar2 = iwbVar;
                    if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
                        h1(lf0Var2, lf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    } else {
                        d1(lf0Var2, lf0Var2.getImageReceiver(), starsTransaction2.amount.amount);
                    }
                    linearLayout.addView(lf0Var2, k1f.t(dv7.p2, dv7.p2, 17, 0, -8, 0, 10));
                } else if (starsTransaction.extended_media.isEmpty()) {
                    context2 = context;
                    i2 = i;
                    starsTransaction2 = starsTransaction;
                    linearLayout = j6;
                    z4 = z;
                    j2 = j;
                    iwbVar2 = iwbVar;
                    TL_stars.StarsTransactionPeer starsTransactionPeer4 = starsTransaction2.peer;
                    if (starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeer) {
                        if (starsTransaction2.photo != null) {
                            lf0Var2.setRoundRadius(bm.M(50.0f));
                            z3 = z9;
                            lf0Var2.q(ws5.p(q6d.c(starsTransaction2.photo)), "100_100", null, null);
                            str = "";
                        } else {
                            z3 = z9;
                            lf0Var2.setRoundRadius(bm.M(50.0f));
                            if (z3) {
                                peer = starsTransaction2.starref_peer;
                            } else if (starsTransaction2.subscription && z4) {
                                j3 = j2;
                                zc0 zc0Var = new zc0();
                                str = "";
                                if (j3 < 0) {
                                    TLRPC.User X12 = xi7.s1(i2).X1(Long.valueOf(j3));
                                    zc0Var.n(X12);
                                    lf0Var2.g(X12, zc0Var);
                                } else {
                                    TLRPC.Chat M02 = xi7.s1(i2).M0(Long.valueOf(-j3));
                                    zc0Var.l(M02);
                                    lf0Var2.g(M02, zc0Var);
                                }
                            } else {
                                peer = starsTransaction2.peer.peer;
                            }
                            j3 = gi3.n(peer);
                            zc0 zc0Var2 = new zc0();
                            str = "";
                            if (j3 < 0) {
                            }
                        }
                        linearLayout.addView(lf0Var2, k1f.t(100, 100, 17, 0, 0, 0, 10));
                    } else {
                        str = "";
                        z3 = z9;
                        zo2 a3 = gha.a(100, starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAppStore ? "ios" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPlayMarket ? "android" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerPremiumBot ? "premiumbot" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerFragment ? "fragment" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAds ? "ads" : starsTransactionPeer4 instanceof TL_stars.TL_starsTransactionPeerAPI ? "api" : "?");
                        int M5 = bm.M(40.0f);
                        int M6 = bm.M(40.0f);
                        a3.e = M5;
                        a3.f = M6;
                        lf0Var2.setImageDrawable(a3);
                    }
                } else {
                    lf0Var2.setRoundRadius(bm.M(30.0f));
                    TLRPC.MessageMedia messageMedia3 = starsTransaction.extended_media.get(0);
                    if (messageMedia3 instanceof TLRPC.TL_messageMediaPhoto) {
                        c = ws5.i(hf4.w(bm.M(100.0f), messageMedia3.photo.sizes, true), messageMedia3.photo);
                    } else if (messageMedia3 instanceof TLRPC.TL_messageMediaDocument) {
                        c = ws5.c(hf4.w(bm.M(100.0f), messageMedia3.document.thumbs, true), messageMedia3.document);
                    } else {
                        ws5Var = null;
                        lf0Var2.k(ws5Var, "100_100", null, null, null, 0);
                        j6.addView(lf0Var2, k1f.t(100, 100, 17, 0, 0, 0, 10));
                        context2 = context;
                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: b6b
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                boolean z11 = z;
                                TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                                long n7 = z11 ? j : gi3.n(starsTransaction8.peer.peer);
                                ArrayList arrayList3 = new ArrayList();
                                for (int i19 = 0; i19 < starsTransaction8.extended_media.size(); i19++) {
                                    TLRPC.MessageMedia messageMedia4 = starsTransaction8.extended_media.get(i19);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.id = starsTransaction8.msg_id;
                                    tL_message.dialog_id = n7;
                                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                    tL_message.from_id = tL_peerChannel;
                                    long j11 = -n7;
                                    tL_peerChannel.channel_id = j11;
                                    TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                    tL_message.peer_id = tL_peerChannel2;
                                    tL_peerChannel2.channel_id = j11;
                                    tL_message.date = starsTransaction8.date;
                                    tL_message.flags |= 512;
                                    tL_message.media = messageMedia4;
                                    tL_message.noforwards = true;
                                    arrayList3.add(new pa7(i, tL_message, false, false));
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                PhotoViewer.r0().T1(null, LaunchActivity.Q(), iwbVar);
                                PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new u6b(lf0Var2, j6, n7));
                            }
                        };
                        starsTransaction2 = starsTransaction;
                        z4 = z;
                        iwbVar2 = iwbVar;
                        i2 = i;
                        linearLayout = j6;
                        j2 = j;
                        lf0Var2.setOnClickListener(onClickListener);
                        str = "";
                        z3 = z9;
                    }
                    ws5Var = c;
                    lf0Var2.k(ws5Var, "100_100", null, null, null, 0);
                    j6.addView(lf0Var2, k1f.t(100, 100, 17, 0, 0, 0, 10));
                    context2 = context;
                    View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: b6b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            boolean z11 = z;
                            TL_stars.StarsTransaction starsTransaction8 = starsTransaction;
                            long n7 = z11 ? j : gi3.n(starsTransaction8.peer.peer);
                            ArrayList arrayList3 = new ArrayList();
                            for (int i19 = 0; i19 < starsTransaction8.extended_media.size(); i19++) {
                                TLRPC.MessageMedia messageMedia4 = starsTransaction8.extended_media.get(i19);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.id = starsTransaction8.msg_id;
                                tL_message.dialog_id = n7;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_message.from_id = tL_peerChannel;
                                long j11 = -n7;
                                tL_peerChannel.channel_id = j11;
                                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                                tL_message.peer_id = tL_peerChannel2;
                                tL_peerChannel2.channel_id = j11;
                                tL_message.date = starsTransaction8.date;
                                tL_message.flags |= 512;
                                tL_message.media = messageMedia4;
                                tL_message.noforwards = true;
                                arrayList3.add(new pa7(i, tL_message, false, false));
                            }
                            if (arrayList3.isEmpty()) {
                                return;
                            }
                            PhotoViewer.r0().T1(null, LaunchActivity.Q(), iwbVar);
                            PhotoViewer.r0().n1(arrayList3, 0, n7, 0L, 0L, new u6b(lf0Var2, j6, n7));
                        }
                    };
                    starsTransaction2 = starsTransaction;
                    z4 = z;
                    iwbVar2 = iwbVar;
                    i2 = i;
                    linearLayout = j6;
                    j2 = j;
                    lf0Var2.setOnClickListener(onClickListener2);
                    str = "";
                    z3 = z9;
                }
                TextView textView = new TextView(context2);
                i3 = nwb.j5;
                bh4.w(textView, i3, iwbVar2, 1, 20.0f);
                textView.setGravity(17);
                textView.setText(L0(i2, z4, starsTransaction2));
                TextView m = js8.m(linearLayout, textView, k1f.t(-1, -2, 17, 36, 0, 36, 4), context2);
                m.setTextSize(1, 18.0f);
                m.setTypeface(bm.o());
                m.setGravity(17);
                lxb.X(m, !positive ? nwb.jk : nwb.lk, iwbVar2);
                TL_stars.StarsAmount starsAmount5 = starsTransaction2.amount;
                m.setText(b1(starsAmount5 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, G0(starsAmount5), " ⭐️"), 0.8f, null));
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m.getText());
                if (!starsTransaction2.refund) {
                    D0(spannableStringBuilder4, m, kh6.L0(2131744620));
                } else if (starsTransaction2.failed) {
                    lxb.X(m, nwb.lk, iwbVar2);
                    D0(spannableStringBuilder4, m, kh6.L0(2131744700));
                } else if (starsTransaction2.pending) {
                    lxb.X(m, nwb.nk, iwbVar2);
                    D0(spannableStringBuilder4, m, kh6.L0(2131744643));
                }
                m.setText(spannableStringBuilder4);
                linearLayout.addView(m, k1f.t(-1, -2, 17, 36, 0, 36, 4));
                if (!starsTransaction2.paid_message && starsTransaction2.starref_commission_permille > 0 && positive) {
                    ic6 ic6Var4 = new ic6(context2);
                    lxb.X(ic6Var4, i3, iwbVar2);
                    ic6Var4.setTextSize(1, 14.0f);
                    ic6Var4.setGravity(17);
                    lxb.G(ic6Var4, nwb.Xc, iwbVar2);
                    ic6Var4.setDisablePaddingsOffsetY(true);
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                    spannableStringBuilder5.append((CharSequence) bm.V2(kh6.Z(2131744530, fc.J0(1000 - starsTransaction2.starref_commission_permille))));
                    if (j2 == njc.h(i2).e() || we2.w(2, xi7.s1(i2).M0(Long.valueOf(-j2)))) {
                        spannableStringBuilder5.append((CharSequence) " ");
                        spannableStringBuilder5.append((CharSequence) bm.G2(bm.S2(kh6.L0(2131744529).replace(' ', (char) 160), new in0(j2, i2, (byte) 3)), true));
                    }
                    ic6Var4.setText(spannableStringBuilder5);
                    linearLayout.addView(ic6Var4, k1f.t(-1, -2, 17, 36, 0, 36, 4));
                    vy0VarArr2 = vy0VarArr;
                    urb urbVar92 = new urb(context2, iwbVar2);
                    starGift = starsTransaction2.stargift;
                    if (starGift == null) {
                    }
                    starsTransactionPeer = starsTransaction3.peer;
                    if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    }
                    z5 = z6;
                    byte b1422 = 25;
                    if (!TextUtils.isEmpty(starsTransaction3.id)) {
                    }
                    if (starsTransaction3.floodskip) {
                    }
                    urbVar2.e(kh6.Z(2131742274, kh6.D0().r0().format(new Date(starsTransaction3.date * 1000)), kh6.D0().o0().format(new Date(starsTransaction3.date * 1000))), kh6.L0(2131744550));
                    starGift2 = starsTransaction3.stargift;
                    if (starGift2 != null) {
                    }
                    ViewGroup viewGroup322 = viewGroup;
                    viewGroup322.addView(urbVar2, k1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    if (!z5) {
                    }
                    l61 l61Var22 = new l61(context3, iwbVar3);
                    l61Var22.f();
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    viewGroup322.addView(l61Var22, k1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                    vy0 vy0Var322 = vy0Var;
                    vy0Var322.N = viewGroup322;
                    vy0VarArr3[r3] = vy0Var322;
                    vy0Var322.R0 = r3;
                    if ((starsTransaction3.flags & 32) != 0) {
                    }
                    vy0VarArr3[0].G();
                    S = LaunchActivity.S();
                    if (!bm.R1()) {
                    }
                    vy0VarArr3[0].show();
                    return vy0VarArr3[0];
                }
                if ((starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) && (z2 || starsTransaction2.gift)) {
                    TLRPC.User X13 = starsTransaction2.sent_by == null ? null : xi7.s1(i2).X1(Long.valueOf(gi3.n(starsTransaction2.sent_by)));
                    TLRPC.User X14 = starsTransaction2.sent_by == null ? null : xi7.s1(i2).X1(Long.valueOf(gi3.n(starsTransaction2.received_by)));
                    boolean D = bkc.D(X13);
                    if (D) {
                        lxb.X(m, nwb.G6, iwbVar2);
                        TL_stars.StarsAmount starsAmount6 = starsTransaction2.amount;
                        i4 = 1;
                        m.setText(b1(starsAmount6 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(G0(starsAmount6), " ⭐️"), 0.8f, null));
                    } else {
                        i4 = 1;
                    }
                    ic6 ic6Var5 = new ic6(context2);
                    lxb.X(ic6Var5, i3, iwbVar2);
                    ic6Var5.setTextSize(i4, 16.0f);
                    ic6Var5.setGravity(17);
                    lxb.G(ic6Var5, nwb.Xc, iwbVar2);
                    ic6Var5.setDisablePaddingsOffsetY(i4);
                    if (D) {
                        Object[] objArr = new Object[i4];
                        objArr[0] = bkc.l(X14);
                        L0 = kh6.Z(2131754624, objArr);
                    } else {
                        L0 = kh6.L0(2131754623);
                    }
                    vy0VarArr2 = vy0VarArr;
                    ic6Var5.setText(TextUtils.concat(bm.V2(L0), " ", bm.G2(bm.S2(kh6.L0(2131749363).replace(' ', (char) 160), new e6b(context2, vy0VarArr2)), true)));
                    linearLayout.addView(ic6Var5, k1f.t(-1, -2, 17, 36, 0, 36, 4));
                } else {
                    vy0VarArr2 = vy0VarArr;
                    if (starsTransaction2.description != null && starsTransaction2.extended_media.isEmpty()) {
                        TextView textView2 = new TextView(context2);
                        lxb.X(textView2, i3, iwbVar2);
                        textView2.setTextSize(1, 16.0f);
                        textView2.setGravity(17);
                        textView2.setText(starsTransaction2.description);
                        linearLayout.addView(textView2, k1f.t(-1, -2, 17, 36, 0, 36, 4));
                    }
                }
                urb urbVar922 = new urb(context2, iwbVar2);
                starGift = starsTransaction2.stargift;
                if (starGift == null) {
                }
                starsTransactionPeer = starsTransaction3.peer;
                if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
                    long n62 = gi3.n(starsTransactionPeer.peer);
                    if (z) {
                    }
                    M0 = xi7.s1(i5).M0(Long.valueOf(-n62));
                    if (M0 != null) {
                    }
                }
                z5 = z6;
                byte b14222 = 25;
                if (!TextUtils.isEmpty(starsTransaction3.id)) {
                }
                if (starsTransaction3.floodskip) {
                }
                urbVar2.e(kh6.Z(2131742274, kh6.D0().r0().format(new Date(starsTransaction3.date * 1000)), kh6.D0().o0().format(new Date(starsTransaction3.date * 1000))), kh6.L0(2131744550));
                starGift2 = starsTransaction3.stargift;
                if (starGift2 != null) {
                }
                ViewGroup viewGroup3222 = viewGroup;
                viewGroup3222.addView(urbVar2, k1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
                if ((starsTransaction3.flags & 32) != 0) {
                }
                if (!z5) {
                }
                l61 l61Var222 = new l61(context3, iwbVar3);
                l61Var222.f();
                if ((starsTransaction3.flags & 32) != 0) {
                }
                viewGroup3222.addView(l61Var222, k1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
                vy0 vy0Var3222 = vy0Var;
                vy0Var3222.N = viewGroup3222;
                vy0VarArr3[r3] = vy0Var3222;
                vy0Var3222.R0 = r3;
                if ((starsTransaction3.flags & 32) != 0) {
                }
                vy0VarArr3[0].G();
                S = LaunchActivity.S();
                if (!bm.R1()) {
                }
                vy0VarArr3[0].show();
                return vy0VarArr3[0];
            }
            if (starGift4 instanceof TL_stars.TL_starGiftUnique) {
                lf0Var2.setImageDrawable(new v2b(lf0Var2, starsTransaction.stargift, 94, 0.44f));
                j6.addView(lf0Var2, k1f.t(94, 94, 17, 0, 2, 0, 10));
            } else {
                f1(lf0Var2.getImageReceiver(), starsTransaction.stargift, dv7.p2);
                j6.addView(lf0Var2, k1f.t(dv7.p2, dv7.p2, 17, 0, -8, 0, 10));
            }
        }
        iwbVar2 = iwbVar;
        context2 = context;
        i2 = i;
        starsTransaction2 = starsTransaction;
        linearLayout = j6;
        str = "";
        z3 = z9;
        z4 = z;
        j2 = j;
        TextView textView3 = new TextView(context2);
        i3 = nwb.j5;
        bh4.w(textView3, i3, iwbVar2, 1, 20.0f);
        textView3.setGravity(17);
        textView3.setText(L0(i2, z4, starsTransaction2));
        TextView m2 = js8.m(linearLayout, textView3, k1f.t(-1, -2, 17, 36, 0, 36, 4), context2);
        m2.setTextSize(1, 18.0f);
        m2.setTypeface(bm.o());
        m2.setGravity(17);
        lxb.X(m2, !positive ? nwb.jk : nwb.lk, iwbVar2);
        TL_stars.StarsAmount starsAmount52 = starsTransaction2.amount;
        m2.setText(b1(starsAmount52 instanceof TL_stars.TL_starsTonAmount, TextUtils.concat(positive ? "+" : str, G0(starsAmount52), " ⭐️"), 0.8f, null));
        SpannableStringBuilder spannableStringBuilder42 = new SpannableStringBuilder(m2.getText());
        if (!starsTransaction2.refund) {
        }
        m2.setText(spannableStringBuilder42);
        linearLayout.addView(m2, k1f.t(-1, -2, 17, 36, 0, 36, 4));
        if (!starsTransaction2.paid_message) {
        }
        if (starsTransaction2.amount instanceof TL_stars.TL_starsTonAmount) {
        }
        vy0VarArr2 = vy0VarArr;
        if (starsTransaction2.description != null) {
            TextView textView22 = new TextView(context2);
            lxb.X(textView22, i3, iwbVar2);
            textView22.setTextSize(1, 16.0f);
            textView22.setGravity(17);
            textView22.setText(starsTransaction2.description);
            linearLayout.addView(textView22, k1f.t(-1, -2, 17, 36, 0, 36, 4));
        }
        urb urbVar9222 = new urb(context2, iwbVar2);
        starGift = starsTransaction2.stargift;
        if (starGift == null) {
        }
        starsTransactionPeer = starsTransaction3.peer;
        if (starsTransactionPeer instanceof TL_stars.TL_starsTransactionPeer) {
        }
        z5 = z6;
        byte b142222 = 25;
        if (!TextUtils.isEmpty(starsTransaction3.id)) {
        }
        if (starsTransaction3.floodskip) {
        }
        urbVar2.e(kh6.Z(2131742274, kh6.D0().r0().format(new Date(starsTransaction3.date * 1000)), kh6.D0().o0().format(new Date(starsTransaction3.date * 1000))), kh6.L0(2131744550));
        starGift2 = starsTransaction3.stargift;
        if (starGift2 != null) {
        }
        ViewGroup viewGroup32222 = viewGroup;
        viewGroup32222.addView(urbVar2, k1f.k(16.0f, 17.0f, 16.0f, 0.0f, -1, -2));
        if ((starsTransaction3.flags & 32) != 0) {
        }
        if (!z5) {
        }
        l61 l61Var2222 = new l61(context3, iwbVar3);
        l61Var2222.f();
        if ((starsTransaction3.flags & 32) != 0) {
        }
        viewGroup32222.addView(l61Var2222, k1f.k(16.0f, 15.0f, 16.0f, 0.0f, -1, 48));
        vy0 vy0Var32222 = vy0Var;
        vy0Var32222.N = viewGroup32222;
        vy0VarArr3[r3] = vy0Var32222;
        vy0Var32222.R0 = r3;
        if ((starsTransaction3.flags & 32) != 0) {
        }
        vy0VarArr3[0].G();
        S = LaunchActivity.S();
        if (!bm.R1()) {
        }
        vy0VarArr3[0].show();
        return vy0VarArr3[0];
    }

    public static void m1(Activity activity, int i, int i2, TLRPC.TL_messageActionPaymentRefunded tL_messageActionPaymentRefunded, iwb iwbVar) {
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
        l1(activity, false, 0L, i, starsTransaction, iwbVar);
    }

    public static void n1(Context context, int i, TLRPC.TL_payments_paymentReceiptStars tL_payments_paymentReceiptStars, iwb iwbVar) {
        TL_stars.StarsTransaction starsTransaction = new TL_stars.StarsTransaction();
        starsTransaction.title = tL_payments_paymentReceiptStars.title;
        starsTransaction.description = tL_payments_paymentReceiptStars.description;
        starsTransaction.photo = tL_payments_paymentReceiptStars.photo;
        TL_stars.TL_starsTransactionPeer tL_starsTransactionPeer = new TL_stars.TL_starsTransactionPeer();
        starsTransaction.peer = tL_starsTransactionPeer;
        tL_starsTransactionPeer.peer = xi7.s1(i).y1(tL_payments_paymentReceiptStars.bot_id);
        starsTransaction.date = tL_payments_paymentReceiptStars.date;
        starsTransaction.amount = TL_stars.StarsAmount.ofStars(-tL_payments_paymentReceiptStars.total_amount);
        starsTransaction.id = tL_payments_paymentReceiptStars.transaction_id;
        l1(context, false, 0L, i, starsTransaction, iwbVar);
    }

    public static CharSequence t1(CharSequence charSequence, boolean z) {
        imc c;
        if (z && (charSequence instanceof Spanned)) {
            for (wo2 wo2Var : (wo2[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), wo2.class)) {
                Drawable drawable = wo2Var.c;
                if (drawable != null && !(drawable instanceof imc) && (c = imc.c(a.b.getResources(), R.drawable.mini_gram_72_white, null)) != null) {
                    c.setBounds(wo2Var.c.getBounds());
                    wo2Var.c = c;
                    wo2Var.d = false;
                }
            }
        }
        return charSequence;
    }

    public final void E0() {
        r1();
        hf9 hf9Var = this.c;
        if (hf9Var == null || this.V == null || hf9Var.getLayoutParams() == null) {
            return;
        }
        int y = k10.y(48.0f, this.c0, -bm.M(8.0f));
        int y2 = k10.y(48.0f, this.d0, -bm.M(8.0f));
        bm.y3(this.c, 0, y, 0, y2);
        hf9 hf9Var2 = this.c;
        int i = -y;
        hf9Var2.setPadding(hf9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void F0(ArrayList arrayList, bic bicVar) {
        hf9 hf9Var;
        o1("FILL_BEFORE");
        cta ctaVar = this.V;
        boolean z = ctaVar != null && ctaVar.f0;
        this.b0 = -1;
        if (getParentActivity() == null) {
            return;
        }
        s5b v = s5b.v(this.currentAccount, false);
        wb wbVar = (wb) super.o0(getParentActivity());
        sgc sgcVar = new sgc(-2);
        sgcVar.c = wbVar;
        arrayList.add(sgcVar);
        arrayList.add(sgc.k(this.j0));
        l61 l61Var = this.s0;
        if (l61Var != null) {
            l61Var.setVisibility(getMessagesController().n4.H2.f ? 0 : 8);
        }
        arrayList.add(sgc.D(null));
        if (getMessagesController().n4.N2.f) {
            arrayList.add(bc.i(-4, getThemedColor(nwb.jk), eb2.b0(kh6.M0(2131743354, null)), kh6.M0(2131743355, null)));
            arrayList.add(sgc.D(null));
        }
        if (v.e && !v.v.isEmpty()) {
            arrayList.add(sgc.v(kh6.M0(2131744793, null)));
            for (int i = 0; i < v.v.size(); i++) {
                TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) v.v.get(i);
                int i2 = p7b.b;
                sgc L = sgc.L(p7b.class);
                L.H = starsSubscription;
                arrayList.add(L);
            }
            if (v.x) {
                arrayList.add(sgc.q(arrayList.size(), 33));
            } else if (!v.y) {
                sgc c = sgc.c(-3, R.drawable.arrow_more, kh6.M0(2131744792, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(sgc.D(null));
        }
        boolean K = v.K(0);
        this.t0 = K;
        if (K) {
            this.b0 = arrayList.size();
            arrayList.add(sgc.n(this.W, -2));
            if (z && (hf9Var = this.c) != null) {
                hf9Var.removeCallbacks(this.g0);
                this.c.post(this.g0);
            }
        } else {
            arrayList.add(sgc.m(this.h0));
        }
        o1("FILL_AFTER");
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
    public final void M0(int i) {
        sgc G;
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
        final x6b x6bVar;
        final vy0[] vy0VarArr;
        final int i5;
        ?? r5;
        e S;
        zb zbVar = this.v0;
        if (zbVar == null || (G = zbVar.G(i)) == null) {
            return;
        }
        int i6 = G.d;
        if (i6 == -1) {
            this.v0.O(true);
            return;
        }
        if (i6 == -2) {
            s5b.v(this.currentAccount, false).r();
            d25.a1(true, yk0.a(this.currentAccount).b());
            return;
        }
        if (i6 == -3) {
            s5b.v(this.currentAccount, false).V();
            this.v0.O(true);
            return;
        }
        if (i6 == -4) {
            if (xi7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new yh1(getUserConfig().e()));
                return;
            }
        }
        if (G.I(j7b.class)) {
            if (G.H instanceof TL_stars.TL_starsTopupOption) {
                s5b.v(this.currentAccount, false).d(getParentActivity(), (TL_stars.TL_starsTopupOption) G.H, new lg7(this, G, (byte) 13), null);
                return;
            }
            return;
        }
        if (G.I(p7b.class) && (G.H instanceof TL_stars.StarsSubscription)) {
            Activity parentActivity = getParentActivity();
            int i7 = this.currentAccount;
            final TL_stars.StarsSubscription starsSubscription = (TL_stars.StarsSubscription) G.H;
            iwb resourceProvider = getResourceProvider();
            if (starsSubscription == null || parentActivity == null) {
                return;
            }
            vy0 i8 = js8.i(parentActivity, false, 1, resourceProvider);
            vy0[] vy0VarArr2 = new vy0[1];
            LinearLayout l = lu2.l(parentActivity, 1);
            l.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(4.0f));
            l.setClipChildren(false);
            l.setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(parentActivity);
            l.addView(frameLayout, k1f.t(-1, -2, 7, 0, 0, 0, 10));
            boolean[] zArr3 = new boolean[1];
            x6b x6bVar2 = new x6b(zArr3, vy0VarArr2);
            dv7.f(i7).a(x6bVar2, dv7.D3);
            long n = gi3.n(starsSubscription.peer);
            lf0 lf0Var = new lf0(parentActivity);
            int i9 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            String str4 = "";
            if (i9 >= 0) {
                TLRPC.User X1 = xi7.s1(i7).X1(Long.valueOf(n));
                String r = bkc.r(X1);
                boolean v = bkc.v(X1);
                z = !v;
                str = r;
                zArr = zArr3;
                z2 = v;
                i2 = i9;
                chat = X1;
            } else {
                i2 = i9;
                zArr = zArr3;
                TLRPC.Chat M0 = xi7.s1(i7).M0(Long.valueOf(-n));
                str = M0 == null ? "" : M0.title;
                z = false;
                z2 = false;
                chat = M0;
            }
            TLRPC.Chat chat3 = chat;
            if (starsSubscription.photo != null) {
                lf0Var.setRoundRadius(bm.M(21.0f));
                zArr2 = zArr;
                lf0Var.q(ws5.p(q6d.c(starsSubscription.photo)), "100_100", null, null);
            } else {
                zArr2 = zArr;
                lf0Var.setRoundRadius(bm.M(50.0f));
                zc0 zc0Var = new zc0((iwb) null);
                if (i2 < 0) {
                    chat2 = chat3;
                    str2 = str;
                    TLRPC.Chat M02 = xi7.s1(i7).M0(Long.valueOf(-n));
                    zc0Var.p(M02);
                    lf0Var.g(M02, zc0Var);
                    frameLayout.addView(lf0Var, k1f.e(100, 100, 17));
                    Drawable drawable = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
                    lxb.x(frameLayout, drawable, nwb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
                    Drawable drawable2 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
                    if (starsSubscription.photo == null) {
                        ImageView imageView = new ImageView(parentActivity);
                        imageView.setImageDrawable(drawable);
                        frameLayout.addView(imageView, k1f.e(28, 28, 17));
                        imageView.setTranslationX(bm.M(34.0f));
                        imageView.setTranslationY(bm.M(35.0f));
                        imageView.setScaleX(1.1f);
                        imageView.setScaleY(1.1f);
                        ImageView imageView2 = new ImageView(parentActivity);
                        imageView2.setImageDrawable(drawable2);
                        frameLayout.addView(imageView2, k1f.e(28, 28, 17));
                        imageView2.setTranslationX(bm.M(34.0f));
                        imageView2.setTranslationY(bm.M(35.0f));
                    }
                    TextView textView = new TextView(parentActivity);
                    bh4.w(textView, nwb.j5, resourceProvider, 1, 20.0f);
                    textView.setGravity(17);
                    if (TextUtils.isEmpty(starsSubscription.title)) {
                        textView.setText(starsSubscription.title);
                    } else {
                        textView.setText(kh6.M0(2131744561, null));
                    }
                    l.addView(textView, k1f.t(-1, -2, 17, 20, 0, 20, 4));
                    TextView textView2 = new TextView(parentActivity);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    lxb.X(textView2, nwb.B6, resourceProvider);
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = starsSubscription.pricing;
                    i3 = tL_starsSubscriptionPricing.period;
                    if (i3 != 2592000) {
                        textView2.setText(b1(false, kh6.a0(null, null, 2131744573, Long.valueOf(tL_starsSubscriptionPricing.amount)), 0.8f, null));
                    } else {
                        textView2.setText(b1(false, kh6.a0(null, null, 2131744573, Long.valueOf(tL_starsSubscriptionPricing.amount), i3 == 300 ? "5min" : "min"), 0.8f, null));
                    }
                    l.addView(textView2, k1f.t(-1, -2, 17, 20, 0, 20, 4));
                    urb urbVar = new urb(parentActivity, resourceProvider);
                    ic6 ic6Var = new ic6(parentActivity, resourceProvider);
                    ic6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                    ic6Var.setEllipsize(TextUtils.TruncateAt.END);
                    int i10 = nwb.Xc;
                    lxb.X(ic6Var, i10, resourceProvider);
                    lxb.G(ic6Var, i10, resourceProvider);
                    ic6Var.setTextSize(1, 14.0f);
                    ic6Var.setSingleLine(true);
                    ic6Var.setDisablePaddingsOffsetY(true);
                    od0 od0Var = new od0(24.0f, i7, ic6Var);
                    if (i2 < 0) {
                        TLRPC.User X12 = xi7.s1(i7).X1(Long.valueOf(n));
                        z3 = X12 == null || bkc.z(X12);
                        str4 = bkc.r(X12);
                        od0Var.e(X12);
                        activity = parentActivity;
                    } else {
                        activity = parentActivity;
                        TLRPC.Chat M03 = xi7.s1(i7).M0(Long.valueOf(-n));
                        if (M03 == null) {
                            z3 = true;
                        } else {
                            str4 = M03.title;
                            z3 = false;
                        }
                        od0Var.b(M03);
                    }
                    String str5 = str4;
                    final TLRPC.Chat chat4 = chat2;
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str5));
                    spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
                    spannableStringBuilder.setSpan(new y6b(vy0VarArr2, n), 3, spannableStringBuilder.length(), 33);
                    ic6Var.setText(spannableStringBuilder);
                    if (!z3) {
                        urbVar.m(ic6Var, kh6.M0(i2 < 0 ? 2131744585 : z ? 2131744595 : 2131744600, null));
                    }
                    if (i2 >= 0 || TextUtils.isEmpty(starsSubscription.title)) {
                        str3 = null;
                    } else {
                        str3 = null;
                        urbVar.g(kh6.M0(z ? 2131744593 : 2131744598, null), starsSubscription.title, null, null);
                    }
                    urbVar.g(kh6.M0(2131744566, str3), kh6.a0(null, null, 2131742274, kh6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), kh6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
                    currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                    if (!starsSubscription.canceled || starsSubscription.bot_canceled) {
                        j = n;
                        i4 = 2131744559;
                    } else {
                        j = n;
                        i4 = currentTime > ((long) starsSubscription.until_date) ? 2131744560 : 2131744558;
                    }
                    urbVar.g(kh6.M0(i4, null), kh6.a0(null, null, 2131742274, kh6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), kh6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
                    l.addView(urbVar, k1f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
                    Activity activity2 = activity;
                    ic6 ic6Var2 = new ic6(activity2, resourceProvider);
                    int i11 = nwb.z6;
                    lxb.X(ic6Var2, i11, resourceProvider);
                    lxb.G(ic6Var2, i10, resourceProvider);
                    ic6Var2.setTextSize(1, 14.0f);
                    ic6Var2.setText(bm.Q2(kh6.M0(2131744516, null), -1, 0, new o9(activity2, (byte) 5), null));
                    ic6Var2.setGravity(17);
                    l.addView(ic6Var2, k1f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
                    if (currentTime < starsSubscription.until_date) {
                        x6bVar = x6bVar2;
                        vy0VarArr = vy0VarArr2;
                        i5 = i7;
                        ic6 ic6Var3 = new ic6(activity2, resourceProvider);
                        lxb.X(ic6Var3, i11, resourceProvider);
                        lxb.G(ic6Var3, i10, resourceProvider);
                        ic6Var3.setTextSize(1, 14.0f);
                        ic6Var3.setText(kh6.a0(null, null, 2131744575, kh6.u(starsSubscription.until_date, false)));
                        ic6Var3.setSingleLine(false);
                        ic6Var3.setMaxLines(4);
                        ic6Var3.setGravity(17);
                        l.addView(ic6Var3, k1f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                            l61 l61Var = new l61(resourceProvider, activity2, true);
                            l61Var.setRoundRadius(24);
                            r5 = 0;
                            l61Var.i(kh6.M0(2131744601, null), false, true);
                            l.addView(l61Var, k1f.o(-1, 48));
                            l61Var.setOnClickListener(new u83(l61Var, starsSubscription, i5, vy0VarArr, resourceProvider, zArr2, activity2));
                            i8.N = l;
                            vy0VarArr[r5] = i8;
                            i8.R0 = r5;
                            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: m6b
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    dv7.f(i5).n(x6bVar, dv7.D3);
                                }
                            });
                            vy0VarArr[r5].G();
                            S = LaunchActivity.S();
                            if (!bm.R1() && !bm.v1(S)) {
                                vy0VarArr[r5].U(S);
                            }
                            vy0VarArr[r5].show();
                        }
                    } else if (starsSubscription.can_refulfill) {
                        ic6 ic6Var4 = new ic6(activity2, resourceProvider);
                        lxb.X(ic6Var4, i11, resourceProvider);
                        lxb.G(ic6Var4, i10, resourceProvider);
                        ic6Var4.setTextSize(1, 14.0f);
                        ic6Var4.setText(kh6.a0(null, null, z2 ? 2131744596 : 2131744571, kh6.u(starsSubscription.until_date, false)));
                        ic6Var4.setSingleLine(false);
                        ic6Var4.setMaxLines(4);
                        ic6Var4.setGravity(17);
                        l.addView(ic6Var4, k1f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        l61 l61Var2 = new l61(resourceProvider, activity2, true);
                        l61Var2.i(kh6.M0(z2 ? 2131744597 : 2131744572, null), false, true);
                        l.addView(l61Var2, k1f.o(-1, 48));
                        x6bVar = x6bVar2;
                        vy0VarArr = vy0VarArr2;
                        k6b k6bVar = new k6b(l61Var2, i7, starsSubscription, vy0VarArr, j, activity2, resourceProvider, z, str2);
                        i5 = i7;
                        l61Var2.setOnClickListener(k6bVar);
                    } else {
                        x6bVar = x6bVar2;
                        vy0VarArr = vy0VarArr2;
                        i5 = i7;
                        if (starsSubscription.bot_canceled) {
                            ic6 ic6Var5 = new ic6(activity2, resourceProvider);
                            lxb.X(ic6Var5, nwb.lk, resourceProvider);
                            lxb.G(ic6Var5, i10, resourceProvider);
                            ic6Var5.setTextSize(1, 14.0f);
                            ic6Var5.setText(kh6.M0(z ? 2131744594 : 2131744599, null));
                            ic6Var5.setSingleLine(false);
                            ic6Var5.setMaxLines(4);
                            ic6Var5.setGravity(17);
                            l.addView(ic6Var5, k1f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                        } else if (starsSubscription.canceled) {
                            ic6 ic6Var6 = new ic6(activity2, resourceProvider);
                            lxb.X(ic6Var6, nwb.lk, resourceProvider);
                            lxb.G(ic6Var6, i10, resourceProvider);
                            ic6Var6.setTextSize(1, 14.0f);
                            ic6Var6.setText(kh6.M0(2131744588, null));
                            ic6Var6.setSingleLine(false);
                            ic6Var6.setMaxLines(4);
                            ic6Var6.setGravity(17);
                            l.addView(ic6Var6, k1f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            if (starsSubscription.chat_invite_hash != null || starsSubscription.invoice_slug != null) {
                                l61 l61Var3 = new l61(resourceProvider, activity2, true);
                                l61Var3.i(kh6.M0(2131744570, null), false, true);
                                l.addView(l61Var3, k1f.o(-1, 48));
                                l61Var3.setOnClickListener(new ve(l61Var3, starsSubscription, i5, vy0VarArr, chat4, str2));
                            }
                        } else {
                            ic6 ic6Var7 = new ic6(activity2, resourceProvider);
                            lxb.X(ic6Var7, i11, resourceProvider);
                            lxb.G(ic6Var7, i10, resourceProvider);
                            ic6Var7.setTextSize(1, 14.0f);
                            ic6Var7.setText(kh6.a0(null, null, 2131744591, kh6.u(starsSubscription.until_date, false)));
                            ic6Var7.setSingleLine(false);
                            ic6Var7.setMaxLines(4);
                            ic6Var7.setGravity(17);
                            l.addView(ic6Var7, k1f.k(26.0f, 7.0f, 26.0f, 15.0f, -1, -2));
                            final l61 l61Var4 = new l61(resourceProvider, activity2, false);
                            l61Var4.i(kh6.M0(2131744592, null), false, true);
                            l61Var4.setTextColorKey(nwb.lk);
                            l.addView(l61Var4, k1f.o(-1, 48));
                            l61Var4.setOnClickListener(new View.OnClickListener() { // from class: l6b
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final l61 l61Var5 = l61Var4;
                                    if (l61Var5.R) {
                                        return;
                                    }
                                    l61Var5.setLoading(true);
                                    TL_stars.TL_changeStarsSubscription tL_changeStarsSubscription = new TL_stars.TL_changeStarsSubscription();
                                    tL_changeStarsSubscription.canceled = Boolean.TRUE;
                                    tL_changeStarsSubscription.peer = new TLRPC.TL_inputPeerSelf();
                                    final TL_stars.StarsSubscription starsSubscription2 = starsSubscription;
                                    tL_changeStarsSubscription.subscription_id = starsSubscription2.id;
                                    final int i12 = i5;
                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i12);
                                    final TLObject tLObject = chat4;
                                    final boolean z4 = z;
                                    final boolean z5 = z2;
                                    final vy0[] vy0VarArr3 = vy0VarArr;
                                    connectionsManager.sendRequest(tL_changeStarsSubscription, new RequestDelegate() { // from class: q6b
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                                            bm.f3(new rw9(i12, l61Var5, tLObject, starsSubscription2, z4, z5, vy0VarArr3));
                                        }
                                    });
                                }
                            });
                        }
                    }
                    r5 = 0;
                    i8.N = l;
                    vy0VarArr[r5] = i8;
                    i8.R0 = r5;
                    i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: m6b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            dv7.f(i5).n(x6bVar, dv7.D3);
                        }
                    });
                    vy0VarArr[r5].G();
                    S = LaunchActivity.S();
                    if (!bm.R1()) {
                        vy0VarArr[r5].U(S);
                    }
                    vy0VarArr[r5].show();
                }
                TLRPC.User X13 = xi7.s1(i7).X1(Long.valueOf(n));
                zc0Var.q(X13);
                lf0Var.g(X13, zc0Var);
            }
            chat2 = chat3;
            str2 = str;
            frameLayout.addView(lf0Var, k1f.e(100, 100, 17));
            Drawable drawable3 = parentActivity.getResources().getDrawable(R.drawable.star_small_outline);
            lxb.x(frameLayout, drawable3, nwb.h5, resourceProvider, PorterDuff.Mode.SRC_IN);
            Drawable drawable22 = parentActivity.getResources().getDrawable(R.drawable.star_small_inner);
            if (starsSubscription.photo == null) {
            }
            TextView textView3 = new TextView(parentActivity);
            bh4.w(textView3, nwb.j5, resourceProvider, 1, 20.0f);
            textView3.setGravity(17);
            if (TextUtils.isEmpty(starsSubscription.title)) {
            }
            l.addView(textView3, k1f.t(-1, -2, 17, 20, 0, 20, 4));
            TextView textView22 = new TextView(parentActivity);
            textView22.setTextSize(1, 14.0f);
            textView22.setGravity(17);
            lxb.X(textView22, nwb.B6, resourceProvider);
            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = starsSubscription.pricing;
            i3 = tL_starsSubscriptionPricing2.period;
            if (i3 != 2592000) {
            }
            l.addView(textView22, k1f.t(-1, -2, 17, 20, 0, 20, 4));
            urb urbVar2 = new urb(parentActivity, resourceProvider);
            ic6 ic6Var8 = new ic6(parentActivity, resourceProvider);
            ic6Var8.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
            ic6Var8.setEllipsize(TextUtils.TruncateAt.END);
            int i102 = nwb.Xc;
            lxb.X(ic6Var8, i102, resourceProvider);
            lxb.G(ic6Var8, i102, resourceProvider);
            ic6Var8.setTextSize(1, 14.0f);
            ic6Var8.setSingleLine(true);
            ic6Var8.setDisablePaddingsOffsetY(true);
            od0 od0Var2 = new od0(24.0f, i7, ic6Var8);
            if (i2 < 0) {
            }
            String str52 = str4;
            final TLObject chat42 = chat2;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  " + ((Object) str52));
            spannableStringBuilder2.setSpan(od0Var2, 0, 1, 33);
            spannableStringBuilder2.setSpan(new y6b(vy0VarArr2, n), 3, spannableStringBuilder2.length(), 33);
            ic6Var8.setText(spannableStringBuilder2);
            if (!z3) {
            }
            if (i2 >= 0) {
            }
            str3 = null;
            urbVar2.g(kh6.M0(2131744566, str3), kh6.a0(null, null, 2131742274, kh6.D0().r0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000)), kh6.D0().o0().format(new Date((starsSubscription.until_date - starsSubscription.pricing.period) * 1000))), null, null);
            currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
            if (starsSubscription.canceled) {
            }
            j = n;
            i4 = 2131744559;
            urbVar2.g(kh6.M0(i4, null), kh6.a0(null, null, 2131742274, kh6.D0().r0().format(new Date(starsSubscription.until_date * 1000)), kh6.D0().o0().format(new Date(starsSubscription.until_date * 1000))), null, null);
            l.addView(urbVar2, k1f.k(0.0f, 17.0f, 0.0f, 0.0f, -1, -2));
            Activity activity22 = activity;
            ic6 ic6Var22 = new ic6(activity22, resourceProvider);
            int i112 = nwb.z6;
            lxb.X(ic6Var22, i112, resourceProvider);
            lxb.G(ic6Var22, i102, resourceProvider);
            ic6Var22.setTextSize(1, 14.0f);
            ic6Var22.setText(bm.Q2(kh6.M0(2131744516, null), -1, 0, new o9(activity22, (byte) 5), null));
            ic6Var22.setGravity(17);
            l.addView(ic6Var22, k1f.k(14.0f, 15.0f, 14.0f, 7.0f, -1, -2));
            if (currentTime < starsSubscription.until_date) {
            }
            r5 = 0;
            i8.N = l;
            vy0VarArr[r5] = i8;
            i8.R0 = r5;
            i8.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: m6b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    dv7.f(i5).n(x6bVar, dv7.D3);
                }
            });
            vy0VarArr[r5].G();
            S = LaunchActivity.S();
            if (!bm.R1()) {
            }
            vy0VarArr[r5].show();
        }
    }

    public final /* synthetic */ void N0(Context context) {
        if (xi7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new o7b(context, this.resourceProvider).show();
        }
    }

    public final /* synthetic */ void O0(Context context) {
        new o7b(context, this.resourceProvider).show();
    }

    public final void P0() {
        s5b.v(this.currentAccount, false).r();
        d25.a1(true, yk0.a(this.currentAccount).b());
    }

    public final void Q0(sgc sgcVar, Boolean bool, String str) {
        if (getParentActivity() != null) {
            if (bool.booleanValue()) {
                m41.b0(this).I(R.raw.stars_topup, kh6.M0(2131744749, null), bm.V2(kh6.G((int) sgcVar.C, "StarsAcquiredInfo", new Object[0]))).j();
                this.i0.c(true);
                s5b.v(this.currentAccount, false).Q(true);
            } else if (str != null) {
                m41.b0(this).Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, str)).j();
            }
        }
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final View createView(final Context context) {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        final byte b = 0;
        this.H = false;
        this.F = bm.M(238.0f);
        cta ctaVar = new cta(context);
        this.V = ctaVar;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        ctaVar.setDebugLoggingEnabled(true);
        this.V.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            jq5 jq5Var = this.parentLayout;
            this.c0 = (jq5Var == null || !((ActionBarLayout) jq5Var).T0) ? bm.m : 0;
            this.d0 = bm.n;
        }
        byte b2 = 12;
        this.V.setGeometry(new sm9(this, b2));
        this.V.A(-k10.y(48.0f, this.c0, -bm.M(8.0f)), -k10.y(48.0f, this.d0, -bm.M(8.0f)));
        cta ctaVar2 = this.V;
        ctaVar2.getClass();
        byte b3 = 9;
        this.W = new uy8(b3, context, ctaVar2);
        this.U = new x7b(context, this.currentAccount, false, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new uy8((byte) 10, context, this);
        super.createView(context);
        o65 o65Var = this.s;
        getBaseSimpleGlass().j(o65Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new mh0(this, new s6b(o65Var, b), b3);
        View view = this.U.d;
        View view2 = new View(getParentActivity());
        this.X = view2;
        view2.setAlpha(0.0f);
        cta ctaVar3 = this.V;
        ctaVar3.addView(this.X, ctaVar3.indexOfChild(view), k1f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        w5b w5bVar = new w5b(this, b);
        t63 t63Var = t63.h;
        nn0 nn0Var = new nn0(0, w5bVar, t63Var, 380L, false);
        this.Y = nn0Var;
        this.Z = new nn0(1, new w5b(this, c3 == true ? 1 : 0), t63Var, 380L, false);
        this.a0 = new nn0(2, new w5b(this, (byte) 2), t63Var, 380L, false);
        nn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new c7b(this, b));
        r1();
        qm0 c4 = getBaseSimpleGlass().c.c(view, null, false);
        c4.q(v2e.l(this.resourceProvider));
        c4.r(bm.M(9.66f));
        c4.s(bm.M(18.0f));
        view.setBackground(c4);
        jq5 jq5Var2 = this.parentLayout;
        if (jq5Var2 != null && ((ActionBarLayout) jq5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        tw4 tw4Var = new tw4(context, 1, 2);
        this.T = tw4Var;
        jw4 jw4Var = tw4Var.b;
        jw4Var.z = nwb.Uk;
        jw4Var.A = nwb.Vk;
        jw4Var.b();
        this.T.setStarParticlesView(this.e);
        this.S.addView(this.T, k1f.d(dv7.T2, 190.0f, 17, 0.0f, 12.0f, 0.0f, 24.0f));
        j0(kh6.M0(2131743801, null), bm.G2(bm.Q2(kh6.M0(2131743798, null), -1, 0, new ih1(context, (byte) 15), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63Var);
        je3Var.n(350L);
        this.c.setItemAnimator(je3Var);
        this.c.setOnItemClickListener(new lb9(this, b2));
        bn4 bn4Var = new bn4(getParentActivity());
        this.i0 = bn4Var;
        this.s.addView(bn4Var, k1f.c(-1.0f, -1));
        s5b v = s5b.v(this.currentAccount, false);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(24.0f), 0, bm.M(10.0f));
        io ioVar = new io(getParentActivity(), false, true, false);
        this.l0 = ioVar;
        ioVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        lxb.U(this.l0, nwb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        et5 et5Var = new et5(42.0f, this.currentAccount, this.l0);
        ia9 ia9Var = new ia9(R.raw.star_reaction, bm.M(42.0f), bm.M(42.0f));
        ImageReceiver imageReceiver = et5Var.b;
        imageReceiver.g0(ia9Var);
        imageReceiver.M(2);
        et5Var.f = false;
        et5Var.h = -bm.M(3.0f);
        this.k0.setSpan(et5Var, 0, 1, 33);
        this.j0.addView(this.l0, k1f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(getParentActivity());
        this.m0 = textView;
        textView.setTextSize(1, 14.0f);
        this.m0.setGravity(17);
        this.m0.setText(kh6.M0(2131742281, null));
        lxb.X(this.m0, nwb.z6, this.resourceProvider);
        this.j0.addView(this.m0, k1f.d(-1, -2.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
        i46 i46Var = new i46((byte) 28, getParentActivity(), this);
        this.o0 = i46Var;
        frameLayout2.addView(i46Var);
        l61 l61Var = new l61(this.resourceProvider, getParentActivity(), true);
        this.p0 = l61Var;
        l61Var.f();
        this.p0.i("", false, true);
        this.p0.setOnClickListener(new View.OnClickListener(this) { // from class: d6b
            public final /* synthetic */ y7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = b;
                Context context2 = context;
                y7b y7bVar = this.b;
                switch (b4) {
                    case 0:
                        y7bVar.N0(context2);
                        break;
                    default:
                        y7bVar.O0(context2);
                        break;
                }
            }
        });
        this.o0.addView(this.p0, k1f.e(-1, 48, dv7.D1));
        bxb bxbVar = new bxb((byte) 19, getParentActivity(), this);
        this.q0 = bxbVar;
        frameLayout2.addView(bxbVar);
        l61 l61Var2 = new l61(this.resourceProvider, getParentActivity(), true);
        this.r0 = l61Var2;
        l61Var2.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
        spannableStringBuilder.setSpan(new wo2(R.drawable.mini_topup, 2), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) kh6.M0(2131744555, null));
        this.r0.i(spannableStringBuilder, false, true);
        l61 l61Var3 = this.r0;
        final char c5 = c2 == true ? 1 : 0;
        l61Var3.setOnClickListener(new View.OnClickListener(this) { // from class: d6b
            public final /* synthetic */ y7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = c5;
                Context context2 = context;
                y7b y7bVar = this.b;
                switch (b4) {
                    case 0:
                        y7bVar.N0(context2);
                        break;
                    default:
                        y7bVar.O0(context2);
                        break;
                }
            }
        });
        this.q0.addView(this.r0, k1f.q(-1, 48, 17.0f, 1, 0, 0, 8, 0));
        l61 l61Var4 = new l61(this.resourceProvider, getParentActivity(), true);
        this.n0 = l61Var4;
        l61Var4.f();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x  ");
        spannableStringBuilder2.setSpan(new wo2(R.drawable.mini_stats, 2), 0, 1, 33);
        spannableStringBuilder2.append((CharSequence) kh6.M0(2131744612, null));
        this.n0.i(spannableStringBuilder2, false, true);
        this.n0.setOnClickListener(new View.OnClickListener(this) { // from class: i6b
            public final /* synthetic */ y7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = b;
                y7b y7bVar = this.b;
                switch (b4) {
                    case 0:
                        y7bVar.presentFragment(new ju0(0, y7bVar.getUserConfig().e()));
                        break;
                    default:
                        y7bVar.P0();
                        break;
                }
            }
        });
        this.q0.addView(this.n0, k1f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        this.j0.addView(frameLayout2, k1f.d(-1, 48.0f, 17, 20.0f, 17.0f, 20.0f, 0.0f));
        l61 l61Var5 = new l61(this.resourceProvider, getParentActivity(), false);
        this.s0 = l61Var5;
        l61Var5.f();
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "G  ");
        spannableStringBuilder3.setSpan(new wo2(R.drawable.menu_stars_gift, 0), 0, 1, 33);
        spannableStringBuilder3.append((CharSequence) kh6.M0(2131743799, null));
        this.s0.i(spannableStringBuilder3, false, true);
        l61 l61Var6 = this.s0;
        final char c6 = c == true ? 1 : 0;
        l61Var6.setOnClickListener(new View.OnClickListener(this) { // from class: i6b
            public final /* synthetic */ y7b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                byte b4 = c6;
                y7b y7bVar = this.b;
                switch (b4) {
                    case 0:
                        y7bVar.presentFragment(new ju0(0, y7bVar.getUserConfig().e()));
                        break;
                    default:
                        y7bVar.P0();
                        break;
                }
            }
        });
        this.j0.addView(this.s0, k1f.d(-1, 48.0f, 17, 20.0f, 8.0f, 20.0f, 0.0f));
        p1();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        tu0.g(this.currentAccount).r(getUserConfig().e());
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        q1(v.m().amount > 0 && h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive(), false);
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.y3;
        int i4 = dv7.D3;
        int i5 = dv7.C3;
        if (i == i5 || i == i4 || i == i3) {
            o1("NOTIFICATION_" + i);
        }
        if (i == i3) {
            u0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            h0();
            return;
        }
        if (i == i5) {
            s5b v = s5b.v(this.currentAccount, false);
            if (this.t0 != v.K(0)) {
                this.t0 = v.K(0);
                u0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                h0();
                return;
            }
            return;
        }
        if (i == i4) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
                return;
            }
            return;
        }
        if (i == dv7.B3) {
            p1();
        } else if (i == dv7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            p1();
        }
    }

    @Override // p65
    public final void h0() {
        cta ctaVar;
        o1("RESTORE_BEFORE");
        super.h0();
        if (this.f0 && (ctaVar = this.V) != null && this.b0 != -1) {
            ctaVar.a();
        }
        this.f0 = false;
        o1("RESTORE_AFTER");
    }

    @Override // p65
    public final void i0() {
        this.s.addView(this.V, k1f.c(-1.0f, -1));
        this.V.v(this.c, new w5b(this, (byte) 3));
        cta ctaVar = this.V;
        x7b x7bVar = this.U;
        ctaVar.y(x7bVar, x7bVar.b, new zma((byte) 14));
        this.V.z(this.U.d);
        this.U.d.setLayoutParams(k1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        E0();
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        cta ctaVar = this.V;
        return ctaVar == null || motionEvent == null || ctaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.b.b == 0;
    }

    @Override // p65
    public final mf9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new mq8(this, (byte) 26), getResourceProvider(), (byte) 4);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // p65
    public final ra6 l0(Context context) {
        cta ctaVar = this.V;
        ctaVar.getClass();
        return new nh2((Object) ctaVar, (byte) 5);
    }

    @Override // p65
    public final o3b m0() {
        return new d7b(getParentActivity(), 75, 1);
    }

    @Override // p65
    public final View o0(Context context) {
        throw null;
    }

    public final void o1(String str) {
        if (this.V != null) {
            StringBuilder p = js8.p("Stars event=", str, " row=");
            p.append(this.b0);
            p.append(" hasTransactions=");
            p.append(this.t0);
            p.append(" savedPosition=");
            p.append(this.Q);
            p.append(" savedOffset=");
            p.append(this.R);
            p.append(" savedPinned=");
            p.append(this.f0);
            p.append(" boundaryAttached=");
            uy8 uy8Var = this.W;
            p.append((uy8Var == null || uy8Var.getParent() == null) ? false : true);
            p.append(" boundaryTop=");
            uy8 uy8Var2 = this.W;
            p.append(uy8Var2 == null ? 0 : uy8Var2.getTop());
            p.append(" boundaryHeight=");
            uy8 uy8Var3 = this.W;
            p.append(uy8Var3 != null ? uy8Var3.getHeight() : 0);
            Log.d("SiblingScroll", p.toString());
            cta ctaVar = this.V;
            if (ctaVar.a) {
                ctaVar.b = Math.max(ctaVar.b, 30);
                ctaVar.f(str, null, 0, 0, true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.y3);
        dv7.f(this.currentAccount).b(this, dv7.B3);
        dv7.f(this.currentAccount).b(this, dv7.C3);
        dv7.f(this.currentAccount).b(this, dv7.D3);
        dv7.f(this.currentAccount).b(this, dv7.F3);
        s5b.v(this.currentAccount, false).Q(true);
        s5b.v(this.currentAccount, false).P();
        s5b.v(this.currentAccount, false).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        hf9 hf9Var = this.c;
        if (hf9Var != null) {
            hf9Var.removeCallbacks(this.g0);
        }
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.y3);
        dv7.f(this.currentAccount).n(this, dv7.B3);
        dv7.f(this.currentAccount).n(this, dv7.C3);
        dv7.f(this.currentAccount).n(this, dv7.D3);
        dv7.f(this.currentAccount).n(this, dv7.F3);
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        E0();
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        tw4 tw4Var = this.T;
        if (tw4Var != null) {
            tw4Var.setPaused(true);
            this.T.setDialogVisible(true);
        }
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        tw4 tw4Var = this.T;
        if (tw4Var != null) {
            tw4Var.setPaused(false);
            this.T.setDialogVisible(false);
        }
    }

    public final void p1() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = false;
        s5b v = s5b.v(this.currentAccount, false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) H0(v.m(), 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        this.p0.i(kh6.M0(v.m().amount > 0 ? 2131744740 : 2131744741, null), true, true);
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(getUserConfig().e(), false);
        if (h != null && (tL_starsRevenueStatus = h.status) != null && tL_starsRevenueStatus.overall_revenue.positive()) {
            z = true;
        }
        q1(z, true);
    }

    @Override // p65
    public final float q0() {
        hf9 hf9Var = this.c;
        if (hf9Var == null) {
            return 0.0f;
        }
        return hf9Var.getY();
    }

    public final void q1(final boolean z, boolean z2) {
        this.u0 = z;
        i46 i46Var = this.o0;
        if (z2) {
            i46Var.setVisibility(0);
            this.q0.setVisibility(0);
            final byte b = 0;
            this.o0.animate().alpha(z ? 0.0f : 1.0f).withEndAction(new Runnable(this) { // from class: p6b
                public final /* synthetic */ y7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z3 = z;
                    y7b y7bVar = this.b;
                    switch (b2) {
                        case 0:
                            if (z3) {
                                y7bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                y7bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            final byte b2 = 1;
            this.q0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new Runnable(this) { // from class: p6b
                public final /* synthetic */ y7b b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z3 = z;
                    y7b y7bVar = this.b;
                    switch (b22) {
                        case 0:
                            if (z3) {
                                y7bVar.o0.setVisibility(8);
                                break;
                            }
                            break;
                        default:
                            if (!z3) {
                                y7bVar.q0.setVisibility(8);
                                break;
                            }
                            break;
                    }
                }
            }).start();
            return;
        }
        i46Var.animate().cancel();
        this.q0.animate().cancel();
        this.q0.setAlpha(z ? 1.0f : 0.0f);
        this.o0.setAlpha(z ? 0.0f : 1.0f);
        this.q0.setVisibility(z ? 0 : 8);
        this.o0.setVisibility(z ? 8 : 0);
    }

    @Override // p65
    public final View r0() {
        return this.V;
    }

    public final void r1() {
        if (this.X == null) {
            return;
        }
        int M = bm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        s1();
    }

    @Override // p65
    public final void s0(boolean z) {
        nn0 nn0Var = this.a0;
        if (nn0Var == null || nn0Var.f == z) {
            return;
        }
        nn0Var.a(z, true);
    }

    public final void s1() {
        View view = this.X;
        if (view == null) {
            return;
        }
        nn0 nn0Var = this.Y;
        float f = nn0Var == null ? 0.0f : nn0Var.e;
        nn0 nn0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (nn0Var2 != null ? nn0Var2.e : 0.0f)) * bm.M(44.0f)));
    }

    @Override // p65
    public final void u0() {
        o1("SAVE_BEFORE");
        super.u0();
        cta ctaVar = this.V;
        this.f0 = ctaVar != null && ctaVar.f0;
        hf9 hf9Var = this.c;
        if (hf9Var != null && this.Q >= 0) {
            this.R -= hf9Var.getPaddingTop();
        }
        o1("SAVE_AFTER");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
