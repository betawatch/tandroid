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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vj6 extends qua {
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
    public final uj6 R;
    public boolean S;
    public final pj6 T;
    public final pj6 U;
    public final pj6 V;
    public boolean W;
    public final tj6 a;
    public final /* synthetic */ im6 a0;
    public final TextView b;
    public final hxa c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final zb n;
    public final zb r;
    public final TextView s;
    public final jm6 w;
    public final g99 x;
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
    public vj6(im6 im6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = im6Var;
        this.T = new pj6(this, (byte) 4);
        this.U = new pj6(this, (byte) 6);
        this.V = new pj6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        g99 g99Var = new g99(context);
        this.x = g99Var;
        if (!z || im6Var.G == 3) {
            g99Var.f(R.raw.email_check_inbox, yt7.E1, yt7.E1, null);
        } else {
            g99Var.f(R.raw.email_setup_heart, yt7.E1, yt7.E1, null);
        }
        final byte b2 = 0;
        g99Var.setAutoRepeat(false);
        frameLayout.addView(g99Var, n0f.e(yt7.E1, yt7.E1, 1));
        if (!ul.O1()) {
            Point point = ul.q;
            if (point.x <= point.y || ul.Q1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, n0f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                gu2.s(textView, 1, 18.0f);
                textView.setText(fg6.M0(im6Var.G != 3 ? 2131752101 : z ? 2131743216 : 2131752103, null));
                textView.setGravity(17);
                textView.setLineSpacing(ul.M(2.0f), 1.0f);
                addView(textView, n0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                hxa hxaVar = new hxa(null, context, false);
                this.c = hxaVar;
                hxaVar.setTextSize(1, 14.0f);
                hxaVar.setGravity(17);
                hxaVar.setLineSpacing(ul.M(2.0f), 1.0f);
                addView(hxaVar, n0f.t(-2, -2, 1, 24, 8, 24, 0));
                tj6 tj6Var = new tj6((byte) 0, context, this);
                this.a = tj6Var;
                addView(tj6Var, n0f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(ul.M(2.0f), 1.0f);
                textView2.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, ul.M(9.0f), ul.M(18.0f), ul.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new h03(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) fg6.M0(2131744994, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: sj6
                    public final /* synthetic */ vj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        vj6 vj6Var = this.b;
                        switch (b4) {
                            case 0:
                                yt7.e().a(new cd0(vj6Var, (byte) 1), yt7.h5);
                                Context context2 = vj6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = j21.h;
                                r4f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                wd4 a = mwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new c64(vj6Var, a, (byte) 22));
                                break;
                            case 1:
                                vj6Var.o();
                                break;
                            default:
                                TextView textView3 = vj6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    vj6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = vj6Var.M;
                                    tL_auth_resendCode.phone_code_hash = vj6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", vj6Var.J);
                                    bundle.putString("ephone", vj6Var.K);
                                    bundle.putString("phoneFormated", vj6Var.M);
                                    i2 = ((e) vj6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ua5(vj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                ul.V3(frameLayout2, im6Var.G == 3 && !z, 1.0f, true, false);
                zb zbVar = new zb(context, (byte) 24);
                this.n = zbVar;
                zbVar.setText(fg6.M0(2131748481, null));
                zbVar.setGravity(17);
                zbVar.setTextSize(1, 14.0f);
                zbVar.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                zbVar.setMaxLines(2);
                zbVar.setOnClickListener(new hy5(this, context, (byte) 8));
                frameLayout2.addView(zbVar);
                zb zbVar2 = new zb(context, (byte) 25);
                this.r = zbVar2;
                zbVar2.setGravity(17);
                zbVar2.setTextSize(1, 14.0f);
                zbVar2.setLineSpacing(ul.M(2.0f), 1.0f);
                zbVar2.setMaxLines(3);
                zbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: sj6
                    public final /* synthetic */ vj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        vj6 vj6Var = this.b;
                        switch (b4) {
                            case 0:
                                yt7.e().a(new cd0(vj6Var, (byte) 1), yt7.h5);
                                Context context2 = vj6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = j21.h;
                                r4f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                wd4 a = mwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new c64(vj6Var, a, (byte) 22));
                                break;
                            case 1:
                                vj6Var.o();
                                break;
                            default:
                                TextView textView3 = vj6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    vj6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = vj6Var.M;
                                    tL_auth_resendCode.phone_code_hash = vj6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", vj6Var.J);
                                    bundle.putString("ephone", vj6Var.K);
                                    bundle.putString("phoneFormated", vj6Var.M);
                                    i2 = ((e) vj6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ua5(vj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                zbVar2.setPadding(0, ul.M(16.0f), 0, ul.M(16.0f));
                zbVar2.setVisibility(8);
                frameLayout2.addView(zbVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(ul.M(2.0f), 1.0f);
                textView3.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(fg6.M0(2131745793, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: sj6
                    public final /* synthetic */ vj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        vj6 vj6Var = this.b;
                        switch (b4) {
                            case 0:
                                yt7.e().a(new cd0(vj6Var, (byte) 1), yt7.h5);
                                Context context2 = vj6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = j21.h;
                                r4f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                wd4 a = mwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new c64(vj6Var, a, (byte) 22));
                                break;
                            case 1:
                                vj6Var.o();
                                break;
                            default:
                                TextView textView32 = vj6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    vj6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = vj6Var.M;
                                    tL_auth_resendCode.phone_code_hash = vj6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", vj6Var.J);
                                    bundle.putString("ephone", vj6Var.K);
                                    bundle.putString("phoneFormated", vj6Var.M);
                                    i2 = ((e) vj6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ua5(vj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                ul.V3(textView3, false, 1.0f, true, false);
                jm6 jm6Var = new jm6(context);
                this.w = jm6Var;
                ou9.e(jm6Var);
                uj6 uj6Var = new uj6(context, b2);
                this.R = uj6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                n63 n63Var = lv3.e;
                loadAnimation.setInterpolator(n63Var);
                uj6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(n63Var);
                uj6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, n0f.e(-2, -2, 17));
                uj6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(fg6.M0(2131742361, "WrongCode"));
                textView4.setLineSpacing(ul.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                uj6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(uj6Var, n0f.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, n0f.e(-1, -2, 48));
                    frameLayout4.addView(jm6Var, n0f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(uj6Var, n0f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, n0f.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, n0f.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        gu2.s(textView5, 1, 18.0f);
        textView5.setText(fg6.M0(im6Var.G != 3 ? 2131752101 : z ? 2131743216 : 2131752103, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView5, n0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        hxa hxaVar2 = new hxa(null, context, false);
        this.c = hxaVar2;
        hxaVar2.setTextSize(1, 14.0f);
        hxaVar2.setGravity(17);
        hxaVar2.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(hxaVar2, n0f.t(-2, -2, 1, 24, 8, 24, 0));
        tj6 tj6Var2 = new tj6((byte) 0, context, this);
        this.a = tj6Var2;
        addView(tj6Var2, n0f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(ul.M(2.0f), 1.0f);
        textView22.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, ul.M(9.0f), ul.M(18.0f), ul.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new h03(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) fg6.M0(2131744994, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: sj6
            public final /* synthetic */ vj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                vj6 vj6Var = this.b;
                switch (b4) {
                    case 0:
                        yt7.e().a(new cd0(vj6Var, (byte) 1), yt7.h5);
                        Context context2 = vj6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = j21.h;
                        r4f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        wd4 a = mwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new c64(vj6Var, a, (byte) 22));
                        break;
                    case 1:
                        vj6Var.o();
                        break;
                    default:
                        TextView textView32 = vj6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            vj6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = vj6Var.M;
                            tL_auth_resendCode.phone_code_hash = vj6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", vj6Var.J);
                            bundle.putString("ephone", vj6Var.K);
                            bundle.putString("phoneFormated", vj6Var.M);
                            i2 = ((e) vj6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ua5(vj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        ul.V3(frameLayout22, im6Var.G == 3 && !z, 1.0f, true, false);
        zb zbVar3 = new zb(context, (byte) 24);
        this.n = zbVar3;
        zbVar3.setText(fg6.M0(2131748481, null));
        zbVar3.setGravity(17);
        zbVar3.setTextSize(1, 14.0f);
        zbVar3.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        zbVar3.setMaxLines(2);
        zbVar3.setOnClickListener(new hy5(this, context, (byte) 8));
        frameLayout22.addView(zbVar3);
        zb zbVar22 = new zb(context, (byte) 25);
        this.r = zbVar22;
        zbVar22.setGravity(17);
        zbVar22.setTextSize(1, 14.0f);
        zbVar22.setLineSpacing(ul.M(2.0f), 1.0f);
        zbVar22.setMaxLines(3);
        zbVar22.setOnClickListener(new View.OnClickListener(this) { // from class: sj6
            public final /* synthetic */ vj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                vj6 vj6Var = this.b;
                switch (b4) {
                    case 0:
                        yt7.e().a(new cd0(vj6Var, (byte) 1), yt7.h5);
                        Context context2 = vj6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = j21.h;
                        r4f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        wd4 a = mwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new c64(vj6Var, a, (byte) 22));
                        break;
                    case 1:
                        vj6Var.o();
                        break;
                    default:
                        TextView textView32 = vj6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            vj6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = vj6Var.M;
                            tL_auth_resendCode.phone_code_hash = vj6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", vj6Var.J);
                            bundle.putString("ephone", vj6Var.K);
                            bundle.putString("phoneFormated", vj6Var.M);
                            i2 = ((e) vj6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ua5(vj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        zbVar22.setPadding(0, ul.M(16.0f), 0, ul.M(16.0f));
        zbVar22.setVisibility(8);
        frameLayout22.addView(zbVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(ul.M(2.0f), 1.0f);
        textView32.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(fg6.M0(2131745793, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: sj6
            public final /* synthetic */ vj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                vj6 vj6Var = this.b;
                switch (b4) {
                    case 0:
                        yt7.e().a(new cd0(vj6Var, (byte) 1), yt7.h5);
                        Context context2 = vj6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = j21.h;
                        r4f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        wd4 a = mwe.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new c64(vj6Var, a, (byte) 22));
                        break;
                    case 1:
                        vj6Var.o();
                        break;
                    default:
                        TextView textView322 = vj6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            vj6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = vj6Var.M;
                            tL_auth_resendCode.phone_code_hash = vj6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", vj6Var.J);
                            bundle.putString("ephone", vj6Var.K);
                            bundle.putString("phoneFormated", vj6Var.M);
                            i2 = ((e) vj6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new ua5(vj6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        ul.V3(textView32, false, 1.0f, true, false);
        jm6 jm6Var2 = new jm6(context);
        this.w = jm6Var2;
        ou9.e(jm6Var2);
        uj6 uj6Var2 = new uj6(context, b2);
        this.R = uj6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        n63 n63Var2 = lv3.e;
        loadAnimation3.setInterpolator(n63Var2);
        uj6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(n63Var2);
        uj6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, n0f.e(-2, -2, 17));
        uj6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(fg6.M0(2131742361, "WrongCode"));
        textView42.setLineSpacing(ul.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        uj6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, n0f.l(1.0f, -1, 0));
    }

    @Override // qua
    public final void g() {
        if (this.I != 0) {
            ul.r(this.V);
        }
    }

    @Override // qua
    public String getHeaderName() {
        return fg6.M0(2131743216, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qua
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        ul.r(this.U);
        tj6 tj6Var = this.a;
        byte b = 1;
        tj6Var.e = true;
        jm2[] jm2VarArr = tj6Var.f;
        byte b2 = 0;
        if (jm2VarArr != null) {
            for (jm2 jm2Var : jm2VarArr) {
                jm2Var.C(0.0f);
            }
        }
        String code = tj6Var.getCode();
        int length = code.length();
        im6 im6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (im6Var.getParentActivity() == null) {
                return;
            }
            try {
                tj6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (jm2 jm2Var2 : tj6Var.f) {
                jm2Var2.B(1.0f);
            }
            tj6Var.f[0].requestFocus();
            ul.C3(10.0f, tj6Var, new pj6(this, b));
            return;
        }
        this.F = true;
        im6Var.B1(0, true);
        if (im6Var.G == 3) {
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
        tj6Var.e = true;
        jm2[] jm2VarArr2 = tj6Var.f;
        if (jm2VarArr2 != null) {
            for (jm2 jm2Var3 : jm2VarArr2) {
                jm2Var3.C(0.0f);
            }
        }
        i = ((e) im6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new mj6(this, code, b2), 10);
    }

    @Override // qua
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            ul.f3(new pj6(this, (byte) 8), im6.A0);
        }
    }

    @Override // qua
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

    @Override // qua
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

    @Override // qua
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
            im6 im6Var = this.a0;
            byte b = im6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            hxa hxaVar = this.c;
            if (b == 3) {
                hxaVar.setText(fg6.a0(null, null, 2131752100, this.L));
                ul.V3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                hxaVar.setText(fg6.a0(null, null, 2131743215, this.L));
                ul.V3(frameLayout, false, 1.0f, true, false);
            } else {
                ul.V3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.I == 0 ? 0 : 8);
                this.r.setVisibility(this.I != 0 ? 0 : 8);
                if (this.I != 0) {
                    q();
                }
            }
            int i2 = this.P;
            tj6 tj6Var = this.a;
            tj6Var.b(i2, 1);
            for (jm2 jm2Var : tj6Var.f) {
                jm2Var.setShowSoftInputOnFocusCompat(ul.C1());
                jm2Var.addTextChangedListener(new d7(this, (byte) 27));
                jm2Var.setOnFocusChangeListener(new xt0(this, (byte) 6));
            }
            tj6Var.setText("");
            if (!this.O && im6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    jub jubVar = new jub();
                    jubVar.a |= 256;
                    jubVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    jubVar.c = i3;
                    spannableStringBuilder.setSpan(new kub(jubVar, 0), indexOf, i3, 0);
                }
                hxaVar.setText(ul.n0(fg6.M0(2131752102, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            im6Var.M1(tj6Var.f[0]);
            tj6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                ul.f3(this.U, bundle.getInt("timeout"));
            }
            if (this.I != 0) {
                ul.f3(this.V, 1000L);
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
            tj6 tj6Var = this.a;
            if (i >= tj6Var.f.length) {
                tj6Var.postDelayed(new j86(this, runnable, (byte) 14), (r2.length * 75) + 400);
                return;
            } else {
                tj6Var.postDelayed(new kn3((Object) this, i, (byte) 20), i * 75);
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
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new nj6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        removeCallbacks(this.U);
    }

    public final void p(boolean z) {
        ul.T3(this.f, z);
        ul.T3(this.h, (z || this.a0.G == 3 || this.Q) ? false : true);
        jm6 jm6Var = this.w;
        if (jm6Var.getVisibility() != 8) {
            jm6Var.setLayoutParams(n0f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            jm6Var.requestLayout();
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
            zbVar.setText(fg6.M0(2131748475, null));
            ul.f3(new pj6(this, b), 1000L);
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
            a0 = fg6.a0(null, null, 2131748478, fg6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = fg6.a0(null, null, 2131748478, sb.toString());
        }
        String a02 = fg6.a0(null, null, 2131748477, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new lr4(svb.q6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        zbVar.setText(valueOf);
        ul.f3(this.V, 1000L);
    }

    @Override // qua
    public final void updateColors() {
        this.b.setTextColor(svb.x0(null, svb.G6, false));
        int i = svb.D6;
        this.c.setTextColor(svb.x0(null, i, false));
        int i2 = svb.q6;
        this.d.setTextColor(svb.x0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(svb.x0(null, i2, false));
        this.n.setTextColor(svb.x0(null, i2, false));
        this.r.setTextColor(svb.x0(null, i, false));
        this.s.setTextColor(svb.x0(null, svb.q7, false));
        this.a.invalidate();
    }
}
