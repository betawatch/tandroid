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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh implements d8f {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ KeyEvent.Callback e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ zh(int i, int i2, kj kjVar, mj mjVar, int i3, lj ljVar) {
        this.b = i;
        this.c = i2;
        this.e = kjVar;
        this.f = mjVar;
        this.d = i3;
        this.g = ljVar;
    }

    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.String, re] */
    /* JADX WARN: Type inference failed for: r5v29 */
    @Override // d8f
    public final void a(Object obj) {
        int i;
        int i2;
        ?? r5;
        AlertDialog$Builder alertDialog$Builder;
        AlertDialog$Builder alertDialog$Builder2;
        lyb lybVar;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        int i3 = this.d;
        int i4 = this.c;
        int i5 = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                kj kjVar = (kj) callback;
                mj mjVar = (mj) obj3;
                lj ljVar = (lj) obj2;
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
                    i2 = kjVar.getValue();
                    i = mjVar.getValue();
                } else {
                    i = i3 % 60;
                    i2 = (i3 - i) / 60;
                    if (i2 == 24) {
                        i2--;
                        i = 59;
                    }
                }
                kjVar.setMinValue(i7);
                kjVar.setMaxValue(i9);
                if (i2 > i9) {
                    kjVar.setValue(i9);
                    i2 = i9;
                } else if (i2 < i7) {
                    kjVar.setValue(i7);
                    i2 = i7;
                }
                if (i2 <= i7) {
                    mjVar.setMinValue(i6);
                    mjVar.setMaxValue(i7 == i9 ? i8 : 59);
                } else if (i2 >= i9) {
                    if (i7 != i9) {
                        i6 = 0;
                    }
                    mjVar.setMinValue(i6);
                    mjVar.setMaxValue(i8);
                } else if (i7 == i9) {
                    mjVar.setMinValue(i6);
                    mjVar.setMaxValue(i8);
                } else {
                    mjVar.setMinValue(0);
                    mjVar.setMaxValue(59);
                }
                if (i > mjVar.getMaxValue()) {
                    i = mjVar.getMaxValue();
                    mjVar.setValue(i);
                } else if (i < mjVar.getMinValue()) {
                    i = mjVar.getMinValue();
                    mjVar.setValue(i);
                }
                if (!bool.booleanValue()) {
                    kjVar.setValue(i2);
                    mjVar.setValue(i);
                }
                ljVar.invalidate();
                break;
            default:
                final c3b c3bVar = (c3b) callback;
                final z35[] z35VarArr = (z35[]) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                Long l = (Long) obj;
                if (l.longValue() != -99 && l.longValue() != -98) {
                    xna xnaVar = new xna(c3bVar, l, z35VarArr, (byte) 11);
                    if (l.longValue() < 0) {
                        vub P0 = gj7.w1(c3bVar.a).P0(-l.longValue());
                        if (P0 == null) {
                            vqd vqdVar = new vqd();
                            vqdVar.channel = gj7.w1(c3bVar.a).j1(-l.longValue());
                            ConnectionsManager.getInstance(c3bVar.a).sendRequest(vqdVar, new ata(c3bVar, xnaVar, (byte) 2));
                            break;
                        } else if (!P0.stargifts_available) {
                            alertDialog$Builder2 = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                            String M0 = ki6.M0(2131750140, null);
                            ze zeVar = alertDialog$Builder2.a;
                            zeVar.V = M0;
                            zeVar.X = ki6.M0(2131750141, null);
                        }
                    } else if (l.longValue() >= 0) {
                        qzc b2 = gj7.w1(c3bVar.a).b2(l);
                        rzc c2 = gj7.w1(c3bVar.a).c2(l.longValue());
                        if (c2 != null && (lybVar = c2.disallowed_stargifts) != null && lybVar.disallow_unique_stargifts) {
                            h50.w(ki6.a0(null, null, 2131743191, fj3.s(l.longValue())), new u41(z35VarArr[0].c, c3bVar.K0), R.raw.error, 36);
                            break;
                        } else if (c2 == null && b2 != null) {
                            nbe nbeVar = new nbe();
                            nbeVar.id = gj7.w1(c3bVar.a).u1(b2);
                            ConnectionsManager.getInstance(c3bVar.a).sendRequest(nbeVar, new rv0((Object) c3bVar, (Object) z35VarArr, (Object) l, (Object) xnaVar, (byte) 21));
                            break;
                        }
                    }
                    xnaVar.run();
                    break;
                } else if (i5 >= i4) {
                    if (l.longValue() == -98) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                        String M02 = ki6.M0(2131749982, null);
                        ze zeVar2 = alertDialog$Builder3.a;
                        zeVar2.V = M02;
                        zeVar2.X = ki6.M0(2131749981, null);
                        String A = c.F(c3bVar.a).A();
                        LinearLayout linearLayout = new LinearLayout(c3bVar.getContext());
                        linearLayout.setOrientation(1);
                        if (!TextUtils.isEmpty(A)) {
                            TextView textView = new TextView(c3bVar.getContext());
                            textView.setTypeface(nm.r1("fonts/rmono.ttf"));
                            textView.setTextSize(1, 16.5f);
                            textView.setLetterSpacing(0.01818182f);
                            textView.setLineSpacing(nm.M(23.0f) - textView.getPaint().getFontMetricsInt(null), 1.0f);
                            textView.setIncludeFontPadding(false);
                            textView.setGravity(17);
                            textView.setPadding(0, nm.M(14.0f), 0, nm.M(14.0f));
                            int i10 = aje.d5;
                            int u0 = aje.u0(i10, c3bVar.K0);
                            ShapeDrawable Z = aje.Z(nm.M(20.0f), aje.q1(0.045f, u0));
                            yje K = cke.K(0.045f, i10);
                            wie wieVar = c3bVar.K0;
                            textView.setBackground(Z);
                            cke.j(textView, Z, K, null, wieVar);
                            int u02 = aje.u0(aje.l5, c3bVar.K0);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            int length = (A.length() + 3) / 4;
                            for (int i11 = 0; i11 < length; i11++) {
                                if (i11 > 0) {
                                    spannableStringBuilder.append((CharSequence) (i11 % 4 == 0 ? "\n" : " "));
                                }
                                int length2 = spannableStringBuilder.length();
                                int i12 = i11 << 2;
                                spannableStringBuilder.append((CharSequence) A, i12, Math.min(A.length(), i12 + 4));
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(((i11 / 4) + (i11 % 4)) % 2 == 0 ? u0 : u02), length2, spannableStringBuilder.length(), 33);
                            }
                            textView.setText(spannableStringBuilder);
                            linearLayout.addView(textView, nqh.k(20.0f, 0.0f, 20.0f, 14.0f, -1, -2));
                        }
                        TextView textView2 = new TextView(c3bVar.getContext());
                        textView2.setTextSize(1, 15.0f);
                        cke.X(textView2, aje.d5, c3bVar.K0);
                        g59.p(textView2, 17, null, 2131749986);
                        linearLayout.addView(textView2, nqh.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(c3bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        int i13 = aje.l5;
                        c3bVar.Y0(linearLayout2, R.drawable.msg_settings, 14, i13, ki6.M0(2131745051, null), true);
                        c3bVar.Y0(linearLayout2, R.drawable.mini_gram_14, 15, aje.xi, ki6.M0(2131742638, null), true);
                        c3bVar.Y0(linearLayout2, R.drawable.menu_gift, 14, i13, ki6.M0(2131742613, null), false);
                        linearLayout.addView(linearLayout2, nqh.t(-2, -2, 1, 0, 7, 0, 3));
                        c3bVar.B3 = true;
                        ni2 ni2Var = new ni2(1, c3bVar.K0, c3bVar.getContext());
                        int i14 = aje.c6;
                        wu9 d0 = aje.d0(aje.u0(i14, c3bVar.K0), 7, nm.M(12.0f));
                        yje M = cke.M(i14);
                        wie wieVar2 = c3bVar.K0;
                        ni2Var.setBackground(d0);
                        cke.j(ni2Var, d0, null, M, wieVar2);
                        ni2Var.setMultiline(true);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ni2Var.getCheckBoxView().getLayoutParams();
                        layoutParams.topMargin = 0;
                        layoutParams.gravity = (ki6.a0 ? 5 : 3) | 16;
                        ni2Var.getCheckBoxView().setLayoutParams(layoutParams);
                        ni2Var.e(ki6.M0(2131750016, null), "", true, false, false);
                        ni2Var.setPadding(ki6.a0 ? nm.M(4.0f) : 0, nm.M(12.0f), ki6.a0 ? 0 : nm.M(4.0f), nm.M(12.0f));
                        ni2Var.setOnClickListener(new zx8(c3bVar, ni2Var, (byte) 21));
                        linearLayout.addView(ni2Var, nqh.k(8.0f, 4.0f, 8.0f, 0.0f, -1, -2));
                        alertDialog$Builder3.n(linearLayout);
                        zeVar2.K = (byte) 20;
                        r5 = 0;
                        final byte b3 = 0;
                        alertDialog$Builder3.j(ki6.M0(2131749987, null), new re() { // from class: c0b
                            @Override // re
                            public final void u(ze zeVar3, int i15) {
                                byte b4 = b3;
                                z35[] z35VarArr2 = z35VarArr;
                                c3b c3bVar2 = c3bVar;
                                switch (b4) {
                                    case 0:
                                        d21 h = zeVar3.h(i15, true, true);
                                        z35 z35Var = z35VarArr2[0];
                                        Objects.requireNonNull(z35Var);
                                        c3bVar2.C2(true, zeVar3, h, new p35(z35Var, (byte) 2));
                                        break;
                                    default:
                                        d21 h2 = zeVar3.h(i15, true, true);
                                        z35 z35Var2 = z35VarArr2[0];
                                        Objects.requireNonNull(z35Var2);
                                        c3bVar2.C2(false, zeVar3, h2, new p35(z35Var2, (byte) 2));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder3;
                    } else {
                        LinearLayout linearLayout3 = new LinearLayout(c3bVar.getContext());
                        linearLayout3.setOrientation(1);
                        linearLayout3.addView(new d2b(c3bVar.getContext(), tL_starGiftUnique), nqh.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView3 = new TextView(c3bVar.getContext());
                        int i15 = aje.d5;
                        rh4.w(textView3, i15, c3bVar.K0, 1, 20.0f);
                        textView3.setText(ki6.M0(2131750090, null));
                        linearLayout3.addView(textView3, nqh.t(-1, -2, 48, 24, 4, 24, 14));
                        TextView textView4 = new TextView(c3bVar.getContext());
                        cke.X(textView4, i15, c3bVar.K0);
                        textView4.setTextSize(1, 16.0f);
                        g59.q(null, null, 2131750091, new Object[]{c3bVar.r1()}, textView4);
                        linearLayout3.addView(textView4, nqh.t(-1, -2, 48, 24, 0, 24, 4));
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                        alertDialog$Builder4.n(linearLayout3);
                        r5 = 0;
                        final byte b4 = 1;
                        alertDialog$Builder4.j(ki6.M0(2131750092, null), new re() { // from class: c0b
                            @Override // re
                            public final void u(ze zeVar3, int i152) {
                                byte b42 = b4;
                                z35[] z35VarArr2 = z35VarArr;
                                c3b c3bVar2 = c3bVar;
                                switch (b42) {
                                    case 0:
                                        d21 h = zeVar3.h(i152, true, true);
                                        z35 z35Var = z35VarArr2[0];
                                        Objects.requireNonNull(z35Var);
                                        c3bVar2.C2(true, zeVar3, h, new p35(z35Var, (byte) 2));
                                        break;
                                    default:
                                        d21 h2 = zeVar3.h(i152, true, true);
                                        z35 z35Var2 = z35VarArr2[0];
                                        Objects.requireNonNull(z35Var2);
                                        c3bVar2.C2(false, zeVar3, h2, new p35(z35Var2, (byte) 2));
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder = alertDialog$Builder4;
                    }
                    vs8.z(r5, 2131752532, alertDialog$Builder, r5);
                    break;
                } else {
                    alertDialog$Builder2 = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                    String M03 = ki6.M0(2131750085, null);
                    ze zeVar3 = alertDialog$Builder2.a;
                    zeVar3.V = M03;
                    zeVar3.X = ki6.G(Math.max(1, i3), "Gift2ExportTONUnlocksAlertText", new Object[0]);
                }
                h50.v(null, 2131747396, alertDialog$Builder2, null);
                break;
        }
    }

    public /* synthetic */ zh(c3b c3bVar, int i, int i2, int i3, z35[] z35VarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.e = c3bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.f = z35VarArr;
        this.g = tL_starGiftUnique;
    }
}
