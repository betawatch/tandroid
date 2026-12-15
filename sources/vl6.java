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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vl6 extends pwa {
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
    public final ul6 R;
    public boolean S;
    public final pl6 T;
    public final pl6 U;
    public final pl6 V;
    public boolean W;
    public final tl6 a;
    public final /* synthetic */ io6 a0;
    public final TextView b;
    public final hza c;
    public final TextView d;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final ac n;
    public final ac r;
    public final TextView s;
    public final jo6 w;
    public final db9 x;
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
    public vl6(io6 io6Var, Context context, boolean z) {
        super(context);
        int i;
        this.a0 = io6Var;
        this.T = new pl6(this, (byte) 4);
        this.U = new pl6(this, (byte) 6);
        this.V = new pl6(this, (byte) 7);
        this.Q = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        db9 db9Var = new db9(context);
        this.x = db9Var;
        if (!z || io6Var.G == 3) {
            db9Var.f(R.raw.email_check_inbox, ov7.E1, ov7.E1, null);
        } else {
            db9Var.f(R.raw.email_setup_heart, ov7.E1, ov7.E1, null);
        }
        final byte b2 = 0;
        db9Var.setAutoRepeat(false);
        frameLayout.addView(db9Var, x2f.e(ov7.E1, ov7.E1, 1));
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, x2f.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                zu2.r(textView, 1, 18.0f);
                textView.setText(fi6.M0(io6Var.G != 3 ? 2131752102 : z ? 2131743177 : 2131752104, null));
                textView.setGravity(17);
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView, x2f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                hza hzaVar = new hza(null, context, false);
                this.c = hzaVar;
                hzaVar.setTextSize(1, 14.0f);
                hzaVar.setGravity(17);
                hzaVar.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(hzaVar, x2f.t(-2, -2, 1, 24, 8, 24, 0));
                tl6 tl6Var = new tl6((byte) 0, context, this);
                this.a = tl6Var;
                addView(tl6Var, x2f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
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
                spannableStringBuilder.append((CharSequence) fi6.M0(2131744955, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: sl6
                    public final /* synthetic */ vl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        vl6 vl6Var = this.b;
                        switch (b4) {
                            case 0:
                                ov7.e().a(new id0(vl6Var, (byte) 1), ov7.h5);
                                Context context2 = vl6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                z6f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                ne4 a = xye.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new s64(vl6Var, a, (byte) 23));
                                break;
                            case 1:
                                vl6Var.o();
                                break;
                            default:
                                TextView textView3 = vl6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    vl6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = vl6Var.M;
                                    tL_auth_resendCode.phone_code_hash = vl6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", vl6Var.J);
                                    bundle.putString("ephone", vl6Var.K);
                                    bundle.putString("phoneFormated", vl6Var.M);
                                    i2 = ((e) vl6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new uc5(vl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                bm.W3(frameLayout2, io6Var.G == 3 && !z, 1.0f, true, false);
                ac acVar = new ac(context, (byte) 24);
                this.n = acVar;
                acVar.setText(fi6.M0(2131748455, null));
                acVar.setGravity(17);
                acVar.setTextSize(1, 14.0f);
                acVar.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                acVar.setMaxLines(2);
                acVar.setOnClickListener(new cy5(this, context, (byte) 10));
                frameLayout2.addView(acVar);
                ac acVar2 = new ac(context, (byte) 25);
                this.r = acVar2;
                acVar2.setGravity(17);
                acVar2.setTextSize(1, 14.0f);
                acVar2.setLineSpacing(bm.M(2.0f), 1.0f);
                acVar2.setMaxLines(3);
                acVar2.setOnClickListener(new View.OnClickListener(this) { // from class: sl6
                    public final /* synthetic */ vl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        vl6 vl6Var = this.b;
                        switch (b4) {
                            case 0:
                                ov7.e().a(new id0(vl6Var, (byte) 1), ov7.h5);
                                Context context2 = vl6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                z6f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                ne4 a = xye.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new s64(vl6Var, a, (byte) 23));
                                break;
                            case 1:
                                vl6Var.o();
                                break;
                            default:
                                TextView textView3 = vl6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    vl6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = vl6Var.M;
                                    tL_auth_resendCode.phone_code_hash = vl6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", vl6Var.J);
                                    bundle.putString("ephone", vl6Var.K);
                                    bundle.putString("phoneFormated", vl6Var.M);
                                    i2 = ((e) vl6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new uc5(vl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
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
                textView3.setText(fi6.M0(2131745760, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: sl6
                    public final /* synthetic */ vl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        vl6 vl6Var = this.b;
                        switch (b4) {
                            case 0:
                                ov7.e().a(new id0(vl6Var, (byte) 1), ov7.h5);
                                Context context2 = vl6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = o21.h;
                                z6f.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.F)) {
                                    Scope scope = GoogleSignInOptions.E;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                ne4 a = xye.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new s64(vl6Var, a, (byte) 23));
                                break;
                            case 1:
                                vl6Var.o();
                                break;
                            default:
                                TextView textView32 = vl6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    vl6Var.p(false);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode.phone_number = vl6Var.M;
                                    tL_auth_resendCode.phone_code_hash = vl6Var.N;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", vl6Var.J);
                                    bundle.putString("ephone", vl6Var.K);
                                    bundle.putString("phoneFormated", vl6Var.M);
                                    i2 = ((e) vl6Var.a0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new uc5(vl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                bm.W3(textView3, false, 1.0f, true, false);
                jo6 jo6Var = new jo6(context);
                this.w = jo6Var;
                ym9.e(jo6Var);
                ul6 ul6Var = new ul6(context, b2);
                this.R = ul6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                f73 f73Var = bw3.e;
                loadAnimation.setInterpolator(f73Var);
                ul6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(f73Var);
                ul6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, x2f.e(-2, -2, 17));
                ul6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(fi6.M0(2131742318, "WrongCode"));
                textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                ul6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(ul6Var, x2f.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, x2f.e(-1, -2, 48));
                    frameLayout4.addView(jo6Var, x2f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, x2f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(ul6Var, x2f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, x2f.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, x2f.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        zu2.r(textView5, 1, 18.0f);
        textView5.setText(fi6.M0(io6Var.G != 3 ? 2131752102 : z ? 2131743177 : 2131752104, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView5, x2f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        hza hzaVar2 = new hza(null, context, false);
        this.c = hzaVar2;
        hzaVar2.setTextSize(1, 14.0f);
        hzaVar2.setGravity(17);
        hzaVar2.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(hzaVar2, x2f.t(-2, -2, 1, 24, 8, 24, 0));
        tl6 tl6Var2 = new tl6((byte) 0, context, this);
        this.a = tl6Var2;
        addView(tl6Var2, x2f.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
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
        spannableStringBuilder2.append((CharSequence) fi6.M0(2131744955, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: sl6
            public final /* synthetic */ vl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                vl6 vl6Var = this.b;
                switch (b4) {
                    case 0:
                        ov7.e().a(new id0(vl6Var, (byte) 1), ov7.h5);
                        Context context2 = vl6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        z6f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        ne4 a = xye.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new s64(vl6Var, a, (byte) 23));
                        break;
                    case 1:
                        vl6Var.o();
                        break;
                    default:
                        TextView textView32 = vl6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            vl6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = vl6Var.M;
                            tL_auth_resendCode.phone_code_hash = vl6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", vl6Var.J);
                            bundle.putString("ephone", vl6Var.K);
                            bundle.putString("phoneFormated", vl6Var.M);
                            i2 = ((e) vl6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new uc5(vl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        bm.W3(frameLayout22, io6Var.G == 3 && !z, 1.0f, true, false);
        ac acVar3 = new ac(context, (byte) 24);
        this.n = acVar3;
        acVar3.setText(fi6.M0(2131748455, null));
        acVar3.setGravity(17);
        acVar3.setTextSize(1, 14.0f);
        acVar3.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        acVar3.setMaxLines(2);
        acVar3.setOnClickListener(new cy5(this, context, (byte) 10));
        frameLayout22.addView(acVar3);
        ac acVar22 = new ac(context, (byte) 25);
        this.r = acVar22;
        acVar22.setGravity(17);
        acVar22.setTextSize(1, 14.0f);
        acVar22.setLineSpacing(bm.M(2.0f), 1.0f);
        acVar22.setMaxLines(3);
        acVar22.setOnClickListener(new View.OnClickListener(this) { // from class: sl6
            public final /* synthetic */ vl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                vl6 vl6Var = this.b;
                switch (b4) {
                    case 0:
                        ov7.e().a(new id0(vl6Var, (byte) 1), ov7.h5);
                        Context context2 = vl6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        z6f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        ne4 a = xye.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new s64(vl6Var, a, (byte) 23));
                        break;
                    case 1:
                        vl6Var.o();
                        break;
                    default:
                        TextView textView32 = vl6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            vl6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = vl6Var.M;
                            tL_auth_resendCode.phone_code_hash = vl6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", vl6Var.J);
                            bundle.putString("ephone", vl6Var.K);
                            bundle.putString("phoneFormated", vl6Var.M);
                            i2 = ((e) vl6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new uc5(vl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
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
        textView32.setText(fi6.M0(2131745760, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: sl6
            public final /* synthetic */ vl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                vl6 vl6Var = this.b;
                switch (b4) {
                    case 0:
                        ov7.e().a(new id0(vl6Var, (byte) 1), ov7.h5);
                        Context context2 = vl6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = o21.h;
                        z6f.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.F)) {
                            Scope scope = GoogleSignInOptions.E;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        ne4 a = xye.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new s64(vl6Var, a, (byte) 23));
                        break;
                    case 1:
                        vl6Var.o();
                        break;
                    default:
                        TextView textView322 = vl6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            vl6Var.p(false);
                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                            tL_auth_resendCode.phone_number = vl6Var.M;
                            tL_auth_resendCode.phone_code_hash = vl6Var.N;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", vl6Var.J);
                            bundle.putString("ephone", vl6Var.K);
                            bundle.putString("phoneFormated", vl6Var.M);
                            i2 = ((e) vl6Var.a0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(tL_auth_resendCode, new uc5(vl6Var, bundle, tL_auth_resendCode, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        bm.W3(textView32, false, 1.0f, true, false);
        jo6 jo6Var2 = new jo6(context);
        this.w = jo6Var2;
        ym9.e(jo6Var2);
        ul6 ul6Var2 = new ul6(context, b2);
        this.R = ul6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        f73 f73Var2 = bw3.e;
        loadAnimation3.setInterpolator(f73Var2);
        ul6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(f73Var2);
        ul6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, x2f.e(-2, -2, 17));
        ul6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(fi6.M0(2131742318, "WrongCode"));
        textView42.setLineSpacing(bm.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        ul6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, x2f.l(1.0f, -1, 0));
    }

    @Override // pwa
    public final void g() {
        if (this.I != 0) {
            bm.r(this.V);
        }
    }

    @Override // pwa
    public String getHeaderName() {
        return fi6.M0(2131743177, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pwa
    public final void h(String str) {
        TLRPC.TL_auth_signIn tL_auth_signIn;
        int i;
        if (this.F) {
            return;
        }
        bm.r(this.U);
        tl6 tl6Var = this.a;
        byte b = 1;
        tl6Var.e = true;
        zm2[] zm2VarArr = tl6Var.f;
        byte b2 = 0;
        if (zm2VarArr != null) {
            for (zm2 zm2Var : zm2VarArr) {
                zm2Var.C(0.0f);
            }
        }
        String code = tl6Var.getCode();
        int length = code.length();
        io6 io6Var = this.a0;
        if (length == 0 && this.G == null) {
            if (io6Var.getParentActivity() == null) {
                return;
            }
            try {
                tl6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (zm2 zm2Var2 : tl6Var.f) {
                zm2Var2.B(1.0f);
            }
            tl6Var.f[0].requestFocus();
            bm.D3(10.0f, tl6Var, new pl6(this, b));
            return;
        }
        this.F = true;
        io6Var.C1(0, true);
        if (io6Var.G == 3) {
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
        tl6Var.e = true;
        zm2[] zm2VarArr2 = tl6Var.f;
        if (zm2VarArr2 != null) {
            for (zm2 zm2Var3 : zm2VarArr2) {
                zm2Var3.C(0.0f);
            }
        }
        i = ((e) io6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_signIn, new ml6(this, code, b2), 10);
    }

    @Override // pwa
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            bm.g3(new pl6(this, (byte) 8), io6.C0);
        }
    }

    @Override // pwa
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

    @Override // pwa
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

    @Override // pwa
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
            io6 io6Var = this.a0;
            byte b = io6Var.G;
            int i = 8;
            FrameLayout frameLayout = this.h;
            hza hzaVar = this.c;
            if (b == 3) {
                hzaVar.setText(fi6.a0(null, null, 2131752101, this.L));
                bm.W3(frameLayout, false, 1.0f, true, false);
            } else if (this.Q) {
                hzaVar.setText(fi6.a0(null, null, 2131743176, this.L));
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
            tl6 tl6Var = this.a;
            tl6Var.b(i2, 1);
            for (zm2 zm2Var : tl6Var.f) {
                zm2Var.setShowSoftInputOnFocusCompat(bm.D1());
                zm2Var.addTextChangedListener(new d7(this, (byte) 29));
                zm2Var.setOnFocusChangeListener(new cu0(this, (byte) 6));
            }
            tl6Var.setText("");
            if (!this.O && io6Var.G != 3) {
                String string = this.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    owb owbVar = new owb();
                    owbVar.a |= 256;
                    owbVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    owbVar.c = i3;
                    spannableStringBuilder.setSpan(new pwb(owbVar, 0), indexOf, i3, 0);
                }
                hzaVar.setText(bm.n0(fi6.M0(2131752103, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            io6Var.O1(tl6Var.f[0]);
            tl6Var.requestFocus();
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
            tl6 tl6Var = this.a;
            if (i >= tl6Var.f.length) {
                tl6Var.postDelayed(new x76(this, runnable, (byte) 17), (r2.length * 75) + 400);
                return;
            } else {
                tl6Var.postDelayed(new f33((Object) this, i, (byte) 21), i * 75);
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
        this.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new nl6(this, bundle, tL_auth_resetLoginEmail, (byte) 0), 10);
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
        jo6 jo6Var = this.w;
        if (jo6Var.getVisibility() != 8) {
            jo6Var.setLayoutParams(x2f.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            jo6Var.requestLayout();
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
            acVar.setText(fi6.M0(2131748449, null));
            bm.g3(new pl6(this, b), 1000L);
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
            a0 = fi6.a0(null, null, 2131748452, fi6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = fi6.a0(null, null, 2131748452, sb.toString());
        }
        String a02 = fi6.a0(null, null, 2131748451, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new cs4(vxb.k6, this.a0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        acVar.setText(valueOf);
        bm.g3(this.V, 1000L);
    }

    @Override // pwa
    public final void updateColors() {
        this.b.setTextColor(vxb.v0(null, vxb.A6, false));
        int i = vxb.x6;
        this.c.setTextColor(vxb.v0(null, i, false));
        int i2 = vxb.k6;
        this.d.setTextColor(vxb.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(vxb.v0(null, i2, false));
        this.n.setTextColor(vxb.v0(null, i2, false));
        this.r.setTextColor(vxb.v0(null, i, false));
        this.s.setTextColor(vxb.v0(null, vxb.k7, false));
        this.a.invalidate();
    }
}
