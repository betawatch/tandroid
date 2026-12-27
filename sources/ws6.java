// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Timer;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ws6 extends i5b {
    public boolean H;
    public int I;
    public int J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public Bundle P;
    public boolean Q;
    public Timer R;
    public final Object S;
    public int T;
    public double U;
    public boolean V;
    public Bundle W;
    public final byte a;
    public TLRPC.TL_auth_sentCode a0;
    public final y98 b;
    public final ts6 b0;
    public final n7 c;
    public final ts6 c0;
    public final vr6 d;
    public float d0;
    public final TextView e;
    public final /* synthetic */ vu6 e0;
    public final TextView f;
    public final ti9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final yt6 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ws6(vu6 vu6Var, Context context, int i) {
        super(context);
        boolean z;
        bqd bqdVar;
        bqd bqdVar2;
        bqd bqdVar3;
        this.e0 = vu6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.H = false;
        this.S = new Object();
        this.T = 60000;
        this.b0 = new ts6(this, (byte) 1);
        this.c0 = new ts6(this, (byte) 2);
        this.d0 = -3.0f;
        this.a = i;
        byte b3 = 16;
        boolean z2 = i != 16;
        setOrientation(1);
        ti9 ti9Var = new ti9(context);
        this.h = ti9Var;
        ti9Var.setScaleType(ImageView.ScaleType.CENTER);
        ti9Var.f(R.raw.bubble, 95, 95, null);
        if (!an.Q1()) {
            Point point = an.q;
            if (point.x <= point.y || an.S1()) {
                z = false;
                ti9Var.setVisibility(!z ? 8 : 0);
                addView(ti9Var, hyg.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(an.o());
                textView.setLineSpacing(an.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(oo6.M0(z2 ? 2131745512 : 2131745520, null));
                addView(textView, hyg.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(an.M(2.0f), 1.0f);
                addView(textView2, hyg.t(-2, -2, 1, 8, 5, 8, 16));
                y98 y98Var = new y98(context, null);
                this.b = y98Var;
                y98Var.setText(oo6.M0(z2 ? 2131745519 : 2131745527, null));
                n7 n7Var = new n7((byte) 4, context, this);
                this.c = n7Var;
                n7Var.setSingleLine();
                n7Var.setLines(1);
                n7Var.setCursorSize(an.M(20.0f));
                n7Var.setCursorWidth(1.5f);
                n7Var.setImeOptions(268435461);
                n7Var.setTextSize(1, 18.0f);
                n7Var.setMaxLines(1);
                n7Var.setBackground(null);
                n7Var.setHint(oo6.M0(z2 ? 2131745515 : 2131745523, null));
                n7Var.addTextChangedListener(new ak(this));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!oo6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new lv0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(an.o());
                textView3.setText(oo6.M0(2131747000, null));
                textView3.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = fqd.i6;
                bqdVar = ((e) vu6Var).resourceProvider;
                int u0 = fqd.u0(i2, bqdVar);
                bqdVar2 = ((e) vu6Var).resourceProvider;
                hrd.X(textView3, i2, bqdVar2);
                int M = an.M(6.0f);
                int q1 = fqd.q1(0.12f, u0);
                int q12 = fqd.q1(0.15f, u0);
                f3a h0 = fqd.h0(M, M, M, M, q1, q12, q12);
                drd K = hrd.K(0.12f, i2);
                drd K2 = hrd.K(0.15f, i2);
                bqdVar3 = ((e) vu6Var).resourceProvider;
                textView3.setBackground(h0);
                hrd.j(textView3, h0, K, K2, bqdVar3);
                y4h.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(an.M(16.0f), an.M(13.34f), an.M(16.0f), an.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: vs6
                    public final /* synthetic */ ws6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b4 = b2;
                        CharSequence charSequence = null;
                        final byte b5 = 0;
                        final ws6 ws6Var = this.b;
                        final byte b6 = 1;
                        switch (b4) {
                            case 0:
                                n7 n7Var2 = ws6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ws6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ws6Var.getContext());
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ws6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ws6Var.p(true);
                                break;
                            case 1:
                                ws6Var.c(true);
                                break;
                            default:
                                vu6 vu6Var2 = ws6Var.e0;
                                yt6 yt6Var = ws6Var.w;
                                if (ws6Var.T <= 0 || ws6Var.R == null) {
                                    Bundle bundle = ws6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ws6Var.a0) != null) {
                                        vu6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ws6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                an.D3(false);
                                                if (!ws6Var.V && !ws6Var.Q && !vu6Var2.x0) {
                                                    ws6Var.Q = true;
                                                    yt6Var.invalidate();
                                                    hrd.X(yt6Var, fqd.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ws6Var.N);
                                                    bundle2.putString("ephone", ws6Var.M);
                                                    bundle2.putString("phoneFormated", ws6Var.K);
                                                    ws6Var.V = true;
                                                    lvc lvcVar = new lvc();
                                                    lvcVar.phone_number = ws6Var.K;
                                                    lvcVar.phone_code_hash = ws6Var.L;
                                                    i4 = ((e) vu6Var2).currentAccount;
                                                    vu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(lvcVar, new RequestDelegate() { // from class: ss6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle3 = bundle2;
                                                            ws6 ws6Var2 = ws6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    an.h3(new us6(ws6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    an.h3(new us6(ws6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ws6Var.Q = true;
                                            yt6Var.invalidate();
                                            hrd.X(yt6Var, fqd.C6, null);
                                            yt6Var.setTextSize(1, 15.0f);
                                            int i6 = ws6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                yt6Var.setText(oo6.M0(2131752540, null));
                                            } else {
                                                yt6Var.setText(oo6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ws6Var.N);
                                            bundle3.putString("ephone", ws6Var.M);
                                            bundle3.putString("phoneFormated", ws6Var.K);
                                            bundle3.putInt("prevType", ws6Var.a);
                                            lvc lvcVar2 = new lvc();
                                            lvcVar2.phone_number = ws6Var.K;
                                            lvcVar2.phone_code_hash = ws6Var.L;
                                            i3 = ((e) vu6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(lvcVar2, new RequestDelegate() { // from class: ss6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ws6 ws6Var2 = ws6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                y98Var.addView(n7Var, hyg.d(-1, -2.0f, q28.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                y98Var.e(n7Var);
                y98Var.addView(textView3, hyg.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(y98Var, hyg.r(-1, -2, 1));
                addView(linearLayout, hyg.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new t6(this, b3));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, hyg.o(-1, -2));
                vr6 vr6Var = new vr6(vu6Var, context);
                this.d = vr6Var;
                int i3 = fqd.C6;
                hrd.G(vr6Var, i3, null);
                hrd.X(vr6Var, i3, vu6Var.getResourceProvider());
                vr6Var.setTextSize(1, 14.0f);
                vr6Var.setLineSpacing(an.M(2.0f), 1.0f);
                vr6Var.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
                vr6Var.setOnClickListener(new View.OnClickListener(this) { // from class: vs6
                    public final /* synthetic */ ws6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b4 = b;
                        CharSequence charSequence = null;
                        final byte b5 = 0;
                        final ws6 ws6Var = this.b;
                        final byte b6 = 1;
                        switch (b4) {
                            case 0:
                                n7 n7Var2 = ws6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ws6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ws6Var.getContext());
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ws6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ws6Var.p(true);
                                break;
                            case 1:
                                ws6Var.c(true);
                                break;
                            default:
                                vu6 vu6Var2 = ws6Var.e0;
                                yt6 yt6Var = ws6Var.w;
                                if (ws6Var.T <= 0 || ws6Var.R == null) {
                                    Bundle bundle = ws6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ws6Var.a0) != null) {
                                        vu6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ws6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                an.D3(false);
                                                if (!ws6Var.V && !ws6Var.Q && !vu6Var2.x0) {
                                                    ws6Var.Q = true;
                                                    yt6Var.invalidate();
                                                    hrd.X(yt6Var, fqd.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ws6Var.N);
                                                    bundle2.putString("ephone", ws6Var.M);
                                                    bundle2.putString("phoneFormated", ws6Var.K);
                                                    ws6Var.V = true;
                                                    lvc lvcVar = new lvc();
                                                    lvcVar.phone_number = ws6Var.K;
                                                    lvcVar.phone_code_hash = ws6Var.L;
                                                    i4 = ((e) vu6Var2).currentAccount;
                                                    vu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(lvcVar, new RequestDelegate() { // from class: ss6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle32 = bundle2;
                                                            ws6 ws6Var2 = ws6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ws6Var.Q = true;
                                            yt6Var.invalidate();
                                            hrd.X(yt6Var, fqd.C6, null);
                                            yt6Var.setTextSize(1, 15.0f);
                                            int i6 = ws6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                yt6Var.setText(oo6.M0(2131752540, null));
                                            } else {
                                                yt6Var.setText(oo6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ws6Var.N);
                                            bundle3.putString("ephone", ws6Var.M);
                                            bundle3.putString("phoneFormated", ws6Var.K);
                                            bundle3.putInt("prevType", ws6Var.a);
                                            lvc lvcVar2 = new lvc();
                                            lvcVar2.phone_number = ws6Var.K;
                                            lvcVar2.phone_code_hash = ws6Var.L;
                                            i32 = ((e) vu6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(lvcVar2, new RequestDelegate() { // from class: ss6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ws6 ws6Var2 = ws6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                addView(vr6Var, hyg.t(-2, -2, 1, 0, 18, 0, 0));
                vr6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(oo6.M0(z2 ? 2131745516 : 2131745524, null));
                hrd.X(textView4, fqd.j7, vu6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, hyg.d(-1, -2.0f, q28.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-an.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(oo6.M0(z2 ? 2131745514 : 2131745522, null));
                hrd.X(textView5, fqd.s6, vu6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, hyg.d(-1, -2.0f, q28.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                yt6 yt6Var = new yt6(this, context);
                this.w = yt6Var;
                hrd.G(yt6Var, i3, null);
                yt6Var.setLineSpacing(an.M(2.0f), 1.0f);
                yt6Var.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
                yt6Var.setTextSize(1, 15.0f);
                yt6Var.setGravity(19);
                final byte b4 = 2;
                yt6Var.setOnClickListener(new View.OnClickListener(this) { // from class: vs6
                    public final /* synthetic */ ws6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b42 = b4;
                        CharSequence charSequence = null;
                        final byte b5 = 0;
                        final ws6 ws6Var = this.b;
                        final byte b6 = 1;
                        switch (b42) {
                            case 0:
                                n7 n7Var2 = ws6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ws6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ws6Var.getContext());
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ws6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ws6Var.p(true);
                                break;
                            case 1:
                                ws6Var.c(true);
                                break;
                            default:
                                vu6 vu6Var2 = ws6Var.e0;
                                yt6 yt6Var2 = ws6Var.w;
                                if (ws6Var.T <= 0 || ws6Var.R == null) {
                                    Bundle bundle = ws6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ws6Var.a0) != null) {
                                        vu6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ws6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                an.D3(false);
                                                if (!ws6Var.V && !ws6Var.Q && !vu6Var2.x0) {
                                                    ws6Var.Q = true;
                                                    yt6Var2.invalidate();
                                                    hrd.X(yt6Var2, fqd.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ws6Var.N);
                                                    bundle2.putString("ephone", ws6Var.M);
                                                    bundle2.putString("phoneFormated", ws6Var.K);
                                                    ws6Var.V = true;
                                                    lvc lvcVar = new lvc();
                                                    lvcVar.phone_number = ws6Var.K;
                                                    lvcVar.phone_code_hash = ws6Var.L;
                                                    i4 = ((e) vu6Var2).currentAccount;
                                                    vu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(lvcVar, new RequestDelegate() { // from class: ss6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle32 = bundle2;
                                                            ws6 ws6Var2 = ws6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ws6Var.Q = true;
                                            yt6Var2.invalidate();
                                            hrd.X(yt6Var2, fqd.C6, null);
                                            yt6Var2.setTextSize(1, 15.0f);
                                            int i6 = ws6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                yt6Var2.setText(oo6.M0(2131752540, null));
                                            } else {
                                                yt6Var2.setText(oo6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ws6Var.N);
                                            bundle3.putString("ephone", ws6Var.M);
                                            bundle3.putString("phoneFormated", ws6Var.K);
                                            bundle3.putInt("prevType", ws6Var.a);
                                            lvc lvcVar2 = new lvc();
                                            lvcVar2.phone_number = ws6Var.K;
                                            lvcVar2.phone_code_hash = ws6Var.L;
                                            i32 = ((e) vu6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(lvcVar2, new RequestDelegate() { // from class: ss6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ws6 ws6Var2 = ws6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(yt6Var, hyg.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, hyg.r(-1, -1, 80));
                sg8.o(yt6Var);
            }
        }
        z = true;
        ti9Var.setVisibility(!z ? 8 : 0);
        addView(ti9Var, hyg.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(an.o());
        textView6.setLineSpacing(an.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(oo6.M0(z2 ? 2131745512 : 2131745520, null));
        addView(textView6, hyg.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView22, hyg.t(-2, -2, 1, 8, 5, 8, 16));
        y98 y98Var2 = new y98(context, null);
        this.b = y98Var2;
        y98Var2.setText(oo6.M0(z2 ? 2131745519 : 2131745527, null));
        n7 n7Var2 = new n7((byte) 4, context, this);
        this.c = n7Var2;
        n7Var2.setSingleLine();
        n7Var2.setLines(1);
        n7Var2.setCursorSize(an.M(20.0f));
        n7Var2.setCursorWidth(1.5f);
        n7Var2.setImeOptions(268435461);
        n7Var2.setTextSize(1, 18.0f);
        n7Var2.setMaxLines(1);
        n7Var2.setBackground(null);
        n7Var2.setHint(oo6.M0(z2 ? 2131745515 : 2131745523, null));
        n7Var2.addTextChangedListener(new ak(this));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!oo6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new lv0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(an.o());
        textView32.setText(oo6.M0(2131747000, null));
        textView32.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = fqd.i6;
        bqdVar = ((e) vu6Var).resourceProvider;
        int u02 = fqd.u0(i22, bqdVar);
        bqdVar2 = ((e) vu6Var).resourceProvider;
        hrd.X(textView32, i22, bqdVar2);
        int M2 = an.M(6.0f);
        int q13 = fqd.q1(0.12f, u02);
        int q122 = fqd.q1(0.15f, u02);
        f3a h02 = fqd.h0(M2, M2, M2, M2, q13, q122, q122);
        drd K3 = hrd.K(0.12f, i22);
        drd K22 = hrd.K(0.15f, i22);
        bqdVar3 = ((e) vu6Var).resourceProvider;
        textView32.setBackground(h02);
        hrd.j(textView32, h02, K3, K22, bqdVar3);
        y4h.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(an.M(16.0f), an.M(13.34f), an.M(16.0f), an.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: vs6
            public final /* synthetic */ ws6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b42 = b2;
                CharSequence charSequence = null;
                final byte b5 = 0;
                final ws6 ws6Var = this.b;
                final byte b6 = 1;
                switch (b42) {
                    case 0:
                        n7 n7Var22 = ws6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ws6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ws6Var.getContext());
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ws6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ws6Var.p(true);
                        break;
                    case 1:
                        ws6Var.c(true);
                        break;
                    default:
                        vu6 vu6Var2 = ws6Var.e0;
                        yt6 yt6Var2 = ws6Var.w;
                        if (ws6Var.T <= 0 || ws6Var.R == null) {
                            Bundle bundle = ws6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ws6Var.a0) != null) {
                                vu6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ws6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        an.D3(false);
                                        if (!ws6Var.V && !ws6Var.Q && !vu6Var2.x0) {
                                            ws6Var.Q = true;
                                            yt6Var2.invalidate();
                                            hrd.X(yt6Var2, fqd.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ws6Var.N);
                                            bundle2.putString("ephone", ws6Var.M);
                                            bundle2.putString("phoneFormated", ws6Var.K);
                                            ws6Var.V = true;
                                            lvc lvcVar = new lvc();
                                            lvcVar.phone_number = ws6Var.K;
                                            lvcVar.phone_code_hash = ws6Var.L;
                                            i4 = ((e) vu6Var2).currentAccount;
                                            vu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(lvcVar, new RequestDelegate() { // from class: ss6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ws6 ws6Var2 = ws6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ws6Var.Q = true;
                                    yt6Var2.invalidate();
                                    hrd.X(yt6Var2, fqd.C6, null);
                                    yt6Var2.setTextSize(1, 15.0f);
                                    int i6 = ws6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        yt6Var2.setText(oo6.M0(2131752540, null));
                                    } else {
                                        yt6Var2.setText(oo6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ws6Var.N);
                                    bundle3.putString("ephone", ws6Var.M);
                                    bundle3.putString("phoneFormated", ws6Var.K);
                                    bundle3.putInt("prevType", ws6Var.a);
                                    lvc lvcVar2 = new lvc();
                                    lvcVar2.phone_number = ws6Var.K;
                                    lvcVar2.phone_code_hash = ws6Var.L;
                                    i32 = ((e) vu6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(lvcVar2, new RequestDelegate() { // from class: ss6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ws6 ws6Var2 = ws6Var;
                                            switch (b7) {
                                                case 0:
                                                    an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                    break;
                                            }
                                        }
                                    }, 10);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        y98Var2.addView(n7Var2, hyg.d(-1, -2.0f, q28.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        y98Var2.e(n7Var2);
        y98Var2.addView(textView32, hyg.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(y98Var2, hyg.r(-1, -2, 1));
        addView(linearLayout2, hyg.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new t6(this, b3));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, hyg.o(-1, -2));
        vr6 vr6Var2 = new vr6(vu6Var, context);
        this.d = vr6Var2;
        int i32 = fqd.C6;
        hrd.G(vr6Var2, i32, null);
        hrd.X(vr6Var2, i32, vu6Var.getResourceProvider());
        vr6Var2.setTextSize(1, 14.0f);
        vr6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        vr6Var2.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
        vr6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: vs6
            public final /* synthetic */ ws6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b42 = b;
                CharSequence charSequence = null;
                final byte b5 = 0;
                final ws6 ws6Var = this.b;
                final byte b6 = 1;
                switch (b42) {
                    case 0:
                        n7 n7Var22 = ws6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ws6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ws6Var.getContext());
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ws6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ws6Var.p(true);
                        break;
                    case 1:
                        ws6Var.c(true);
                        break;
                    default:
                        vu6 vu6Var2 = ws6Var.e0;
                        yt6 yt6Var2 = ws6Var.w;
                        if (ws6Var.T <= 0 || ws6Var.R == null) {
                            Bundle bundle = ws6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ws6Var.a0) != null) {
                                vu6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ws6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        an.D3(false);
                                        if (!ws6Var.V && !ws6Var.Q && !vu6Var2.x0) {
                                            ws6Var.Q = true;
                                            yt6Var2.invalidate();
                                            hrd.X(yt6Var2, fqd.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ws6Var.N);
                                            bundle2.putString("ephone", ws6Var.M);
                                            bundle2.putString("phoneFormated", ws6Var.K);
                                            ws6Var.V = true;
                                            lvc lvcVar = new lvc();
                                            lvcVar.phone_number = ws6Var.K;
                                            lvcVar.phone_code_hash = ws6Var.L;
                                            i4 = ((e) vu6Var2).currentAccount;
                                            vu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(lvcVar, new RequestDelegate() { // from class: ss6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ws6 ws6Var2 = ws6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ws6Var.Q = true;
                                    yt6Var2.invalidate();
                                    hrd.X(yt6Var2, fqd.C6, null);
                                    yt6Var2.setTextSize(1, 15.0f);
                                    int i6 = ws6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        yt6Var2.setText(oo6.M0(2131752540, null));
                                    } else {
                                        yt6Var2.setText(oo6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ws6Var.N);
                                    bundle3.putString("ephone", ws6Var.M);
                                    bundle3.putString("phoneFormated", ws6Var.K);
                                    bundle3.putInt("prevType", ws6Var.a);
                                    lvc lvcVar2 = new lvc();
                                    lvcVar2.phone_number = ws6Var.K;
                                    lvcVar2.phone_code_hash = ws6Var.L;
                                    i322 = ((e) vu6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(lvcVar2, new RequestDelegate() { // from class: ss6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ws6 ws6Var2 = ws6Var;
                                            switch (b7) {
                                                case 0:
                                                    an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                    break;
                                            }
                                        }
                                    }, 10);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        addView(vr6Var2, hyg.t(-2, -2, 1, 0, 18, 0, 0));
        vr6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(oo6.M0(z2 ? 2131745516 : 2131745524, null));
        hrd.X(textView42, fqd.j7, vu6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, hyg.d(-1, -2.0f, q28.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-an.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(oo6.M0(z2 ? 2131745514 : 2131745522, null));
        hrd.X(textView52, fqd.s6, vu6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, hyg.d(-1, -2.0f, q28.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        yt6 yt6Var2 = new yt6(this, context);
        this.w = yt6Var2;
        hrd.G(yt6Var2, i32, null);
        yt6Var2.setLineSpacing(an.M(2.0f), 1.0f);
        yt6Var2.setPadding(an.M(14.0f), an.M(8.0f), an.M(14.0f), an.M(16.0f));
        yt6Var2.setTextSize(1, 15.0f);
        yt6Var2.setGravity(19);
        final byte b42 = 2;
        yt6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: vs6
            public final /* synthetic */ ws6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b422 = b42;
                CharSequence charSequence = null;
                final byte b5 = 0;
                final ws6 ws6Var = this.b;
                final byte b6 = 1;
                switch (b422) {
                    case 0:
                        n7 n7Var22 = ws6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ws6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ws6Var.getContext());
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ws6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ws6Var.p(true);
                        break;
                    case 1:
                        ws6Var.c(true);
                        break;
                    default:
                        vu6 vu6Var2 = ws6Var.e0;
                        yt6 yt6Var22 = ws6Var.w;
                        if (ws6Var.T <= 0 || ws6Var.R == null) {
                            Bundle bundle = ws6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ws6Var.a0) != null) {
                                vu6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ws6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        an.D3(false);
                                        if (!ws6Var.V && !ws6Var.Q && !vu6Var2.x0) {
                                            ws6Var.Q = true;
                                            yt6Var22.invalidate();
                                            hrd.X(yt6Var22, fqd.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ws6Var.N);
                                            bundle2.putString("ephone", ws6Var.M);
                                            bundle2.putString("phoneFormated", ws6Var.K);
                                            ws6Var.V = true;
                                            lvc lvcVar = new lvc();
                                            lvcVar.phone_number = ws6Var.K;
                                            lvcVar.phone_code_hash = ws6Var.L;
                                            i4 = ((e) vu6Var2).currentAccount;
                                            vu6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(lvcVar, new RequestDelegate() { // from class: ss6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ws6 ws6Var2 = ws6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ws6Var.Q = true;
                                    yt6Var22.invalidate();
                                    hrd.X(yt6Var22, fqd.C6, null);
                                    yt6Var22.setTextSize(1, 15.0f);
                                    int i6 = ws6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        yt6Var22.setText(oo6.M0(2131752540, null));
                                    } else {
                                        yt6Var22.setText(oo6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ws6Var.N);
                                    bundle3.putString("ephone", ws6Var.M);
                                    bundle3.putString("phoneFormated", ws6Var.K);
                                    bundle3.putInt("prevType", ws6Var.a);
                                    lvc lvcVar2 = new lvc();
                                    lvcVar2.phone_number = ws6Var.K;
                                    lvcVar2.phone_code_hash = ws6Var.L;
                                    i322 = ((e) vu6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(lvcVar2, new RequestDelegate() { // from class: ss6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ws6 ws6Var2 = ws6Var;
                                            switch (b7) {
                                                case 0:
                                                    an.h3(new us6(ws6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    an.h3(new us6(ws6Var2, tL_error, bundle32, tLObject));
                                                    break;
                                            }
                                        }
                                    }, 10);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(yt6Var2, hyg.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, hyg.r(-1, -1, 80));
        sg8.o(yt6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // i5b
    public final boolean b() {
        return true;
    }

    @Override // i5b
    public final boolean c(boolean z) {
        vu6 vu6Var = this.e0;
        vu6Var.O1(true, true);
        int i = this.J;
        if (i != 0) {
            vu6Var.a2(i, true, null, true);
            return false;
        }
        this.P = null;
        this.V = false;
        return true;
    }

    @Override // i5b
    public final void d() {
        this.V = false;
    }

    @Override // i5b
    public final void f() {
        an.r(this.b0);
    }

    @Override // i5b
    public String getHeaderName() {
        return oo6.M0(2131747900, "NewPassword");
    }

    @Override // i5b
    public final void h(String str) {
        if (this.V) {
            return;
        }
        String obj = this.c.getText().toString();
        if (obj.length() == 0) {
            r(false);
            return;
        }
        if (!o(obj)) {
            r(true);
            return;
        }
        this.V = true;
        pvc pvcVar = new pvc();
        pvcVar.phone_number = this.K;
        pvcVar.phone_code = obj;
        pvcVar.phone_code_hash = this.L;
        vu6 vu6Var = this.e0;
        vu6Var.R1(vu6Var.getConnectionsManager().sendRequest(pvcVar, new qs6(this, pvcVar, (byte) 0), 10), true);
        vu6Var.b2(true, true);
    }

    @Override // i5b
    public final void i() {
        p(true);
    }

    @Override // i5b
    public final void j() {
        an.i3(new ts6(this, (byte) 3), vu6.G0);
    }

    @Override // i5b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.P = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // i5b
    public final void l(Bundle bundle) {
        if (this.P != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.P);
        }
    }

    @Override // i5b
    public final void m(Bundle bundle, boolean z) {
        yt6 yt6Var = this.w;
        if (bundle == null) {
            if (this.W == null || this.a0 == null) {
                return;
            }
            hrd.X(yt6Var, fqd.C6, null);
            int i = this.I;
            yt6Var.setText(an.J2(oo6.M0(i == 17 ? 2131745611 : i == 16 ? 2131745609 : i == 3 ? 2131745608 : 2131745610, null), true, an.M(1.0f), an.M(1.0f)));
            return;
        }
        n7 n7Var = this.c;
        n7Var.setText("");
        this.P = bundle;
        this.O = null;
        this.I = bundle.getInt("nextType");
        this.J = bundle.getInt("prevType", 0);
        this.M = bundle.getString("ephone");
        if (this.P.containsKey("beginning")) {
            this.O = this.P.getString("beginning");
        }
        this.K = bundle.getString("phoneFormated");
        this.L = bundle.getString("phoneHash");
        this.N = this.P.getString("phone");
        this.T = bundle.getInt("timeout");
        int i2 = this.J;
        vr6 vr6Var = this.d;
        if (i2 == 17) {
            vr6Var.setVisibility(0);
            vr6Var.setText(an.J2(oo6.M0(2131753708, null), true, an.M(-1.0f), an.M(1.0f)));
        } else if (i2 == 16) {
            vr6Var.setVisibility(0);
            vr6Var.setText(an.J2(oo6.M0(2131753707, null), true, an.M(-1.0f), an.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            vr6Var.setVisibility(0);
            vr6Var.setText(an.J2(oo6.M0(2131753709, null), true, an.M(-1.0f), an.M(1.0f)));
        } else {
            vr6Var.setVisibility(8);
        }
        this.W = null;
        this.a0 = null;
        this.V = false;
        this.Q = false;
        vu6 vu6Var = this.e0;
        vu6Var.x0 = false;
        yt6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + wm8.g().f(wm8.i(this.N, false));
        String str2 = this.O;
        TextView textView = this.r;
        if (str2 == null) {
            dd9.q(null, null, !z2 ? 2131745513 : 2131745521, new Object[]{str}, textView);
        } else {
            dd9.q(null, null, !z2 ? 2131745517 : 2131745525, new Object[]{str, str2}, textView);
        }
        vu6Var.d2(n7Var);
        n7Var.requestFocus();
        ti9 ti9Var = this.h;
        if (ti9Var.getAnimatedDrawable() != null) {
            ti9Var.getAnimatedDrawable().J(0, false, false);
        }
        an.i3(new k46(ti9Var, (byte) 18), 500L);
        p(false);
        n(false);
        this.U = System.currentTimeMillis();
        int i3 = fqd.s6;
        hrd.X(yt6Var, i3, null);
        int i4 = this.I;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            yt6Var.setVisibility(8);
            return;
        }
        if (this.R != null) {
            return;
        }
        hrd.X(yt6Var, i3, null);
        yt6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.R = timer;
        timer.schedule(new t34(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * an.M(-5.0f));
        c93 c93Var = c93.h;
        g09.u(translationY, c93Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * an.M(this.y ? 5.0f : -5.0f)).setInterpolator(c93Var).setDuration(290L).start();
    }

    public final boolean o(String str) {
        if (this.O == null) {
            return true;
        }
        String lowerCase = s(str).toLowerCase();
        String lowerCase2 = this.O.toLowerCase();
        int min = Math.min(lowerCase.length(), lowerCase2.length());
        if (min <= 0) {
            return true;
        }
        return TextUtils.equals(lowerCase.substring(0, min), lowerCase2.substring(0, min));
    }

    public final void p(boolean z) {
        ts6 ts6Var = this.b0;
        an.r(ts6Var);
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        boolean z2 = TextUtils.isEmpty(this.c.getText()) && clipboardManager != null && clipboardManager.hasPrimaryClip();
        if (this.x != z2) {
            this.x = z2;
            TextView textView = this.s;
            float f = 0.9f;
            TextView textView2 = this.f;
            float f2 = 0.0f;
            if (z) {
                ViewPropertyAnimator scaleY = textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.7f).scaleY(z2 ? 1.0f : 0.7f);
                c93 c93Var = c93.h;
                scaleY.setInterpolator(c93Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = an.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(c93Var).setDuration(300L).start();
            } else {
                textView.setAlpha(z2 ? 1.0f : 0.0f);
                textView.setScaleX(z2 ? 1.0f : 0.7f);
                textView.setScaleY(z2 ? 1.0f : 0.7f);
                textView2.setScaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                textView2.setScaleY(f);
                textView2.setAlpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = an.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        an.i3(ts6Var, 5000L);
    }

    public final void q() {
        yt6 yt6Var = this.w;
        int i = fqd.s6;
        hrd.X(yt6Var, i, null);
        this.w.setTag(R.id.color_key_tag, Integer.valueOf(i));
        try {
            synchronized (this.S) {
                Timer timer = this.R;
                if (timer != null) {
                    timer.cancel();
                    this.R = null;
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void r(boolean z) {
        n7 n7Var = this.c;
        if (this.e0.getParentActivity() == null) {
            return;
        }
        try {
            n7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        boolean z2 = this.a != 16;
        TextView textView = this.e;
        if (z) {
            textView.setText(oo6.M0(!z2 ? 2131745518 : 2131745526, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(oo6.M0(!z2 ? 2131745516 : 2131745524, null));
        }
        if (!this.y && !this.H) {
            an.F3(this.d0, n7Var, null);
            an.F3(this.d0, textView, null);
        }
        ts6 ts6Var = this.c0;
        an.r(ts6Var);
        n(true);
        an.i3(ts6Var, 10000L);
        this.d0 = -this.d0;
    }

    @Override // i5b
    public final void updateColors() {
        int i = fqd.A6;
        vu6 vu6Var = this.e0;
        this.n.setTextColor(vu6Var.getThemedColor(i));
        this.r.setTextColor(vu6Var.getThemedColor(fqd.x6));
        int themedColor = vu6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(vu6Var.getThemedColor(fqd.f6));
        n7Var.setHintTextColor(vu6Var.getThemedColor(fqd.B6));
        this.b.f();
    }
}
