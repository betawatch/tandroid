// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ParagraphStyle;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_checkUsername;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vh4 extends FrameLayout implements c76 {
    public static final /* synthetic */ int V0 = 0;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Rect E0;
    public final qh4[] F0;
    public int G0;
    public final uh4 H;
    public int H0;
    public int I;
    public int I0;
    public String J;
    public int J0;
    public boolean K;
    public int[] K0;
    public final Drawable L;
    public int[] L0;
    public final b6 M;
    public String[] M0;
    public final ci4 N;
    public float N0;
    public final mh4 O;
    public final Paint O0;
    public final me P;
    public final TextPaint P0;
    public final ArrayList Q;
    public Drawable Q0;
    public final ArrayList R;
    public final ih4 R0;
    public final ArrayList S;
    public boolean S0;
    public rh4 T;
    public boolean T0;
    public qh7 U;
    public boolean U0;
    public ArrayList V;
    public ArrayList W;
    public final int a;
    public boolean a0;
    public final z6c b;
    public boolean b0;
    public final yg0 c;
    public boolean c0;
    public final pn d;
    public boolean d0;
    public final ph4[] e;
    public int e0;
    public final TextView[] f;
    public boolean f0;
    public int g0;
    public final boolean[] h;
    public float h0;
    public float i0;
    public float j0;
    public int k0;
    public int l0;
    public int m0;
    public final TextView n;
    public int n0;
    public int o0;
    public float p0;
    public ValueAnimator q0;
    public final TextView r;
    public float r0;
    public final TextView s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final bo w;
    public float w0;
    public final TextView x;
    public float x0;
    public final uh4 y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public vh4(int i, z6c z6cVar, Context context) {
        super(context);
        this.e = new ph4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.j0 = 1.0f;
        this.p0 = 1.0f;
        this.E0 = new Rect();
        this.F0 = new qh4[4];
        int i2 = 0;
        this.K0 = new int[0];
        this.L0 = new int[0];
        this.M0 = new String[0];
        final byte b = 1;
        this.O0 = new Paint(1);
        this.P0 = new TextPaint(1);
        this.R0 = new ih4(this, (byte) 0);
        this.a = i;
        this.b = z6cVar;
        setWillNotDraw(false);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(8.0f));
        addView(yg0Var);
        int i3 = d7c.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        v28.i(textView);
        textView.setTypeface(cn.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(cn.M(3.0f));
        addView(textView);
        pn pnVar = new pn(cn.M(16.0f), textView);
        this.d = pnVar;
        pnVar.setBounds(0, 0, cn.M(16.0f), cn.M(16.0f));
        int i4 = d7c.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.r = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.s = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(cn.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.L = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(d7c.u0(i4, z6cVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        uh4 uh4Var = new uh4(i4, z6cVar, context);
        this.y = uh4Var;
        uh4Var.setSingleLine(true);
        uh4Var.setEllipsize(truncateAt);
        addView(uh4Var);
        uh4 uh4Var2 = new uh4(d7c.s6, z6cVar, context);
        this.H = uh4Var2;
        uh4Var2.setMaxLines(2);
        uh4Var2.setEllipsize(truncateAt);
        int i5 = d7c.D6;
        uh4Var2.setLinkTextColor(d7c.u0(i5, z6cVar));
        addView(uh4Var2);
        bo boVar = new bo(context);
        boVar.setCacheType(26);
        z(boVar, 15, d7c.a9);
        this.w = boVar;
        v28.i(boVar);
        boVar.setMaxLines(3);
        boVar.setEllipsize(truncateAt);
        boVar.setGravity(8388659);
        addView(boVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.M = b6Var;
        final ci4 ci4Var = new ci4(context, z6cVar);
        this.N = ci4Var;
        ci4Var.setMonoCopier(new jh4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        ci4Var.setOnLinkPressListener(new sj6(this) { // from class: kh4
            public final /* synthetic */ vh4 b;

            {
                this.b = this;
            }

            @Override // sj6
            public final void a(ClickableSpan clickableSpan) {
                qh7 qh7Var;
                String url;
                byte b2 = objArr;
                vh4 vh4Var = this.b;
                switch (b2) {
                    case 0:
                        rh4 rh4Var = vh4Var.T;
                        if (rh4Var != null && (qh7Var = vh4Var.U) != null) {
                            if (!((j08) rh4Var).Z1(qh7Var, clickableSpan)) {
                                ((j08) vh4Var.T).u3.f(ci4Var, vh4Var.U, vh4Var.V, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(vh4Var.N);
                            break;
                        }
                        break;
                    default:
                        if (vh4Var.T != null && vh4Var.U != null) {
                            ci4 ci4Var2 = ci4Var;
                            ci4Var2.performHapticFeedback(0);
                            rh4 rh4Var2 = vh4Var.T;
                            qh7 qh7Var2 = vh4Var.U;
                            ArrayList arrayList = vh4Var.V;
                            j08 j08Var = (j08) rh4Var2;
                            o08 o08Var = j08Var.F3;
                            l08 l08Var = (l08) o08Var.Z.get(o08.I1(j08Var.q3, qh7Var2));
                            if (!(l08Var != null ? l08Var.b() : o08Var.Y.b())) {
                                d18 d18Var = j08Var.u3;
                                o08 o08Var2 = d18Var.a;
                                if (clickableSpan != null && o08Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof fsc)) {
                                        if (!(clickableSpan instanceof jx4)) {
                                            if (!(clickableSpan instanceof csc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        d18Var.k(ci4Var2, qh7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        d18Var.l(ci4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((csc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        d18Var.k(ci4Var2, qh7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        vv1 d = d18Var.d(ci4Var2, clickableSpan);
                                                                        TLObject g2 = d18Var.a().g2(substring);
                                                                        op1 op1Var = new op1(d18Var, d, ci4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o08Var2.getCurrentAccount());
                                                                        TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                                        tLMethod_account_checkUsername.username = substring;
                                                                        d.b = new xx2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new kq0((Object) d18Var, (Object) g2, (Object) op1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 4)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                d18Var.i(ci4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            d18Var.m(ci4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        d18Var.l(ci4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            jx4 jx4Var = (jx4) clickableSpan;
                                            d18Var.j(ci4Var2, qh7Var2, arrayList, jx4Var, jx4Var.b);
                                            break;
                                        }
                                    } else if (!d18Var.c(qh7Var2, clickableSpan)) {
                                        d18Var.f(ci4Var2, qh7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ci4Var.setOnLinkLongPressListener(new sj6(this) { // from class: kh4
            public final /* synthetic */ vh4 b;

            {
                this.b = this;
            }

            @Override // sj6
            public final void a(ClickableSpan clickableSpan) {
                qh7 qh7Var;
                String url;
                byte b2 = b;
                vh4 vh4Var = this.b;
                switch (b2) {
                    case 0:
                        rh4 rh4Var = vh4Var.T;
                        if (rh4Var != null && (qh7Var = vh4Var.U) != null) {
                            if (!((j08) rh4Var).Z1(qh7Var, clickableSpan)) {
                                ((j08) vh4Var.T).u3.f(ci4Var, vh4Var.U, vh4Var.V, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(vh4Var.N);
                            break;
                        }
                        break;
                    default:
                        if (vh4Var.T != null && vh4Var.U != null) {
                            ci4 ci4Var2 = ci4Var;
                            ci4Var2.performHapticFeedback(0);
                            rh4 rh4Var2 = vh4Var.T;
                            qh7 qh7Var2 = vh4Var.U;
                            ArrayList arrayList = vh4Var.V;
                            j08 j08Var = (j08) rh4Var2;
                            o08 o08Var = j08Var.F3;
                            l08 l08Var = (l08) o08Var.Z.get(o08.I1(j08Var.q3, qh7Var2));
                            if (!(l08Var != null ? l08Var.b() : o08Var.Y.b())) {
                                d18 d18Var = j08Var.u3;
                                o08 o08Var2 = d18Var.a;
                                if (clickableSpan != null && o08Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof fsc)) {
                                        if (!(clickableSpan instanceof jx4)) {
                                            if (!(clickableSpan instanceof csc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        d18Var.k(ci4Var2, qh7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        d18Var.l(ci4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((csc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        d18Var.k(ci4Var2, qh7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        vv1 d = d18Var.d(ci4Var2, clickableSpan);
                                                                        TLObject g2 = d18Var.a().g2(substring);
                                                                        op1 op1Var = new op1(d18Var, d, ci4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o08Var2.getCurrentAccount());
                                                                        TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                                        tLMethod_account_checkUsername.username = substring;
                                                                        d.b = new xx2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new kq0((Object) d18Var, (Object) g2, (Object) op1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 4)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                d18Var.i(ci4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            d18Var.m(ci4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        d18Var.l(ci4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            jx4 jx4Var = (jx4) clickableSpan;
                                            d18Var.j(ci4Var2, qh7Var2, arrayList, jx4Var, jx4Var.b);
                                            break;
                                        }
                                    } else if (!d18Var.c(qh7Var2, clickableSpan)) {
                                        d18Var.f(ci4Var2, qh7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ci4Var.setTextSize(1, xwa.S0);
        f8c.X(ci4Var, i3, z6cVar);
        ci4Var.setLinkTextColor(d7c.u0(i5, z6cVar));
        ci4Var.setIncludeFontPadding(false);
        ci4Var.setGravity(8388659);
        v28.i(ci4Var);
        b6Var.addView(ci4Var);
        addView(b6Var);
        int i6 = d7c.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(uo6.M0(2131744895, null));
        textView4.setSingleLine(true);
        addView(textView4);
        me meVar = new me((byte) 20, context, (Object) this);
        this.P = meVar;
        mh4 mh4Var = new mh4(context, (byte) 0);
        this.O = mh4Var;
        mh4Var.setHorizontalScrollBarEnabled(false);
        mh4Var.setLayoutDirection(0);
        mh4Var.addView(meVar, new FrameLayout.LayoutParams(-2, -1));
        mh4Var.setVisibility(4);
        mh4Var.setOnScrollChangeListener(new cx(this, b));
        addView(mh4Var);
        int i7 = 0;
        while (true) {
            ph4[] ph4VarArr = this.e;
            if (i7 >= ph4VarArr.length) {
                break;
            }
            ph4 ph4Var = new ph4(context);
            ph4VarArr[i7] = ph4Var;
            ph4Var.setRoundRadius(cn.M(8.0f));
            ph4Var.getImageReceiver().n1 = (byte) 1;
            addView(ph4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 >= textViewArr.length) {
                this.P0.setTextSize(cn.M(12.0f));
                this.P0.setTypeface(cn.o());
                this.P0.setColor(-1);
                a();
                return;
            }
            TextView nh4Var = new nh4(context);
            z(nh4Var, 12, d7c.A6);
            nh4Var.setTextColor(-1);
            nh4Var.setGravity(17);
            textViewArr[i2] = nh4Var;
            addView(nh4Var);
            i2++;
        }
    }

    public static String E(qh7 qh7Var) {
        TLRPC.Document I0 = qh7Var.I0();
        if (qh7.X4(qh7Var.k) && I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return cn.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.text.Spannable] */
    public static CharSequence F(int i, TextPaint textPaint, CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        charSequence2 = charSequence;
        if (charSequence != null && i > 0) {
            SpannableStringBuilder spannableStringBuilder = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
            spannableStringBuilder.setSpan(new sh4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        nr2 nr2Var = new nr2(R.drawable.msg_translate, 0);
        nr2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        nr2Var.s = f;
        if (i != 0) {
            nr2Var.y = i;
        }
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(qh7 qh7Var) {
        int i;
        int i2;
        TLRPC.Document I0 = qh7Var.I0();
        if (I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            int size = arrayList.size();
            i = 0;
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i3);
                i3++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                    i = documentAttribute2.w;
                    i2 = documentAttribute2.h;
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i <= 0 || i2 <= 0) {
            TLRPC.Photo s = s(qh7Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = s != null ? s.sizes : I0 != null ? I0.thumbs : null;
            TLRPC.PhotoSize y = arrayList2 != null ? mk4.y(arrayList2, cn.b1(false), false, null, false) : null;
            if (y != null) {
                i = y.w;
                i2 = y.h;
            }
        }
        if (i <= 0 || i2 <= 0) {
            return 1.0f;
        }
        return i / i2;
    }

    public static int l() {
        return cn.M(xwa.S0 + 44);
    }

    public static int n() {
        return uo6.a0 ? cn.M(14.0f) : l();
    }

    public static boolean o(qh7 qh7Var) {
        if (qh7Var.I1 != null) {
            return true;
        }
        if (s(qh7Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document I0 = qh7Var.I0();
        return (I0 == null || I0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo s(qh7 qh7Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = qh7Var.k;
        if (message != null && message.rich_message != null) {
            return qh7.G1(message);
        }
        TLRPC.MessageMedia r1 = qh7.r1(message);
        TLRPC.Photo photo = r1 != null ? r1.photo : null;
        return (photo != null || r1 == null || (webPage = r1.webpage) == null) ? photo : webPage.photo;
    }

    public static int t() {
        return Math.max(11, xwa.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y(yg0 yg0Var, qh7 qh7Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        tz5 tz5Var;
        tz5 tz5Var2;
        boolean z3;
        String str2;
        String q;
        String str3;
        BitmapDrawable bitmapDrawable2 = qh7Var.I1;
        TLRPC.Photo s = s(qh7Var);
        TLRPC.Document I0 = qh7Var.I0();
        tz5 tz5Var3 = null;
        if (s != null) {
            TLRPC.PhotoSize y = mk4.y(s.sizes, i, z, null, true);
            tz5 i2 = y != null ? tz5.i(y, s) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = sz5.i(s.sizes);
            }
            TLRPC.PhotoSize y2 = (z2 || i > cn.M(72.0f)) ? mk4.y(s.sizes, cn.M(72.0f), true, null, true) : mk4.y(s.sizes, 40, false, null, false);
            if (y2 != null && y2 != y) {
                tz5Var3 = tz5.i(y2, s);
            }
            z3 = i > cn.M(72.0f) && y2 != null && y2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            tz5Var = i2;
        } else {
            if (I0 == null) {
                bitmapDrawable = bitmapDrawable2;
                tz5Var = null;
                tz5Var2 = null;
                z3 = false;
                if (tz5Var != null && bitmapDrawable == null && tz5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    q = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        yg0Var.a.Y(tz5Var, str2, tz5Var2, str3, bitmapDrawable, 0L, null, qh7Var, 1);
                        yg0Var.f();
                        return true;
                    }
                    str2 = str;
                    q = pl4.q(str2, "_b");
                }
                str3 = q;
                yg0Var.a.Y(tz5Var, str2, tz5Var2, str3, bitmapDrawable, 0L, null, qh7Var, 1);
                yg0Var.f();
                return true;
            }
            TLRPC.PhotoSize y3 = mk4.y(I0.thumbs, i, z, null, true);
            tz5 c = y3 != null ? tz5.c(y3, I0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = sz5.i(I0.thumbs);
            }
            TLRPC.PhotoSize y4 = (z2 || i > cn.M(72.0f)) ? mk4.y(I0.thumbs, cn.M(72.0f), true, null, true) : mk4.y(I0.thumbs, 40, false, null, false);
            if (y4 != null && y4 != y3) {
                tz5Var3 = tz5.c(y4, I0);
            }
            z3 = i > cn.M(72.0f) && y4 != null && y4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            tz5Var = c;
        }
        tz5Var2 = tz5Var3;
        if (tz5Var != null) {
        }
        if (!z2) {
        }
        str3 = q;
        yg0Var.a.Y(tz5Var, str2, tz5Var2, str3, bitmapDrawable, 0L, null, qh7Var, 1);
        yg0Var.f();
        return true;
    }

    public final float A(float f, float f2) {
        float f3 = this.p0;
        return f3 >= 1.0f ? f2 : cn.V1(f, f2, f3);
    }

    public final void B() {
        qh7 qh7Var;
        rh4 rh4Var = this.T;
        if (rh4Var == null || (qh7Var = this.U) == null) {
            return;
        }
        j08 j08Var = (j08) rh4Var;
        o08 o08Var = j08Var.F3;
        l08 l08Var = (l08) o08Var.Z.get(o08.I1(j08Var.q3, qh7Var));
        if (l08Var == null) {
            l08Var = o08Var.Y;
        }
        float f = l08Var.a;
        j08 j08Var2 = (j08) this.T;
        l08 l08Var2 = (l08) j08Var2.F3.a0.get(o08.I1(j08Var2.q3, this.U));
        float f2 = l08Var2 != null ? l08Var2.a : 0.0f;
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float max2 = Math.max(0.0f, Math.min(1.0f, f2));
        if (this.h0 == max && this.i0 == max2) {
            return;
        }
        this.h0 = max;
        this.i0 = max2;
        boolean z = max >= 1.0f;
        if (this.c0 && z != this.S0) {
            this.S0 = z;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.S;
                if (i >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.Q;
                if (i >= arrayList2.size()) {
                    break;
                }
                if (qh7.X4(((qh7) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((yg0) arrayList2.get(i)).getImageReceiver();
                    imageReceiver.x0 = z;
                    if (z) {
                        imageReceiver.v0(false);
                    } else {
                        imageReceiver.w0();
                        tb2.e((View) arrayList2.get(i));
                    }
                }
                i++;
            }
            C();
        }
        requestLayout();
        invalidate();
    }

    public final void C() {
        int i;
        ih4 ih4Var = this.R0;
        cn.r(ih4Var);
        if (isAttachedToWindow() && this.c0 && this.S0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.S;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.Q;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (qh7.X4(((qh7) arrayList.get(i2)).k)) {
                    ho l = ((yg0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((nh4) this.R.get(i2)).d(cn.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                cn.h3(ih4Var, 250L);
            }
        }
    }

    public final void D(boolean z) {
        if (this.U != null) {
            int i = this.I;
            String str = this.J;
            boolean z2 = this.K;
            v();
            if (i == this.I && TextUtils.equals(str, this.J) && z2 == this.K) {
                return;
            }
            boolean z3 = z2 != this.K;
            boolean z4 = z && isAttachedToWindow() && isLaidOut() && getHeight() > 0;
            uh4 uh4Var = this.H;
            uh4 uh4Var2 = this.y;
            if (z4) {
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.u0 = this.y0;
                this.C0 = A(this.C0, this.B0);
                w();
                qh4[] qh4VarArr = this.F0;
                if (z3) {
                    qh4VarArr[0] = qh4.a(this.w);
                    qh4 a = qh4.a(this.M);
                    qh4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                qh4VarArr[2] = qh4.a(uh4Var2);
                qh4VarArr[3] = qh4.a(uh4Var);
            }
            boolean z5 = uh4Var.getVisibility() == 0;
            boolean z6 = uh4Var2.getVisibility() == 0;
            if (z3) {
                f();
            }
            g();
            this.A0 = z4 && !z5 && uh4Var.getVisibility() == 0;
            this.D0 = z4 && !z6 && uh4Var2.getVisibility() == 0;
            if (!z4) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.q0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.p0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.q0 = ofFloat;
            ofFloat.addUpdateListener(new lh4(this, r1));
            this.q0.addListener(new xi2((Object) this, (byte) 25));
            r1 = (this.A0 || this.D0) ? (byte) 1 : (byte) 0;
            this.q0.setDuration(r1 != 0 ? 380L : 320L);
            this.q0.setInterpolator(r1 != 0 ? k93.f : k93.h);
            this.q0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.J0;
        int i2 = xwa.S0;
        if (i == i2) {
            return;
        }
        this.J0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.n.setTextSize(1, y50.A(i2, 2.0f, 13.0f, 3.0f));
        this.r.setTextSize(1, f);
        TextView textView = this.s;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.L;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.w.setTextSize(1, t());
        this.N.setTextSize(1, xwa.S0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.H.setTextSize(1, xwa.S0 - 1);
    }

    public final void b(boolean z) {
        int M = cn.M(8.0f);
        ph4[] ph4VarArr = this.e;
        if (!z) {
            ph4VarArr[0].getImageReceiver().q0(M, 0, 0, M);
            ph4VarArr[1].getImageReceiver().q0(0, M, 0, 0);
            ph4VarArr[2].getImageReceiver().q0(0, 0, M, 0);
        } else {
            for (ph4 ph4Var : ph4VarArr) {
                ph4Var.setRoundRadius(M);
            }
        }
    }

    @Override // c76
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.N0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = uo6.a0;
        int width = getWidth();
        int height = getHeight();
        if (z) {
            float f5 = width;
            f = f5;
            f2 = f5 - f4;
        } else {
            f = f4;
            f2 = 0.0f;
        }
        int i = d7c.xi;
        z6c z6cVar = this.b;
        int u0 = d7c.u0(i, z6cVar);
        Paint paint = this.O0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.Q0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.Q0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = uo6.M0(2131747877, null);
        float min = Math.min(1.0f, f4 / cn.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (cn.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = cn.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float V1 = cn.V1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = cn.M(24.0f);
        canvas.save();
        canvas.scale(V1, V1, M, f7 - cn.M(8.0f));
        float f8 = M2 / f3;
        this.Q0.setBounds((int) (M - f8), (int) ((f7 - cn.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - cn.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.Q0.setAlpha(i2);
        this.Q0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.P0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + cn.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(d7c.u0(d7c.X5, z6cVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override // c76
    public final void e(Canvas canvas, float f) {
        this.T0 = true;
        draw(canvas);
        this.T0 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x02ad, code lost:
    
        if (r10 != null) goto L173;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016e A[LOOP:2: B:84:0x016c->B:85:0x016e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0195  */
    /* JADX WARN: Type inference failed for: r6v14, types: [android.text.SpannableStringBuilder, int[], java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        int i;
        CharSequence charSequence;
        int i2;
        int length;
        int i3;
        int i4;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i5;
        int i6;
        int length2;
        int i7;
        int i8;
        int i9;
        boolean z2;
        CharSequence charSequence2;
        z6c z6cVar;
        float f;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        CharSequence charSequence3;
        ?? r6;
        boolean isEmpty;
        ci4 ci4Var;
        CharSequence m;
        CharSequence F;
        CharSequence z1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        Object[] objArr;
        int i10;
        boolean o;
        qh7 qh7Var = this.U;
        TLRPC.Message message = qh7Var.k;
        long E0 = qh7.E0(message);
        ArrayList arrayList4 = qh7Var.b2;
        if (this.K) {
            TLRPC.TL_textWithEntities tL_textWithEntities = message.translatedText;
            str = tL_textWithEntities.text;
            arrayList = tL_textWithEntities.entities;
        } else {
            str = message.message;
            arrayList = message.entities;
        }
        ArrayList<TLRPC.MessageEntity> arrayList5 = arrayList;
        boolean z3 = TextUtils.isEmpty(str) && message.rich_message == null;
        if (!z3 || message.media == null || qh7Var.R3()) {
            i = -1;
        } else {
            ArrayList arrayList6 = this.W;
            TLRPC.MessageMedia messageMedia = qh7Var.k.media;
            i = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? d7c.i9 : (qh7Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList6 != null && arrayList6.size() > 1)) ? d7c.j9 : d7c.i9;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList7 = this.W;
            if (arrayList7 == null || arrayList7.size() <= 1) {
                charSequence = qh7Var.D == 14 ? y50.j("🎧 \u2068", qh7Var.A1(true), " - ", qh7Var.C1(true), "\u2069") : qh7Var.v;
            } else {
                int size = arrayList7.size();
                boolean z4 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList7.get(i11);
                    i11++;
                    qh7 qh7Var2 = (qh7) obj;
                    z4 |= qh7.X4(qh7Var2.k) || qh7Var2.s4();
                }
                charSequence = uo6.G(arrayList7.size(), z4 ? "Media" : "Photos", new Object[0]);
            }
        } else {
            charSequence = str;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
        boolean isEmpty2 = TextUtils.isEmpty(str);
        bo boVar = this.w;
        if (!isEmpty2 && arrayList5 != null && !arrayList5.isEmpty() && spannableStringBuilder2.length() == str.length()) {
            qh7.O5(spannableStringBuilder2, arrayList5, boVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z3 && qh7Var.z != null) {
            ArrayList arrayList8 = this.W;
            if (arrayList8 != null && !arrayList8.isEmpty()) {
                int size2 = arrayList8.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                        o = false;
                        break;
                    }
                    Object obj2 = arrayList8.get(i12);
                    i12++;
                    if (o((qh7) obj2)) {
                        o = true;
                        break;
                    }
                }
            } else {
                o = o(qh7Var);
            }
            if (!o) {
                i2 = 0;
                spannableStringBuilder2.insert(0, (CharSequence) (qh7.X4(qh7Var.k) ? "📹 " : qh7.d5(qh7Var.k) ? "🎤 " : qh7Var.U3() ? "🎧 " : qh7.d4(qh7Var.k) ? "🖼 " : "📎 "));
                p24[] p24VarArr = (p24[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), p24.class);
                length = p24VarArr.length;
                for (i3 = i2; i3 < length; i3++) {
                    spannableStringBuilder2.removeSpan(p24VarArr[i3]);
                }
                for (i4 = 0; i4 < spannableStringBuilder2.length(); i4++) {
                    if (spannableStringBuilder2.charAt(i4) == '\n') {
                        spannableStringBuilder2.replace(i4, i4 + 1, (CharSequence) " ");
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    spannableStringBuilder = spannableStringBuilder2;
                    z = z3;
                    i5 = i;
                    i6 = 0;
                    qh7.b(spannableStringBuilder, arrayList5, false, true, false, false, 0);
                } else {
                    z = z3;
                    spannableStringBuilder = spannableStringBuilder2;
                    i5 = i;
                    i6 = 0;
                }
                Object[] spans = spannableStringBuilder.getSpans(i6, spannableStringBuilder.length(), Object.class);
                length2 = spans.length;
                i7 = i6;
                while (i7 < length2) {
                    Object obj3 = spans[i7];
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof bsc) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof xo2) || (obj3 instanceof to2) || (obj3 instanceof ki9) || (obj3 instanceof ParagraphStyle)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof vrc) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof w5c) {
                            v5c v5cVar = ((w5c) obj3).b;
                            arrayList3 = arrayList5;
                            if (v5cVar.b() == cn.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                i10 = length2;
                                v5c v5cVar2 = new v5c(v5cVar);
                                v5cVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (v5cVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new w5c(v5cVar2, 0), spanStart, spanEnd, spanFlags);
                                }
                            }
                        } else {
                            arrayList3 = arrayList5;
                        }
                        objArr = spans;
                        i10 = length2;
                    }
                    i7++;
                    arrayList5 = arrayList3;
                    spans = objArr;
                    length2 = i10;
                }
                ArrayList<TLRPC.MessageEntity> arrayList9 = arrayList5;
                z6c z6cVar2 = this.b;
                i8 = i5;
                if (i8 < 0) {
                    i9 = 0;
                    spannableStringBuilder.setSpan(new dx4(i8, z6cVar2), 0, spannableStringBuilder.length(), 33);
                } else {
                    i9 = 0;
                }
                if (arrayList4 != null || arrayList4.isEmpty()) {
                    z2 = true;
                } else {
                    int indexOf = spannableStringBuilder.toString().toLowerCase().indexOf((String) arrayList4.get(i9));
                    if (indexOf > 40) {
                        for (int i13 = indexOf - 20; i13 < indexOf; i13++) {
                            if (Character.isWhitespace(spannableStringBuilder.charAt(i13))) {
                                z2 = true;
                                spannableStringBuilder.delete(0, i13 + 1);
                                spannableStringBuilder.insert(0, (CharSequence) "…");
                                break;
                            }
                        }
                    }
                    z2 = true;
                    charSequence2 = cn.z1(spannableStringBuilder, arrayList4, z6cVar2);
                }
                charSequence2 = spannableStringBuilder;
                boVar.setText(F(t() != 15 ? Math.max(cn.M(1.0f), (int) (cn.M(19.0f) - boVar.getPaint().getFontSpacing())) : cn.M(1.0f), boVar.getPaint(), s24.m(charSequence2, boVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.j0 = 1.0f;
                if (TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                    r6 = 0;
                    z6cVar = z6cVar2;
                    arrayList2 = arrayList9;
                    qh7.b(spannableStringBuilder3, arrayList2, false, true, false, false, 0);
                    charSequence3 = spannableStringBuilder3;
                    f = 1.0f;
                } else {
                    z6cVar = z6cVar2;
                    f = 1.0f;
                    Object obj4 = null;
                    arrayList2 = arrayList9;
                    if (!z || this.S.isEmpty()) {
                        charSequence3 = qh7Var.v;
                        r6 = obj4;
                        if (i8 >= 0) {
                            r6 = obj4;
                            if (!TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder4.setSpan(new dx4(i8, z6cVar), 0, spannableStringBuilder4.length(), 33);
                                charSequence3 = spannableStringBuilder4;
                                r6 = obj4;
                            }
                        }
                    } else {
                        charSequence3 = null;
                        r6 = obj4;
                    }
                }
                isEmpty = TextUtils.isEmpty(charSequence3);
                this.b0 = !isEmpty;
                if (!isEmpty && arrayList4 != null && !arrayList4.isEmpty() && (z1 = cn.z1(charSequence3, arrayList4, z6cVar)) != null) {
                    charSequence3 = z1;
                }
                boolean z5 = this.b0;
                ci4Var = this.N;
                m = !z5 ? s24.m(charSequence3, ci4Var.getPaint().getFontMetricsInt(), false, r6, 0) : r6;
                if (this.b0 && !TextUtils.isEmpty(str) && arrayList2 != null && !arrayList2.isEmpty() && m.length() == str.length()) {
                    m = qh7.O5(m, arrayList2, ci4Var.getPaint().getFontMetricsInt(), false);
                }
                ci4Var.setAccentColor(this.g0);
                F = !this.b0 ? F(cn.M(f), ci4Var.getPaint(), new SpannableStringBuilder(m)) : r6;
                boolean z6 = (!message.noforwards || cq7.w1(this.a).I2(E0)) ? z2 : false;
                ci4Var.W = false;
                ci4Var.a0 = false;
                ci4Var.e0 = 0;
                if (F != null) {
                    ci4Var.d0 = r6;
                    ci4Var.setText((CharSequence) r6);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = F instanceof SpannableStringBuilder ? (SpannableStringBuilder) F : new SpannableStringBuilder(F);
                    for (xo2 xo2Var : (xo2[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), xo2.class)) {
                        int spanStart2 = spannableStringBuilder5.getSpanStart(xo2Var);
                        int spanEnd2 = spannableStringBuilder5.getSpanEnd(xo2Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            spannableStringBuilder5.setSpan(new yh4(xo2Var, spanStart2 == 0 ? z2 : false, (spanEnd2 >= spannableStringBuilder5.length() || spanEnd2 + 1 >= spannableStringBuilder5.length()) ? z2 : false, z6, ci4Var.getPaint()), spanStart2, spanEnd2, 33);
                        }
                    }
                    for (li9 li9Var : (li9[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), li9.class)) {
                        int spanStart3 = spannableStringBuilder5.getSpanStart(li9Var);
                        int spanEnd3 = spannableStringBuilder5.getSpanEnd(li9Var);
                        if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                            li9Var.b = false;
                            spannableStringBuilder5.setSpan(new bi4(cn.M(xwa.S0 - 2)), spanStart3, spanEnd3, 33);
                        }
                    }
                    ci4Var.d0 = spannableStringBuilder5;
                    ci4Var.e(spannableStringBuilder5);
                    ci4Var.requestLayout();
                }
                ci4Var.setAlpha(f);
            }
        }
        i2 = 0;
        p24[] p24VarArr2 = (p24[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), p24.class);
        length = p24VarArr2.length;
        while (i3 < length) {
        }
        while (i4 < spannableStringBuilder2.length()) {
        }
        if (TextUtils.isEmpty(str)) {
        }
        Object[] spans2 = spannableStringBuilder.getSpans(i6, spannableStringBuilder.length(), Object.class);
        length2 = spans2.length;
        i7 = i6;
        while (i7 < length2) {
        }
        ArrayList<TLRPC.MessageEntity> arrayList92 = arrayList5;
        z6c z6cVar22 = this.b;
        i8 = i5;
        if (i8 < 0) {
        }
        if (arrayList4 != null) {
        }
        z2 = true;
        charSequence2 = spannableStringBuilder;
        boVar.setText(F(t() != 15 ? Math.max(cn.M(1.0f), (int) (cn.M(19.0f) - boVar.getPaint().getFontSpacing())) : cn.M(1.0f), boVar.getPaint(), s24.m(charSequence2, boVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.j0 = 1.0f;
        if (TextUtils.isEmpty(str)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.b0 = !isEmpty;
        if (!isEmpty) {
            charSequence3 = z1;
        }
        boolean z52 = this.b0;
        ci4Var = this.N;
        if (!z52) {
        }
        if (this.b0) {
            m = qh7.O5(m, arrayList2, ci4Var.getPaint().getFontMetricsInt(), false);
        }
        ci4Var.setAccentColor(this.g0);
        if (!this.b0) {
        }
        if (message.noforwards) {
        }
        ci4Var.W = false;
        ci4Var.a0 = false;
        ci4Var.e0 = 0;
        if (F != null) {
        }
        ci4Var.setAlpha(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011b A[LOOP:0: B:41:0x0119->B:42:0x011b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        int i;
        CharSequence charSequence;
        String a0;
        boolean z;
        uh4 uh4Var;
        SpannableStringBuilder G;
        String G0;
        int i2 = this.I;
        String str = this.J;
        String B0 = (str == null || "?".equals(str) || (G0 = onc.G0(str, null, null)) == null) ? null : onc.B0(G0);
        String M0 = i2 == 1 ? uo6.M0(2131747820, null) : i2 == 2 ? B0 != null ? B0 : "" : null;
        boolean z2 = i2 == 1;
        uh4 uh4Var2 = this.y;
        if (uh4Var2.R != z2) {
            uh4Var2.R = z2;
            uh4Var2.invalidate();
        }
        uh4Var2.setText(M0 == null ? null : G(M0, uh4Var2.getPaint(), cn.M(1.0f), 0));
        this.B0 = i2 != 2 ? 0.0f : 1.0f;
        uh4Var2.setVisibility(M0 == null ? 8 : 0);
        if (i2 == 1) {
            charSequence = uo6.M0(2131747821, null);
        } else {
            if (i2 == 2 || i2 == 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i2 == 2) {
                    String str2 = this.J;
                    if (B0 == null) {
                        a0 = uo6.M0(2131747824, null);
                    } else {
                        boolean[] zArr = new boolean[1];
                        String G02 = onc.G0(str2, null, zArr);
                        a0 = (!zArr[0] || G02 == null) ? uo6.a0(null, null, 2131747822, B0) : uo6.a0(null, null, 2131747823, G02);
                    }
                    spannableStringBuilder.append((CharSequence) a0);
                    spannableStringBuilder.append((CharSequence) " ");
                }
                String M02 = uo6.M0(i2 == 2 ? 2131744890 : 2131747839, null);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) M02);
                int u0 = i2 == 3 ? d7c.u0(d7c.D6, this.b) : 0;
                spannableStringBuilder.setSpan(new y51(this, (byte) 5), length, spannableStringBuilder.length(), 33);
                i = u0;
                charSequence = spannableStringBuilder;
                z = i2 == 1;
                uh4Var = this.H;
                if (uh4Var.R != z) {
                    uh4Var.R = z;
                    uh4Var.invalidate();
                }
                G = charSequence != null ? G(charSequence, uh4Var.getPaint(), 0.0f, i) : null;
                if (i != 0 && k09.B(G)) {
                    for (ClickableSpan clickableSpan : (ClickableSpan[]) G.getSpans(0, G.length(), ClickableSpan.class)) {
                        G.setSpan(clickableSpan, 0, G.getSpanEnd(clickableSpan), 33);
                    }
                }
                if (!TextUtils.equals(uh4Var.getText(), G != null ? G : "")) {
                    uh4Var.b.e(false);
                }
                uh4Var.setText(G);
                uh4Var.setVisibility(charSequence == null ? 8 : 0);
            }
            charSequence = null;
        }
        i = 0;
        if (i2 == 1) {
        }
        uh4Var = this.H;
        if (uh4Var.R != z) {
        }
        if (charSequence != null) {
        }
        if (i != 0) {
            while (r5 < r4) {
            }
        }
        if (!TextUtils.equals(uh4Var.getText(), G != null ? G : "")) {
        }
        uh4Var.setText(G);
        uh4Var.setVisibility(charSequence == null ? 8 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<qh7> getMedia() {
        return this.S;
    }

    public qh7 getMessage() {
        return this.U;
    }

    public int getMorphHeight() {
        return Math.round(cn.Y1(this.h0, this.k0, this.l0));
    }

    public float getProgress() {
        return this.h0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.x;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(qh7 qh7Var) {
        if (!qh7.X4(qh7Var.k) || qh7Var.s4()) {
            return false;
        }
        boolean z = xwa.a;
        if (!ml6.e(1024) || qh7Var.J3() || qh7Var.C2()) {
            return false;
        }
        if (qh7Var.z0 || qh7Var.y0) {
            return true;
        }
        return qh7Var.B() && gx3.q(this.a).d(qh7Var);
    }

    public final void i() {
        ValueAnimator valueAnimator = this.q0;
        if (valueAnimator != null) {
            this.q0 = null;
            valueAnimator.cancel();
        }
        this.p0 = 1.0f;
        this.A0 = false;
        this.D0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (!this.f0 || this.T0) {
            return;
        }
        float Y1 = cn.Y1(this.h0, cn.M(14.0f), l());
        if (uo6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, d7c.h0);
        } else {
            canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, d7c.h0);
        }
    }

    public final void k(Canvas canvas) {
        if (this.p0 < 1.0f) {
            for (qh4 qh4Var : this.F0) {
                if (qh4Var != null) {
                    Paint paint = qh4Var.d;
                    Bitmap bitmap = qh4Var.b;
                    View view = qh4Var.a;
                    if (qh4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, qh4Var.e) * 255.0f));
                        if (qh4Var.c) {
                            canvas.clipRect(0, 0, Math.max(bitmap.getWidth(), view.getWidth()), Math.max(view.getHeight(), 1));
                        }
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                        canvas.restore();
                    }
                }
            }
        }
    }

    public final float m(int i) {
        float f = this.p0;
        if (f >= 1.0f || this.F0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.c0) {
            C();
        }
        this.d.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        cn.r(this.R0);
        this.d.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x041f A[EDGE_INSN: B:115:0x041f->B:116:0x041f BREAK  A[LOOP:0: B:70:0x0383->B:103:0x0414], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0514 A[EDGE_INSN: B:163:0x0514->B:164:0x0514 BREAK  A[LOOP:2: B:135:0x048f->B:157:0x050d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0407  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        uh4 uh4Var;
        float f3;
        float A;
        qh4 qh4Var;
        qh4 qh4Var2;
        int i5;
        qh4 qh4Var3;
        qh4 qh4Var4;
        float f4;
        boolean z2;
        float f5;
        int M;
        boolean z3;
        int i6;
        int size;
        TextView[] textViewArr;
        boolean z4;
        int i7;
        int M2;
        int i8;
        int i9;
        int i10;
        float x;
        boolean z5;
        int measuredWidth = getMeasuredWidth();
        float f6 = this.h0;
        boolean z6 = uo6.a0;
        int round = Math.round(((((xwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i11 = xwa.S0 + 20;
        float f7 = round;
        int M3 = cn.M(f7);
        View view = this.r;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.n;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + cn.M(10.0f);
        float M4 = cn.M(12.0f);
        int M5 = cn.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.s;
        float V1 = cn.V1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f6);
        float f8 = i11;
        int M6 = cn.M(f8) / 2;
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M6);
        r(yg0Var, cn.M(14.0f), cn.V1(max - (cn.M(f7) / 2.0f), cn.M(12.0f), f6), cn.V1(f7, f8, f6) / f8);
        float V12 = cn.V1(0.8666667f, 1.0f, this.h0);
        float measuredWidth2 = textView.getMeasuredWidth() * V12;
        int M7 = cn.M(round + 20);
        int l = l();
        textView.setTextColor(mr2.f(f6, d7c.u0(d7c.A6, this.b), this.g0));
        float Y1 = cn.Y1(f6, M7, l);
        r(textView, Y1, V1 - ((textView.getMeasuredHeight() * V12) / 2.0f), V12);
        float m = m(2);
        if (this.D0) {
            float f9 = this.p0;
            if (f9 < 1.0f) {
                f2 = cn.V1(0.6f, 1.0f, f9);
                f = u(this.p0, 0.0f, 0.6f);
                uh4Var = this.y;
                int measuredHeight4 = uh4Var.getMeasuredHeight();
                int measuredWidth3 = uh4Var.getMeasuredWidth();
                r(uh4Var, Y1 + measuredWidth2 + cn.M(6.0f), V1 - ((measuredHeight4 * f2) / 2.0f), f2);
                if (this.p0 >= 1.0f) {
                    f3 = V1;
                    int ceil = (int) Math.ceil(Math.max(0.0f, this.y0 - cn.M(6.0f)) / f2);
                    boolean z7 = uo6.a0;
                    Rect rect = this.E0;
                    if (z7) {
                        rect.set(measuredWidth3 - ceil, 0, measuredWidth3, measuredHeight4);
                    } else {
                        rect.set(0, 0, ceil, measuredHeight4);
                    }
                    uh4Var.setClipBounds(rect);
                } else {
                    f3 = V1;
                    if (uh4Var.getClipBounds() != null) {
                        uh4Var.setClipBounds(null);
                    }
                }
                float u = 1.0f - u(f6, 0.0f, 0.5f);
                uh4Var.setAlpha(f * u);
                A = A(this.C0, this.B0);
                if (uh4Var.W != A) {
                    uh4Var.W = A;
                    uh4Var.e();
                }
                qh4[] qh4VarArr = this.F0;
                qh4Var = qh4VarArr[2];
                if (qh4Var != null) {
                    qh4Var.e = (1.0f - this.p0) * u;
                }
                float V13 = cn.V1(M7 + measuredWidth2 + cn.M(6.0f) + this.y0, (measuredWidth - cn.M(14.0f)) - view.getMeasuredWidth(), f6);
                float measuredHeight5 = f3 - (view.getMeasuredHeight() / 2.0f);
                r(view, V13, measuredHeight5, 1.0f);
                float V14 = cn.V1(0.7f, 1.0f, f6);
                r(view2, (V13 - cn.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight5, 1.0f);
                view2.setPivotX(!uo6.a0 ? 0.0f : view2.getMeasuredWidth());
                view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
                view2.setScaleX(V14);
                view2.setScaleY(V14);
                view2.setAlpha(f6);
                float Y12 = cn.Y1(f6, cn.M(14.0f), l);
                float Y13 = cn.Y1(f6, this.m0, this.n0);
                float u2 = u(f6, 0.0f, 0.6f);
                float u3 = u(f6, 0.3f, 1.0f);
                float V15 = cn.V1(1.0f, xwa.S0 / t(), f6);
                View view3 = this.w;
                r(view3, Y12, Y13, V15);
                view3.setVisibility(u2 >= 1.0f ? 0 : 4);
                float f10 = 1.0f - u2;
                view3.setAlpha(m(0) * this.j0 * f10);
                qh4Var2 = qh4VarArr[0];
                if (qh4Var2 != null) {
                    qh4Var2.e = (1.0f - this.p0) * this.j0 * f10;
                }
                float V16 = cn.V1(t() / xwa.S0, 1.0f, f6);
                float Y14 = cn.Y1(f6, this.m0, this.o0);
                i5 = 3;
                float m2 = m(3);
                if (this.A0) {
                    float f11 = this.p0;
                    if (f11 < 1.0f) {
                        Y14 = hd9.d(this.z0, this.x0, V16, Y14);
                        m2 = u(f11, 0.2f, 1.0f);
                    }
                }
                View view4 = this.H;
                r(view4, Y12, Y14, V16);
                view4.setAlpha(m2 * u3);
                qh4Var3 = qh4VarArr[3];
                if (qh4Var3 != null) {
                    qh4Var3.e = (1.0f - this.p0) * u3;
                }
                View view5 = this.M;
                r(view5, Y12, Y13, V16);
                ci4 ci4Var = this.N;
                ci4Var.layout(0, 0, ci4Var.getMeasuredWidth(), ci4Var.getMeasuredHeight());
                view5.setAlpha(m(1) * u3);
                qh4Var4 = qh4VarArr[1];
                if (qh4Var4 != null) {
                    qh4Var4.e = (1.0f - this.p0) * u3;
                }
                view5.setVisibility((this.b0 || u3 <= 0.0f) ? 4 : 0);
                boolean z8 = this.H0 >= this.G0;
                f4 = 4.0f;
                float M8 = ((cn.M(4.0f) + view5.getMeasuredHeight()) * V16) + Y13;
                View view6 = this.x;
                r(view6, Y12, M8, 1.0f);
                float f12 = !z8 ? (1.0f - this.i0) * u3 : 0.0f;
                view6.setAlpha(f12);
                view6.setVisibility(f12 <= 0.0f ? 0 : 4);
                int measuredHeight6 = view5.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.i0) * (cn.M(4.0f) + Math.max(cn.M(20.0f), view6.getMeasuredHeight()))) : 0);
                z2 = this.b0;
                int i12 = this.n0;
                f5 = 8.0f;
                if (z2) {
                    M = cn.M(4.0f);
                } else {
                    i12 += measuredHeight6;
                    M = cn.M(8.0f);
                }
                int i13 = M + i12;
                mh4 mh4Var = this.O;
                mh4Var.layout(0, i13, measuredWidth, mh4Var.getMeasuredHeight() + i13);
                z3 = f6 <= 0.0f && !this.S.isEmpty();
                mh4Var.setVisibility(z3 ? 0 : 4);
                if (z3) {
                    q();
                }
                i6 = 0;
                while (true) {
                    ArrayList arrayList = this.Q;
                    size = arrayList.size();
                    textViewArr = this.f;
                    if (i6 < size) {
                        break;
                    }
                    ArrayList arrayList2 = this.R;
                    nh4 nh4Var = (nh4) arrayList2.get(i6);
                    float f13 = f5;
                    boolean z9 = i6 < this.e0 && p(i6);
                    float f14 = f4;
                    if (i6 < this.e0 && i6 < textViewArr.length) {
                        boolean[] zArr = this.h;
                        if (z9 != zArr[i6]) {
                            zArr[i6] = z9;
                            if (z9) {
                                z5 = false;
                                if (nh4Var.b) {
                                    nh4Var.c(false, false);
                                    nh4Var.c(true, true);
                                }
                            } else {
                                ((nh4) textViewArr[i6]).a(nh4Var);
                                z5 = false;
                                ((nh4) textViewArr[i6]).c(false, true);
                                nh4Var.c(false, false);
                            }
                            if (!this.S0 && i6 >= this.e0) {
                                nh4Var.c(z5, true);
                            }
                            ((yg0) arrayList.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                            i6++;
                            f5 = f13;
                            f4 = f14;
                        }
                    }
                    z5 = false;
                    if (!this.S0) {
                        nh4Var.c(z5, true);
                    }
                    ((yg0) arrayList.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                    ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                    i6++;
                    f5 = f13;
                    f4 = f14;
                }
                float f15 = f5;
                float f16 = f4;
                z4 = f6 <= 0.0f || this.e0 < 3;
                if (z4 != this.d0) {
                    this.d0 = z4;
                    b(z4);
                }
                ph4[] ph4VarArr = this.e;
                if (f6 > 0.0f) {
                    for (int i14 = 0; i14 < this.e0; i14++) {
                        ph4VarArr[i14].setRoundRadius(Math.round(cn.Y1(f6, cn.M(f15), cn.M(10.0f))));
                    }
                }
                if (z6) {
                    i7 = 2;
                    M2 = (measuredWidth - cn.M(11.0f)) - (this.e0 == 2 ? cn.M(100.0f) : cn.M(72.0f));
                } else {
                    M2 = cn.M(11.0f);
                    i7 = 2;
                }
                int M9 = cn.M(10.0f);
                int M10 = cn.M(72.0f);
                int E = k09.E(2.0f, cn.M(72.0f), i7);
                i8 = 0;
                while (true) {
                    i9 = this.e0;
                    if (i8 < i9) {
                        break;
                    }
                    float f17 = M9;
                    if (i9 >= i5) {
                        x = i8 == 0 ? M2 : (M2 + M10) - E;
                        if (i8 == 2) {
                            f17 = (M9 + M10) - E;
                        }
                    } else {
                        x = hd9.x(52.0f, i8, M2);
                    }
                    if (f6 > 0.0f && i8 < this.K0.length) {
                        x = cn.V1(x, (n() + this.K0[i8]) - mh4Var.getScrollX(), f6);
                        f17 = cn.V1(f17, i13, f6);
                    }
                    ph4 ph4Var = ph4VarArr[i8];
                    int round2 = Math.round(x);
                    int round3 = Math.round(f17);
                    int i15 = M2;
                    ph4Var.layout(round2, round3, ph4Var.getMeasuredWidth() + round2, ph4Var.getMeasuredHeight() + round3);
                    ph4Var.setAlpha(p(i8) ? 0.0f : 1.0f);
                    float u4 = u(f6, 0.2f, 1.0f);
                    if (ph4Var.N != u4) {
                        ph4Var.N = u4;
                        if (ph4Var.K) {
                            ph4Var.invalidate();
                        }
                    }
                    i8++;
                    M2 = i15;
                    i5 = 3;
                }
                float Y15 = cn.Y1(f6, cn.M(f16), cn.M(6.0f));
                i10 = 0;
                while (i10 < textViewArr.length) {
                    TextView textView2 = textViewArr[i10];
                    ph4 ph4Var2 = ph4VarArr[i10];
                    int round4 = Math.round(ph4Var2.getRight() - Y15);
                    int round5 = Math.round(ph4Var2.getBottom() - Y15);
                    textView2.layout(round4 - textView2.getMeasuredWidth(), round5 - cn.M(16.0f), round4, round5);
                    textView2.setAlpha((i10 >= this.e0 || p(i10)) ? 0.0f : this.e0 <= 2 ? 1.0f : u(f6, 0.4f, 1.0f));
                    i10++;
                }
            }
        }
        f = m;
        f2 = 1.0f;
        uh4Var = this.y;
        int measuredHeight42 = uh4Var.getMeasuredHeight();
        int measuredWidth32 = uh4Var.getMeasuredWidth();
        r(uh4Var, Y1 + measuredWidth2 + cn.M(6.0f), V1 - ((measuredHeight42 * f2) / 2.0f), f2);
        if (this.p0 >= 1.0f) {
        }
        float u5 = 1.0f - u(f6, 0.0f, 0.5f);
        uh4Var.setAlpha(f * u5);
        A = A(this.C0, this.B0);
        if (uh4Var.W != A) {
        }
        qh4[] qh4VarArr2 = this.F0;
        qh4Var = qh4VarArr2[2];
        if (qh4Var != null) {
        }
        float V132 = cn.V1(M7 + measuredWidth2 + cn.M(6.0f) + this.y0, (measuredWidth - cn.M(14.0f)) - view.getMeasuredWidth(), f6);
        float measuredHeight52 = f3 - (view.getMeasuredHeight() / 2.0f);
        r(view, V132, measuredHeight52, 1.0f);
        float V142 = cn.V1(0.7f, 1.0f, f6);
        r(view2, (V132 - cn.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight52, 1.0f);
        view2.setPivotX(!uo6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(V142);
        view2.setScaleY(V142);
        view2.setAlpha(f6);
        float Y122 = cn.Y1(f6, cn.M(14.0f), l);
        float Y132 = cn.Y1(f6, this.m0, this.n0);
        float u22 = u(f6, 0.0f, 0.6f);
        float u32 = u(f6, 0.3f, 1.0f);
        float V152 = cn.V1(1.0f, xwa.S0 / t(), f6);
        View view32 = this.w;
        r(view32, Y122, Y132, V152);
        view32.setVisibility(u22 >= 1.0f ? 0 : 4);
        float f102 = 1.0f - u22;
        view32.setAlpha(m(0) * this.j0 * f102);
        qh4Var2 = qh4VarArr2[0];
        if (qh4Var2 != null) {
        }
        float V162 = cn.V1(t() / xwa.S0, 1.0f, f6);
        float Y142 = cn.Y1(f6, this.m0, this.o0);
        i5 = 3;
        float m22 = m(3);
        if (this.A0) {
        }
        View view42 = this.H;
        r(view42, Y122, Y142, V162);
        view42.setAlpha(m22 * u32);
        qh4Var3 = qh4VarArr2[3];
        if (qh4Var3 != null) {
        }
        View view52 = this.M;
        r(view52, Y122, Y132, V162);
        ci4 ci4Var2 = this.N;
        ci4Var2.layout(0, 0, ci4Var2.getMeasuredWidth(), ci4Var2.getMeasuredHeight());
        view52.setAlpha(m(1) * u32);
        qh4Var4 = qh4VarArr2[1];
        if (qh4Var4 != null) {
        }
        view52.setVisibility((this.b0 || u32 <= 0.0f) ? 4 : 0);
        if (this.H0 >= this.G0) {
        }
        f4 = 4.0f;
        float M82 = ((cn.M(4.0f) + view52.getMeasuredHeight()) * V162) + Y132;
        View view62 = this.x;
        r(view62, Y122, M82, 1.0f);
        if (!z8) {
        }
        view62.setAlpha(f12);
        view62.setVisibility(f12 <= 0.0f ? 0 : 4);
        int measuredHeight62 = view52.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.i0) * (cn.M(4.0f) + Math.max(cn.M(20.0f), view62.getMeasuredHeight()))) : 0);
        z2 = this.b0;
        int i122 = this.n0;
        f5 = 8.0f;
        if (z2) {
        }
        int i132 = M + i122;
        mh4 mh4Var2 = this.O;
        mh4Var2.layout(0, i132, measuredWidth, mh4Var2.getMeasuredHeight() + i132);
        if (f6 <= 0.0f) {
        }
        mh4Var2.setVisibility(z3 ? 0 : 4);
        if (z3) {
        }
        i6 = 0;
        while (true) {
            ArrayList arrayList3 = this.Q;
            size = arrayList3.size();
            textViewArr = this.f;
            if (i6 < size) {
            }
            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
            i6++;
            f5 = f13;
            f4 = f14;
        }
        float f152 = f5;
        float f162 = f4;
        if (f6 <= 0.0f) {
        }
        if (z4 != this.d0) {
        }
        ph4[] ph4VarArr2 = this.e;
        if (f6 > 0.0f) {
        }
        if (z6) {
        }
        int M92 = cn.M(10.0f);
        int M102 = cn.M(72.0f);
        int E2 = k09.E(2.0f, cn.M(72.0f), i7);
        i8 = 0;
        while (true) {
            i9 = this.e0;
            if (i8 < i9) {
            }
            i8++;
            M2 = i15;
            i5 = 3;
        }
        float Y152 = cn.Y1(f6, cn.M(f162), cn.M(6.0f));
        i10 = 0;
        while (i10 < textViewArr.length) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.h0;
        int M2 = size - (this.a0 ? (this.e0 == 2 ? cn.M(100.0f) : cn.M(72.0f)) + cn.M(40.0f) : cn.M(25.0f));
        int l = (size - l()) - cn.M(14.0f);
        TextView textView = this.r;
        int ceil = (int) Math.ceil(k09.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int M3 = textView2.getVisibility() == 8 ? 0 : cn.M(10.0f) + textView2.getMeasuredWidth();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(140.0f), TLObject.FLAG_31);
        uh4 uh4Var = this.y;
        uh4Var.measure(makeMeasureSpec, 0);
        this.y0 = A(this.u0, uh4Var.getVisibility() == 8 ? 0.0f : cn.M(6.0f) + uh4Var.getMeasuredWidth());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (cn.Y1(f, jz6.z(Math.round(((((xwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil) - Math.round(this.y0), ((l - ceil) - M3) - cn.M(8.0f)) / cn.V1(0.8666667f, 1.0f, this.h0))), TLObject.FLAG_31);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.m0 = cn.M(5.0f) + cn.M(10.0f) + Math.max(cn.M(Math.round(((((xwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.n0 = cn.M(4.0f) + cn.M(12.0f) + Math.max(cn.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_31);
        uh4 uh4Var2 = this.H;
        uh4Var2.measure(makeMeasureSpec3, 0);
        float M4 = uh4Var2.getVisibility() == 8 ? 0.0f : cn.M(6.0f) + uh4Var2.getMeasuredHeight();
        this.z0 = M4;
        float A = A(this.t0, M4);
        this.x0 = A;
        int i3 = this.n0;
        this.o0 = i3;
        this.n0 = Math.round(A) + i3;
        int i4 = TLObject.FLAG_30;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), 0);
        this.v0 = A(this.r0, r12.getMeasuredHeight());
        int E = k09.E(2.0f, cn.M(72.0f), 2);
        this.k0 = Math.max(cn.M(11.0f) + Math.round(this.v0) + this.m0, this.a0 ? cn.M(94.0f) : 0);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30);
        ci4 ci4Var = this.N;
        ci4Var.measure(makeMeasureSpec4, 0);
        this.G0 = this.b0 ? ci4Var.getMeasuredHeight() : 0;
        Layout layout = ci4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.G0 : layout.getLineBottom(9);
        this.H0 = lineBottom;
        boolean z = lineBottom < this.G0;
        float A2 = A(this.s0, Math.round(cn.Y1(this.i0, lineBottom, r13)));
        this.w0 = A2;
        int round = Math.round(A2);
        this.M.measure(View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.x.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.i0) * (cn.M(4.0f) + Math.max(cn.M(20.0f), r9.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.S;
        int size2 = arrayList.size();
        if (this.K0.length != size2) {
            this.K0 = new int[size2];
            this.L0 = new int[size2];
        }
        if (size2 == 0) {
            this.I0 = 0;
        } else if (size2 == 1) {
            float c = c((qh7) arrayList.get(0));
            float f2 = l;
            float min = Math.min(f2 / c, Math.min(cn.M(420.0f), 1.25f * f2));
            this.L0[0] = (int) Math.min(f2, c * min);
            this.I0 = (int) Math.max(min, cn.M(120.0f));
        } else {
            float f3 = l;
            this.I0 = (int) Math.min(cn.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float c2 = c((qh7) arrayList.get(i5));
                this.K0[i5] = i6;
                int[] iArr = this.L0;
                float f4 = this.I0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = hd9.v(4.0f, this.L0[i5], i6);
                i5++;
                i4 = TLObject.FLAG_30;
            }
        }
        int i7 = i4;
        this.O.measure(View.MeasureSpec.makeMeasureSpec(size, i7), View.MeasureSpec.makeMeasureSpec(this.I0, i7));
        int i8 = this.n0;
        boolean z2 = this.b0;
        int i9 = (z2 ? round + round2 : 0) + i8;
        if (this.I0 > 0) {
            int i10 = round + round2;
            if (z2) {
                i8 += i10;
                M = cn.M(8.0f);
            } else {
                M = cn.M(4.0f);
            }
            i9 = M + i8 + this.I0;
        }
        this.l0 = jz6.d(12.0f, i9, cn.M(xwa.S0 + 44));
        int M5 = cn.M(xwa.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            ph4[] ph4VarArr = this.e;
            if (i11 >= ph4VarArr.length) {
                break;
            }
            int i12 = this.e0;
            int M6 = i12 >= 3 ? E : i12 == 2 ? cn.M(48.0f) : cn.M(72.0f);
            int M7 = (this.e0 < 3 || i11 <= 0) ? cn.M(72.0f) : E;
            if (i11 < this.e0) {
                if (i11 < this.L0.length && f > 0.0f) {
                    M6 = Math.round(cn.Y1(f, M6, r8[i11]));
                    M7 = Math.round(cn.Y1(f, M7, this.I0));
                }
            }
            ph4VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M7, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.f) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.e0 == 2 ? cn.M(40.0f) : cn.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(cn.Y1(f, this.k0, this.l0)));
    }

    public final boolean p(int i) {
        if (this.h0 < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.Q;
        return i < arrayList.size() && ((yg0) arrayList.get(i)).getImageReceiver().B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    public final void q() {
        if (this.c0) {
            return;
        }
        ArrayList arrayList = this.S;
        if (arrayList.isEmpty()) {
            return;
        }
        ?? r2 = 1;
        this.c0 = true;
        if (this.M0.length != arrayList.size()) {
            this.M0 = new String[arrayList.size()];
        }
        boolean z = false;
        int i = 0;
        while (i < arrayList.size()) {
            String[] strArr = this.M0;
            Point point = cn.q;
            int min = (int) (Math.min(point.x, point.y) / cn.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            qh7 qh7Var = (qh7) arrayList.get(i);
            boolean h = h(qh7Var);
            ArrayList arrayList2 = this.Q;
            if (h) {
                yg0 yg0Var = (yg0) arrayList2.get(i);
                String str = this.M0[i];
                boolean z2 = this.h0 >= 1.0f ? r2 : z;
                TLRPC.Document I0 = qh7Var.I0();
                tz5 tz5Var = null;
                TLRPC.PhotoSize y = mk4.y(I0.thumbs, cn.b1(z), z, null, r2);
                TLRPC.PhotoSize y2 = mk4.y(I0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                imageReceiver.A0 = r2;
                imageReceiver.x0 = z2;
                imageReceiver.L(r2);
                tz5 b = tz5.b(I0);
                tz5 c = tz5.c(y, I0);
                if (y2 != null && y2 != y) {
                    tz5Var = tz5.c(y2, I0);
                }
                imageReceiver.X(b, "g", c, str, tz5Var, pl4.q(str, "_b"), qh7Var.I1, I0.size, null, qh7Var, 0);
                if (z2) {
                    imageReceiver.v0(false);
                }
            } else {
                y((yg0) arrayList2.get(i), qh7Var, cn.b1(z), false, this.M0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.e0 && i2 < arrayList.size(); i2++) {
            y(this.e[i2], (qh7) arrayList.get(i2), cn.b1(false), false, this.M0[i2], true);
        }
        this.S0 = this.h0 >= 1.0f;
        C();
    }

    public final void r(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(uo6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (uo6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(rh4 rh4Var) {
        this.T = rh4Var;
    }

    public void setMessage(qh7 qh7Var) {
        x(qh7Var, null);
    }

    @Override // c76
    public void setScrimHidden(boolean z) {
        if (this.U0 != z) {
            this.U0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v() {
        int i;
        rh4 rh4Var;
        boolean z;
        TLRPC.Message message = this.U.k;
        rh4 rh4Var2 = this.T;
        if (rh4Var2 != null) {
            j08 j08Var = (j08) rh4Var2;
            if (j08Var.q3 == 0) {
                i = j08Var.F3.t0.k(message);
                this.I = i;
                rh4Var = this.T;
                String str = null;
                if (rh4Var != null) {
                    qh7 qh7Var = this.U;
                    j08 j08Var2 = (j08) rh4Var;
                    if (j08Var2.q3 == 0) {
                        str = j08Var2.F3.t0.j(qh7Var.k);
                    }
                }
                this.J = str;
                z = (this.I == 2 || message.translatedText == null || TextUtils.isEmpty(message.message) || TextUtils.isEmpty(message.translatedText.text)) ? false : true;
                this.K = z;
                if (z && this.I == 2) {
                    this.I = 0;
                    return;
                }
            }
        }
        i = 0;
        this.I = i;
        rh4Var = this.T;
        String str2 = null;
        if (rh4Var != null) {
        }
        this.J = str2;
        if (this.I == 2) {
        }
        this.K = z;
        if (z) {
        }
    }

    public final void w() {
        int i = 0;
        while (true) {
            qh4[] qh4VarArr = this.F0;
            if (i >= qh4VarArr.length) {
                return;
            }
            qh4 qh4Var = qh4VarArr[i];
            if (qh4Var != null) {
                qh4Var.b.recycle();
            }
            qh4VarArr[i] = null;
            i++;
        }
    }

    public final void x(qh7 qh7Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        TextView[] textViewArr;
        ph4[] ph4VarArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        ArrayList arrayList4 = arrayList;
        a();
        this.U = qh7Var;
        TLRPC.Message message = qh7Var.k;
        long E0 = qh7.E0(message);
        int i3 = this.a;
        TLObject O0 = E0 < 0 ? cq7.w1(i3).O0(Long.valueOf(-E0)) : cq7.w1(i3).b2(Long.valueOf(E0));
        le0 le0Var = new le0((z6c) null);
        if (O0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) O0;
            le0Var.p(chat);
            str = chat.title;
            i = fh2.F(chat);
        } else if (O0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) O0;
            le0Var.q(user);
            str = lvc.r(user);
            i = lvc.f(user);
        } else {
            str = "";
            i = 0;
        }
        z6c z6cVar = this.b;
        if (i < 7) {
            e = d7c.u0(d7c.l8[i], z6cVar);
        } else {
            tp7 tp7Var = cq7.w1(i3).K3;
            sp7 d = tp7Var != null ? tp7Var.d(i) : null;
            e = d != null ? d.e(0, z6cVar) : d7c.u0(d7c.l8[0], z6cVar);
        }
        this.g0 = e;
        this.c.g(O0, le0Var);
        long c = im3.c(O0);
        TextView textView = this.n;
        pn pnVar = this.d;
        if (c != 0) {
            pnVar.j(c, false);
            pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
            textView.setCompoundDrawables(pnVar, null, null, null);
        } else {
            pnVar.g(null, false);
            textView.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = qh7Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = cn.z1(str, arrayList5, z6cVar)) == null) {
            charSequence = str;
        }
        textView.setText(s24.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? uo6.P(j) : uo6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView2 = this.r;
        textView2.setText(P);
        int i4 = message.views;
        String S = i4 > 0 ? uo6.S(null, i4) : null;
        TextView textView3 = this.s;
        textView3.setText(S);
        textView3.setVisibility(message.views > 0 ? 0 : 8);
        this.W = arrayList4;
        boolean z = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(qh7Var);
        }
        this.V = arrayList4;
        ArrayList arrayList6 = this.S;
        arrayList6.clear();
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList4.get(i5);
            i5++;
            qh7 qh7Var2 = (qh7) obj;
            if (o(qh7Var2)) {
                arrayList6.add(qh7Var2);
            }
        }
        i();
        v();
        f();
        g();
        this.e0 = 0;
        int i6 = 0;
        while (true) {
            textViewArr = this.f;
            if (i6 >= textViewArr.length) {
                break;
            }
            nh4 nh4Var = (nh4) textViewArr[i6];
            nh4Var.c(false, false);
            nh4Var.a = null;
            this.h[i6] = false;
            i6++;
        }
        int i7 = 0;
        while (true) {
            int size2 = arrayList4.size();
            ph4VarArr = this.e;
            if (i7 >= size2 || (i2 = this.e0) >= ph4VarArr.length) {
                break;
            }
            ph4 ph4Var = ph4VarArr[i2];
            ph4Var.setImageDrawable(null);
            if (y(ph4Var, (qh7) arrayList4.get(i7), cn.M(72.0f), true, "72_72", false)) {
                textViewArr[this.e0].setText(E((qh7) arrayList4.get(i7)));
                boolean z2 = qh7.X4(((qh7) arrayList4.get(i7)).k) && !h((qh7) arrayList4.get(i7));
                if (ph4Var.K != z2) {
                    ph4Var.K = z2;
                    ph4Var.invalidate();
                }
                this.e0++;
            }
            i7++;
        }
        this.a0 = this.e0 > 0;
        int i8 = 0;
        while (i8 < ph4VarArr.length) {
            ph4VarArr[i8].setVisibility(i8 < this.e0 ? 0 : 8);
            if (i8 >= this.e0) {
                ph4VarArr[i8].setImageDrawable(null);
            }
            i8++;
        }
        boolean z3 = this.e0 < 3;
        this.d0 = z3;
        b(z3);
        int i9 = 0;
        while (i9 < textViewArr.length) {
            TextView textView4 = textViewArr[i9];
            textView4.setVisibility((i9 >= this.e0 || TextUtils.isEmpty(textView4.getText())) ? 8 : 0);
            i9++;
        }
        this.c0 = false;
        this.O.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.Q;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.R;
            if (size3 >= size4) {
                break;
            }
            ph4 ph4Var2 = new ph4(getContext());
            ph4Var2.setRoundRadius(cn.M(10.0f));
            ph4Var2.getImageReceiver().n1 = (byte) 2;
            ph4Var2.getImageReceiver().k1 = new jh4(this);
            ph4Var2.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(ph4Var2);
            me meVar = this.P;
            meVar.addView(ph4Var2);
            nh4 nh4Var2 = new nh4(getContext());
            z(nh4Var2, 12, d7c.A6);
            nh4Var2.setTextColor(-1);
            nh4Var2.setGravity(17);
            nh4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(nh4Var2);
            meVar.addView(nh4Var2);
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            yg0 yg0Var = (yg0) arrayList2.get(i10);
            TextView textView5 = (TextView) arrayList3.get(i10);
            yg0Var.setImageDrawable(null);
            boolean z4 = i10 < arrayList6.size() ? z : false;
            yg0Var.setVisibility(z4 ? 0 : 8);
            String E = z4 ? E((qh7) arrayList6.get(i10)) : null;
            nh4 nh4Var3 = (nh4) textView5;
            nh4Var3.c(false, false);
            nh4Var3.a = null;
            textView5.setText(E);
            textView5.setVisibility(TextUtils.isEmpty(E) ? 8 : 0);
            boolean z5 = z4 && h((qh7) arrayList6.get(i10));
            ph4 ph4Var3 = (ph4) yg0Var;
            boolean z6 = z4 && qh7.X4(((qh7) arrayList6.get(i10)).k) && !z5;
            if (ph4Var3.K != z6) {
                ph4Var3.K = z6;
                ph4Var3.invalidate();
            }
            qh7 qh7Var3 = z5 ? (qh7) arrayList6.get(i10) : null;
            ph4Var3.L = i3;
            if (ph4Var3.M != qh7Var3) {
                ph4Var3.M = qh7Var3;
                if (qh7Var3 == null) {
                    tb2.e(ph4Var3);
                }
            }
            i10++;
            z = true;
        }
        cn.r(this.R0);
        setContentDescription(str + ", " + ((Object) textView2.getText()) + ", " + ((Object) this.w.getText()));
        rh4 rh4Var = this.T;
        if (rh4Var != null) {
            j08 j08Var = (j08) rh4Var;
            o08 o08Var = j08Var.F3;
            l08 l08Var = (l08) o08Var.Z.get(o08.I1(j08Var.q3, qh7Var));
            if (l08Var == null) {
                l08Var = o08Var.Y;
            }
            this.h0 = Math.max(0.0f, Math.min(1.0f, l08Var.a));
            j08 j08Var2 = (j08) this.T;
            l08 l08Var2 = (l08) j08Var2.F3.a0.get(o08.I1(j08Var2.q3, qh7Var));
            this.i0 = Math.max(0.0f, Math.min(1.0f, l08Var2 != null ? l08Var2.a : 0.0f));
        }
        if (this.h0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        f8c.X(textView, i2, this.b);
        textView.setIncludeFontPadding(false);
        textView.setElegantTextHeight(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            textView.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            textView.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        textView.setGravity(16);
    }
}
