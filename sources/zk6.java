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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zk6 extends hva {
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
    public final yk6 R;
    public boolean S;
    public final tk6 T;
    public final tk6 U;
    public final tk6 V;
    public boolean W;
    public final xk6 a;
    public final /* synthetic */ nn6 a0;
    public final TextView b;
    public final xxa c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final zb n;
    public final zb r;
    public final TextView s;
    public final on6 w;
    public final ca9 x;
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
    public zk6(nn6 nn6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = nn6Var;
        this.T = new tk6(this, (byte) 4);
        this.U = new tk6(this, (byte) 6);
        this.V = new tk6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ca9 ca9Var = new ca9(context);
        this.x = ca9Var;
        if (!z || nn6Var.G == 3) {
            ca9Var.f(R.raw.email_check_inbox, ru7.E1, ru7.E1, null);
        } else {
            ca9Var.f(R.raw.email_setup_heart, ru7.E1, ru7.E1, null);
        }
        final byte b2 = 0;
        ca9Var.setAutoRepeat(false);
        frameLayout.addView(ca9Var, b1f.e(ru7.E1, ru7.E1, 1));
        if (!am.P1()) {
            Point point = am.q;
            if (point.x <= point.y || am.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, b1f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                ku2.s(textView, 1, 18.0f);
                textView.setText(jh6.M0(nn6Var.G != 3 ? 2131752102 : z ? 2131743193 : 2131752104, null));
                textView.setGravity(17);
                textView.setLineSpacing(am.M(2.0f), 1.0f);
                addView(textView, b1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                xxa xxaVar = new xxa(null, context, false);
                this.c = xxaVar;
                xxaVar.setTextSize(1, 14.0f);
                xxaVar.setGravity(17);
                xxaVar.setLineSpacing(am.M(2.0f), 1.0f);
                addView(xxaVar, b1f.t(-2, -2, 1, 24, 8, 24, 0));
                xk6 xk6Var = new xk6((byte) 0, context, this);
                this.a = xk6Var;
                addView(xk6Var, b1f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(am.M(2.0f), 1.0f);
                textView2.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, am.M(9.0f), am.M(18.0f), am.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new j03(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) jh6.M0(2131744971, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: wk6
                    public final /* synthetic */ zk6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        zk6 zk6Var = this.b;
                        switch (b4) {
                            case 0:
                                ru7.e().a(new hd0(zk6Var, (byte) 1), ru7.h5);
                                Context context2 = zk6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                f5f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                zd4 a = dxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new e64(zk6Var, a, (byte) 22));
                                break;
                            case 1:
                                zk6Var.o();
                                break;
                            default:
                                TextView textView3 = zk6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    zk6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = zk6Var.M;
                                    tL_auth_resendCode.phone_code_hash = zk6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", zk6Var.J);
                                    bundle.putString("ephone", zk6Var.K);
                                    bundle.putString("phoneFormated", zk6Var.M);
                                    i2 = ((e) zk6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(zk6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                am.W3(frameLayout2, nn6Var.G == 3 && !z, 1.0f, true, false);
                zb zbVar = new zb(context, (byte) 24);
                this.n = zbVar;
                zbVar.setText(jh6.M0(2131748464, null));
                zbVar.setGravity(17);
                zbVar.setTextSize(1, 14.0f);
                zbVar.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
                zbVar.setMaxLines(2);
                zbVar.setOnClickListener(new gx5(this, context, (byte) 10));
                frameLayout2.addView(zbVar);
                zb zbVar2 = new zb(context, (byte) 25);
                this.r = zbVar2;
                zbVar2.setGravity(17);
                zbVar2.setTextSize(1, 14.0f);
                zbVar2.setLineSpacing(am.M(2.0f), 1.0f);
                zbVar2.setMaxLines(3);
                zbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: wk6
                    public final /* synthetic */ zk6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        zk6 zk6Var = this.b;
                        switch (b4) {
                            case 0:
                                ru7.e().a(new hd0(zk6Var, (byte) 1), ru7.h5);
                                Context context2 = zk6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                f5f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                zd4 a = dxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new e64(zk6Var, a, (byte) 22));
                                break;
                            case 1:
                                zk6Var.o();
                                break;
                            default:
                                TextView textView3 = zk6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    zk6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = zk6Var.M;
                                    tL_auth_resendCode.phone_code_hash = zk6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", zk6Var.J);
                                    bundle.putString("ephone", zk6Var.K);
                                    bundle.putString("phoneFormated", zk6Var.M);
                                    i2 = ((e) zk6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(zk6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                zbVar2.setPadding(0, am.M(16.0f), 0, am.M(16.0f));
                zbVar2.setVisibility(8);
                frameLayout2.addView(zbVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(am.M(2.0f), 1.0f);
                textView3.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(jh6.M0(2131745776, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: wk6
                    public final /* synthetic */ zk6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        zk6 zk6Var = this.b;
                        switch (b4) {
                            case 0:
                                ru7.e().a(new hd0(zk6Var, (byte) 1), ru7.h5);
                                Context context2 = zk6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                f5f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                zd4 a = dxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new e64(zk6Var, a, (byte) 22));
                                break;
                            case 1:
                                zk6Var.o();
                                break;
                            default:
                                TextView textView32 = zk6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    zk6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = zk6Var.M;
                                    tL_auth_resendCode.phone_code_hash = zk6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", zk6Var.J);
                                    bundle.putString("ephone", zk6Var.K);
                                    bundle.putString("phoneFormated", zk6Var.M);
                                    i2 = ((e) zk6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(zk6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                am.W3(textView3, false, 1.0f, true, false);
                on6 on6Var = new on6(context);
                this.w = on6Var;
                op9.d(on6Var);
                yk6 yk6Var = new yk6(context, b2);
                this.R = yk6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                r63 r63Var = nv3.e;
                loadAnimation.setInterpolator(r63Var);
                yk6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(r63Var);
                yk6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, b1f.e(-2, -2, 17));
                yk6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(jh6.M0(2131742338, "WrongCode"));
                textView4.setLineSpacing(am.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
                yk6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(yk6Var, b1f.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, b1f.e(-1, -2, 48));
                    frameLayout4.addView(on6Var, b1f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(yk6Var, b1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, b1f.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, b1f.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        ku2.s(textView5, 1, 18.0f);
        textView5.setText(jh6.M0(nn6Var.G != 3 ? 2131752102 : z ? 2131743193 : 2131752104, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView5, b1f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        xxa xxaVar2 = new xxa(null, context, false);
        this.c = xxaVar2;
        xxaVar2.setTextSize(1, 14.0f);
        xxaVar2.setGravity(17);
        xxaVar2.setLineSpacing(am.M(2.0f), 1.0f);
        addView(xxaVar2, b1f.t(-2, -2, 1, 24, 8, 24, 0));
        xk6 xk6Var2 = new xk6((byte) 0, context, this);
        this.a = xk6Var2;
        addView(xk6Var2, b1f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(am.M(2.0f), 1.0f);
        textView22.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, am.M(9.0f), am.M(18.0f), am.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new j03(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) jh6.M0(2131744971, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: wk6
            public final /* synthetic */ zk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                zk6 zk6Var = this.b;
                switch (b4) {
                    case 0:
                        ru7.e().a(new hd0(zk6Var, (byte) 1), ru7.h5);
                        Context context2 = zk6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        f5f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        zd4 a = dxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new e64(zk6Var, a, (byte) 22));
                        break;
                    case 1:
                        zk6Var.o();
                        break;
                    default:
                        TextView textView32 = zk6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            zk6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = zk6Var.M;
                            tL_auth_resendCode.phone_code_hash = zk6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", zk6Var.J);
                            bundle.putString("ephone", zk6Var.K);
                            bundle.putString("phoneFormated", zk6Var.M);
                            i2 = ((e) zk6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(zk6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        am.W3(frameLayout22, nn6Var.G == 3 && !z, 1.0f, true, false);
        zb zbVar3 = new zb(context, (byte) 24);
        this.n = zbVar3;
        zbVar3.setText(jh6.M0(2131748464, null));
        zbVar3.setGravity(17);
        zbVar3.setTextSize(1, 14.0f);
        zbVar3.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        zbVar3.setMaxLines(2);
        zbVar3.setOnClickListener(new gx5(this, context, (byte) 10));
        frameLayout22.addView(zbVar3);
        zb zbVar22 = new zb(context, (byte) 25);
        this.r = zbVar22;
        zbVar22.setGravity(17);
        zbVar22.setTextSize(1, 14.0f);
        zbVar22.setLineSpacing(am.M(2.0f), 1.0f);
        zbVar22.setMaxLines(3);
        zbVar22.setOnClickListener(new View.OnClickListener(this) { // from class: wk6
            public final /* synthetic */ zk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                zk6 zk6Var = this.b;
                switch (b4) {
                    case 0:
                        ru7.e().a(new hd0(zk6Var, (byte) 1), ru7.h5);
                        Context context2 = zk6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        f5f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        zd4 a = dxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new e64(zk6Var, a, (byte) 22));
                        break;
                    case 1:
                        zk6Var.o();
                        break;
                    default:
                        TextView textView32 = zk6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            zk6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = zk6Var.M;
                            tL_auth_resendCode.phone_code_hash = zk6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", zk6Var.J);
                            bundle.putString("ephone", zk6Var.K);
                            bundle.putString("phoneFormated", zk6Var.M);
                            i2 = ((e) zk6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(zk6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        zbVar22.setPadding(0, am.M(16.0f), 0, am.M(16.0f));
        zbVar22.setVisibility(8);
        frameLayout22.addView(zbVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(am.M(2.0f), 1.0f);
        textView32.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(jh6.M0(2131745776, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: wk6
            public final /* synthetic */ zk6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                zk6 zk6Var = this.b;
                switch (b4) {
                    case 0:
                        ru7.e().a(new hd0(zk6Var, (byte) 1), ru7.h5);
                        Context context2 = zk6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        f5f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        zd4 a = dxe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new e64(zk6Var, a, (byte) 22));
                        break;
                    case 1:
                        zk6Var.o();
                        break;
                    default:
                        TextView textView322 = zk6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            zk6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = zk6Var.M;
                            tL_auth_resendCode.phone_code_hash = zk6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", zk6Var.J);
                            bundle.putString("ephone", zk6Var.K);
                            bundle.putString("phoneFormated", zk6Var.M);
                            i2 = ((e) zk6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new zb5(zk6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        am.W3(textView32, false, 1.0f, true, false);
        on6 on6Var2 = new on6(context);
        this.w = on6Var2;
        op9.d(on6Var2);
        yk6 yk6Var2 = new yk6(context, b2);
        this.R = yk6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        r63 r63Var2 = nv3.e;
        loadAnimation3.setInterpolator(r63Var2);
        yk6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(r63Var2);
        yk6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, b1f.e(-2, -2, 17));
        yk6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(jh6.M0(2131742338, "WrongCode"));
        textView42.setLineSpacing(am.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        yk6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, b1f.l(1.0f, -1, 0));
    }

    @Override // hva
    public final void g() {
        if (this.I != 0) {
            am.r(this.V);
        }
    }

    @Override // hva
    public String getHeaderName() {
        return jh6.M0(2131743193, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hva
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        am.r(this.U);
        xk6 xk6Var = this.a;
        byte b = 1;
        xk6Var.e = true;
        nm2[] nm2VarArr = xk6Var.f;
        byte b2 = 0;
        if (nm2VarArr != null) {
            for (nm2 nm2Var : nm2VarArr) {
                nm2Var.C(0.0f);
            }
        }
        String code = xk6Var.getCode();
        int length = code.length();
        nn6 nn6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (nn6Var.getParentActivity() == null) {
                return;
            }
            try {
                xk6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (nm2 nm2Var2 : xk6Var.f) {
                nm2Var2.B(1.0f);
            }
            xk6Var.f[0].requestFocus();
            am.D3(10.0f, xk6Var, new tk6(this, b));
            return;
        }
        this.F = true;
        nn6Var.C1(0, true);
        if (nn6Var.G == 3) {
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
        xk6Var.e = true;
        nm2[] nm2VarArr2 = xk6Var.f;
        if (nm2VarArr2 != null) {
            for (nm2 nm2Var3 : nm2VarArr2) {
                nm2Var3.C(0.0f);
            }
        }
        i = ((e) nn6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new qk6(this, code, b2), 10);
    }

    @Override // hva
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            am.g3(new tk6(this, (byte) 8), nn6.C0);
        }
    }

    @Override // hva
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

    @Override // hva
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

    @Override // hva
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
            nn6 nn6Var = this.a0;
            byte b = nn6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            xxa xxaVar = this.c;
            if (b == 3) {
                xxaVar.setText(jh6.a0(null, null, 2131752101, this.L));
                am.W3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                xxaVar.setText(jh6.a0(null, null, 2131743192, this.L));
                am.W3(frameLayout, false, 1.0f, true, false);
            } else {
                am.W3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.I == 0 ? 0 : 8);
                this.r.setVisibility(this.I != 0 ? 0 : 8);
                if (this.I != 0) {
                    q();
                }
            }
            int i2 = this.P;
            xk6 xk6Var = this.a;
            xk6Var.b(i2, 1);
            for (nm2 nm2Var : xk6Var.f) {
                nm2Var.setShowSoftInputOnFocusCompat(am.D1());
                nm2Var.addTextChangedListener(new d7(this, (byte) 29));
                nm2Var.setOnFocusChangeListener(new cu0(this, (byte) 6));
            }
            xk6Var.setText("");
            if (!this.O && nn6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    bvb bvbVar = new bvb();
                    bvbVar.a |= 256;
                    bvbVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    bvbVar.c = i3;
                    spannableStringBuilder.setSpan(new cvb(bvbVar, 0), indexOf, i3, 0);
                }
                xxaVar.setText(am.n0(jh6.M0(2131752103, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            nn6Var.O1(xk6Var.f[0]);
            xk6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                am.g3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                am.g3(this.V, 1000L);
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
            xk6 xk6Var = this.a;
            if (i >= xk6Var.f.length) {
                xk6Var.postDelayed(new b76(this, runnable, (byte) 18), (r2.length * 75) + 400);
                return;
            } else {
                xk6Var.postDelayed(new t23((Object) this, i, (byte) 21), i * 75);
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
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new rk6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        am.U3(this.f, z);
        am.U3(this.h, (z || this.a0.G == 3 || this.Q) ? false : true);
        on6 on6Var = this.w;
        if (on6Var.getVisibility() != 8) {
            on6Var.setLayoutParams(b1f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            on6Var.requestLayout();
        }
    }

    public final void q() {
        String a0;
        int currentTimeMillis = (int) (this.I - (System.currentTimeMillis() / 1000));
        int i = this.I;
        byte b = 0;
        zb zbVar = this.r;
        if (i <= 0 || currentTimeMillis <= 0) {
            zbVar.setVisibility(0);
            zbVar.setText(jh6.M0(2131748458, null));
            am.g3(new tk6(this, b), 1000L);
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
            a0 = jh6.a0(null, null, 2131748461, jh6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = jh6.a0(null, null, 2131748461, sb.toString());
        }
        String a02 = jh6.a0(null, null, 2131748460, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new pr4(jwb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        zbVar.setText(valueOf);
        am.g3(this.V, 1000L);
    }

    @Override // hva
    public final void updateColors() {
        this.b.setTextColor(jwb.x0(null, jwb.G6, false));
        int i = jwb.D6;
        this.c.setTextColor(jwb.x0(null, i, false));
        int i2 = jwb.q6;
        this.d.setTextColor(jwb.x0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(jwb.x0(null, i2, false));
        this.n.setTextColor(jwb.x0(null, i2, false));
        this.r.setTextColor(jwb.x0(null, i, false));
        this.s.setTextColor(jwb.x0(null, jwb.q7, false));
        this.a.invalidate();
    }
}
