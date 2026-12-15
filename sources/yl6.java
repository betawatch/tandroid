// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yl6 extends twa {
    public Bundle E;
    public boolean F;
    public GoogleSignInAccount G;
    public int H;
    public int I;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public boolean O;
    public int P;
    public final boolean Q;
    public final xl6 R;
    public boolean S;
    public final sl6 T;
    public final sl6 U;
    public final sl6 V;
    public boolean W;
    public final wl6 a;
    public final /* synthetic */ lo6 a0;
    public final TextView b;
    public final lza c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final mo6 w;
    public final hb9 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yl6(lo6 lo6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = lo6Var;
        this.T = new sl6(this, (byte) 4);
        this.U = new sl6(this, (byte) 6);
        this.V = new sl6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        hb9 hb9Var = new hb9(context);
        this.x = hb9Var;
        if (!z || lo6Var.G == 3) {
            hb9Var.f(R.raw.email_check_inbox, sv7.E1, sv7.E1, null);
        } else {
            hb9Var.f(R.raw.email_setup_heart, sv7.E1, sv7.E1, null);
        }
        final byte b2 = 0;
        hb9Var.setAutoRepeat(false);
        frameLayout.addView(hb9Var, j3f.e(sv7.E1, sv7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, j3f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                zu2.r(textView, 1, 18.0f);
                textView.setText(ii6.M0(lo6Var.G != 3 ? 2131752102 : z ? 2131743177 : 2131752104, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, j3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                lza lzaVar = new lza(null, context, false);
                this.c = lzaVar;
                lzaVar.setTextSize(1, 14.0f);
                lzaVar.setGravity(17);
                lzaVar.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(lzaVar, j3f.t(-2, -2, 1, 24, 8, 24, 0));
                wl6 wl6Var = new wl6((byte) 0, context, this);
                this.a = wl6Var;
                addView(wl6Var, j3f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                textView2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, bm.M(9.0f), bm.M(18.0f), bm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new w03(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) ii6.M0(2131744955, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: vl6
                    public final /* synthetic */ yl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        yl6 yl6Var = this.b;
                        switch (b4) {
                            case 0:
                                sv7.e().a(new id0(yl6Var, (byte) 1), sv7.h5);
                                Context context2 = yl6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                l7f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                qe4 a = jze.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new v64(yl6Var, a, (byte) 23));
                                break;
                            case 1:
                                yl6Var.o();
                                break;
                            default:
                                TextView textView3 = yl6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    yl6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = yl6Var.M;
                                    tL_auth_resendCode.phone_code_hash = yl6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", yl6Var.J);
                                    bundle.putString("ephone", yl6Var.K);
                                    bundle.putString("phoneFormated", yl6Var.M);
                                    i2 = ((e) yl6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new xc5(yl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                bm.W3(frameLayout2, lo6Var.G == 3 && !z, 1.0f, true, false);
                ac acVar = new ac(context, (byte) 24);
                this.n = acVar;
                acVar.setText(ii6.M0(2131748455, null));
                acVar.setGravity(17);
                acVar.setTextSize(1, 14.0f);
                acVar.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                acVar.setMaxLines(2);
                acVar.setOnClickListener(new fy5(this, context, (byte) 10));
                frameLayout2.addView(acVar);
                ac acVar2 = new ac(context, (byte) 25);
                this.r = acVar2;
                acVar2.setGravity(17);
                acVar2.setTextSize(1, 14.0f);
                acVar2.setLineSpacing(bm.M(2.0f), 1.0f);
                acVar2.setMaxLines(3);
                acVar2.setOnClickListener(new View.OnClickListener(this) { // from class: vl6
                    public final /* synthetic */ yl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        yl6 yl6Var = this.b;
                        switch (b4) {
                            case 0:
                                sv7.e().a(new id0(yl6Var, (byte) 1), sv7.h5);
                                Context context2 = yl6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                l7f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                qe4 a = jze.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new v64(yl6Var, a, (byte) 23));
                                break;
                            case 1:
                                yl6Var.o();
                                break;
                            default:
                                TextView textView3 = yl6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    yl6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = yl6Var.M;
                                    tL_auth_resendCode.phone_code_hash = yl6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", yl6Var.J);
                                    bundle.putString("ephone", yl6Var.K);
                                    bundle.putString("phoneFormated", yl6Var.M);
                                    i2 = ((e) yl6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new xc5(yl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                acVar2.setPadding(0, bm.M(16.0f), 0, bm.M(16.0f));
                acVar2.setVisibility(8);
                frameLayout2.addView(acVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(bm.M(2.0f), 1.0f);
                textView3.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(ii6.M0(2131745760, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: vl6
                    public final /* synthetic */ yl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        yl6 yl6Var = this.b;
                        switch (b4) {
                            case 0:
                                sv7.e().a(new id0(yl6Var, (byte) 1), sv7.h5);
                                Context context2 = yl6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                l7f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                qe4 a = jze.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new v64(yl6Var, a, (byte) 23));
                                break;
                            case 1:
                                yl6Var.o();
                                break;
                            default:
                                TextView textView32 = yl6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    yl6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = yl6Var.M;
                                    tL_auth_resendCode.phone_code_hash = yl6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", yl6Var.J);
                                    bundle.putString("ephone", yl6Var.K);
                                    bundle.putString("phoneFormated", yl6Var.M);
                                    i2 = ((e) yl6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new xc5(yl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bm.W3(textView3, false, 1.0f, true, false);
                mo6 mo6Var = new mo6(context);
                this.w = mo6Var;
                cn9.e(mo6Var);
                xl6 xl6Var = new xl6(context, b2);
                this.R = xl6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                f73 f73Var = ew3.e;
                loadAnimation.setInterpolator(f73Var);
                xl6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(f73Var);
                xl6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, j3f.e(-2, -2, 17));
                xl6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(ii6.M0(2131742318, "WrongCode"));
                textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                xl6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(xl6Var, j3f.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, j3f.e(-1, -2, 48));
                    frameLayout4.addView(mo6Var, j3f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, j3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(xl6Var, j3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, j3f.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, j3f.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        zu2.r(textView5, 1, 18.0f);
        textView5.setText(ii6.M0(lo6Var.G != 3 ? 2131752102 : z ? 2131743177 : 2131752104, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView5, j3f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        lza lzaVar2 = new lza(null, context, false);
        this.c = lzaVar2;
        lzaVar2.setTextSize(1, 14.0f);
        lzaVar2.setGravity(17);
        lzaVar2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(lzaVar2, j3f.t(-2, -2, 1, 24, 8, 24, 0));
        wl6 wl6Var2 = new wl6((byte) 0, context, this);
        this.a = wl6Var2;
        addView(wl6Var2, j3f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        textView22.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, bm.M(9.0f), bm.M(18.0f), bm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new w03(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) ii6.M0(2131744955, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: vl6
            public final /* synthetic */ yl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                yl6 yl6Var = this.b;
                switch (b4) {
                    case 0:
                        sv7.e().a(new id0(yl6Var, (byte) 1), sv7.h5);
                        Context context2 = yl6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        l7f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        qe4 a = jze.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new v64(yl6Var, a, (byte) 23));
                        break;
                    case 1:
                        yl6Var.o();
                        break;
                    default:
                        TextView textView32 = yl6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            yl6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = yl6Var.M;
                            tL_auth_resendCode.phone_code_hash = yl6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", yl6Var.J);
                            bundle.putString("ephone", yl6Var.K);
                            bundle.putString("phoneFormated", yl6Var.M);
                            i2 = ((e) yl6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new xc5(yl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        bm.W3(frameLayout22, lo6Var.G == 3 && !z, 1.0f, true, false);
        ac acVar3 = new ac(context, (byte) 24);
        this.n = acVar3;
        acVar3.setText(ii6.M0(2131748455, null));
        acVar3.setGravity(17);
        acVar3.setTextSize(1, 14.0f);
        acVar3.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        acVar3.setMaxLines(2);
        acVar3.setOnClickListener(new fy5(this, context, (byte) 10));
        frameLayout22.addView(acVar3);
        ac acVar22 = new ac(context, (byte) 25);
        this.r = acVar22;
        acVar22.setGravity(17);
        acVar22.setTextSize(1, 14.0f);
        acVar22.setLineSpacing(bm.M(2.0f), 1.0f);
        acVar22.setMaxLines(3);
        acVar22.setOnClickListener(new View.OnClickListener(this) { // from class: vl6
            public final /* synthetic */ yl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                yl6 yl6Var = this.b;
                switch (b4) {
                    case 0:
                        sv7.e().a(new id0(yl6Var, (byte) 1), sv7.h5);
                        Context context2 = yl6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        l7f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        qe4 a = jze.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new v64(yl6Var, a, (byte) 23));
                        break;
                    case 1:
                        yl6Var.o();
                        break;
                    default:
                        TextView textView32 = yl6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            yl6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = yl6Var.M;
                            tL_auth_resendCode.phone_code_hash = yl6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", yl6Var.J);
                            bundle.putString("ephone", yl6Var.K);
                            bundle.putString("phoneFormated", yl6Var.M);
                            i2 = ((e) yl6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new xc5(yl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        acVar22.setPadding(0, bm.M(16.0f), 0, bm.M(16.0f));
        acVar22.setVisibility(8);
        frameLayout22.addView(acVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(bm.M(2.0f), 1.0f);
        textView32.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(ii6.M0(2131745760, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: vl6
            public final /* synthetic */ yl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                yl6 yl6Var = this.b;
                switch (b4) {
                    case 0:
                        sv7.e().a(new id0(yl6Var, (byte) 1), sv7.h5);
                        Context context2 = yl6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        l7f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        qe4 a = jze.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new v64(yl6Var, a, (byte) 23));
                        break;
                    case 1:
                        yl6Var.o();
                        break;
                    default:
                        TextView textView322 = yl6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            yl6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = yl6Var.M;
                            tL_auth_resendCode.phone_code_hash = yl6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", yl6Var.J);
                            bundle.putString("ephone", yl6Var.K);
                            bundle.putString("phoneFormated", yl6Var.M);
                            i2 = ((e) yl6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new xc5(yl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        bm.W3(textView32, false, 1.0f, true, false);
        mo6 mo6Var2 = new mo6(context);
        this.w = mo6Var2;
        cn9.e(mo6Var2);
        xl6 xl6Var2 = new xl6(context, b2);
        this.R = xl6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        f73 f73Var2 = ew3.e;
        loadAnimation3.setInterpolator(f73Var2);
        xl6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(f73Var2);
        xl6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, j3f.e(-2, -2, 17));
        xl6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(ii6.M0(2131742318, "WrongCode"));
        textView42.setLineSpacing(bm.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        xl6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, j3f.l(1.0f, -1, 0));
    }

    @Override // twa
    public final void g() {
        if (this.I != 0) {
            bm.r(this.V);
        }
    }

    @Override // twa
    public String getHeaderName() {
        return ii6.M0(2131743177, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // twa
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        bm.r(this.U);
        wl6 wl6Var = this.a;
        byte b = 1;
        wl6Var.e = true;
        zm2[] zm2VarArr = wl6Var.f;
        byte b2 = 0;
        if (zm2VarArr != null) {
            for (zm2 zm2Var : zm2VarArr) {
                zm2Var.C(0.0f);
            }
        }
        String code = wl6Var.getCode();
        int length = code.length();
        lo6 lo6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (lo6Var.getParentActivity() == null) {
                return;
            }
            try {
                wl6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (zm2 zm2Var2 : wl6Var.f) {
                zm2Var2.B(1.0f);
            }
            wl6Var.f[0].requestFocus();
            bm.D3(10.0f, wl6Var, new sl6(this, b));
            return;
        }
        this.F = true;
        lo6Var.C1(0, true);
        if (lo6Var.G == 3) {
            TL_account.verifyEmail verifyemail = new TL_account.verifyEmail();
            verifyemail.purpose = new TLRPC.TL_emailVerifyPurposeLoginChange();
            TLRPC.TL_emailVerificationCode tL_emailVerificationCode = new TLRPC.TL_emailVerificationCode();
            tL_emailVerificationCode.code = code;
            verifyemail.verification = tL_emailVerificationCode;
            tL_auth_signIn = verifyemail;
        } else if (this.O) {
            TL_account.verifyEmail verifyemail2 = new TL_account.verifyEmail();
            TLRPC.TL_emailVerifyPurposeLoginSetup tL_emailVerifyPurposeLoginSetup = new TLRPC.TL_emailVerifyPurposeLoginSetup();
            tL_emailVerifyPurposeLoginSetup.phone_number = this.M;
            tL_emailVerifyPurposeLoginSetup.phone_code_hash = this.N;
            verifyemail2.purpose = tL_emailVerifyPurposeLoginSetup;
            TLRPC.TL_emailVerificationCode tL_emailVerificationCode2 = new TLRPC.TL_emailVerificationCode();
            tL_emailVerificationCode2.code = code;
            verifyemail2.verification = tL_emailVerificationCode2;
            tL_auth_signIn = verifyemail2;
        } else {
            TLRPC.TL_auth_signIn tL_auth_signIn2 = new TLRPC.TL_auth_signIn();
            tL_auth_signIn2.phone_number = this.M;
            tL_auth_signIn2.phone_code_hash = this.N;
            if (this.G != null) {
                TLRPC.TL_emailVerificationGoogle tL_emailVerificationGoogle = new TLRPC.TL_emailVerificationGoogle();
                tL_emailVerificationGoogle.token = this.G.b;
                tL_auth_signIn2.email_verification = tL_emailVerificationGoogle;
            } else {
                TLRPC.TL_emailVerificationCode tL_emailVerificationCode3 = new TLRPC.TL_emailVerificationCode();
                tL_emailVerificationCode3.code = code;
                tL_auth_signIn2.email_verification = tL_emailVerificationCode3;
            }
            tL_auth_signIn2.flags |= 2;
            tL_auth_signIn = tL_auth_signIn2;
        }
        wl6Var.e = true;
        zm2[] zm2VarArr2 = wl6Var.f;
        if (zm2VarArr2 != null) {
            for (zm2 zm2Var3 : zm2VarArr2) {
                zm2Var3.C(0.0f);
            }
        }
        i = ((e) lo6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new pl6(this, code, b2), 10);
    }

    @Override // twa
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            bm.g3(new sl6(this, (byte) 8), lo6.C0);
        }
    }

    @Override // twa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailcode_params");
        this.E = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailcode_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override // twa
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("emailcode_code", code);
        }
        Bundle bundle2 = this.E;
        if (bundle2 != null) {
            bundle.putBundle("emailcode_params", bundle2);
        }
    }

    @Override // twa
    public final void m(Bundle bundle, boolean z) {
        if (bundle != null) {
            this.E = bundle;
            this.M = bundle.getString("phoneFormated");
            this.N = this.E.getString("phoneHash");
            this.J = this.E.getString("phone");
            this.K = this.E.getString("ephone");
            this.O = this.E.getBoolean("setup");
            this.P = this.E.getInt("length");
            this.L = this.E.getString("email");
            this.H = this.E.getInt("resetAvailablePeriod");
            this.I = this.E.getInt("resetPendingDate");
            lo6 lo6Var = this.a0;
            byte b = lo6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            lza lzaVar = this.c;
            if (b == 3) {
                lzaVar.setText(ii6.a0(null, null, 2131752101, this.L));
                bm.W3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                lzaVar.setText(ii6.a0(null, null, 2131743176, this.L));
                bm.W3(frameLayout, false, 1.0f, true, false);
            } else {
                bm.W3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.I == 0 ? 0 : 8);
                this.r.setVisibility(this.I != 0 ? 0 : 8);
                if (this.I != 0) {
                    q();
                }
            }
            int i2 = this.P;
            wl6 wl6Var = this.a;
            wl6Var.b(i2, 1);
            for (zm2 zm2Var : wl6Var.f) {
                zm2Var.setShowSoftInputOnFocusCompat(bm.D1());
                zm2Var.addTextChangedListener(new d7(this, (byte) 29));
                zm2Var.setOnFocusChangeListener(new cu0(this, (byte) 6));
            }
            wl6Var.setText("");
            if (!this.O && lo6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    xwb xwbVar = new xwb();
                    xwbVar.a |= 256;
                    xwbVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    xwbVar.c = i3;
                    spannableStringBuilder.setSpan(new ywb(xwbVar, 0), indexOf, i3, 0);
                }
                lzaVar.setText(bm.n0(ii6.M0(2131752103, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            lo6Var.O1(wl6Var.f[0]);
            wl6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                bm.g3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                bm.g3(this.V, 1000L);
            }
        }
    }

    public final void n(Runnable runnable) {
        if (this.G != null) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            wl6 wl6Var = this.a;
            if (i >= wl6Var.f.length) {
                wl6Var.postDelayed(new a86(this, runnable, (byte) 17), (r2.length * 75) + 400);
                return;
            } else {
                wl6Var.postDelayed(new f33((Object) this, i, (byte) 21), i * 75);
                i++;
            }
        }
    }

    public final void o() {
        if (this.W) {
            return;
        }
        this.W = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.J);
        bundle.putString("ephone", this.K);
        bundle.putString("phoneFormated", this.M);
        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
        tL_auth_resetLoginEmail.phone_number = this.M;
        tL_auth_resetLoginEmail.phone_code_hash = this.N;
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new ql6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        bm.U3(this.f, z);
        bm.U3(this.h, (z || this.a0.G == 3 || this.Q) ? false : true);
        mo6 mo6Var = this.w;
        if (mo6Var.getVisibility() != 8) {
            mo6Var.setLayoutParams(j3f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            mo6Var.requestLayout();
        }
    }

    public final void q() {
        String a0;
        int currentTimeMillis = (int) (this.I - (System.currentTimeMillis() / 1000));
        int i = this.I;
        byte b = 0;
        ac acVar = this.r;
        if (i <= 0 || currentTimeMillis <= 0) {
            acVar.setVisibility(0);
            acVar.setText(ii6.M0(2131748449, null));
            bm.g3(new sl6(this, b), 1000L);
            return;
        }
        int i2 = currentTimeMillis / 86400;
        int i3 = currentTimeMillis % 86400;
        int i4 = i3 / 3600;
        int i5 = i3 % 3600;
        int i6 = i5 / 60;
        int i7 = i5 % 60;
        if (i4 >= 16) {
            i2++;
        }
        if (i2 != 0) {
            a0 = ii6.a0(null, null, 2131748452, ii6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = ii6.a0(null, null, 2131748452, sb.toString());
        }
        String a02 = ii6.a0(null, null, 2131748451, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new fs4(eyb.k6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        acVar.setText(valueOf);
        bm.g3(this.V, 1000L);
    }

    @Override // twa
    public final void updateColors() {
        this.b.setTextColor(eyb.v0(null, eyb.A6, false));
        int i = eyb.x6;
        this.c.setTextColor(eyb.v0(null, i, false));
        int i2 = eyb.k6;
        this.d.setTextColor(eyb.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(eyb.v0(null, i2, false));
        this.n.setTextColor(eyb.v0(null, i2, false));
        this.r.setTextColor(eyb.v0(null, i, false));
        this.s.setTextColor(eyb.v0(null, eyb.k7, false));
        this.a.invalidate();
    }
}
