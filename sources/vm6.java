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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vm6 extends axa {
    public Bundle H;
    public boolean I;
    public GoogleSignInAccount J;
    public int K;
    public int L;
    public String M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public boolean R;
    public int S;
    public final boolean T;
    public final um6 U;
    public boolean V;
    public final pm6 W;
    public final tm6 a;
    public final pm6 a0;
    public final TextView b;
    public final pm6 b0;
    public final qza c;
    public boolean c0;
    public final TextView d;
    public final /* synthetic */ kp6 d0;
    public final FrameLayout e;
    public final TextView f;
    public final FrameLayout h;
    public final yb n;
    public final yb r;
    public final TextView s;
    public final lp6 w;
    public final lc9 x;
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
    public vm6(kp6 kp6Var, Context context, boolean z) {
        super(context);
        int i;
        this.d0 = kp6Var;
        this.W = new pm6(this, (byte) 4);
        this.a0 = new pm6(this, (byte) 6);
        this.b0 = new pm6(this, (byte) 7);
        this.T = z;
        final byte b = 1;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        lc9 lc9Var = new lc9(context);
        this.x = lc9Var;
        if (!z || kp6Var.J == 3) {
            lc9Var.f(R.raw.email_check_inbox, ex7.E1, ex7.E1, null);
        } else {
            lc9Var.f(R.raw.email_setup_heart, ex7.E1, ex7.E1, null);
        }
        final byte b2 = 0;
        lc9Var.setAutoRepeat(false);
        frameLayout.addView(lc9Var, euh.e(ex7.E1, ex7.E1, 1));
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, euh.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                eu2.t(textView, 1, 18.0f);
                textView.setText(fj6.M0(kp6Var.J != 3 ? 2131752066 : z ? 2131743034 : 2131752068, null));
                textView.setGravity(17);
                textView.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(textView, euh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                qza qzaVar = new qza(null, context, false);
                this.c = qzaVar;
                qzaVar.setTextSize(1, 14.0f);
                qzaVar.setGravity(17);
                qzaVar.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(qzaVar, euh.t(-2, -2, 1, 24, 8, 24, 0));
                tm6 tm6Var = new tm6((byte) 0, context, this);
                this.a = tm6Var;
                addView(tm6Var, euh.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setGravity(17);
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                textView2.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                final byte b3 = 2;
                textView2.setMaxLines(2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d ");
                Drawable drawable = context.getDrawable(R.drawable.googleg_standard_color_18);
                drawable.setBounds(0, nm.M(9.0f), nm.M(18.0f), nm.M(27.0f));
                spannableStringBuilder.setSpan(new ImageSpan(drawable, 0), 0, 1, 33);
                spannableStringBuilder.setSpan(new c03(b3), 1, 2, 33);
                spannableStringBuilder.append((CharSequence) fj6.M0(2131744844, null));
                textView2.setText(spannableStringBuilder);
                textView2.setOnClickListener(new View.OnClickListener(this) { // from class: sm6
                    public final /* synthetic */ vm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b2;
                        vm6 vm6Var = this.b;
                        switch (b4) {
                            case 0:
                                ex7.e().a(new ae0(vm6Var, (byte) 1), ex7.l5);
                                Context context2 = vm6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = z21.h;
                                ryh.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                if4 a = nqh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new jx3(vm6Var, a, (byte) 27));
                                break;
                            case 1:
                                vm6Var.o();
                                break;
                            default:
                                TextView textView3 = vm6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    vm6Var.q(false);
                                    rrd rrdVar = new rrd();
                                    rrdVar.phone_number = vm6Var.P;
                                    rrdVar.phone_code_hash = vm6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", vm6Var.M);
                                    bundle.putString("ephone", vm6Var.N);
                                    bundle.putString("phoneFormated", vm6Var.P);
                                    i2 = ((e) vm6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(rrdVar, new oe5(vm6Var, bundle, rrdVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.h = frameLayout2;
                nm.Y3(frameLayout2, kp6Var.J == 3 && !z, 1.0f, true, false);
                yb ybVar = new yb(context, (byte) 28);
                this.n = ybVar;
                ybVar.setText(fj6.M0(2131748343, null));
                ybVar.setGravity(17);
                ybVar.setTextSize(1, 14.0f);
                ybVar.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                ybVar.setMaxLines(2);
                ybVar.setOnClickListener(new wy5(this, context, (byte) 10));
                frameLayout2.addView(ybVar);
                yb ybVar2 = new yb(context, (byte) 29);
                this.r = ybVar2;
                ybVar2.setGravity(17);
                ybVar2.setTextSize(1, 14.0f);
                ybVar2.setLineSpacing(nm.M(2.0f), 1.0f);
                ybVar2.setMaxLines(3);
                ybVar2.setOnClickListener(new View.OnClickListener(this) { // from class: sm6
                    public final /* synthetic */ vm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b;
                        vm6 vm6Var = this.b;
                        switch (b4) {
                            case 0:
                                ex7.e().a(new ae0(vm6Var, (byte) 1), ex7.l5);
                                Context context2 = vm6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = z21.h;
                                ryh.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                if4 a = nqh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new jx3(vm6Var, a, (byte) 27));
                                break;
                            case 1:
                                vm6Var.o();
                                break;
                            default:
                                TextView textView3 = vm6Var.f;
                                if (textView3.getVisibility() == 0 && textView3.getAlpha() == 1.0f) {
                                    vm6Var.q(false);
                                    rrd rrdVar = new rrd();
                                    rrdVar.phone_number = vm6Var.P;
                                    rrdVar.phone_code_hash = vm6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", vm6Var.M);
                                    bundle.putString("ephone", vm6Var.N);
                                    bundle.putString("phoneFormated", vm6Var.P);
                                    i2 = ((e) vm6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(rrdVar, new oe5(vm6Var, bundle, rrdVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                ybVar2.setPadding(0, nm.M(16.0f), 0, nm.M(16.0f));
                ybVar2.setVisibility(8);
                frameLayout2.addView(ybVar2);
                TextView textView3 = new TextView(context);
                this.f = textView3;
                textView3.setGravity(17);
                textView3.setTextSize(1, 14.0f);
                textView3.setLineSpacing(nm.M(2.0f), 1.0f);
                textView3.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                textView3.setMaxLines(2);
                textView3.setText(fj6.M0(2131745649, null));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: sm6
                    public final /* synthetic */ vm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i2;
                        byte b4 = b3;
                        vm6 vm6Var = this.b;
                        switch (b4) {
                            case 0:
                                ex7.e().a(new ae0(vm6Var, (byte) 1), ex7.l5);
                                Context context2 = vm6Var.getContext();
                                HashSet hashSet = new HashSet();
                                HashMap hashMap = new HashMap();
                                String str = z21.h;
                                ryh.f(str);
                                hashSet.add(GoogleSignInOptions.x);
                                if (hashSet.contains(GoogleSignInOptions.I)) {
                                    Scope scope = GoogleSignInOptions.H;
                                    if (hashSet.contains(scope)) {
                                        hashSet.remove(scope);
                                    }
                                }
                                hashSet.add(GoogleSignInOptions.y);
                                if4 a = nqh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                                a.k().addOnCompleteListener(new jx3(vm6Var, a, (byte) 27));
                                break;
                            case 1:
                                vm6Var.o();
                                break;
                            default:
                                TextView textView32 = vm6Var.f;
                                if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                                    vm6Var.q(false);
                                    rrd rrdVar = new rrd();
                                    rrdVar.phone_number = vm6Var.P;
                                    rrdVar.phone_code_hash = vm6Var.Q;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("phone", vm6Var.M);
                                    bundle.putString("ephone", vm6Var.N);
                                    bundle.putString("phoneFormated", vm6Var.P);
                                    i2 = ((e) vm6Var.d0).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(rrdVar, new oe5(vm6Var, bundle, rrdVar, (byte) 7), 10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                nm.Y3(textView3, false, 1.0f, true, false);
                lp6 lp6Var = new lp6(context);
                this.w = lp6Var;
                cc7.b(lp6Var);
                um6 um6Var = new um6(context, b2);
                this.U = um6Var;
                Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
                i63 i63Var = tw3.e;
                loadAnimation.setInterpolator(i63Var);
                um6Var.setInAnimation(loadAnimation);
                Animation loadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.text_out);
                loadAnimation2.setInterpolator(i63Var);
                um6Var.setOutAnimation(loadAnimation2);
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.e = frameLayout3;
                frameLayout3.addView(textView3, euh.e(-2, -2, 17));
                um6Var.addView(frameLayout3);
                TextView textView4 = new TextView(context);
                this.s = textView4;
                textView4.setText(fj6.M0(2131742172, "WrongCode"));
                textView4.setLineSpacing(nm.M(2.0f), 1.0f);
                textView4.setTextSize(1, 15.0f);
                textView4.setGravity(49);
                textView4.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                um6Var.addView(textView4);
                FrameLayout frameLayout4 = new FrameLayout(context);
                if (z) {
                    frameLayout4.addView(um6Var, euh.e(-1, -2, 48));
                    frameLayout4.addView(frameLayout2, euh.e(-1, -2, 48));
                    frameLayout4.addView(lp6Var, euh.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, 16.0f));
                    frameLayout4.addView(textView2, euh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                } else {
                    frameLayout4.addView(um6Var, euh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                }
                addView(frameLayout4, euh.l(1.0f, -1, 0));
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, euh.e(-1, -2, 1));
        TextView textView5 = new TextView(context);
        this.b = textView5;
        eu2.t(textView5, 1, 18.0f);
        textView5.setText(fj6.M0(kp6Var.J != 3 ? 2131752066 : z ? 2131743034 : 2131752068, null));
        textView5.setGravity(17);
        textView5.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView5, euh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        qza qzaVar2 = new qza(null, context, false);
        this.c = qzaVar2;
        qzaVar2.setTextSize(1, 14.0f);
        qzaVar2.setGravity(17);
        qzaVar2.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(qzaVar2, euh.t(-2, -2, 1, 24, 8, 24, 0));
        tm6 tm6Var2 = new tm6((byte) 0, context, this);
        this.a = tm6Var2;
        addView(tm6Var2, euh.t(-2, 42, 1, 0, !z ? 48 : 32, 0, 0));
        TextView textView22 = new TextView(context);
        this.d = textView22;
        textView22.setGravity(17);
        textView22.setTextSize(1, 14.0f);
        textView22.setLineSpacing(nm.M(2.0f), 1.0f);
        textView22.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        final byte b32 = 2;
        textView22.setMaxLines(2);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("d ");
        Drawable drawable2 = context.getDrawable(R.drawable.googleg_standard_color_18);
        drawable2.setBounds(0, nm.M(9.0f), nm.M(18.0f), nm.M(27.0f));
        spannableStringBuilder2.setSpan(new ImageSpan(drawable2, 0), 0, 1, 33);
        spannableStringBuilder2.setSpan(new c03(b32), 1, 2, 33);
        spannableStringBuilder2.append((CharSequence) fj6.M0(2131744844, null));
        textView22.setText(spannableStringBuilder2);
        textView22.setOnClickListener(new View.OnClickListener(this) { // from class: sm6
            public final /* synthetic */ vm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b2;
                vm6 vm6Var = this.b;
                switch (b4) {
                    case 0:
                        ex7.e().a(new ae0(vm6Var, (byte) 1), ex7.l5);
                        Context context2 = vm6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = z21.h;
                        ryh.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        if4 a = nqh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new jx3(vm6Var, a, (byte) 27));
                        break;
                    case 1:
                        vm6Var.o();
                        break;
                    default:
                        TextView textView32 = vm6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            vm6Var.q(false);
                            rrd rrdVar = new rrd();
                            rrdVar.phone_number = vm6Var.P;
                            rrdVar.phone_code_hash = vm6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", vm6Var.M);
                            bundle.putString("ephone", vm6Var.N);
                            bundle.putString("phoneFormated", vm6Var.P);
                            i2 = ((e) vm6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(rrdVar, new oe5(vm6Var, bundle, rrdVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        this.h = frameLayout22;
        nm.Y3(frameLayout22, kp6Var.J == 3 && !z, 1.0f, true, false);
        yb ybVar3 = new yb(context, (byte) 28);
        this.n = ybVar3;
        ybVar3.setText(fj6.M0(2131748343, null));
        ybVar3.setGravity(17);
        ybVar3.setTextSize(1, 14.0f);
        ybVar3.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        ybVar3.setMaxLines(2);
        ybVar3.setOnClickListener(new wy5(this, context, (byte) 10));
        frameLayout22.addView(ybVar3);
        yb ybVar22 = new yb(context, (byte) 29);
        this.r = ybVar22;
        ybVar22.setGravity(17);
        ybVar22.setTextSize(1, 14.0f);
        ybVar22.setLineSpacing(nm.M(2.0f), 1.0f);
        ybVar22.setMaxLines(3);
        ybVar22.setOnClickListener(new View.OnClickListener(this) { // from class: sm6
            public final /* synthetic */ vm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b;
                vm6 vm6Var = this.b;
                switch (b4) {
                    case 0:
                        ex7.e().a(new ae0(vm6Var, (byte) 1), ex7.l5);
                        Context context2 = vm6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = z21.h;
                        ryh.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        if4 a = nqh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new jx3(vm6Var, a, (byte) 27));
                        break;
                    case 1:
                        vm6Var.o();
                        break;
                    default:
                        TextView textView32 = vm6Var.f;
                        if (textView32.getVisibility() == 0 && textView32.getAlpha() == 1.0f) {
                            vm6Var.q(false);
                            rrd rrdVar = new rrd();
                            rrdVar.phone_number = vm6Var.P;
                            rrdVar.phone_code_hash = vm6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", vm6Var.M);
                            bundle.putString("ephone", vm6Var.N);
                            bundle.putString("phoneFormated", vm6Var.P);
                            i2 = ((e) vm6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(rrdVar, new oe5(vm6Var, bundle, rrdVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        ybVar22.setPadding(0, nm.M(16.0f), 0, nm.M(16.0f));
        ybVar22.setVisibility(8);
        frameLayout22.addView(ybVar22);
        TextView textView32 = new TextView(context);
        this.f = textView32;
        textView32.setGravity(17);
        textView32.setTextSize(1, 14.0f);
        textView32.setLineSpacing(nm.M(2.0f), 1.0f);
        textView32.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        textView32.setMaxLines(2);
        textView32.setText(fj6.M0(2131745649, null));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: sm6
            public final /* synthetic */ vm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                byte b4 = b32;
                vm6 vm6Var = this.b;
                switch (b4) {
                    case 0:
                        ex7.e().a(new ae0(vm6Var, (byte) 1), ex7.l5);
                        Context context2 = vm6Var.getContext();
                        HashSet hashSet = new HashSet();
                        HashMap hashMap = new HashMap();
                        String str = z21.h;
                        ryh.f(str);
                        hashSet.add(GoogleSignInOptions.x);
                        if (hashSet.contains(GoogleSignInOptions.I)) {
                            Scope scope = GoogleSignInOptions.H;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        hashSet.add(GoogleSignInOptions.y);
                        if4 a = nqh.a(context2, new GoogleSignInOptions(3, new ArrayList(hashSet), null, true, false, false, str, null, hashMap, null));
                        a.k().addOnCompleteListener(new jx3(vm6Var, a, (byte) 27));
                        break;
                    case 1:
                        vm6Var.o();
                        break;
                    default:
                        TextView textView322 = vm6Var.f;
                        if (textView322.getVisibility() == 0 && textView322.getAlpha() == 1.0f) {
                            vm6Var.q(false);
                            rrd rrdVar = new rrd();
                            rrdVar.phone_number = vm6Var.P;
                            rrdVar.phone_code_hash = vm6Var.Q;
                            Bundle bundle = new Bundle();
                            bundle.putString("phone", vm6Var.M);
                            bundle.putString("ephone", vm6Var.N);
                            bundle.putString("phoneFormated", vm6Var.P);
                            i2 = ((e) vm6Var.d0).currentAccount;
                            ConnectionsManager.getInstance(i2).sendRequest(rrdVar, new oe5(vm6Var, bundle, rrdVar, (byte) 7), 10);
                            break;
                        }
                        break;
                }
            }
        });
        nm.Y3(textView32, false, 1.0f, true, false);
        lp6 lp6Var2 = new lp6(context);
        this.w = lp6Var2;
        cc7.b(lp6Var2);
        um6 um6Var2 = new um6(context, b2);
        this.U = um6Var2;
        Animation loadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.text_in);
        i63 i63Var2 = tw3.e;
        loadAnimation3.setInterpolator(i63Var2);
        um6Var2.setInAnimation(loadAnimation3);
        Animation loadAnimation22 = AnimationUtils.loadAnimation(context, R.anim.text_out);
        loadAnimation22.setInterpolator(i63Var2);
        um6Var2.setOutAnimation(loadAnimation22);
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.e = frameLayout32;
        frameLayout32.addView(textView32, euh.e(-2, -2, 17));
        um6Var2.addView(frameLayout32);
        TextView textView42 = new TextView(context);
        this.s = textView42;
        textView42.setText(fj6.M0(2131742172, "WrongCode"));
        textView42.setLineSpacing(nm.M(2.0f), 1.0f);
        textView42.setTextSize(1, 15.0f);
        textView42.setGravity(49);
        textView42.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        um6Var2.addView(textView42);
        FrameLayout frameLayout42 = new FrameLayout(context);
        if (z) {
        }
        addView(frameLayout42, euh.l(1.0f, -1, 0));
    }

    @Override // axa
    public final void g() {
        if (this.L != 0) {
            nm.r(this.b0);
        }
    }

    @Override // axa
    public String getHeaderName() {
        return fj6.M0(2131743034, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // axa
    public final void h(String str) {
        vrd vrdVar;
        int i;
        if (this.I) {
            return;
        }
        nm.r(this.a0);
        tm6 tm6Var = this.a;
        byte b = 1;
        tm6Var.e = true;
        im2[] im2VarArr = tm6Var.f;
        byte b2 = 0;
        if (im2VarArr != null) {
            for (im2 im2Var : im2VarArr) {
                im2Var.C(0.0f);
            }
        }
        String code = tm6Var.getCode();
        int length = code.length();
        kp6 kp6Var = this.d0;
        if (length == 0 && this.J == null) {
            if (kp6Var.getParentActivity() == null) {
                return;
            }
            try {
                tm6Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            for (im2 im2Var2 : tm6Var.f) {
                im2Var2.B(1.0f);
            }
            tm6Var.f[0].requestFocus();
            nm.F3(10.0f, tm6Var, new pm6(this, b));
            return;
        }
        this.I = true;
        kp6Var.R1(0, true);
        if (kp6Var.J == 3) {
            nqd nqdVar = new nqd();
            nqdVar.purpose = new p1c((byte) 0);
            m1c m1cVar = new m1c();
            m1cVar.code = code;
            nqdVar.verification = m1cVar;
            vrdVar = nqdVar;
        } else if (this.R) {
            nqd nqdVar2 = new nqd();
            q1c q1cVar = new q1c();
            q1cVar.phone_number = this.P;
            q1cVar.phone_code_hash = this.Q;
            nqdVar2.purpose = q1cVar;
            m1c m1cVar2 = new m1c();
            m1cVar2.code = code;
            nqdVar2.verification = m1cVar2;
            vrdVar = nqdVar2;
        } else {
            vrd vrdVar2 = new vrd();
            vrdVar2.phone_number = this.P;
            vrdVar2.phone_code_hash = this.Q;
            if (this.J != null) {
                n1c n1cVar = new n1c();
                n1cVar.token = this.J.b;
                vrdVar2.email_verification = n1cVar;
                vrdVar = vrdVar2;
            } else {
                m1c m1cVar3 = new m1c();
                m1cVar3.code = code;
                vrdVar2.email_verification = m1cVar3;
                vrdVar = vrdVar2;
            }
        }
        tm6Var.e = true;
        im2[] im2VarArr2 = tm6Var.f;
        if (im2VarArr2 != null) {
            for (im2 im2Var3 : im2VarArr2) {
                im2Var3.C(0.0f);
            }
        }
        i = ((e) kp6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(vrdVar, new mm6(this, code, b2), 10);
    }

    @Override // axa
    public final void j() {
        if (this.y) {
            this.y = false;
        } else {
            nm.i3(new pm6(this, (byte) 8), kp6.G0);
        }
    }

    @Override // axa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("emailcode_params");
        this.H = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("emailcode_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override // axa
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("emailcode_code", code);
        }
        Bundle bundle2 = this.H;
        if (bundle2 != null) {
            bundle.putBundle("emailcode_params", bundle2);
        }
    }

    @Override // axa
    public final void m(Bundle bundle, boolean z) {
        if (bundle != null) {
            this.H = bundle;
            this.P = bundle.getString("phoneFormated");
            this.Q = this.H.getString("phoneHash");
            this.M = this.H.getString("phone");
            this.N = this.H.getString("ephone");
            this.R = this.H.getBoolean("setup");
            this.S = this.H.getInt("length");
            this.O = this.H.getString("email");
            this.K = this.H.getInt("resetAvailablePeriod");
            this.L = this.H.getInt("resetPendingDate");
            kp6 kp6Var = this.d0;
            byte b = kp6Var.J;
            int i = 8;
            FrameLayout frameLayout = this.h;
            qza qzaVar = this.c;
            if (b == 3) {
                qzaVar.setText(fj6.a0(null, null, 2131752065, this.O));
                nm.Y3(frameLayout, false, 1.0f, true, false);
            } else if (this.T) {
                qzaVar.setText(fj6.a0(null, null, 2131743033, this.O));
                nm.Y3(frameLayout, false, 1.0f, true, false);
            } else {
                nm.Y3(frameLayout, true, 1.0f, true, false);
                this.n.setVisibility(this.L == 0 ? 0 : 8);
                this.r.setVisibility(this.L != 0 ? 0 : 8);
                if (this.L != 0) {
                    r();
                }
            }
            int i2 = this.S;
            tm6 tm6Var = this.a;
            tm6Var.b(i2, 1);
            for (im2 im2Var : tm6Var.f) {
                im2Var.setShowSoftInputOnFocusCompat(nm.E1());
                im2Var.addTextChangedListener(new i25(this, (byte) 5));
                im2Var.setOnFocusChangeListener(new lu0(this, (byte) 6));
            }
            tm6Var.setText("");
            if (!this.R && kp6Var.J != 3) {
                String string = this.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    oke okeVar = new oke();
                    okeVar.a |= 256;
                    okeVar.b = indexOf;
                    int i3 = lastIndexOf + 1;
                    okeVar.c = i3;
                    spannableStringBuilder.setSpan(new pke(okeVar, 0), indexOf, i3, 0);
                }
                qzaVar.setText(nm.n0(fj6.M0(2131752067, null), spannableStringBuilder));
            }
            if (bundle.getBoolean("googleSignInAllowed") && b.b.hasServices()) {
                i = 0;
            }
            this.w.setVisibility(i);
            this.d.setVisibility(i);
            kp6Var.d2(tm6Var.f[0]);
            tm6Var.requestFocus();
            if (!z && bundle.containsKey("nextType")) {
                nm.i3(this.a0, bundle.getInt("timeout"));
            }
            if (this.L != 0) {
                nm.i3(this.b0, 1000L);
            }
        }
    }

    public final void n(Runnable runnable) {
        if (this.J != null) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            tm6 tm6Var = this.a;
            if (i >= tm6Var.f.length) {
                tm6Var.postDelayed(new m66(this, runnable, (byte) 28), (r2.length * 75) + 400);
                return;
            } else {
                tm6Var.postDelayed(new l23((Object) this, i, (byte) 20), i * 75);
                i++;
            }
        }
    }

    public final void o() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.M);
        bundle.putString("ephone", this.N);
        bundle.putString("phoneFormated", this.P);
        trd trdVar = new trd();
        trdVar.phone_number = this.P;
        trdVar.phone_code_hash = this.Q;
        this.d0.getConnectionsManager().sendRequest(trdVar, new nm6(this, bundle, trdVar, (byte) 0), 10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.W);
        removeCallbacks(this.a0);
    }

    public final void q(boolean z) {
        nm.W3(this.f, z);
        nm.W3(this.h, (z || this.d0.J == 3 || this.T) ? false : true);
        lp6 lp6Var = this.w;
        if (lp6Var.getVisibility() != 8) {
            lp6Var.setLayoutParams(euh.d(-1, 16.0f, 17, 0.0f, 0.0f, 0.0f, z ? 8.0f : 16.0f));
            lp6Var.requestLayout();
        }
    }

    public final void r() {
        String a0;
        int currentTimeMillis = (int) (this.L - (System.currentTimeMillis() / 1000));
        int i = this.L;
        byte b = 0;
        yb ybVar = this.r;
        if (i <= 0 || currentTimeMillis <= 0) {
            ybVar.setVisibility(0);
            ybVar.setText(fj6.M0(2131748337, null));
            nm.i3(new pm6(this, b), 1000L);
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
            a0 = fj6.a0(null, null, 2131748340, fj6.G(i2, "Days", new Object[0]));
        } else {
            StringBuilder sb = new StringBuilder(i4 != 0 ? String.format(Locale.ROOT, "%02d:", Integer.valueOf(i4)) : "");
            Locale locale = Locale.ROOT;
            sb.append(String.format(locale, "%02d:", Integer.valueOf(i6)));
            sb.append(String.format(locale, "%02d", Integer.valueOf(i7)));
            a0 = fj6.a0(null, null, 2131748340, sb.toString());
        }
        String a02 = fj6.a0(null, null, 2131748339, a0);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(a02);
        int indexOf = a02.indexOf(42);
        int lastIndexOf = a02.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            valueOf.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            valueOf.replace(indexOf, indexOf + 1, (CharSequence) "");
            valueOf.setSpan(new bt4(yle.k6, this.d0.getResourceProvider()), indexOf, lastIndexOf - 1, 33);
        }
        ybVar.setText(valueOf);
        nm.i3(this.b0, 1000L);
    }

    @Override // axa
    public final void updateColors() {
        this.b.setTextColor(yle.v0(null, yle.A6, false));
        int i = yle.x6;
        this.c.setTextColor(yle.v0(null, i, false));
        int i2 = yle.k6;
        this.d.setTextColor(yle.v0(null, i2, false));
        this.w.updateColors();
        this.f.setTextColor(yle.v0(null, i2, false));
        this.n.setTextColor(yle.v0(null, i2, false));
        this.r.setTextColor(yle.v0(null, i, false));
        this.s.setTextColor(yle.v0(null, yle.k7, false));
        this.a.invalidate();
    }
}
