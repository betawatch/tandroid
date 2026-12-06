// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg implements mkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ xg(int i, int i2, ni niVar, pi piVar, int i3, oi oiVar) {
        this.b = i;
        this.c = i2;
        this.e = niVar;
        this.f = piVar;
        this.d = i3;
        this.g = oiVar;
    }

    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [java.lang.String, td] */
    /* JADX WARN: Type inference failed for: r4v40 */
    @Override // mkc
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r4;
        AlertDialog$Builder alertDialog$Builder;
        AlertDialog$Builder alertDialog$Builder2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i3 = this.d;
        int i4 = this.c;
        int i5 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                ni niVar = (ni) callback;
                pi piVar = (pi) obj3;
                oi oiVar = (oi) obj2;
                Boolean bool = (Boolean) obj;
                int i6 = i5 % 60;
                int i7 = (i5 - i6) / 60;
                int i8 = i4 % 60;
                int i9 = (i4 - i8) / 60;
                if (i8 == 0 && i9 > 0) {
                    i9--;
                    i8 = 59;
                }
                if (bool.booleanValue()) {
                    i2 = niVar.getValue();
                    i = piVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                niVar.setMinValue(i7);
                niVar.setMaxValue(i9);
                if (i2 > i9) {
                    niVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    niVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    piVar.setMinValue(i6);
                    piVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    piVar.setMinValue(i6);
                    piVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    piVar.setMinValue(i6);
                    piVar.setMaxValue(i8);
                } else {
                    piVar.setMinValue(0);
                    piVar.setMaxValue(59);
                }
                if (i > piVar.getMaxValue()) {
                    i = piVar.getMaxValue();
                    piVar.setValue(i);
                } else if (i < piVar.getMinValue()) {
                    i = piVar.getMinValue();
                    piVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    niVar.setValue(i2);
                    piVar.setValue(i);
                }
                oiVar.invalidate();
                break;
            default:
                final m2b m2bVar = (m2b) callback;
                final z05[] z05VarArr = (z05[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    et9 et9Var = new et9(m2bVar, l, z05VarArr, (byte) 28);
                    if (l.longValue() < 0) {
                        TLRPC.ChatFull N0 = qh7.s1(m2bVar.a).N0(-l.longValue());
                        if (N0 == null) {
                            TLRPC.TL_channels_getFullChannel tL_channels_getFullChannel = new TLRPC.TL_channels_getFullChannel();
                            tL_channels_getFullChannel.channel = qh7.s1(m2bVar.a).h1(-l.longValue());
                            ConnectionsManager.getInstance(m2bVar.a).sendRequest(tL_channels_getFullChannel, new iq7(m2bVar, et9Var, (byte) 29));
                            break;
                        } else if (!N0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
                            String M0 = fg6.M0(2131750214, null);
                            wd wdVar = alertDialog$Builder2.a;
                            wdVar.S = M0;
                            wdVar.U = fg6.M0(2131750215, null);
                        }
                    } else if (l.longValue() >= 0) {
                        TLRPC.User X1 = qh7.s1(m2bVar.a).X1(l);
                        TLRPC.UserFull Y1 = qh7.s1(m2bVar.a).Y1(l.longValue());
                        if (Y1 != null && (disallowedGiftsSettings = Y1.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                            f10.v(fg6.a0(null, null, 2131743339, ai3.s(l.longValue())), new h41(z05VarArr[0].c, m2bVar.H0), R.raw.error, 36);
                            break;
                        } else if (Y1 == null && X1 != null) {
                            TLRPC.TL_users_getFullUser tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
                            tL_users_getFullUser.id = qh7.s1(m2bVar.a).q1(X1);
                            ConnectionsManager.getInstance(m2bVar.a).sendRequest(tL_users_getFullUser, new ev0((Object) m2bVar, (Object) z05VarArr, (Object) l, (Object) et9Var, (byte) 20));
                            break;
                        }
                    }
                    et9Var.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
                        String M02 = fg6.M0(2131750056, null);
                        wd wdVar2 = alertDialog$Builder3.a;
                        wdVar2.S = M02;
                        wdVar2.U = fg6.M0(2131750055, null);
                        String y = c.D(m2bVar.a).y();
                        LinearLayout linearLayout = new LinearLayout(m2bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(y)) {
                            TextView textView = new TextView(m2bVar.getContext());
                            textView.setTypeface(ul.p1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(ul.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, ul.M(14.0f), 0, ul.M(14.0f));
                            int i10 = svb.j5;
                            int w0 = svb.w0(i10, m2bVar.H0);
                            ShapeDrawable b0 = svb.b0(ul.M(20.0f), svb.r1(0.045f, w0));
                            mwb K = qwb.K(0.045f, i10);
                            nvb nvbVar = m2bVar.H0;
                            textView.setBackground(b0);
                            qwb.j(textView, b0, K, null, nvbVar);
                            int w02 = svb.w0(svb.r5, m2bVar.H0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (y.length() + 3) / 4;
                            for (int i11 = 0; i11 < length; i11++) {
                                if (i11 > 0) {
                                    spannableStringBuilder.append((CharSequence) (i11 % 4 == 0 ? "\n" : " "));
                                }
                                int length2 = spannableStringBuilder.length();
                                int i12 = i11 << 2;
                                spannableStringBuilder.append((CharSequence) y, i12, Math.min(y.length(), i12 + 4));
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(((i11 / 4) + (i11 % 4)) % 2 == 0 ? w0 : w02), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, n0f.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(m2bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        qwb.X(textView2, svb.j5, m2bVar.H0);
                        to9.q(textView2, 17, null, 2131750060);
                        linearLayout.addView(textView2, n0f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(m2bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = svb.r5;
                        m2bVar.W0(linearLayout2, R.drawable.msg_settings, 14, i13, fg6.M0(2131745168, null), true);
                        m2bVar.W0(linearLayout2, R.drawable.mini_gram_14, 15, svb.Di, fg6.M0(2131742787, null), true);
                        m2bVar.W0(linearLayout2, R.drawable.menu_gift, 14, i13, fg6.M0(2131742763, null), false);
                        linearLayout.addView(linearLayout2, n0f.t(-2, -2, 1, 0, 7, 0, 3));
                        m2bVar.r3 = true;
                        ni2 ni2Var = new ni2(1, m2bVar.H0, m2bVar.getContext());
                        int i14 = svb.i6;
                        kg0 f0 = svb.f0(svb.w0(i14, m2bVar.H0), 7, ul.M(12.0f));
                        mwb M = qwb.M(i14);
                        nvb nvbVar2 = m2bVar.H0;
                        ni2Var.setBackground(f0);
                        qwb.j(ni2Var, f0, null, M, nvbVar2);
                        ni2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (fg6.a0 ? 5 : 3) | 16;
                        ni2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ni2Var.e(fg6.M0(2131750090, null), "", true, false, false);
                        ni2Var.setPadding(fg6.a0 ? ul.M(4.0f) : 0, ul.M(12.0f), fg6.a0 ? 0 : ul.M(4.0f), ul.M(12.0f));
                        ni2Var.setOnClickListener(new x39(m2bVar, ni2Var, (byte) 19));
                        linearLayout.addView(ni2Var, n0f.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        wdVar2.H = (byte) 20;
                        r4 = 0;
                        final byte b2 = 0;
                        alertDialog$Builder3.j(fg6.M0(2131750061, null), new td() { // from class: gza
                            @Override // td
                            public final void r(wd wdVar3, int i15) {
                                byte b3 = b2;
                                z05[] z05VarArr2 = z05VarArr;
                                m2b m2bVar2 = m2bVar;
                                switch (b3) {
                                    case 0:
                                        p11 j = wdVar3.j(i15, true, true);
                                        z05 z05Var = z05VarArr2[0];
                                        Objects.requireNonNull(z05Var);
                                        m2bVar2.t2(true, wdVar3, j, new o05(z05Var, (byte) 1));
                                        break;
                                    default:
                                        p11 j2 = wdVar3.j(i15, true, true);
                                        z05 z05Var2 = z05VarArr2[0];
                                        Objects.requireNonNull(z05Var2);
                                        m2bVar2.t2(false, wdVar3, j2, new o05(z05Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(m2bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new n1b(m2bVar.getContext(), tL_starGiftUnique), n0f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(m2bVar.getContext());
                        int i15 = svb.j5;
                        xg4.w(textView3, i15, m2bVar.H0, 1, 20.0f);
                        textView3.setText(fg6.M0(2131750164, null));
                        linearLayout3.addView(textView3, n0f.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(m2bVar.getContext());
                        qwb.X(textView4, i15, m2bVar.H0);
                        textView4.setTextSize(1, 16.0f);
                        to9.r(null, null, 2131750165, new Object[]{m2bVar.n1()}, textView4);
                        linearLayout3.addView(textView4, n0f.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r4 = 0;
                        final byte b3 = 1;
                        alertDialog$Builder4.j(fg6.M0(2131750166, null), new td() { // from class: gza
                            @Override // td
                            public final void r(wd wdVar3, int i152) {
                                byte b32 = b3;
                                z05[] z05VarArr2 = z05VarArr;
                                m2b m2bVar2 = m2bVar;
                                switch (b32) {
                                    case 0:
                                        p11 j = wdVar3.j(i152, true, true);
                                        z05 z05Var = z05VarArr2[0];
                                        Objects.requireNonNull(z05Var);
                                        m2bVar2.t2(true, wdVar3, j, new o05(z05Var, (byte) 1));
                                        break;
                                    default:
                                        p11 j2 = wdVar3.j(i152, true, true);
                                        z05 z05Var2 = z05VarArr2[0];
                                        Objects.requireNonNull(z05Var2);
                                        m2bVar2.t2(false, wdVar3, j2, new o05(z05Var2, (byte) 1));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    er8.y(r4, 2131752563, alertDialog$Builder, r4);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, m2bVar.H0, m2bVar.getContext());
                    String M03 = fg6.M0(2131750159, null);
                    wd wdVar3 = alertDialog$Builder2.a;
                    wdVar3.S = M03;
                    wdVar3.U = fg6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                f10.u(null, 2131747506, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ xg(m2b m2bVar, int i, int i2, int i3, z05[] z05VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = m2bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = z05VarArr;
        this.g = tL_starGiftUnique;
    }
}
