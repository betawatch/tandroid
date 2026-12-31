// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.CallLog;
import android.provider.Settings;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import org.telegram.messenger.CallReceiver;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yk6 extends iqa implements ss7 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final d79 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final a79 T;
    public final a79 U;
    public final a79 V;
    public boolean W;
    public final a79 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final ik2 f;
    public int f0;
    public double g0;
    public final ui6 h;
    public double h0;
    public boolean i0;
    public boolean j0;
    public String k0;
    public final byte l0;
    public int m0;
    public final TextView n;
    public int n0;
    public boolean o0;
    public String p0;
    public String q0;
    public final TextView r;
    public String r0;
    public final d79 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public ahd v0;
    public final wk6 w;
    public boolean w0;
    public final dj6 x;
    public final lk6 x0;
    public final wk6 y;
    public final /* synthetic */ tl6 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x04a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yk6(tl6 tl6Var, Context context, int i) {
        super(context);
        a79 a79Var;
        ViewGroup viewGroup;
        this.y0 = tl6Var;
        this.d0 = new Object();
        this.e0 = 60000;
        this.f0 = 15000;
        this.k0 = "";
        byte b = 0;
        this.o0 = false;
        this.p0 = "*";
        this.q0 = "";
        this.x0 = new lk6(this, (byte) 2);
        this.l0 = i;
        final byte b2 = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.r = textView2;
        os2.t(textView2, 1, 18.0f);
        textView2.setGravity(rf6.a0 ? 5 : 3);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        byte b3 = tl6Var.J;
        String M0 = b3 != 1 ? b3 != 4 ? null : rf6.M0(2131744841, null) : rf6.M0(2131752531, null);
        if (i == 11) {
            textView2.setText(M0 == null ? rf6.M0(2131748012, null) : M0);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            this.P = imageView;
            ImageView imageView2 = new ImageView(context);
            this.Q = imageView2;
            frameLayout.addView(imageView);
            frameLayout.addView(imageView2);
            imageView.setImageResource(R.drawable.login_arrow1);
            imageView2.setImageResource(R.drawable.login_phone1);
            addView(frameLayout, g2i.t(64, 64, 1, 0, 16, 0, 0));
            addView(textView2, g2i.t(-2, -2, 49, 0, 8, 0, 0));
            TextView textView3 = new TextView(context);
            this.N = textView3;
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(1);
            textView3.setLineSpacing(pm.M(2.0f), 1.0f);
            textView3.setText(pm.X2(rf6.M0(2131748014, null)));
            addView(textView3, g2i.t(-1, -2, 49, 36, 16, 36, 0));
            vk6 vk6Var = new vk6(this, context, b);
            this.f = vk6Var;
            LinearLayout j = dd8.j(context, 0);
            TextView textView4 = new TextView(context);
            this.M = textView4;
            textView4.setTextSize(1, 20.0f);
            textView4.setMaxLines(1);
            textView4.setTypeface(pm.o());
            textView4.setPadding(0, 0, 0, 0);
            textView4.setGravity(16);
            j.addView(textView4, g2i.t(-2, -1, 16, 0, 0, 4, 0));
            j.addView(vk6Var, g2i.o(-2, -1));
            addView(j, g2i.t(-2, 34, 1, 0, 28, 0, 0));
            TextView textView5 = new TextView(context);
            this.O = textView5;
            textView5.setTextSize(1, 14.0f);
            textView5.setGravity(1);
            textView5.setLineSpacing(pm.M(2.0f), 1.0f);
            textView5.setText(pm.X2(rf6.M0(2131748013, null)));
            addView(textView5, g2i.t(-1, -2, 49, 36, 28, 36, 12));
        } else {
            int i2 = 64;
            if (i == 3) {
                textView.setGravity(1);
                ViewGroup frameLayout2 = new FrameLayout(context);
                addView(frameLayout2, g2i.l(1.0f, -1, 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, g2i.e(-1, -2, 17));
                ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = pm.S1() ? 0 : pm.m;
                FrameLayout frameLayout3 = new FrameLayout(context);
                linearLayout.addView(frameLayout3, g2i.e(-2, -2, 1));
                d79 d79Var = new d79(context);
                this.s = d79Var;
                a79 a79Var2 = new a79(R.raw.phone_flash_call, pm.M(64.0f), pm.M(64.0f), true, null);
                this.a = a79Var2;
                d79Var.setAnimation(a79Var2);
                frameLayout3.addView(d79Var, g2i.c(64.0f, 64));
                textView2.setText(M0 == null ? rf6.M0(2131742136, null) : M0);
                linearLayout.addView(textView2, g2i.t(-2, -2, 1, 0, 16, 0, 0));
                linearLayout.addView(textView, g2i.t(-2, -2, 1, 0, 8, 0, 0));
                viewGroup = frameLayout2;
                if (i != 11) {
                    vk6 vk6Var2 = new vk6(this, context, b2);
                    this.f = vk6Var2;
                    addView(vk6Var2, g2i.t(-2, 42, 1, 0, 32, 0, 0));
                }
                if (i != 3 || tl6Var.I1()) {
                    this.f.setVisibility(8);
                }
                ui6 ui6Var = new ui6(tl6Var, context);
                this.h = ui6Var;
                int i3 = ave.C6;
                bwe.G(ui6Var, i3, null);
                bwe.X(ui6Var, i3, tl6Var.getResourceProvider());
                ui6Var.setTextSize(1, 14.0f);
                ui6Var.setLineSpacing(pm.M(2.0f), 1.0f);
                ui6Var.setPadding(pm.M(14.0f), pm.M(8.0f), pm.M(14.0f), pm.M(16.0f));
                final byte b4 = 0;
                ui6Var.setOnClickListener(new View.OnClickListener(this) { // from class: tk6
                    public final /* synthetic */ yk6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b5 = b4;
                        yk6 yk6Var = this.b;
                        switch (b5) {
                            case 0:
                                yk6Var.c(true);
                                break;
                            case 1:
                                wk6 wk6Var = yk6Var.w;
                                if (yk6Var.e0 <= 0 || yk6Var.a0 == null) {
                                    yk6Var.o0 = true;
                                    wk6Var.invalidate();
                                    bwe.X(wk6Var, ave.C6, null);
                                    int i5 = yk6Var.m0;
                                    byte b6 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            pm.D3(false);
                                            ws7.e().n(yk6Var, ws7.p4);
                                            yk6Var.i0 = false;
                                            yk6Var.s();
                                            yk6Var.o0 = false;
                                            yk6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            wk6Var.setText(rf6.M0(2131752540, null));
                                        } else {
                                            wk6Var.setText(rf6.M0(2131745100, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", yk6Var.b);
                                        bundle.putString("ephone", yk6Var.e);
                                        bundle.putString("phoneFormated", yk6Var.d);
                                        bundle.putInt("prevType", yk6Var.l0);
                                        yk6Var.q();
                                        t0e t0eVar = new t0e();
                                        t0eVar.phone_number = yk6Var.d;
                                        t0eVar.phone_code_hash = yk6Var.c;
                                        i4 = ((e) yk6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(t0eVar, new qk6(yk6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    yk6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(yk6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                addView(ui6Var, g2i.t(-2, -2, 1, 0, 18, 0, 0));
                ui6Var.setVisibility(8);
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.H = frameLayout4;
                wk6 wk6Var = new wk6(this, context, (byte) 0);
                this.w = wk6Var;
                bwe.G(wk6Var, i3, null);
                wk6Var.setLineSpacing(pm.M(2.0f), 1.0f);
                wk6Var.setPadding(pm.M(14.0f), pm.M(8.0f), pm.M(14.0f), pm.M(16.0f));
                wk6Var.setTextSize(1, 15.0f);
                wk6Var.setGravity(51);
                wk6Var.setOnClickListener(new View.OnClickListener(this) { // from class: tk6
                    public final /* synthetic */ yk6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b5 = b2;
                        yk6 yk6Var = this.b;
                        switch (b5) {
                            case 0:
                                yk6Var.c(true);
                                break;
                            case 1:
                                wk6 wk6Var2 = yk6Var.w;
                                if (yk6Var.e0 <= 0 || yk6Var.a0 == null) {
                                    yk6Var.o0 = true;
                                    wk6Var2.invalidate();
                                    bwe.X(wk6Var2, ave.C6, null);
                                    int i5 = yk6Var.m0;
                                    byte b6 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            pm.D3(false);
                                            ws7.e().n(yk6Var, ws7.p4);
                                            yk6Var.i0 = false;
                                            yk6Var.s();
                                            yk6Var.o0 = false;
                                            yk6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            wk6Var2.setText(rf6.M0(2131752540, null));
                                        } else {
                                            wk6Var2.setText(rf6.M0(2131745100, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", yk6Var.b);
                                        bundle.putString("ephone", yk6Var.e);
                                        bundle.putString("phoneFormated", yk6Var.d);
                                        bundle.putInt("prevType", yk6Var.l0);
                                        yk6Var.q();
                                        t0e t0eVar = new t0e();
                                        t0eVar.phone_number = yk6Var.d;
                                        t0eVar.phone_code_hash = yk6Var.c;
                                        i4 = ((e) yk6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(t0eVar, new qk6(yk6Var, bundle, b6), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    yk6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(yk6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                frameLayout4.addView(wk6Var, g2i.e(-2, -2, 49));
                dj6 dj6Var = new dj6(context, b2);
                this.x = dj6Var;
                if (i == 15) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                    Interpolator interpolator = dv3.e;
                    loadAnimation.setInterpolator(interpolator);
                    dj6Var.setInAnimation(loadAnimation);
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                    loadAnimation2.setInterpolator(interpolator);
                    dj6Var.setOutAnimation(loadAnimation2);
                    wk6 wk6Var2 = new wk6(this, context, (byte) 1);
                    this.y = wk6Var2;
                    wk6Var2.setLineSpacing(pm.M(2.0f), 1.0f);
                    wk6Var2.setTextSize(1, 15.0f);
                    wk6Var2.setGravity(49);
                    wk6Var2.setPadding(pm.M(14.0f), pm.M(8.0f), pm.M(14.0f), pm.M(16.0f));
                    frameLayout4.addView(wk6Var2, g2i.e(-1, -2, 17));
                    dj6Var.addView(frameLayout4, g2i.e(-2, -2, 17));
                } else {
                    Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.scale_in);
                    Interpolator interpolator2 = t43.f;
                    loadAnimation3.setInterpolator(interpolator2);
                    dj6Var.setInAnimation(loadAnimation3);
                    Animation loadAnimation4 = AnimationUtils.loadAnimation(context, R.anim.scale_out);
                    loadAnimation4.setInterpolator(interpolator2);
                    dj6Var.setOutAnimation(loadAnimation4);
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    this.J = linearLayout2;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    int M = pm.M(6.0f);
                    int i4 = ave.Fi;
                    int v0 = ave.v0(null, i4, false);
                    int i5 = ave.K9;
                    int v02 = ave.v0(null, i5, false);
                    rq9 h0 = ave.h0(M, M, M, M, v0, v02, v02);
                    xve M2 = bwe.M(i4);
                    xve M3 = bwe.M(i5);
                    linearLayout2.setBackground(h0);
                    bwe.j(linearLayout2, h0, M2, M3, null);
                    final byte b5 = 2;
                    linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: tk6
                        public final /* synthetic */ yk6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            byte b52 = b5;
                            yk6 yk6Var = this.b;
                            switch (b52) {
                                case 0:
                                    yk6Var.c(true);
                                    break;
                                case 1:
                                    wk6 wk6Var22 = yk6Var.w;
                                    if (yk6Var.e0 <= 0 || yk6Var.a0 == null) {
                                        yk6Var.o0 = true;
                                        wk6Var22.invalidate();
                                        bwe.X(wk6Var22, ave.C6, null);
                                        int i52 = yk6Var.m0;
                                        byte b6 = 0;
                                        if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                            if (i52 == 3) {
                                                pm.D3(false);
                                                ws7.e().n(yk6Var, ws7.p4);
                                                yk6Var.i0 = false;
                                                yk6Var.s();
                                                yk6Var.o0 = false;
                                                yk6Var.v();
                                                break;
                                            }
                                        } else {
                                            if (i52 == 4 || i52 == 11) {
                                                wk6Var22.setText(rf6.M0(2131752540, null));
                                            } else {
                                                wk6Var22.setText(rf6.M0(2131745100, null));
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putString("phone", yk6Var.b);
                                            bundle.putString("ephone", yk6Var.e);
                                            bundle.putString("phoneFormated", yk6Var.d);
                                            bundle.putInt("prevType", yk6Var.l0);
                                            yk6Var.q();
                                            t0e t0eVar = new t0e();
                                            t0eVar.phone_number = yk6Var.d;
                                            t0eVar.phone_code_hash = yk6Var.c;
                                            i42 = ((e) yk6Var.y0).currentAccount;
                                            ConnectionsManager.getInstance(i42).sendRequest(t0eVar, new qk6(yk6Var, bundle, b6), 10);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    try {
                                        yk6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(yk6Var.t0)));
                                        break;
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                        return;
                                    }
                            }
                        }
                    });
                    dj6Var.addView(linearLayout2, g2i.c(52.0f, -1));
                    d79 d79Var2 = new d79(context);
                    this.K = d79Var2;
                    d79Var2.f(R.raw.fragment, 36, 36, null);
                    linearLayout2.addView(d79Var2, g2i.t(36, 36, 16, 0, 0, 2, 0));
                    TextView textView6 = new TextView(context);
                    textView6.setText(rf6.M0(2131747337, null));
                    textView6.setTextColor(-1);
                    textView6.setTextSize(1, 15.0f);
                    textView6.setGravity(17);
                    textView6.setTypeface(pm.o());
                    linearLayout2.addView(textView6);
                }
                TextView textView7 = new TextView(context);
                this.I = textView7;
                textView7.setText(rf6.M0(2131742170, null));
                textView7.setLineSpacing(pm.M(2.0f), 1.0f);
                textView7.setTextSize(1, 15.0f);
                textView7.setGravity(49);
                textView7.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
                dj6Var.addView(textView7, g2i.e(-2, -2, 17));
                if (viewGroup != null) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.addView(dj6Var, g2i.d(i == 15 ? -1 : -2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                    addView(frameLayout5, g2i.l(1.0f, -1, 0));
                } else {
                    viewGroup.addView(dj6Var, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                c27.r(dj6Var);
                if (i == 15) {
                    this.y.setOnClickListener(new kx5(this, context, (byte) 11));
                    return;
                }
                return;
            }
            textView.setGravity(49);
            FrameLayout frameLayout6 = new FrameLayout(context);
            addView(frameLayout6, g2i.t(-2, -2, 49, 0, 16, 0, 0));
            if (i == 1) {
                i2 = 128;
                float f = 128;
                a79Var = new a79(R.raw.code_laptop, pm.M(f), pm.M(f), true, null);
                this.a = a79Var;
            } else {
                float f2 = 64;
                a79 a79Var3 = new a79(R.raw.sms_incoming_info, pm.M(f2), pm.M(f2), true, null);
                this.a = a79Var3;
                this.T = new a79(R.raw.phone_stars_to_dots, pm.M(f2), pm.M(f2), true, null);
                this.U = new a79(R.raw.phone_dots, pm.M(f2), pm.M(f2), true, null);
                this.V = new a79(R.raw.phone_dots_to_stars, pm.M(f2), pm.M(f2), true, null);
                a79Var = a79Var3;
            }
            d79 d79Var3 = new d79(context);
            this.s = d79Var3;
            d79Var3.setAnimation(a79Var);
            if (i == 1 && !pm.Q1()) {
                d79Var3.setTranslationY(-pm.M(24.0f));
            }
            frameLayout6.addView(d79Var3, g2i.d(i2, i2, 51, 0.0f, 0.0f, 0.0f, (i != 1 || pm.Q1()) ? 0.0f : -pm.M(16.0f)));
            if (M0 == null) {
                M0 = rf6.M0(i == 1 ? 2131745095 : 2131745089, null);
            }
            textView2.setText(M0);
            addView(textView2, g2i.t(-2, -2, 49, 0, 18, 0, 0));
            int i6 = i == 15 ? 16 : 0;
            addView(textView, g2i.t(-2, -2, 49, i6, 17, i6, 0));
        }
        viewGroup = null;
        if (i != 11) {
        }
        if (i != 3) {
        }
        this.f.setVisibility(8);
        ui6 ui6Var2 = new ui6(tl6Var, context);
        this.h = ui6Var2;
        int i32 = ave.C6;
        bwe.G(ui6Var2, i32, null);
        bwe.X(ui6Var2, i32, tl6Var.getResourceProvider());
        ui6Var2.setTextSize(1, 14.0f);
        ui6Var2.setLineSpacing(pm.M(2.0f), 1.0f);
        ui6Var2.setPadding(pm.M(14.0f), pm.M(8.0f), pm.M(14.0f), pm.M(16.0f));
        final byte b42 = 0;
        ui6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: tk6
            public final /* synthetic */ yk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b52 = b42;
                yk6 yk6Var = this.b;
                switch (b52) {
                    case 0:
                        yk6Var.c(true);
                        break;
                    case 1:
                        wk6 wk6Var22 = yk6Var.w;
                        if (yk6Var.e0 <= 0 || yk6Var.a0 == null) {
                            yk6Var.o0 = true;
                            wk6Var22.invalidate();
                            bwe.X(wk6Var22, ave.C6, null);
                            int i52 = yk6Var.m0;
                            byte b6 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    pm.D3(false);
                                    ws7.e().n(yk6Var, ws7.p4);
                                    yk6Var.i0 = false;
                                    yk6Var.s();
                                    yk6Var.o0 = false;
                                    yk6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    wk6Var22.setText(rf6.M0(2131752540, null));
                                } else {
                                    wk6Var22.setText(rf6.M0(2131745100, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", yk6Var.b);
                                bundle.putString("ephone", yk6Var.e);
                                bundle.putString("phoneFormated", yk6Var.d);
                                bundle.putInt("prevType", yk6Var.l0);
                                yk6Var.q();
                                t0e t0eVar = new t0e();
                                t0eVar.phone_number = yk6Var.d;
                                t0eVar.phone_code_hash = yk6Var.c;
                                i42 = ((e) yk6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(t0eVar, new qk6(yk6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            yk6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(yk6Var.t0)));
                            break;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                }
            }
        });
        addView(ui6Var2, g2i.t(-2, -2, 1, 0, 18, 0, 0));
        ui6Var2.setVisibility(8);
        FrameLayout frameLayout42 = new FrameLayout(context);
        this.H = frameLayout42;
        wk6 wk6Var3 = new wk6(this, context, (byte) 0);
        this.w = wk6Var3;
        bwe.G(wk6Var3, i32, null);
        wk6Var3.setLineSpacing(pm.M(2.0f), 1.0f);
        wk6Var3.setPadding(pm.M(14.0f), pm.M(8.0f), pm.M(14.0f), pm.M(16.0f));
        wk6Var3.setTextSize(1, 15.0f);
        wk6Var3.setGravity(51);
        wk6Var3.setOnClickListener(new View.OnClickListener(this) { // from class: tk6
            public final /* synthetic */ yk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b52 = b2;
                yk6 yk6Var = this.b;
                switch (b52) {
                    case 0:
                        yk6Var.c(true);
                        break;
                    case 1:
                        wk6 wk6Var22 = yk6Var.w;
                        if (yk6Var.e0 <= 0 || yk6Var.a0 == null) {
                            yk6Var.o0 = true;
                            wk6Var22.invalidate();
                            bwe.X(wk6Var22, ave.C6, null);
                            int i52 = yk6Var.m0;
                            byte b6 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    pm.D3(false);
                                    ws7.e().n(yk6Var, ws7.p4);
                                    yk6Var.i0 = false;
                                    yk6Var.s();
                                    yk6Var.o0 = false;
                                    yk6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    wk6Var22.setText(rf6.M0(2131752540, null));
                                } else {
                                    wk6Var22.setText(rf6.M0(2131745100, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", yk6Var.b);
                                bundle.putString("ephone", yk6Var.e);
                                bundle.putString("phoneFormated", yk6Var.d);
                                bundle.putInt("prevType", yk6Var.l0);
                                yk6Var.q();
                                t0e t0eVar = new t0e();
                                t0eVar.phone_number = yk6Var.d;
                                t0eVar.phone_code_hash = yk6Var.c;
                                i42 = ((e) yk6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(t0eVar, new qk6(yk6Var, bundle, b6), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            yk6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(yk6Var.t0)));
                            break;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                }
            }
        });
        frameLayout42.addView(wk6Var3, g2i.e(-2, -2, 49));
        dj6 dj6Var2 = new dj6(context, b2);
        this.x = dj6Var2;
        if (i == 15) {
        }
        TextView textView72 = new TextView(context);
        this.I = textView72;
        textView72.setText(rf6.M0(2131742170, null));
        textView72.setLineSpacing(pm.M(2.0f), 1.0f);
        textView72.setTextSize(1, 15.0f);
        textView72.setGravity(49);
        textView72.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        dj6Var2.addView(textView72, g2i.e(-2, -2, 17));
        if (viewGroup != null) {
        }
        c27.r(dj6Var2);
        if (i == 15) {
        }
    }

    public static void p(a79 a79Var) {
        if (a79Var != null) {
            a79Var.M(ave.v0(null, ave.J9, false), "Bubble");
            int i = ave.A6;
            a79Var.M(ave.v0(null, i, false), "Phone");
            a79Var.M(ave.v0(null, i, false), "Note");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProblemTextVisible(boolean z) {
        wk6 wk6Var = this.y;
        if (wk6Var != null) {
            float f = z ? 1.0f : 0.0f;
            if (wk6Var.getAlpha() != f) {
                wk6Var.animate().cancel();
                wk6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override // iqa
    public final boolean a() {
        return (this.l0 == 3 || this.y0.I1()) ? false : true;
    }

    @Override // iqa
    public final boolean b() {
        return true;
    }

    @Override // iqa
    public final boolean c(boolean z) {
        int i;
        tl6 tl6Var = this.y0;
        byte b = 0;
        if (tl6Var.J != 0) {
            tl6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            tl6Var.a2(i2, true, null, true);
            return false;
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
            String M0 = rf6.M0(2131751186, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(rf6.a0("EditNumberInfo", null, 2131751185, this.b));
            alertDialog$Builder.j(rf6.M0(2131751964, null), null);
            alertDialog$Builder.g(rf6.M0(2131751258, null), new nk6(this, b));
            tl6Var.showDialog(bfVar);
            return false;
        }
        this.j0 = false;
        y(true);
        h0e h0eVar = new h0e();
        h0eVar.phone_number = this.d;
        h0eVar.phone_code_hash = this.c;
        i = ((e) tl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(h0eVar, new mf1((byte) 2), 10);
        t();
        s();
        this.L = null;
        int i3 = ws7.p4;
        byte b2 = this.l0;
        if (b2 == 15) {
            ws7.e().n(this, i3);
        } else if (b2 == 2) {
            pm.D3(false);
            ws7.e().n(this, i3);
        } else if (b2 == 3) {
            pm.C3(false);
            ws7.e().n(this, ws7.q4);
        }
        this.i0 = false;
        return true;
    }

    @Override // iqa
    public final void d() {
        this.j0 = false;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.i0) {
            ik2 ik2Var = this.f;
            if (ik2Var.f != null) {
                if (i == ws7.p4) {
                    ik2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                    return;
                }
                if (i == ws7.q4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (pm.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            pm.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        oia.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override // iqa
    public final void f() {
        int i = ws7.p4;
        byte b = this.l0;
        if (b == 15) {
            ws7.e().n(this, i);
        } else if (b == 2) {
            pm.D3(false);
            ws7.e().n(this, i);
        } else if (b == 3) {
            pm.C3(false);
            ws7.e().n(this, ws7.q4);
        }
        this.i0 = false;
        t();
        s();
    }

    @Override // iqa
    public final void g() {
        Bundle bundle;
        this.o0 = false;
        this.j0 = false;
        if (this.n0 == 0 || (bundle = this.L) == null) {
            return;
        }
        bundle.putInt("timeout", this.e0);
    }

    @Override // iqa
    public String getHeaderName() {
        byte b = this.l0;
        return (b == 3 || b == 11) ? this.b : rf6.M0(2131742136, "YourCode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iqa
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = ws7.p4;
        int i6 = this.y0.a;
        boolean z = this.j0;
        if (i6 != 11) {
            if (z) {
                return;
            }
            if ((i6 < 1 || i6 > 4) && i6 != 15) {
                return;
            }
        } else if (z) {
            return;
        }
        if (str == null) {
            str = this.f.getCode();
        }
        String str2 = str;
        boolean isEmpty = TextUtils.isEmpty(str2);
        tl6 tl6Var = this.y0;
        byte b = 0;
        if (isEmpty) {
            tl6.U1(this.f, false);
            return;
        }
        int i7 = tl6Var.a;
        if (i7 < 1 || i7 > 4 || !this.f.e) {
            if (!tl6Var.I1() || str2.equals(SmsReceiver.e)) {
                this.j0 = true;
                byte b2 = this.l0;
                if (b2 == 15) {
                    ws7.e().n(this, i5);
                } else if (b2 == 2) {
                    pm.D3(false);
                    ws7.e().n(this, i5);
                } else if (b2 == 3) {
                    ws7.e().n(this, ws7.q4);
                }
                this.i0 = false;
                tl6 tl6Var2 = this.y0;
                byte b3 = tl6Var2.J;
                byte b4 = 22;
                if (b3 == 1) {
                    this.d = tl6Var2.K;
                    uvd uvdVar = new uvd();
                    uvdVar.phone_code = str2;
                    uvdVar.phone_code_hash = this.c;
                    t();
                    ik2 ik2Var = this.f;
                    ik2Var.e = true;
                    vk2[] vk2VarArr = ik2Var.f;
                    int length = vk2VarArr.length;
                    while (b < length) {
                        vk2VarArr[b].C(0.0f);
                        b++;
                    }
                    i = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i).sendRequest(uvdVar, new sy3(this, uvdVar, b4), 2));
                    return;
                }
                if (b3 == 2) {
                    pvd pvdVar = new pvd();
                    pvdVar.phone_number = this.d;
                    pvdVar.phone_code = str2;
                    pvdVar.phone_code_hash = this.c;
                    t();
                    ik2 ik2Var2 = this.f;
                    ik2Var2.e = true;
                    for (vk2 vk2Var : ik2Var2.f) {
                        vk2Var.C(0.0f);
                    }
                    i2 = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i2).sendRequest(pvdVar, new zg5(this, (byte) 5), 2));
                    this.y0.b2(true, true);
                    return;
                }
                if (b3 == 4) {
                    this.d = tl6Var2.K;
                    t();
                    ik2 ik2Var3 = this.f;
                    ik2Var3.e = true;
                    for (vk2 vk2Var2 : ik2Var3.f) {
                        vk2Var2.C(0.0f);
                    }
                    String str3 = str2.equals(SmsReceiver.e) ? CallAudioDevice.NAME_AUTO : "manual";
                    int i8 = SmsReceiver.a;
                    i3 = ((e) this.y0).currentAccount;
                    Utilities.d.b(new ua7((Object) hoa.n(i3), (Object) this.c, (Object) str2, i8, (Object) new p(this, str2, str3, b4), (byte) 27));
                    return;
                }
                x0e x0eVar = new x0e();
                x0eVar.phone_number = this.d;
                x0eVar.phone_code = str2;
                x0eVar.phone_code_hash = this.c;
                x0eVar.auto_code_entry = this.l0 == 2 && str2.equals(SmsReceiver.e);
                t();
                ik2 ik2Var4 = this.f;
                ik2Var4.e = true;
                for (vk2 vk2Var3 : ik2Var4.f) {
                    vk2Var3.C(0.0f);
                }
                i4 = ((e) this.y0).currentAccount;
                z(ConnectionsManager.getInstance(i4).sendRequest(x0eVar, new mk6(this, x0eVar, b), 10));
                this.y0.b2(true, true);
            }
        }
    }

    @Override // iqa
    public final void j() {
        byte b = 0;
        a79 a79Var = this.a;
        if (a79Var != null) {
            a79Var.I(0);
        }
        pm.i3(new lk6(this, b), tl6.G0);
    }

    @Override // iqa
    public final void k(Bundle bundle) {
        StringBuilder sb = new StringBuilder("smsview_params_");
        byte b = this.l0;
        sb.append((int) b);
        Bundle bundle2 = bundle.getBundle(sb.toString());
        this.L = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("catchedPhone");
        if (string != null) {
            this.r0 = string;
        }
        String string2 = bundle.getString("smsview_code_" + ((int) b));
        if (string2 != null) {
            ik2 ik2Var = this.f;
            if (ik2Var.f != null) {
                ik2Var.setText(string2);
            }
        }
        int i = bundle.getInt("time");
        if (i != 0) {
            this.e0 = i;
        }
        int i2 = bundle.getInt("open");
        if (i2 != 0) {
            this.c0 = i2;
        }
    }

    @Override // iqa
    public final void l(Bundle bundle) {
        String code = this.f.getCode();
        int length = code.length();
        byte b = this.l0;
        if (length != 0) {
            bundle.putString("smsview_code_" + ((int) b), code);
        }
        String str = this.r0;
        if (str != null) {
            bundle.putString("catchedPhone", str);
        }
        if (this.L != null) {
            bundle.putBundle(loa.k(b, "smsview_params_"), this.L);
        }
        int i = this.e0;
        if (i != 0) {
            bundle.putInt("time", i);
        }
        int i2 = this.c0;
        if (i2 != 0) {
            bundle.putInt("open", i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:201:0x0569, code lost:
    
        if (r7 == 16) goto L235;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0554  */
    @Override // iqa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Bundle bundle, boolean z) {
        String X2;
        byte b;
        int i;
        String str;
        String string;
        int i2;
        String str2;
        int i3 = ws7.p4;
        byte b2 = 2;
        byte b3 = 0;
        if (bundle == null) {
            if (this.u0 == null || this.v0 == null) {
                return;
            }
            setProblemTextVisible(true);
            this.w.setVisibility(8);
            wk6 wk6Var = this.y;
            if (wk6Var != null) {
                wk6Var.setVisibility(0);
                bwe.X(this.y, ave.C6, null);
                int i4 = this.m0;
                this.y.setText(pm.J2(rf6.M0(i4 == 17 ? 2131745578 : i4 == 16 ? 2131745576 : 2131745577, null), true, pm.M(1.0f), pm.M(1.0f)));
                return;
            }
            return;
        }
        this.i0 = true;
        byte b4 = this.l0;
        if (b4 == 15) {
            ws7.e().a(this, i3);
        } else if (b4 == 2) {
            pm.D3(true);
            ws7.e().a(this, i3);
        } else if (b4 == 3) {
            pm.C3(true);
            ws7.e().a(this, ws7.q4);
            if (z) {
                pm.h3(new uj6(b2));
            }
        }
        this.L = bundle;
        this.b = bundle.getString("phone");
        this.e = bundle.getString("ephone");
        this.d = bundle.getString("phoneFormated");
        this.c = bundle.getString("phoneHash");
        this.e0 = bundle.getInt("timeout");
        this.c0 = (int) (System.currentTimeMillis() / 1000);
        this.m0 = bundle.getInt("nextType");
        this.p0 = bundle.getString("pattern");
        this.q0 = bundle.getString("prefix");
        this.s0 = bundle.getInt("length");
        this.n0 = bundle.getInt("prevType", 0);
        if (this.s0 == 0) {
            this.s0 = 5;
        }
        this.t0 = bundle.getString("url");
        this.u0 = null;
        this.v0 = null;
        this.f.b(this.s0, this.l0);
        boolean I1 = this.y0.I1();
        for (vk2 vk2Var : this.f.f) {
            vk2Var.setShowSoftInputOnFocusCompat(!I1 && (!a() || pm.E1()));
            if (I1) {
                vk2Var.setFocusable(false);
            }
            vk2Var.addTextChangedListener(new ez4(this, (byte) 10));
            vk2Var.setOnFocusChangeListener(new au0(this, (byte) 12));
        }
        int i5 = this.n0;
        ui6 ui6Var = this.h;
        if (i5 == 17) {
            ui6Var.setVisibility(0);
            this.h.setText(pm.J2(rf6.M0(2131753708, null), true, pm.M(-1.0f), pm.M(1.0f)));
        } else if (i5 == 16) {
            ui6Var.setVisibility(0);
            this.h.setText(pm.J2(rf6.M0(2131753707, null), true, pm.M(-1.0f), pm.M(1.0f)));
        } else {
            ui6Var.setVisibility(8);
        }
        if (this.b != null) {
            String f = oc8.g().f(this.b);
            tl6 tl6Var = this.y0;
            if (tl6Var.J == 1) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(rf6.a0("CancelAccountResetInfo2", null, 2131752530, oc8.g().f("+" + f))));
                int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '*');
                int lastIndexOf = TextUtils.lastIndexOf(spannableStringBuilder, '*');
                if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                    this.n.setMovementMethod(new lm(b3));
                    spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                    spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                    spannableStringBuilder.setSpan(new eff("tg://settings/change_number", (qte) null), indexOf, lastIndexOf - 1, 33);
                }
                X2 = spannableStringBuilder;
            } else if (tl6Var.I1() && this.l0 == 2) {
                X2 = pm.X2(rf6.a0(null, null, 2131744818, rf6.a(f)));
            } else {
                byte b5 = this.l0;
                X2 = b5 == 1 ? pm.X2(rf6.a0("SentAppCodeWithPhone", null, 2131745094, rf6.a(f))) : b5 == 2 ? pm.X2(rf6.a0("SentSmsCode", null, 2131745090, rf6.a(f))) : b5 == 3 ? pm.X2(rf6.a0("SentCallCode", null, 2131745093, rf6.a(f))) : b5 == 4 ? pm.X2(rf6.a0("SentCallOnly", null, 2131745092, rf6.a(f))) : b5 == 15 ? pm.X2(rf6.a0("SentFragmentCode", null, 2131745091, rf6.a(f))) : "";
            }
            this.n.setText(X2);
            byte b6 = this.l0;
            if (b6 != 15) {
                if (b6 == 1) {
                    int i6 = this.m0;
                    if (i6 == 3 || i6 == 4 || i6 == 11) {
                        this.y.setText(rf6.M0(2131751367, null));
                    } else {
                        wk6 wk6Var2 = this.y;
                        if (i6 == 15) {
                            wk6Var2.setText(rf6.M0(2131751370, null));
                        } else if (i6 == 0) {
                            wk6Var2.setText(rf6.M0(2131751372, null));
                        } else {
                            wk6Var2.setText(rf6.M0(2131751366, null));
                        }
                    }
                } else {
                    this.y.setText(rf6.M0(2131751372, null));
                }
                if (this.y0.J == 4) {
                    this.y.setText(rf6.M0(2131744831, null));
                }
            }
            if (this.y0.I1()) {
                pm.x1(this.f.f[0]);
            } else if (this.l0 != 3) {
                this.y0.d2(this.f.f[0]);
                this.f.f[0].requestFocus();
            } else {
                pm.x1(this.f.f[0]);
            }
            t();
            s();
            this.g0 = System.currentTimeMillis();
            byte b7 = this.l0;
            if (b7 == 1) {
                setProblemTextVisible(true);
                this.w.setVisibility(8);
                wk6 wk6Var3 = this.y;
                if (wk6Var3 != null) {
                    wk6Var3.setVisibility(0);
                }
            } else if (b7 == 3) {
                int i7 = this.m0;
                if (i7 == 4 || i7 == 2) {
                    i2 = 2131744789;
                } else {
                    i2 = 2131744789;
                    if (i7 != 17 && i7 != 16 && i7 != 11) {
                        this.w.setVisibility(8);
                        if (z) {
                            String str3 = this.p0;
                            try {
                                Cursor query = a.b.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "date"}, "type IN (3,1,5)", null, Build.VERSION.SDK_INT >= 26 ? "date DESC" : "date DESC LIMIT 5");
                                while (query.moveToNext()) {
                                    try {
                                        String string2 = query.getString(0);
                                        long j = query.getLong(1);
                                        if (n21.a) {
                                            qe4.d("number = " + string2);
                                        }
                                        if (Math.abs(System.currentTimeMillis() - j) < 3600000 && pm.x(str3, string2)) {
                                            query.close();
                                            str2 = string2;
                                            break;
                                        }
                                    } finally {
                                    }
                                }
                                query.close();
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                        }
                        str2 = null;
                        if (str2 == null) {
                            h(str2);
                        } else {
                            String str4 = this.r0;
                            if (str4 != null) {
                                h(str4);
                            } else {
                                int i8 = this.m0;
                                if (i8 == 4 || i8 == 2 || i8 == 17 || i8 == 16 || i8 == 11) {
                                    r();
                                }
                            }
                        }
                    }
                }
                setProblemTextVisible(false);
                this.w.setVisibility(0);
                this.y.setVisibility(8);
                int i9 = this.m0;
                if (i9 == 4 || i9 == 11) {
                    this.w.setText(rf6.a0("CallAvailableIn", null, 2131752573, 1, 0));
                } else if (i9 == 2 || i9 == 17 || i9 == 16) {
                    this.w.setText(rf6.a0("SmsAvailableIn", null, i2, 1, 0));
                }
                if (z) {
                }
                str2 = null;
                if (str2 == null) {
                }
            } else {
                if (b7 == 2) {
                    int i10 = this.m0;
                    if (i10 == 2 || i10 == 17) {
                        i = 16;
                    } else {
                        i = 16;
                        b = (i10 == 16 || i10 == 4 || i10 == 3) ? (byte) 4 : (byte) 4;
                    }
                    if (i10 == 2 || i10 == 17 || i10 == i) {
                        this.w.setText(rf6.a0("SmsAvailableIn", null, 2131744789, 1, 0));
                    } else {
                        this.w.setText(rf6.a0("CallAvailableIn", null, 2131752573, 2, 0));
                    }
                    setProblemTextVisible(this.e0 < 1000);
                    this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                    wk6 wk6Var4 = this.y;
                    if (wk6Var4 != null) {
                        wk6Var4.setVisibility(this.e0 < 1000 ? 0 : 8);
                    }
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                    String string3 = sharedPreferences.getString("sms_hash", null);
                    if (!TextUtils.isEmpty(string3) && (string = sharedPreferences.getString("sms_hash_code", null)) != null) {
                        if (string.contains(string3 + "|") && !this.y0.y) {
                            str = string.substring(string.indexOf(ws7.H1) + 1);
                            if (str == null) {
                                this.f.setCode(str);
                                h(null);
                            } else {
                                r();
                            }
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                }
                if (b7 == b) {
                    int i11 = this.m0;
                    int i12 = (i11 == 2 || i11 == 17 || i11 == 11) ? 16 : 16;
                    if (i11 == 2 || i11 == 17 || i11 == i12) {
                        this.w.setText(rf6.a0("SmsAvailableIn", null, 2131744789, 1, 0));
                    } else {
                        this.w.setText(rf6.a0("CallAvailableIn", null, 2131752573, 2, 0));
                    }
                    setProblemTextVisible(this.e0 < 1000);
                    this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                    wk6 wk6Var5 = this.y;
                    if (wk6Var5 != null) {
                        wk6Var5.setVisibility(this.e0 < 1000 ? 0 : 8);
                    }
                    r();
                }
                if (b7 == 11) {
                    int i13 = this.m0;
                    if (i13 == 4 || i13 == 2 || i13 == 17 || i13 == 16 || i13 == 11) {
                        setProblemTextVisible(false);
                        this.w.setVisibility(0);
                        this.y.setVisibility(8);
                        int i14 = this.m0;
                        if (i14 == 4 || i14 == 11) {
                            this.w.setText(rf6.a0("CallAvailableIn", null, 2131752573, 1, 0));
                        } else if (i14 == 2 || i14 == 17 || i14 == 16) {
                            this.w.setText(rf6.a0("SmsAvailableIn", null, 2131744789, 1, 0));
                        }
                        r();
                    }
                } else {
                    this.w.setVisibility(8);
                    wk6 wk6Var6 = this.y;
                    if (wk6Var6 != null) {
                        wk6Var6.setVisibility(0);
                    }
                    setProblemTextVisible(false);
                    q();
                }
            }
            if (this.l0 == 11) {
                String str5 = this.q0;
                for (int i15 = 0; i15 < this.s0; i15++) {
                    str5 = of4.r(str5, "0");
                }
                String f2 = oc8.g().f("+" + str5);
                for (int i16 = 0; i16 < this.s0; i16++) {
                    int lastIndexOf2 = f2.lastIndexOf("0");
                    if (lastIndexOf2 >= 0) {
                        f2 = f2.substring(0, lastIndexOf2);
                    }
                }
                this.M.setText(f2.replaceAll("\\)", "").replaceAll("\\(", ""));
            }
        }
    }

    public final void o(Runnable runnable) {
        if (this.l0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            ik2 ik2Var = this.f;
            if (i >= ik2Var.f.length) {
                ik2Var.postDelayed(new mj6((Object) this, (Object) runnable, (byte) 7), (r2.length * 75) + 400);
                return;
            } else {
                ik2Var.postDelayed(new rk6(this, i, (byte) 2), i * 75);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        vk2[] vk2VarArr;
        super.onConfigurationChanged(configuration);
        ik2 ik2Var = this.f;
        if (ik2Var == null || (vk2VarArr = ik2Var.f) == null) {
            return;
        }
        for (vk2 vk2Var : vk2VarArr) {
            vk2Var.setShowSoftInputOnFocusCompat(!a() || pm.E1());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.x0);
    }

    public final void q() {
        if (this.b0 != null) {
            return;
        }
        this.f0 = 15000;
        int i = this.e0;
        if (i > 15000) {
            this.f0 = i;
        }
        this.b0 = new Timer();
        this.h0 = System.currentTimeMillis();
        this.b0.schedule(new xk6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.a0 != null) {
            return;
        }
        int i = ave.x6;
        wk6 wk6Var = this.w;
        bwe.X(wk6Var, i, null);
        wk6Var.setTag(R.id.color_key_tag, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new xk6(this, (byte) 1), 0L, 1000L);
    }

    public final void s() {
        try {
            synchronized (this.d0) {
                Timer timer = this.b0;
                if (timer != null) {
                    timer.cancel();
                    this.b0 = null;
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void t() {
        wk6 wk6Var = this.w;
        int i = ave.x6;
        bwe.X(wk6Var, i, null);
        this.w.setTag(R.id.color_key_tag, Integer.valueOf(i));
        try {
            synchronized (this.d0) {
                Timer timer = this.a0;
                if (timer != null) {
                    timer.cancel();
                    this.a0 = null;
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:2|3|(1:5)(1:89)|6|7|8|9|(1:11)(1:86)|(1:85)|(1:82)|(3:19|(4:22|(5:24|25|(1:27)(1:31)|28|29)(1:32)|30|20)|33)|35|36|(4:73|74|(1:76)(1:79)|77)(1:38)|39|40|41|(2:43|(13:45|46|47|48|(1:50)|51|(1:67)(1:55)|56|(1:58)(1:66)|59|(1:61)|62|64))|71|46|47|48|(0)|51|(1:53)|67|56|(0)(0)|59|(0)|62|64) */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x024d A[Catch: Exception -> 0x0281, TryCatch #4 {Exception -> 0x0281, blocks: (B:3:0x0005, B:6:0x006f, B:35:0x017f, B:39:0x01bb, B:46:0x01d9, B:51:0x01f1, B:55:0x0210, B:56:0x021b, B:59:0x023f, B:61:0x024d, B:62:0x025a, B:38:0x01b8, B:81:0x01b4, B:88:0x017c, B:9:0x00c8, B:11:0x00d4, B:13:0x00dc, B:16:0x00ec, B:19:0x00f8, B:20:0x00fc, B:22:0x0102, B:25:0x0112, B:28:0x0172, B:31:0x016e, B:82:0x00f2, B:85:0x00e6, B:74:0x0187, B:76:0x019d, B:79:0x01af), top: B:2:0x0005, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(Context context) {
        boolean z;
        int i;
        String str;
        WifiManager wifiManager;
        try {
            boolean z2 = false;
            PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
            Locale locale = Locale.US;
            String str2 = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse("mailto:"));
            intent.putExtra("android.intent.extra.EMAIL", new String[]{"sms@telegram.org"});
            StringBuilder sb = new StringBuilder();
            sb.append(this.e);
            sb.append(" Android Registration/Login Issue ");
            sb.append(str2);
            sb.append(this.y0.e ? " #paidauth" : "");
            intent.putExtra("android.intent.extra.SUBJECT", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Technical Details (PLEASE DO NOT EDIT OR REMOVE)\n");
            sb2.append("Device: ");
            sb2.append(Build.MANUFACTURER);
            sb2.append(" ");
            sb2.append(Build.MODEL);
            sb2.append("\n");
            sb2.append("OS version: SDK ");
            int i2 = Build.VERSION.SDK_INT;
            sb2.append(i2);
            sb2.append("\n");
            sb2.append("Locale: ");
            sb2.append(Locale.getDefault());
            sb2.append("\n");
            sb2.append("\n");
            sb2.append("Target Phone: +");
            sb2.append(this.d);
            sb2.append("\n");
            sb2.append("\n");
            try {
                SubscriptionManager from = SubscriptionManager.from(getContext());
                List<SubscriptionInfo> completeActiveSubscriptionInfoList = i2 >= 30 ? from.getCompleteActiveSubscriptionInfoList() : null;
                if ((completeActiveSubscriptionInfoList == null || completeActiveSubscriptionInfoList.isEmpty()) && i2 >= 28) {
                    completeActiveSubscriptionInfoList = from.getAccessibleSubscriptionInfoList();
                }
                if (completeActiveSubscriptionInfoList == null || completeActiveSubscriptionInfoList.isEmpty()) {
                    completeActiveSubscriptionInfoList = from.getActiveSubscriptionInfoList();
                }
                if (completeActiveSubscriptionInfoList != null) {
                    for (SubscriptionInfo subscriptionInfo : completeActiveSubscriptionInfoList) {
                        String number = subscriptionInfo.getNumber();
                        if (!TextUtils.isEmpty(number)) {
                            String str3 = "SIM" + subscriptionInfo.getSimSlotIndex();
                            sb2.append(str3);
                            sb2.append(".Phone: ");
                            sb2.append(number);
                            sb2.append("\n");
                            sb2.append(str3);
                            sb2.append(".MCC: ");
                            sb2.append(subscriptionInfo.getMcc());
                            sb2.append("\n");
                            sb2.append(str3);
                            sb2.append(".MNC: ");
                            sb2.append(subscriptionInfo.getMnc());
                            sb2.append("\n");
                            sb2.append(str3);
                            sb2.append(".Carrier: ");
                            sb2.append(TextUtils.isEmpty(subscriptionInfo.getCarrierName()) ? "unknown" : subscriptionInfo.getCarrierName());
                            sb2.append("\n\n");
                        }
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(TelephonyManager.class);
                    SignalStrength signalStrength = telephonyManager.getSignalStrength();
                    if (signalStrength != null) {
                        sb2.append("Signal: ");
                        sb2.append(signalStrength.getLevel());
                        sb2.append("/4\n");
                    } else {
                        sb2.append("Signal: unknown\n");
                    }
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            } else {
                sb2.append("Signal: unknown\n");
            }
            sb2.append("Wi-Fi: ");
            Typeface typeface = pm.a;
            try {
                wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            } catch (Exception unused) {
            }
            if (wifiManager != null) {
                if (wifiManager.isWifiEnabled()) {
                    z = true;
                    sb2.append(z);
                    sb2.append("\n");
                    sb2.append("Airplane Mode: ");
                    if (Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0) {
                        z2 = true;
                    }
                    sb2.append(z2);
                    sb2.append("\n");
                    sb2.append("\n");
                    sb2.append("App: ");
                    sb2.append((int) n21.d);
                    sb2.append("\n");
                    i = packageInfo.versionCode % 10;
                    if (i != 1 || i == 2) {
                        str = "store";
                    } else {
                        a.t();
                        a.m();
                        str = "beta";
                    }
                    sb2.append("App version: ");
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    sb2.append("\n");
                    sb2.append("\n");
                    sb2.append("Issue: ");
                    sb2.append(!this.y0.e ? "no_otp" : "no_otp_paid");
                    sb2.append("\n");
                    if (!TextUtils.isEmpty(this.k0)) {
                        sb2.append("Error: ");
                        sb2.append(this.k0);
                        sb2.append("\n");
                    }
                    sb2.append("\n\n================================================\n");
                    sb2.append("WRITE YOUR COMMENT HERE:\n");
                    sb2.append("\n");
                    sb2.append("\n");
                    intent.putExtra("android.intent.extra.TEXT", sb2.toString());
                    getContext().startActivity(Intent.createChooser(intent, "Send email..."));
                }
            }
            z = false;
            sb2.append(z);
            sb2.append("\n");
            sb2.append("Airplane Mode: ");
            if (Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0) {
            }
            sb2.append(z2);
            sb2.append("\n");
            sb2.append("\n");
            sb2.append("App: ");
            sb2.append((int) n21.d);
            sb2.append("\n");
            i = packageInfo.versionCode % 10;
            if (i != 1) {
            }
            str = "store";
            sb2.append("App version: ");
            sb2.append(str2);
            sb2.append(" ");
            sb2.append(str);
            sb2.append("\n");
            sb2.append("\n");
            sb2.append("Issue: ");
            sb2.append(!this.y0.e ? "no_otp" : "no_otp_paid");
            sb2.append("\n");
            if (!TextUtils.isEmpty(this.k0)) {
            }
            sb2.append("\n\n================================================\n");
            sb2.append("WRITE YOUR COMMENT HERE:\n");
            sb2.append("\n");
            sb2.append("\n");
            intent.putExtra("android.intent.extra.TEXT", sb2.toString());
            getContext().startActivity(Intent.createChooser(intent, "Send email..."));
        } catch (Exception unused2) {
            this.y0.P1(rf6.M0(R.string.AppName, null), rf6.M0(2131747735, "NoMailInstalled"));
        }
    }

    @Override // iqa
    public final void updateColors() {
        int v0 = ave.v0(null, this.y0.J == 1 ? ave.A6 : ave.x6, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(ave.v0(null, ave.J9, false));
        int i = ave.A6;
        this.r.setTextColor(ave.v0(null, i, false));
        byte b = this.l0;
        if (b == 11) {
            int i2 = ave.s6;
            this.N.setTextColor(ave.v0(null, i2, false));
            this.O.setTextColor(ave.v0(null, i2, false));
            int v02 = ave.v0(null, ave.f6, false);
            int i3 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            tl6.B1(this.P, v02, i3, mode);
            this.R = v02;
            int v03 = ave.v0(null, i, false);
            tl6.B1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(ave.v0(null, i, false));
        }
        p(this.a);
        p(this.T);
        p(this.U);
        p(this.V);
        ik2 ik2Var = this.f;
        if (ik2Var != null) {
            ik2Var.invalidate();
        }
        wk6 wk6Var = this.w;
        Integer num = (Integer) wk6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(ave.x6);
        }
        wk6Var.setTextColor(ave.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(ave.v0(null, ave.k6, false));
        }
        this.I.setTextColor(ave.v0(null, ave.k7, false));
    }

    public final void v() {
        int i;
        if (this.j0 || this.o0) {
            return;
        }
        tl6 tl6Var = this.y0;
        if (tl6Var.x0) {
            return;
        }
        this.o0 = true;
        this.w.invalidate();
        this.y.invalidate();
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.b);
        bundle.putString("ephone", this.e);
        bundle.putString("phoneFormated", this.d);
        bundle.putInt("prevType", this.l0);
        this.j0 = true;
        t0e t0eVar = new t0e();
        t0eVar.phone_number = this.d;
        t0eVar.phone_code_hash = this.c;
        i = ((e) tl6Var).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(t0eVar, new qk6(this, bundle, (byte) 1), 10));
    }

    public final void w(String str, j6c j6cVar, l6c l6cVar, String str2, boolean z) {
        int i;
        vvd vvdVar = new vvd();
        vvdVar.phone_code = str;
        vvdVar.phone_code_hash = this.c;
        vvdVar.sim = j6cVar;
        vvdVar.status = l6cVar;
        i = ((e) this.y0).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(vvdVar, new pk6(this, l6cVar, j6cVar, str2, z, str, vvdVar), 2));
    }

    public final void x() {
        ik2 ik2Var = this.f;
        try {
            ik2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            vk2[] vk2VarArr = ik2Var.f;
            if (i >= vk2VarArr.length) {
                break;
            }
            vk2VarArr[i].setText("");
            ik2Var.f[i].B(1.0f);
            i++;
        }
        dj6 dj6Var = this.x;
        if (dj6Var.getCurrentView() != this.I) {
            dj6Var.showNext();
        }
        ik2Var.f[0].requestFocus();
        pm.F3(this.l0 == 11 ? 3.5f : 10.0f, ik2Var, new lk6(this, (byte) 7));
        lk6 lk6Var = this.x0;
        removeCallbacks(lk6Var);
        postDelayed(lk6Var, 5000L);
        this.w0 = true;
    }

    public final void y(boolean z) {
        byte b = 1;
        if (this.T == null) {
            this.y0.O1(z, true);
            return;
        }
        if (this.W) {
            this.W = false;
            this.s.setAutoRepeat(false);
            a79 a79Var = this.U;
            a79Var.G(0);
            a79Var.O(a79Var.e[0] - 1, new lk6(this, b));
        }
    }

    public final void z(int i) {
        a79 a79Var = this.T;
        if (a79Var == null) {
            this.y0.R1(i, true);
            return;
        }
        if (this.W) {
            return;
        }
        this.W = true;
        a79 a79Var2 = this.a;
        byte b = 0;
        if (a79Var2.e0 != a79Var2.e[0] - 1) {
            a79Var2.v0 = new rk6(this, i, b);
            return;
        }
        a79Var.v0 = new lk6(this, (byte) 3);
        d79 d79Var = this.s;
        d79Var.setAutoRepeat(false);
        a79Var.J(0, false, false);
        d79Var.setAnimation(a79Var);
        d79Var.d();
    }
}
