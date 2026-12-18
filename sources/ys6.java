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
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ys6 extends r4b implements r18 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final ei9 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final bi9 T;
    public final bi9 U;
    public final bi9 V;
    public boolean W;
    public final bi9 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final on2 f;
    public int f0;
    public double g0;
    public final vq6 h;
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
    public final ei9 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public TLRPC.TL_auth_sentCode v0;
    public final ws6 w;
    public boolean w0;
    public final er6 x;
    public final js6 x0;
    public final ws6 y;
    public final /* synthetic */ ut6 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0490  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ys6(ut6 ut6Var, Context context, int i) {
        super(context);
        bi9 bi9Var;
        ViewGroup viewGroup;
        this.y0 = ut6Var;
        this.d0 = new Object();
        this.e0 = 60000;
        this.f0 = 15000;
        this.k0 = "";
        byte b = 0;
        this.o0 = false;
        this.p0 = "*";
        this.q0 = "";
        this.x0 = new js6(this, (byte) 2);
        this.l0 = i;
        final byte b2 = 1;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(cm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.r = textView2;
        xv2.t(textView2, 1, 18.0f);
        textView2.setGravity(on6.a0 ? 5 : 3);
        textView2.setLineSpacing(cm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        String M0 = ut6Var.J != 1 ? null : on6.M0(2131752563, null);
        if (i == 11) {
            textView2.setText(M0 == null ? on6.M0(2131748086, null) : M0);
            FrameLayout frameLayout = new FrameLayout(context);
            ImageView imageView = new ImageView(context);
            this.P = imageView;
            ImageView imageView2 = new ImageView(context);
            this.Q = imageView2;
            frameLayout.addView(imageView);
            frameLayout.addView(imageView2);
            imageView.setImageResource(R.drawable.login_arrow1);
            imageView2.setImageResource(R.drawable.login_phone1);
            addView(frameLayout, zdf.t(64, 64, 1, 0, 16, 0, 0));
            addView(textView2, zdf.t(-2, -2, 49, 0, 8, 0, 0));
            TextView textView3 = new TextView(context);
            this.N = textView3;
            textView3.setTextSize(1, 14.0f);
            textView3.setGravity(1);
            textView3.setLineSpacing(cm.M(2.0f), 1.0f);
            textView3.setText(cm.V2(on6.M0(2131748088, null)));
            addView(textView3, zdf.t(-1, -2, 49, 36, 16, 36, 0));
            vs6 vs6Var = new vs6(this, context, b);
            this.f = vs6Var;
            LinearLayout k = le9.k(context, 0);
            TextView textView4 = new TextView(context);
            this.M = textView4;
            textView4.setTextSize(1, 20.0f);
            textView4.setMaxLines(1);
            textView4.setTypeface(cm.o());
            textView4.setPadding(0, 0, 0, 0);
            textView4.setGravity(16);
            k.addView(textView4, zdf.t(-2, -1, 16, 0, 0, 4, 0));
            k.addView(vs6Var, zdf.o(-2, -1));
            addView(k, zdf.t(-2, 34, 1, 0, 28, 0, 0));
            TextView textView5 = new TextView(context);
            this.O = textView5;
            textView5.setTextSize(1, 14.0f);
            textView5.setGravity(1);
            textView5.setLineSpacing(cm.M(2.0f), 1.0f);
            textView5.setText(cm.V2(on6.M0(2131748087, null)));
            addView(textView5, zdf.t(-1, -2, 49, 36, 28, 36, 12));
        } else {
            int i2 = 64;
            if (i == 3) {
                textView.setGravity(1);
                ViewGroup frameLayout2 = new FrameLayout(context);
                addView(frameLayout2, zdf.l(1.0f, -1, 0));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(1);
                frameLayout2.addView(linearLayout, zdf.e(-1, -2, 17));
                ((FrameLayout.LayoutParams) linearLayout.getLayoutParams()).bottomMargin = cm.R1() ? 0 : cm.m;
                FrameLayout frameLayout3 = new FrameLayout(context);
                linearLayout.addView(frameLayout3, zdf.e(-2, -2, 1));
                ei9 ei9Var = new ei9(context);
                this.s = ei9Var;
                bi9 bi9Var2 = new bi9(R.raw.phone_flash_call, cm.M(64.0f), cm.M(64.0f), true, null);
                this.a = bi9Var2;
                ei9Var.setAnimation(bi9Var2);
                frameLayout3.addView(ei9Var, zdf.c(64.0f, 64));
                textView2.setText(M0 == null ? on6.M0(2131742246, null) : M0);
                linearLayout.addView(textView2, zdf.t(-2, -2, 1, 0, 16, 0, 0));
                linearLayout.addView(textView, zdf.t(-2, -2, 1, 0, 8, 0, 0));
                viewGroup = frameLayout2;
                if (i != 11) {
                    vs6 vs6Var2 = new vs6(this, context, b2);
                    this.f = vs6Var2;
                    addView(vs6Var2, zdf.t(-2, 42, 1, 0, 32, 0, 0));
                }
                if (i == 3) {
                    this.f.setVisibility(8);
                }
                vq6 vq6Var = new vq6(ut6Var, context);
                this.h = vq6Var;
                int i3 = j6c.C6;
                m7c.G(vq6Var, i3, null);
                m7c.X(vq6Var, i3, ut6Var.getResourceProvider());
                vq6Var.setTextSize(1, 14.0f);
                vq6Var.setLineSpacing(cm.M(2.0f), 1.0f);
                vq6Var.setPadding(cm.M(14.0f), cm.M(8.0f), cm.M(14.0f), cm.M(16.0f));
                final byte b3 = 0;
                vq6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ss6
                    public final /* synthetic */ ys6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b4 = b3;
                        ys6 ys6Var = this.b;
                        switch (b4) {
                            case 0:
                                ys6Var.c(true);
                                break;
                            case 1:
                                ws6 ws6Var = ys6Var.w;
                                if (ys6Var.e0 <= 0 || ys6Var.a0 == null) {
                                    ys6Var.o0 = true;
                                    ws6Var.invalidate();
                                    m7c.X(ws6Var, j6c.C6, null);
                                    int i5 = ys6Var.m0;
                                    byte b5 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            cm.B3(false);
                                            v18.e().n(ys6Var, v18.l4);
                                            ys6Var.i0 = false;
                                            ys6Var.s();
                                            ys6Var.o0 = false;
                                            ys6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            ws6Var.setText(on6.M0(2131752572, null));
                                        } else {
                                            ws6Var.setText(on6.M0(2131745175, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", ys6Var.b);
                                        bundle.putString("ephone", ys6Var.e);
                                        bundle.putString("phoneFormated", ys6Var.d);
                                        bundle.putInt("prevType", ys6Var.l0);
                                        ys6Var.q();
                                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                        tL_auth_resendCode.phone_number = ys6Var.d;
                                        tL_auth_resendCode.phone_code_hash = ys6Var.c;
                                        i4 = ((e) ys6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new ns6(ys6Var, bundle, b5), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    ys6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ys6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                addView(vq6Var, zdf.t(-2, -2, 1, 0, 18, 0, 0));
                vq6Var.setVisibility(8);
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.H = frameLayout4;
                ws6 ws6Var = new ws6(this, context, (byte) 0);
                this.w = ws6Var;
                m7c.G(ws6Var, i3, null);
                ws6Var.setLineSpacing(cm.M(2.0f), 1.0f);
                ws6Var.setPadding(cm.M(14.0f), cm.M(8.0f), cm.M(14.0f), cm.M(16.0f));
                ws6Var.setTextSize(1, 15.0f);
                ws6Var.setGravity(51);
                ws6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ss6
                    public final /* synthetic */ ys6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4;
                        byte b4 = b2;
                        ys6 ys6Var = this.b;
                        switch (b4) {
                            case 0:
                                ys6Var.c(true);
                                break;
                            case 1:
                                ws6 ws6Var2 = ys6Var.w;
                                if (ys6Var.e0 <= 0 || ys6Var.a0 == null) {
                                    ys6Var.o0 = true;
                                    ws6Var2.invalidate();
                                    m7c.X(ws6Var2, j6c.C6, null);
                                    int i5 = ys6Var.m0;
                                    byte b5 = 0;
                                    if (i5 != 4 && i5 != 2 && i5 != 17 && i5 != 16 && i5 != 11 && i5 != 15) {
                                        if (i5 == 3) {
                                            cm.B3(false);
                                            v18.e().n(ys6Var, v18.l4);
                                            ys6Var.i0 = false;
                                            ys6Var.s();
                                            ys6Var.o0 = false;
                                            ys6Var.v();
                                            break;
                                        }
                                    } else {
                                        if (i5 == 4 || i5 == 11) {
                                            ws6Var2.setText(on6.M0(2131752572, null));
                                        } else {
                                            ws6Var2.setText(on6.M0(2131745175, null));
                                        }
                                        Bundle bundle = new Bundle();
                                        bundle.putString("phone", ys6Var.b);
                                        bundle.putString("ephone", ys6Var.e);
                                        bundle.putString("phoneFormated", ys6Var.d);
                                        bundle.putInt("prevType", ys6Var.l0);
                                        ys6Var.q();
                                        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                        tL_auth_resendCode.phone_number = ys6Var.d;
                                        tL_auth_resendCode.phone_code_hash = ys6Var.c;
                                        i4 = ((e) ys6Var.y0).currentAccount;
                                        ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new ns6(ys6Var, bundle, b5), 10);
                                        break;
                                    }
                                }
                                break;
                            default:
                                try {
                                    ys6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ys6Var.t0)));
                                    break;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    return;
                                }
                        }
                    }
                });
                frameLayout4.addView(ws6Var, zdf.e(-2, -2, 49));
                er6 er6Var = new er6(context, b2);
                this.x = er6Var;
                if (i == 15) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                    Interpolator interpolator = ry3.e;
                    loadAnimation.setInterpolator(interpolator);
                    er6Var.setInAnimation(loadAnimation);
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                    loadAnimation2.setInterpolator(interpolator);
                    er6Var.setOutAnimation(loadAnimation2);
                    ws6 ws6Var2 = new ws6(this, context, (byte) 1);
                    this.y = ws6Var2;
                    ws6Var2.setLineSpacing(cm.M(2.0f), 1.0f);
                    ws6Var2.setTextSize(1, 15.0f);
                    ws6Var2.setGravity(49);
                    ws6Var2.setPadding(cm.M(14.0f), cm.M(8.0f), cm.M(14.0f), cm.M(16.0f));
                    frameLayout4.addView(ws6Var2, zdf.e(-1, -2, 17));
                    er6Var.addView(frameLayout4, zdf.e(-2, -2, 17));
                } else {
                    Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.scale_in);
                    Interpolator interpolator2 = i83.f;
                    loadAnimation3.setInterpolator(interpolator2);
                    er6Var.setInAnimation(loadAnimation3);
                    Animation loadAnimation4 = AnimationUtils.loadAnimation(context, R.anim.scale_out);
                    loadAnimation4.setInterpolator(interpolator2);
                    er6Var.setOutAnimation(loadAnimation4);
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    this.J = linearLayout2;
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                    int M = cm.M(6.0f);
                    int i4 = j6c.Fi;
                    int v0 = j6c.v0(null, i4, false);
                    int i5 = j6c.K9;
                    int v02 = j6c.v0(null, i5, false);
                    w2a g0 = j6c.g0(M, M, M, M, v0, v02, v02);
                    i7c M2 = m7c.M(i4);
                    i7c M3 = m7c.M(i5);
                    linearLayout2.setBackground(g0);
                    m7c.j(linearLayout2, g0, M2, M3, null);
                    final byte b4 = 2;
                    linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: ss6
                        public final /* synthetic */ ys6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i42;
                            byte b42 = b4;
                            ys6 ys6Var = this.b;
                            switch (b42) {
                                case 0:
                                    ys6Var.c(true);
                                    break;
                                case 1:
                                    ws6 ws6Var22 = ys6Var.w;
                                    if (ys6Var.e0 <= 0 || ys6Var.a0 == null) {
                                        ys6Var.o0 = true;
                                        ws6Var22.invalidate();
                                        m7c.X(ws6Var22, j6c.C6, null);
                                        int i52 = ys6Var.m0;
                                        byte b5 = 0;
                                        if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                            if (i52 == 3) {
                                                cm.B3(false);
                                                v18.e().n(ys6Var, v18.l4);
                                                ys6Var.i0 = false;
                                                ys6Var.s();
                                                ys6Var.o0 = false;
                                                ys6Var.v();
                                                break;
                                            }
                                        } else {
                                            if (i52 == 4 || i52 == 11) {
                                                ws6Var22.setText(on6.M0(2131752572, null));
                                            } else {
                                                ws6Var22.setText(on6.M0(2131745175, null));
                                            }
                                            Bundle bundle = new Bundle();
                                            bundle.putString("phone", ys6Var.b);
                                            bundle.putString("ephone", ys6Var.e);
                                            bundle.putString("phoneFormated", ys6Var.d);
                                            bundle.putInt("prevType", ys6Var.l0);
                                            ys6Var.q();
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ys6Var.d;
                                            tL_auth_resendCode.phone_code_hash = ys6Var.c;
                                            i42 = ((e) ys6Var.y0).currentAccount;
                                            ConnectionsManager.getInstance(i42).sendRequest(tL_auth_resendCode, new ns6(ys6Var, bundle, b5), 10);
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    try {
                                        ys6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ys6Var.t0)));
                                        break;
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                        return;
                                    }
                            }
                        }
                    });
                    er6Var.addView(linearLayout2, zdf.c(52.0f, -1));
                    ei9 ei9Var2 = new ei9(context);
                    this.K = ei9Var2;
                    ei9Var2.f(R.raw.fragment, 36, 36, null);
                    linearLayout2.addView(ei9Var2, zdf.t(36, 36, 16, 0, 0, 2, 0));
                    TextView textView6 = new TextView(context);
                    textView6.setText(on6.M0(2131747411, null));
                    textView6.setTextColor(-1);
                    textView6.setTextSize(1, 15.0f);
                    textView6.setGravity(17);
                    textView6.setTypeface(cm.o());
                    linearLayout2.addView(textView6);
                }
                TextView textView7 = new TextView(context);
                this.I = textView7;
                textView7.setText(on6.M0(2131742280, null));
                textView7.setLineSpacing(cm.M(2.0f), 1.0f);
                textView7.setTextSize(1, 15.0f);
                textView7.setGravity(49);
                textView7.setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
                er6Var.addView(textView7, zdf.e(-2, -2, 17));
                if (viewGroup != null) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.addView(er6Var, zdf.d(i == 15 ? -1 : -2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                    addView(frameLayout5, zdf.l(1.0f, -1, 0));
                } else {
                    viewGroup.addView(er6Var, zdf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                e29.w(er6Var);
                if (i == 15) {
                    this.y.setOnClickListener(new k36(this, context, (byte) 12));
                    return;
                }
                return;
            }
            textView.setGravity(49);
            FrameLayout frameLayout6 = new FrameLayout(context);
            addView(frameLayout6, zdf.t(-2, -2, 49, 0, 16, 0, 0));
            if (i == 1) {
                i2 = 128;
                float f = 128;
                bi9Var = new bi9(R.raw.code_laptop, cm.M(f), cm.M(f), true, null);
                this.a = bi9Var;
            } else {
                float f2 = 64;
                bi9 bi9Var3 = new bi9(R.raw.sms_incoming_info, cm.M(f2), cm.M(f2), true, null);
                this.a = bi9Var3;
                this.T = new bi9(R.raw.phone_stars_to_dots, cm.M(f2), cm.M(f2), true, null);
                this.U = new bi9(R.raw.phone_dots, cm.M(f2), cm.M(f2), true, null);
                this.V = new bi9(R.raw.phone_dots_to_stars, cm.M(f2), cm.M(f2), true, null);
                bi9Var = bi9Var3;
            }
            ei9 ei9Var3 = new ei9(context);
            this.s = ei9Var3;
            ei9Var3.setAnimation(bi9Var);
            if (i == 1 && !cm.P1()) {
                ei9Var3.setTranslationY(-cm.M(24.0f));
            }
            frameLayout6.addView(ei9Var3, zdf.d(i2, i2, 51, 0.0f, 0.0f, 0.0f, (i != 1 || cm.P1()) ? 0.0f : -cm.M(16.0f)));
            if (M0 == null) {
                M0 = on6.M0(i == 1 ? 2131745170 : 2131745164, null);
            }
            textView2.setText(M0);
            addView(textView2, zdf.t(-2, -2, 49, 0, 18, 0, 0));
            int i6 = i == 15 ? 16 : 0;
            addView(textView, zdf.t(-2, -2, 49, i6, 17, i6, 0));
        }
        viewGroup = null;
        if (i != 11) {
        }
        if (i == 3) {
        }
        vq6 vq6Var2 = new vq6(ut6Var, context);
        this.h = vq6Var2;
        int i32 = j6c.C6;
        m7c.G(vq6Var2, i32, null);
        m7c.X(vq6Var2, i32, ut6Var.getResourceProvider());
        vq6Var2.setTextSize(1, 14.0f);
        vq6Var2.setLineSpacing(cm.M(2.0f), 1.0f);
        vq6Var2.setPadding(cm.M(14.0f), cm.M(8.0f), cm.M(14.0f), cm.M(16.0f));
        final byte b32 = 0;
        vq6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ss6
            public final /* synthetic */ ys6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b42 = b32;
                ys6 ys6Var = this.b;
                switch (b42) {
                    case 0:
                        ys6Var.c(true);
                        break;
                    case 1:
                        ws6 ws6Var22 = ys6Var.w;
                        if (ys6Var.e0 <= 0 || ys6Var.a0 == null) {
                            ys6Var.o0 = true;
                            ws6Var22.invalidate();
                            m7c.X(ws6Var22, j6c.C6, null);
                            int i52 = ys6Var.m0;
                            byte b5 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    cm.B3(false);
                                    v18.e().n(ys6Var, v18.l4);
                                    ys6Var.i0 = false;
                                    ys6Var.s();
                                    ys6Var.o0 = false;
                                    ys6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    ws6Var22.setText(on6.M0(2131752572, null));
                                } else {
                                    ws6Var22.setText(on6.M0(2131745175, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", ys6Var.b);
                                bundle.putString("ephone", ys6Var.e);
                                bundle.putString("phoneFormated", ys6Var.d);
                                bundle.putInt("prevType", ys6Var.l0);
                                ys6Var.q();
                                TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                tL_auth_resendCode.phone_number = ys6Var.d;
                                tL_auth_resendCode.phone_code_hash = ys6Var.c;
                                i42 = ((e) ys6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(tL_auth_resendCode, new ns6(ys6Var, bundle, b5), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            ys6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ys6Var.t0)));
                            break;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                }
            }
        });
        addView(vq6Var2, zdf.t(-2, -2, 1, 0, 18, 0, 0));
        vq6Var2.setVisibility(8);
        FrameLayout frameLayout42 = new FrameLayout(context);
        this.H = frameLayout42;
        ws6 ws6Var3 = new ws6(this, context, (byte) 0);
        this.w = ws6Var3;
        m7c.G(ws6Var3, i32, null);
        ws6Var3.setLineSpacing(cm.M(2.0f), 1.0f);
        ws6Var3.setPadding(cm.M(14.0f), cm.M(8.0f), cm.M(14.0f), cm.M(16.0f));
        ws6Var3.setTextSize(1, 15.0f);
        ws6Var3.setGravity(51);
        ws6Var3.setOnClickListener(new View.OnClickListener(this) { // from class: ss6
            public final /* synthetic */ ys6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42;
                byte b42 = b2;
                ys6 ys6Var = this.b;
                switch (b42) {
                    case 0:
                        ys6Var.c(true);
                        break;
                    case 1:
                        ws6 ws6Var22 = ys6Var.w;
                        if (ys6Var.e0 <= 0 || ys6Var.a0 == null) {
                            ys6Var.o0 = true;
                            ws6Var22.invalidate();
                            m7c.X(ws6Var22, j6c.C6, null);
                            int i52 = ys6Var.m0;
                            byte b5 = 0;
                            if (i52 != 4 && i52 != 2 && i52 != 17 && i52 != 16 && i52 != 11 && i52 != 15) {
                                if (i52 == 3) {
                                    cm.B3(false);
                                    v18.e().n(ys6Var, v18.l4);
                                    ys6Var.i0 = false;
                                    ys6Var.s();
                                    ys6Var.o0 = false;
                                    ys6Var.v();
                                    break;
                                }
                            } else {
                                if (i52 == 4 || i52 == 11) {
                                    ws6Var22.setText(on6.M0(2131752572, null));
                                } else {
                                    ws6Var22.setText(on6.M0(2131745175, null));
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("phone", ys6Var.b);
                                bundle.putString("ephone", ys6Var.e);
                                bundle.putString("phoneFormated", ys6Var.d);
                                bundle.putInt("prevType", ys6Var.l0);
                                ys6Var.q();
                                TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                tL_auth_resendCode.phone_number = ys6Var.d;
                                tL_auth_resendCode.phone_code_hash = ys6Var.c;
                                i42 = ((e) ys6Var.y0).currentAccount;
                                ConnectionsManager.getInstance(i42).sendRequest(tL_auth_resendCode, new ns6(ys6Var, bundle, b5), 10);
                                break;
                            }
                        }
                        break;
                    default:
                        try {
                            ys6Var.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ys6Var.t0)));
                            break;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                }
            }
        });
        frameLayout42.addView(ws6Var3, zdf.e(-2, -2, 49));
        er6 er6Var2 = new er6(context, b2);
        this.x = er6Var2;
        if (i == 15) {
        }
        TextView textView72 = new TextView(context);
        this.I = textView72;
        textView72.setText(on6.M0(2131742280, null));
        textView72.setLineSpacing(cm.M(2.0f), 1.0f);
        textView72.setTextSize(1, 15.0f);
        textView72.setGravity(49);
        textView72.setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
        er6Var2.addView(textView72, zdf.e(-2, -2, 17));
        if (viewGroup != null) {
        }
        e29.w(er6Var2);
        if (i == 15) {
        }
    }

    public static void p(bi9 bi9Var) {
        if (bi9Var != null) {
            bi9Var.M(j6c.v0(null, j6c.J9, false), "Bubble");
            int i = j6c.A6;
            bi9Var.M(j6c.v0(null, i, false), "Phone");
            bi9Var.M(j6c.v0(null, i, false), "Note");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProblemTextVisible(boolean z) {
        ws6 ws6Var = this.y;
        if (ws6Var != null) {
            float f = z ? 1.0f : 0.0f;
            if (ws6Var.getAlpha() != f) {
                ws6Var.animate().cancel();
                ws6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override // r4b
    public final boolean a() {
        return this.l0 != 3;
    }

    @Override // r4b
    public final boolean b() {
        return true;
    }

    @Override // r4b
    public final boolean c(boolean z) {
        int i;
        ut6 ut6Var = this.y0;
        byte b = 0;
        if (ut6Var.J != 0) {
            ut6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            ut6Var.S1(i2, true, null, true);
            return false;
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
            String M0 = on6.M0(2131751222, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = cm.V2(on6.a0("EditNumberInfo", null, 2131751221, this.b));
            alertDialog$Builder.j(on6.M0(2131752000, null), null);
            alertDialog$Builder.g(on6.M0(2131751294, null), new ls6(this, b));
            ut6Var.showDialog(eeVar);
            return false;
        }
        this.j0 = false;
        x(true);
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.d;
        tL_auth_cancelCode.phone_code_hash = this.c;
        i = ((e) ut6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new hi2(b), 10);
        t();
        s();
        this.L = null;
        int i3 = v18.l4;
        byte b2 = this.l0;
        if (b2 == 15) {
            v18.e().n(this, i3);
        } else if (b2 == 2) {
            cm.B3(false);
            v18.e().n(this, i3);
        } else if (b2 == 3) {
            cm.A3(false);
            v18.e().n(this, v18.m4);
        }
        this.i0 = false;
        return true;
    }

    @Override // r4b
    public final void d() {
        this.j0 = false;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.i0) {
            on2 on2Var = this.f;
            if (on2Var.f != null) {
                if (i == v18.l4) {
                    on2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                    return;
                }
                if (i == v18.m4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (cm.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            cm.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        hwa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override // r4b
    public final void e() {
        int i = v18.l4;
        byte b = this.l0;
        if (b == 15) {
            v18.e().n(this, i);
        } else if (b == 2) {
            cm.B3(false);
            v18.e().n(this, i);
        } else if (b == 3) {
            cm.A3(false);
            v18.e().n(this, v18.m4);
        }
        this.i0 = false;
        t();
        s();
    }

    @Override // r4b
    public final void g() {
        Bundle bundle;
        this.o0 = false;
        this.j0 = false;
        if (this.n0 == 0 || (bundle = this.L) == null) {
            return;
        }
        bundle.putInt("timeout", this.e0);
    }

    @Override // r4b
    public String getHeaderName() {
        byte b = this.l0;
        return (b == 3 || b == 11) ? this.b : on6.M0(2131742246, "YourCode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r4b
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        ut6 ut6Var = this.y0;
        int i4 = ut6Var.a;
        boolean z = this.j0;
        if (i4 != 11) {
            if (z) {
                return;
            }
            if ((i4 < 1 || i4 > 4) && i4 != 15) {
                return;
            }
        } else if (z) {
            return;
        }
        on2 on2Var = this.f;
        if (str == null) {
            str = on2Var.getCode();
        }
        byte b = 0;
        if (TextUtils.isEmpty(str)) {
            ut6.M1(on2Var, false);
            return;
        }
        int i5 = ut6Var.a;
        if (i5 < 1 || i5 > 4 || !on2Var.e) {
            this.j0 = true;
            int i6 = v18.l4;
            byte b2 = this.l0;
            if (b2 == 15) {
                v18.e().n(this, i6);
            } else if (b2 == 2) {
                cm.B3(false);
                v18.e().n(this, i6);
            } else if (b2 == 3) {
                v18.e().n(this, v18.m4);
            }
            this.i0 = false;
            byte b3 = ut6Var.J;
            if (b3 == 1) {
                this.d = ut6Var.K;
                TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
                confirmphone.phone_code = str;
                confirmphone.phone_code_hash = this.c;
                t();
                on2Var.e = true;
                co2[] co2VarArr = on2Var.f;
                int length = co2VarArr.length;
                while (b < length) {
                    co2VarArr[b].C(0.0f);
                    b++;
                }
                i = ((e) ut6Var).currentAccount;
                y(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new i24(this, confirmphone, (byte) 21), 2));
                return;
            }
            if (b3 == 2) {
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                on2Var.e = true;
                for (co2 co2Var : on2Var.f) {
                    co2Var.C(0.0f);
                }
                i2 = ((e) ut6Var).currentAccount;
                y(ConnectionsManager.getInstance(i2).sendRequest(changephone, new ic5(this, (byte) 8), 2));
                ut6Var.T1(true, true);
                return;
            }
            TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
            tL_auth_signIn.phone_number = this.d;
            tL_auth_signIn.phone_code = str;
            tL_auth_signIn.phone_code_hash = this.c;
            tL_auth_signIn.flags |= 1;
            t();
            on2Var.e = true;
            for (co2 co2Var2 : on2Var.f) {
                co2Var2.C(0.0f);
            }
            i3 = ((e) ut6Var).currentAccount;
            y(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new ks6(this, tL_auth_signIn, b), 10));
            ut6Var.T1(true, true);
        }
    }

    @Override // r4b
    public final void j() {
        byte b = 0;
        bi9 bi9Var = this.a;
        if (bi9Var != null) {
            bi9Var.I(0);
        }
        cm.g3(new js6(this, b), ut6.F0);
    }

    @Override // r4b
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
            on2 on2Var = this.f;
            if (on2Var.f != null) {
                on2Var.setText(string2);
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

    @Override // r4b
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
            bundle.putBundle(le9.l(b, "smsview_params_"), this.L);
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

    /* JADX WARN: Code restructure failed: missing block: B:193:0x0512, code lost:
    
        if (r7 == 16) goto L218;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0325  */
    @Override // r4b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(Bundle bundle, boolean z) {
        String V2;
        SpannableStringBuilder V22;
        byte b;
        byte b2;
        byte b3;
        String str;
        String string;
        int i;
        String str2;
        int i2 = v18.l4;
        byte b4 = 1;
        byte b5 = 0;
        if (bundle == null) {
            if (this.u0 == null || this.v0 == null) {
                return;
            }
            setProblemTextVisible(true);
            this.w.setVisibility(8);
            ws6 ws6Var = this.y;
            if (ws6Var != null) {
                ws6Var.setVisibility(0);
                m7c.X(this.y, j6c.C6, null);
                int i3 = this.m0;
                this.y.setText(cm.H2(on6.M0(i3 == 17 ? 2131745653 : i3 == 16 ? 2131745651 : 2131745652, null), true, cm.M(1.0f), cm.M(1.0f)));
                return;
            }
            return;
        }
        this.i0 = true;
        byte b6 = this.l0;
        if (b6 == 15) {
            v18.e().a(this, i2);
        } else if (b6 == 2) {
            cm.B3(true);
            v18.e().a(this, i2);
        } else if (b6 == 3) {
            cm.A3(true);
            v18.e().a(this, v18.m4);
            if (z) {
                cm.f3(new us6(b5));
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
        for (co2 co2Var : this.f.f) {
            co2Var.setShowSoftInputOnFocusCompat(!a() || cm.D1());
            co2Var.addTextChangedListener(new xr6(this, b4));
            co2Var.setOnFocusChangeListener(new qu0(this, (byte) 12));
        }
        int i4 = this.n0;
        vq6 vq6Var = this.h;
        if (i4 == 17) {
            vq6Var.setVisibility(0);
            this.h.setText(cm.H2(on6.M0(2131753740, null), true, cm.M(-1.0f), cm.M(1.0f)));
        } else if (i4 == 16) {
            vq6Var.setVisibility(0);
            this.h.setText(cm.H2(on6.M0(2131753739, null), true, cm.M(-1.0f), cm.M(1.0f)));
        } else {
            vq6Var.setVisibility(8);
        }
        if (this.b == null) {
            return;
        }
        String f = om8.g().f(this.b);
        if (this.y0.J == 1) {
            V22 = new SpannableStringBuilder(cm.V2(on6.a0("CancelAccountResetInfo2", null, 2131752562, om8.g().f("+" + f))));
            int indexOf = TextUtils.indexOf((CharSequence) V22, '*');
            int lastIndexOf = TextUtils.lastIndexOf(V22, '*');
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                this.n.setMovementMethod(new yl(b5));
                V22.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                V22.replace(indexOf, indexOf + 1, (CharSequence) "");
                V22.setSpan(new drc("tg://settings/change_number", (a5c) null), indexOf, lastIndexOf - 1, 33);
            }
        } else {
            byte b7 = this.l0;
            if (b7 != 1) {
                V2 = b7 == 2 ? cm.V2(on6.a0("SentSmsCode", null, 2131745165, on6.a(f))) : b7 == 3 ? cm.V2(on6.a0("SentCallCode", null, 2131745168, on6.a(f))) : b7 == 4 ? cm.V2(on6.a0("SentCallOnly", null, 2131745167, on6.a(f))) : b7 == 15 ? cm.V2(on6.a0("SentFragmentCode", null, 2131745166, on6.a(f))) : "";
                this.n.setText(V2);
                b = this.l0;
                if (b != 15) {
                    if (b == 1) {
                        int i5 = this.m0;
                        if (i5 == 3 || i5 == 4 || i5 == 11) {
                            this.y.setText(on6.M0(2131751403, null));
                        } else {
                            ws6 ws6Var2 = this.y;
                            if (i5 == 15) {
                                ws6Var2.setText(on6.M0(2131751406, null));
                            } else if (i5 == 0) {
                                ws6Var2.setText(on6.M0(2131751408, null));
                            } else {
                                ws6Var2.setText(on6.M0(2131751402, null));
                            }
                        }
                    } else {
                        this.y.setText(on6.M0(2131751408, null));
                    }
                }
                if (this.l0 == 3) {
                    this.y0.V1(this.f.f[0]);
                    this.f.f[0].requestFocus();
                } else {
                    cm.w1(this.f.f[0]);
                }
                t();
                s();
                this.g0 = System.currentTimeMillis();
                b2 = this.l0;
                if (b2 != 1) {
                    setProblemTextVisible(true);
                    this.w.setVisibility(8);
                    ws6 ws6Var3 = this.y;
                    if (ws6Var3 != null) {
                        ws6Var3.setVisibility(0);
                    }
                } else if (b2 == 3) {
                    int i6 = this.m0;
                    if (i6 == 4 || i6 == 2) {
                        i = 2131744895;
                    } else {
                        i = 2131744895;
                        if (i6 != 17 && i6 != 16 && i6 != 11) {
                            this.w.setVisibility(8);
                            if (z) {
                                String str3 = this.p0;
                                try {
                                    Cursor query = a.b.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "date"}, "type IN (3,1,5)", null, Build.VERSION.SDK_INT >= 26 ? "date DESC" : "date DESC LIMIT 5");
                                    while (query.moveToNext()) {
                                        try {
                                            String string2 = query.getString(0);
                                            long j = query.getLong(1);
                                            if (g31.a) {
                                                pj4.d("number = " + string2);
                                            }
                                            if (Math.abs(System.currentTimeMillis() - j) < 3600000 && cm.x(str3, string2)) {
                                                query.close();
                                                str2 = string2;
                                                break;
                                            }
                                        } finally {
                                        }
                                    }
                                    query.close();
                                } catch (Exception e) {
                                    pj4.g(e, true);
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
                                    int i7 = this.m0;
                                    if (i7 == 4 || i7 == 2 || i7 == 17 || i7 == 16 || i7 == 11) {
                                        r();
                                    }
                                }
                            }
                        }
                    }
                    setProblemTextVisible(false);
                    this.w.setVisibility(0);
                    this.y.setVisibility(8);
                    int i8 = this.m0;
                    if (i8 == 4 || i8 == 11) {
                        this.w.setText(on6.a0("CallAvailableIn", null, 2131752605, 1, 0));
                    } else if (i8 == 2 || i8 == 17 || i8 == 16) {
                        this.w.setText(on6.a0("SmsAvailableIn", null, i, 1, 0));
                    }
                    if (z) {
                    }
                    str2 = null;
                    if (str2 == null) {
                    }
                } else {
                    if (b2 == 2) {
                        int i9 = this.m0;
                        if (i9 == 2 || i9 == 17 || i9 == 16 || i9 == 4 || i9 == 3) {
                            if (i9 == 2 || i9 == 17 || i9 == 16) {
                                this.w.setText(on6.a0("SmsAvailableIn", null, 2131744895, 1, 0));
                            } else {
                                this.w.setText(on6.a0("CallAvailableIn", null, 2131752605, 2, 0));
                            }
                            setProblemTextVisible(this.e0 < 1000);
                            this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                            ws6 ws6Var4 = this.y;
                            if (ws6Var4 != null) {
                                ws6Var4.setVisibility(this.e0 < 1000 ? 0 : 8);
                            }
                            SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                            String string3 = sharedPreferences.getString("sms_hash", null);
                            if (!TextUtils.isEmpty(string3) && (string = sharedPreferences.getString("sms_hash_code", null)) != null) {
                                if (string.contains(string3 + "|") && !this.y0.y) {
                                    str = string.substring(string.indexOf(v18.H1) + 1);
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
                        } else {
                            b3 = 4;
                        }
                    } else {
                        b3 = 4;
                    }
                    if (b2 == b3) {
                        int i10 = this.m0;
                        int i11 = (i10 == 2 || i10 == 17 || i10 == 11) ? 16 : 16;
                        if (i10 == 2 || i10 == 17 || i10 == i11) {
                            this.w.setText(on6.a0("SmsAvailableIn", null, 2131744895, 1, 0));
                        } else {
                            this.w.setText(on6.a0("CallAvailableIn", null, 2131752605, 2, 0));
                        }
                        setProblemTextVisible(this.e0 < 1000);
                        this.w.setVisibility(this.e0 < 1000 ? 8 : 0);
                        ws6 ws6Var5 = this.y;
                        if (ws6Var5 != null) {
                            ws6Var5.setVisibility(this.e0 < 1000 ? 0 : 8);
                        }
                        r();
                    }
                    if (b2 == 11) {
                        int i12 = this.m0;
                        if (i12 == 4 || i12 == 2 || i12 == 17 || i12 == 16 || i12 == 11) {
                            setProblemTextVisible(false);
                            this.w.setVisibility(0);
                            this.y.setVisibility(8);
                            int i13 = this.m0;
                            if (i13 == 4 || i13 == 11) {
                                this.w.setText(on6.a0("CallAvailableIn", null, 2131752605, 1, 0));
                            } else if (i13 == 2 || i13 == 17 || i13 == 16) {
                                this.w.setText(on6.a0("SmsAvailableIn", null, 2131744895, 1, 0));
                            }
                            r();
                        }
                    } else {
                        this.w.setVisibility(8);
                        ws6 ws6Var6 = this.y;
                        if (ws6Var6 != null) {
                            ws6Var6.setVisibility(0);
                        }
                        setProblemTextVisible(false);
                        q();
                    }
                }
                if (this.l0 != 11) {
                    String str5 = this.q0;
                    for (int i14 = 0; i14 < this.s0; i14++) {
                        str5 = nk4.q(str5, "0");
                    }
                    String f2 = om8.g().f("+" + str5);
                    for (int i15 = 0; i15 < this.s0; i15++) {
                        int lastIndexOf2 = f2.lastIndexOf("0");
                        if (lastIndexOf2 >= 0) {
                            f2 = f2.substring(0, lastIndexOf2);
                        }
                    }
                    this.M.setText(f2.replaceAll("\\)", "").replaceAll("\\(", ""));
                    return;
                }
                return;
            }
            V22 = cm.V2(on6.a0("SentAppCodeWithPhone", null, 2131745169, on6.a(f)));
        }
        V2 = V22;
        this.n.setText(V2);
        b = this.l0;
        if (b != 15) {
        }
        if (this.l0 == 3) {
        }
        t();
        s();
        this.g0 = System.currentTimeMillis();
        b2 = this.l0;
        if (b2 != 1) {
        }
        if (this.l0 != 11) {
        }
    }

    public final void o(Runnable runnable) {
        byte b = 3;
        if (this.l0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            on2 on2Var = this.f;
            if (i >= on2Var.f.length) {
                on2Var.postDelayed(new ps6(this, runnable, b), (r3.length * 75) + 400);
                return;
            } else {
                on2Var.postDelayed(new os6(this, i, (byte) 2), i * 75);
                i++;
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        co2[] co2VarArr;
        super.onConfigurationChanged(configuration);
        on2 on2Var = this.f;
        if (on2Var == null || (co2VarArr = on2Var.f) == null) {
            return;
        }
        for (co2 co2Var : co2VarArr) {
            co2Var.setShowSoftInputOnFocusCompat(!a() || cm.D1());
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
        this.b0.schedule(new xs6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.a0 != null) {
            return;
        }
        int i = j6c.x6;
        ws6 ws6Var = this.w;
        m7c.X(ws6Var, i, null);
        ws6Var.setTag(R.id.color_key_tag, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new xs6(this, (byte) 1), 0L, 1000L);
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
            pj4.g(e, true);
        }
    }

    public final void t() {
        ws6 ws6Var = this.w;
        int i = j6c.x6;
        m7c.X(ws6Var, i, null);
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
            pj4.g(e, true);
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
                pj4.g(e, true);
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
                    pj4.g(e2, true);
                }
            } else {
                sb2.append("Signal: unknown\n");
            }
            sb2.append("Wi-Fi: ");
            Typeface typeface = cm.a;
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
                    sb2.append((int) g31.d);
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
            sb2.append((int) g31.d);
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
            this.y0.H1(on6.M0(R.string.AppName, null), on6.M0(2131747809, "NoMailInstalled"));
        }
    }

    @Override // r4b
    public final void updateColors() {
        int v0 = j6c.v0(null, this.y0.J == 1 ? j6c.A6 : j6c.x6, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(j6c.v0(null, j6c.J9, false));
        int i = j6c.A6;
        this.r.setTextColor(j6c.v0(null, i, false));
        byte b = this.l0;
        if (b == 11) {
            int i2 = j6c.s6;
            this.N.setTextColor(j6c.v0(null, i2, false));
            this.O.setTextColor(j6c.v0(null, i2, false));
            int v02 = j6c.v0(null, j6c.f6, false);
            int i3 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ut6.u1(this.P, v02, i3, mode);
            this.R = v02;
            int v03 = j6c.v0(null, i, false);
            ut6.u1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(j6c.v0(null, i, false));
        }
        p(this.a);
        p(this.T);
        p(this.U);
        p(this.V);
        on2 on2Var = this.f;
        if (on2Var != null) {
            on2Var.invalidate();
        }
        ws6 ws6Var = this.w;
        Integer num = (Integer) ws6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(j6c.x6);
        }
        ws6Var.setTextColor(j6c.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(j6c.v0(null, j6c.k6, false));
        }
        this.I.setTextColor(j6c.v0(null, j6c.k7, false));
    }

    public final void v() {
        int i;
        if (this.j0 || this.o0) {
            return;
        }
        ut6 ut6Var = this.y0;
        if (ut6Var.w0) {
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
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.d;
        tL_auth_resendCode.phone_code_hash = this.c;
        i = ((e) ut6Var).currentAccount;
        y(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new ns6(this, bundle, (byte) 1), 10));
    }

    public final void w() {
        on2 on2Var = this.f;
        try {
            on2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            co2[] co2VarArr = on2Var.f;
            if (i >= co2VarArr.length) {
                break;
            }
            co2VarArr[i].setText("");
            on2Var.f[i].B(1.0f);
            i++;
        }
        er6 er6Var = this.x;
        if (er6Var.getCurrentView() != this.I) {
            er6Var.showNext();
        }
        on2Var.f[0].requestFocus();
        cm.D3(this.l0 == 11 ? 3.5f : 10.0f, on2Var, new js6(this, (byte) 7));
        js6 js6Var = this.x0;
        removeCallbacks(js6Var);
        postDelayed(js6Var, 5000L);
        this.w0 = true;
    }

    public final void x(boolean z) {
        byte b = 1;
        if (this.T == null) {
            this.y0.G1(z, true);
            return;
        }
        if (this.W) {
            this.W = false;
            this.s.setAutoRepeat(false);
            bi9 bi9Var = this.U;
            bi9Var.G(0);
            bi9Var.O(bi9Var.e[0] - 1, new js6(this, b));
        }
    }

    public final void y(int i) {
        bi9 bi9Var = this.T;
        if (bi9Var == null) {
            this.y0.J1(i, true);
            return;
        }
        if (this.W) {
            return;
        }
        this.W = true;
        bi9 bi9Var2 = this.a;
        byte b = 0;
        if (bi9Var2.e0 != bi9Var2.e[0] - 1) {
            bi9Var2.v0 = new os6(this, i, b);
            return;
        }
        bi9Var.v0 = new js6(this, (byte) 3);
        ei9 ei9Var = this.s;
        ei9Var.setAutoRepeat(false);
        bi9Var.J(0, false, false);
        ei9Var.setAnimation(bi9Var);
        ei9Var.d();
    }
}
