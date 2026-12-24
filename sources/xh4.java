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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xh4 extends FrameLayout implements f76 {
    public static final /* synthetic */ int V0 = 0;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Rect E0;
    public final sh4[] F0;
    public int G0;
    public final wh4 H;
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
    public final ei4 N;
    public float N0;
    public final oh4 O;
    public final Paint O0;
    public final me P;
    public final TextPaint P0;
    public final ArrayList Q;
    public Drawable Q0;
    public final ArrayList R;
    public final kh4 R0;
    public final ArrayList S;
    public boolean S0;
    public th4 T;
    public boolean T0;
    public fi7 U;
    public boolean U0;
    public ArrayList V;
    public ArrayList W;
    public final int a;
    public boolean a0;
    public final h8c b;
    public boolean b0;
    public final yg0 c;
    public boolean c0;
    public final pn d;
    public boolean d0;
    public final rh4[] e;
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
    public final wh4 y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public xh4(int i, h8c h8cVar, Context context) {
        super(context);
        this.e = new rh4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.j0 = 1.0f;
        this.p0 = 1.0f;
        this.E0 = new Rect();
        this.F0 = new sh4[4];
        int i2 = 0;
        this.K0 = new int[0];
        this.L0 = new int[0];
        this.M0 = new String[0];
        final byte b = 1;
        this.O0 = new Paint(1);
        this.P0 = new TextPaint(1);
        this.R0 = new kh4(this, (byte) 0);
        this.a = i;
        this.b = h8cVar;
        setWillNotDraw(false);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(8.0f));
        addView(yg0Var);
        int i3 = l8c.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        j38.i(textView);
        textView.setTypeface(cn.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(cn.M(3.0f));
        addView(textView);
        pn pnVar = new pn(cn.M(16.0f), textView);
        this.d = pnVar;
        pnVar.setBounds(0, 0, cn.M(16.0f), cn.M(16.0f));
        int i4 = l8c.k9;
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
        mutate.setColorFilter(new PorterDuffColorFilter(l8c.u0(i4, h8cVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        wh4 wh4Var = new wh4(i4, h8cVar, context);
        this.y = wh4Var;
        wh4Var.setSingleLine(true);
        wh4Var.setEllipsize(truncateAt);
        addView(wh4Var);
        wh4 wh4Var2 = new wh4(l8c.s6, h8cVar, context);
        this.H = wh4Var2;
        wh4Var2.setMaxLines(2);
        wh4Var2.setEllipsize(truncateAt);
        int i5 = l8c.D6;
        wh4Var2.setLinkTextColor(l8c.u0(i5, h8cVar));
        addView(wh4Var2);
        bo boVar = new bo(context);
        boVar.setCacheType(26);
        z(boVar, 15, l8c.a9);
        this.w = boVar;
        j38.i(boVar);
        boVar.setMaxLines(3);
        boVar.setEllipsize(truncateAt);
        boVar.setGravity(8388659);
        addView(boVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.M = b6Var;
        final ei4 ei4Var = new ei4(context, h8cVar);
        this.N = ei4Var;
        ei4Var.setMonoCopier(new lh4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        ei4Var.setOnLinkPressListener(new uj6(this) { // from class: mh4
            public final /* synthetic */ xh4 b;

            {
                this.b = this;
            }

            @Override // uj6
            public final void a(ClickableSpan clickableSpan) {
                fi7 fi7Var;
                String url;
                byte b2 = objArr;
                xh4 xh4Var = this.b;
                switch (b2) {
                    case 0:
                        th4 th4Var = xh4Var.T;
                        if (th4Var != null && (fi7Var = xh4Var.U) != null) {
                            if (!((x08) th4Var).Y1(fi7Var, clickableSpan)) {
                                ((x08) xh4Var.T).u3.f(ei4Var, xh4Var.U, xh4Var.V, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(xh4Var.N);
                            break;
                        }
                        break;
                    default:
                        if (xh4Var.T != null && xh4Var.U != null) {
                            ei4 ei4Var2 = ei4Var;
                            ei4Var2.performHapticFeedback(0);
                            th4 th4Var2 = xh4Var.T;
                            fi7 fi7Var2 = xh4Var.U;
                            ArrayList arrayList = xh4Var.V;
                            x08 x08Var = (x08) th4Var2;
                            c18 c18Var = x08Var.F3;
                            z08 z08Var = (z08) c18Var.Z.get(c18.I1(x08Var.q3, fi7Var2));
                            if (!(z08Var != null ? z08Var.b() : c18Var.Y.b())) {
                                r18 r18Var = x08Var.u3;
                                c18 c18Var2 = r18Var.a;
                                if (clickableSpan != null && c18Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof otc)) {
                                        if (!(clickableSpan instanceof lx4)) {
                                            if (!(clickableSpan instanceof ltc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        r18Var.k(ei4Var2, fi7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        r18Var.l(ei4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((ltc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        r18Var.k(ei4Var2, fi7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        xv1 d = r18Var.d(ei4Var2, clickableSpan);
                                                                        TLObject f2 = r18Var.a().f2(substring);
                                                                        qp1 qp1Var = new qp1(r18Var, d, ei4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(c18Var2.getCurrentAccount());
                                                                        TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                                        tLMethod_account_checkUsername.username = substring;
                                                                        d.b = new zx2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new lq0((Object) r18Var, (Object) f2, (Object) qp1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 4)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                r18Var.i(ei4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            r18Var.m(ei4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        r18Var.l(ei4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            lx4 lx4Var = (lx4) clickableSpan;
                                            r18Var.j(ei4Var2, fi7Var2, arrayList, lx4Var, lx4Var.b);
                                            break;
                                        }
                                    } else if (!r18Var.c(fi7Var2, clickableSpan)) {
                                        r18Var.f(ei4Var2, fi7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ei4Var.setOnLinkLongPressListener(new uj6(this) { // from class: mh4
            public final /* synthetic */ xh4 b;

            {
                this.b = this;
            }

            @Override // uj6
            public final void a(ClickableSpan clickableSpan) {
                fi7 fi7Var;
                String url;
                byte b2 = b;
                xh4 xh4Var = this.b;
                switch (b2) {
                    case 0:
                        th4 th4Var = xh4Var.T;
                        if (th4Var != null && (fi7Var = xh4Var.U) != null) {
                            if (!((x08) th4Var).Y1(fi7Var, clickableSpan)) {
                                ((x08) xh4Var.T).u3.f(ei4Var, xh4Var.U, xh4Var.V, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(xh4Var.N);
                            break;
                        }
                        break;
                    default:
                        if (xh4Var.T != null && xh4Var.U != null) {
                            ei4 ei4Var2 = ei4Var;
                            ei4Var2.performHapticFeedback(0);
                            th4 th4Var2 = xh4Var.T;
                            fi7 fi7Var2 = xh4Var.U;
                            ArrayList arrayList = xh4Var.V;
                            x08 x08Var = (x08) th4Var2;
                            c18 c18Var = x08Var.F3;
                            z08 z08Var = (z08) c18Var.Z.get(c18.I1(x08Var.q3, fi7Var2));
                            if (!(z08Var != null ? z08Var.b() : c18Var.Y.b())) {
                                r18 r18Var = x08Var.u3;
                                c18 c18Var2 = r18Var.a;
                                if (clickableSpan != null && c18Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof otc)) {
                                        if (!(clickableSpan instanceof lx4)) {
                                            if (!(clickableSpan instanceof ltc)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        r18Var.k(ei4Var2, fi7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        r18Var.l(ei4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((ltc) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        r18Var.k(ei4Var2, fi7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        xv1 d = r18Var.d(ei4Var2, clickableSpan);
                                                                        TLObject f2 = r18Var.a().f2(substring);
                                                                        qp1 qp1Var = new qp1(r18Var, d, ei4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(c18Var2.getCurrentAccount());
                                                                        TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                                        tLMethod_account_checkUsername.username = substring;
                                                                        d.b = new zx2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new lq0((Object) r18Var, (Object) f2, (Object) qp1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 4)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                r18Var.i(ei4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            r18Var.m(ei4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        r18Var.l(ei4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            lx4 lx4Var = (lx4) clickableSpan;
                                            r18Var.j(ei4Var2, fi7Var2, arrayList, lx4Var, lx4Var.b);
                                            break;
                                        }
                                    } else if (!r18Var.c(fi7Var2, clickableSpan)) {
                                        r18Var.f(ei4Var2, fi7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ei4Var.setTextSize(1, yxa.S0);
        n9c.X(ei4Var, i3, h8cVar);
        ei4Var.setLinkTextColor(l8c.u0(i5, h8cVar));
        ei4Var.setIncludeFontPadding(false);
        ei4Var.setGravity(8388659);
        j38.i(ei4Var);
        b6Var.addView(ei4Var);
        addView(b6Var);
        int i6 = l8c.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(xo6.M0(2131744892, null));
        textView4.setSingleLine(true);
        addView(textView4);
        me meVar = new me((byte) 20, context, (Object) this);
        this.P = meVar;
        oh4 oh4Var = new oh4(context, (byte) 0);
        this.O = oh4Var;
        oh4Var.setHorizontalScrollBarEnabled(false);
        oh4Var.setLayoutDirection(0);
        oh4Var.addView(meVar, new FrameLayout.LayoutParams(-2, -1));
        oh4Var.setVisibility(4);
        oh4Var.setOnScrollChangeListener(new cx(this, b));
        addView(oh4Var);
        int i7 = 0;
        while (true) {
            rh4[] rh4VarArr = this.e;
            if (i7 >= rh4VarArr.length) {
                break;
            }
            rh4 rh4Var = new rh4(context);
            rh4VarArr[i7] = rh4Var;
            rh4Var.setRoundRadius(cn.M(8.0f));
            rh4Var.getImageReceiver().n1 = (byte) 1;
            addView(rh4Var);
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
            TextView ph4Var = new ph4(context);
            z(ph4Var, 12, l8c.A6);
            ph4Var.setTextColor(-1);
            ph4Var.setGravity(17);
            textViewArr[i2] = ph4Var;
            addView(ph4Var);
            i2++;
        }
    }

    public static String E(fi7 fi7Var) {
        TLRPC.Document I0 = fi7Var.I0();
        if (fi7.X4(fi7Var.k) && I0 != null) {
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
            spannableStringBuilder.setSpan(new uh4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        pr2 pr2Var = new pr2(R.drawable.msg_translate, 0);
        pr2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        pr2Var.s = f;
        if (i != 0) {
            pr2Var.y = i;
        }
        spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(fi7 fi7Var) {
        int i;
        int i2;
        TLRPC.Document I0 = fi7Var.I0();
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
            TLRPC.Photo s = s(fi7Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = s != null ? s.sizes : I0 != null ? I0.thumbs : null;
            TLRPC.PhotoSize y = arrayList2 != null ? ok4.y(arrayList2, cn.b1(false), false, null, false) : null;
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
        return cn.M(yxa.S0 + 44);
    }

    public static int n() {
        return xo6.a0 ? cn.M(14.0f) : l();
    }

    public static boolean o(fi7 fi7Var) {
        if (fi7Var.I1 != null) {
            return true;
        }
        if (s(fi7Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document I0 = fi7Var.I0();
        return (I0 == null || I0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo s(fi7 fi7Var) {
        TLRPC.WebPage webPage;
        TLRPC.Message message = fi7Var.k;
        if (message != null && message.rich_message != null) {
            return fi7.G1(message);
        }
        TLRPC.MessageMedia r1 = fi7.r1(message);
        TLRPC.Photo photo = r1 != null ? r1.photo : null;
        return (photo != null || r1 == null || (webPage = r1.webpage) == null) ? photo : webPage.photo;
    }

    public static int t() {
        return Math.max(11, yxa.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y(yg0 yg0Var, fi7 fi7Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        xz5 xz5Var;
        xz5 xz5Var2;
        boolean z3;
        String str2;
        String q;
        String str3;
        BitmapDrawable bitmapDrawable2 = fi7Var.I1;
        TLRPC.Photo s = s(fi7Var);
        TLRPC.Document I0 = fi7Var.I0();
        xz5 xz5Var3 = null;
        if (s != null) {
            TLRPC.PhotoSize y = ok4.y(s.sizes, i, z, null, true);
            xz5 i2 = y != null ? xz5.i(y, s) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = wz5.i(s.sizes);
            }
            TLRPC.PhotoSize y2 = (z2 || i > cn.M(72.0f)) ? ok4.y(s.sizes, cn.M(72.0f), true, null, true) : ok4.y(s.sizes, 40, false, null, false);
            if (y2 != null && y2 != y) {
                xz5Var3 = xz5.i(y2, s);
            }
            z3 = i > cn.M(72.0f) && y2 != null && y2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            xz5Var = i2;
        } else {
            if (I0 == null) {
                bitmapDrawable = bitmapDrawable2;
                xz5Var = null;
                xz5Var2 = null;
                z3 = false;
                if (xz5Var != null && bitmapDrawable == null && xz5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    q = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        yg0Var.a.Y(xz5Var, str2, xz5Var2, str3, bitmapDrawable, 0L, null, fi7Var, 1);
                        yg0Var.f();
                        return true;
                    }
                    str2 = str;
                    q = rl4.q(str2, "_b");
                }
                str3 = q;
                yg0Var.a.Y(xz5Var, str2, xz5Var2, str3, bitmapDrawable, 0L, null, fi7Var, 1);
                yg0Var.f();
                return true;
            }
            TLRPC.PhotoSize y3 = ok4.y(I0.thumbs, i, z, null, true);
            xz5 c = y3 != null ? xz5.c(y3, I0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = wz5.i(I0.thumbs);
            }
            TLRPC.PhotoSize y4 = (z2 || i > cn.M(72.0f)) ? ok4.y(I0.thumbs, cn.M(72.0f), true, null, true) : ok4.y(I0.thumbs, 40, false, null, false);
            if (y4 != null && y4 != y3) {
                xz5Var3 = xz5.c(y4, I0);
            }
            z3 = i > cn.M(72.0f) && y4 != null && y4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            xz5Var = c;
        }
        xz5Var2 = xz5Var3;
        if (xz5Var != null) {
        }
        if (!z2) {
        }
        str3 = q;
        yg0Var.a.Y(xz5Var, str2, xz5Var2, str3, bitmapDrawable, 0L, null, fi7Var, 1);
        yg0Var.f();
        return true;
    }

    public final float A(float f, float f2) {
        float f3 = this.p0;
        return f3 >= 1.0f ? f2 : cn.V1(f, f2, f3);
    }

    public final void B() {
        fi7 fi7Var;
        th4 th4Var = this.T;
        if (th4Var == null || (fi7Var = this.U) == null) {
            return;
        }
        x08 x08Var = (x08) th4Var;
        c18 c18Var = x08Var.F3;
        z08 z08Var = (z08) c18Var.Z.get(c18.I1(x08Var.q3, fi7Var));
        if (z08Var == null) {
            z08Var = c18Var.Y;
        }
        float f = z08Var.a;
        x08 x08Var2 = (x08) this.T;
        z08 z08Var2 = (z08) x08Var2.F3.a0.get(c18.I1(x08Var2.q3, this.U));
        float f2 = z08Var2 != null ? z08Var2.a : 0.0f;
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
                if (fi7.X4(((fi7) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((yg0) arrayList2.get(i)).getImageReceiver();
                    imageReceiver.x0 = z;
                    if (z) {
                        imageReceiver.v0(false);
                    } else {
                        imageReceiver.w0();
                        vb2.e((View) arrayList2.get(i));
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
        kh4 kh4Var = this.R0;
        cn.r(kh4Var);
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
                if (fi7.X4(((fi7) arrayList.get(i2)).k)) {
                    ho l = ((yg0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((ph4) this.R.get(i2)).d(cn.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                cn.h3(kh4Var, 250L);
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
            wh4 wh4Var = this.H;
            wh4 wh4Var2 = this.y;
            if (z4) {
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.u0 = this.y0;
                this.C0 = A(this.C0, this.B0);
                w();
                sh4[] sh4VarArr = this.F0;
                if (z3) {
                    sh4VarArr[0] = sh4.a(this.w);
                    sh4 a = sh4.a(this.M);
                    sh4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                sh4VarArr[2] = sh4.a(wh4Var2);
                sh4VarArr[3] = sh4.a(wh4Var);
            }
            boolean z5 = wh4Var.getVisibility() == 0;
            boolean z6 = wh4Var2.getVisibility() == 0;
            if (z3) {
                f();
            }
            g();
            this.A0 = z4 && !z5 && wh4Var.getVisibility() == 0;
            this.D0 = z4 && !z6 && wh4Var2.getVisibility() == 0;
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
            ofFloat.addUpdateListener(new nh4(this, r1));
            this.q0.addListener(new zi2((Object) this, (byte) 25));
            r1 = (this.A0 || this.D0) ? (byte) 1 : (byte) 0;
            this.q0.setDuration(r1 != 0 ? 380L : 320L);
            this.q0.setInterpolator(r1 != 0 ? m93.f : m93.h);
            this.q0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.J0;
        int i2 = yxa.S0;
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
        this.N.setTextSize(1, yxa.S0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.H.setTextSize(1, yxa.S0 - 1);
    }

    public final void b(boolean z) {
        int M = cn.M(8.0f);
        rh4[] rh4VarArr = this.e;
        if (!z) {
            rh4VarArr[0].getImageReceiver().q0(M, 0, 0, M);
            rh4VarArr[1].getImageReceiver().q0(0, M, 0, 0);
            rh4VarArr[2].getImageReceiver().q0(0, 0, M, 0);
        } else {
            for (rh4 rh4Var : rh4VarArr) {
                rh4Var.setRoundRadius(M);
            }
        }
    }

    @Override // f76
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
        boolean z = xo6.a0;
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
        int i = l8c.xi;
        h8c h8cVar = this.b;
        int u0 = l8c.u0(i, h8cVar);
        Paint paint = this.O0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.Q0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.Q0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = xo6.M0(2131747874, null);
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
        paint.setColor(l8c.u0(l8c.X5, h8cVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override // f76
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
        h8c h8cVar;
        float f;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        CharSequence charSequence3;
        ?? r6;
        boolean isEmpty;
        ei4 ei4Var;
        CharSequence m;
        CharSequence F;
        CharSequence z1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        Object[] objArr;
        int i10;
        boolean o;
        fi7 fi7Var = this.U;
        TLRPC.Message message = fi7Var.k;
        long E0 = fi7.E0(message);
        ArrayList arrayList4 = fi7Var.b2;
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
        if (!z3 || message.media == null || fi7Var.R3()) {
            i = -1;
        } else {
            ArrayList arrayList6 = this.W;
            TLRPC.MessageMedia messageMedia = fi7Var.k.media;
            i = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? l8c.i9 : (fi7Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList6 != null && arrayList6.size() > 1)) ? l8c.j9 : l8c.i9;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList7 = this.W;
            if (arrayList7 == null || arrayList7.size() <= 1) {
                charSequence = fi7Var.D == 14 ? y50.j("🎧 \u2068", fi7Var.A1(true), " - ", fi7Var.C1(true), "\u2069") : fi7Var.v;
            } else {
                int size = arrayList7.size();
                boolean z4 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList7.get(i11);
                    i11++;
                    fi7 fi7Var2 = (fi7) obj;
                    z4 |= fi7.X4(fi7Var2.k) || fi7Var2.s4();
                }
                charSequence = xo6.G(arrayList7.size(), z4 ? "Media" : "Photos", new Object[0]);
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
            fi7.O5(spannableStringBuilder2, arrayList5, boVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z3 && fi7Var.z != null) {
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
                    if (o((fi7) obj2)) {
                        o = true;
                        break;
                    }
                }
            } else {
                o = o(fi7Var);
            }
            if (!o) {
                i2 = 0;
                spannableStringBuilder2.insert(0, (CharSequence) (fi7.X4(fi7Var.k) ? "📹 " : fi7.d5(fi7Var.k) ? "🎤 " : fi7Var.U3() ? "🎧 " : fi7.d4(fi7Var.k) ? "🖼 " : "📎 "));
                r24[] r24VarArr = (r24[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), r24.class);
                length = r24VarArr.length;
                for (i3 = i2; i3 < length; i3++) {
                    spannableStringBuilder2.removeSpan(r24VarArr[i3]);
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
                    fi7.b(spannableStringBuilder, arrayList5, false, true, false, false, 0);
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
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof ktc) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof zo2) || (obj3 instanceof vo2) || (obj3 instanceof kj9) || (obj3 instanceof ParagraphStyle)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof etc) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof d7c) {
                            c7c c7cVar = ((d7c) obj3).b;
                            arrayList3 = arrayList5;
                            if (c7cVar.b() == cn.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                i10 = length2;
                                c7c c7cVar2 = new c7c(c7cVar);
                                c7cVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (c7cVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new d7c(c7cVar2, 0), spanStart, spanEnd, spanFlags);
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
                h8c h8cVar2 = this.b;
                i8 = i5;
                if (i8 < 0) {
                    i9 = 0;
                    spannableStringBuilder.setSpan(new fx4(i8, h8cVar2), 0, spannableStringBuilder.length(), 33);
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
                    charSequence2 = cn.z1(spannableStringBuilder, arrayList4, h8cVar2);
                }
                charSequence2 = spannableStringBuilder;
                boVar.setText(F(t() != 15 ? Math.max(cn.M(1.0f), (int) (cn.M(19.0f) - boVar.getPaint().getFontSpacing())) : cn.M(1.0f), boVar.getPaint(), u24.m(charSequence2, boVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.j0 = 1.0f;
                if (TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                    r6 = 0;
                    h8cVar = h8cVar2;
                    arrayList2 = arrayList9;
                    fi7.b(spannableStringBuilder3, arrayList2, false, true, false, false, 0);
                    charSequence3 = spannableStringBuilder3;
                    f = 1.0f;
                } else {
                    h8cVar = h8cVar2;
                    f = 1.0f;
                    Object obj4 = null;
                    arrayList2 = arrayList9;
                    if (!z || this.S.isEmpty()) {
                        charSequence3 = fi7Var.v;
                        r6 = obj4;
                        if (i8 >= 0) {
                            r6 = obj4;
                            if (!TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder4.setSpan(new fx4(i8, h8cVar), 0, spannableStringBuilder4.length(), 33);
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
                if (!isEmpty && arrayList4 != null && !arrayList4.isEmpty() && (z1 = cn.z1(charSequence3, arrayList4, h8cVar)) != null) {
                    charSequence3 = z1;
                }
                boolean z5 = this.b0;
                ei4Var = this.N;
                m = !z5 ? u24.m(charSequence3, ei4Var.getPaint().getFontMetricsInt(), false, r6, 0) : r6;
                if (this.b0 && !TextUtils.isEmpty(str) && arrayList2 != null && !arrayList2.isEmpty() && m.length() == str.length()) {
                    m = fi7.O5(m, arrayList2, ei4Var.getPaint().getFontMetricsInt(), false);
                }
                ei4Var.setAccentColor(this.g0);
                F = !this.b0 ? F(cn.M(f), ei4Var.getPaint(), new SpannableStringBuilder(m)) : r6;
                boolean z6 = (!message.noforwards || pq7.v1(this.a).H2(E0)) ? z2 : false;
                ei4Var.W = false;
                ei4Var.a0 = false;
                ei4Var.e0 = 0;
                if (F != null) {
                    ei4Var.d0 = r6;
                    ei4Var.setText((CharSequence) r6);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = F instanceof SpannableStringBuilder ? (SpannableStringBuilder) F : new SpannableStringBuilder(F);
                    for (zo2 zo2Var : (zo2[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), zo2.class)) {
                        int spanStart2 = spannableStringBuilder5.getSpanStart(zo2Var);
                        int spanEnd2 = spannableStringBuilder5.getSpanEnd(zo2Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            spannableStringBuilder5.setSpan(new ai4(zo2Var, spanStart2 == 0 ? z2 : false, (spanEnd2 >= spannableStringBuilder5.length() || spanEnd2 + 1 >= spannableStringBuilder5.length()) ? z2 : false, z6, ei4Var.getPaint()), spanStart2, spanEnd2, 33);
                        }
                    }
                    for (lj9 lj9Var : (lj9[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), lj9.class)) {
                        int spanStart3 = spannableStringBuilder5.getSpanStart(lj9Var);
                        int spanEnd3 = spannableStringBuilder5.getSpanEnd(lj9Var);
                        if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                            lj9Var.b = false;
                            spannableStringBuilder5.setSpan(new di4(cn.M(yxa.S0 - 2)), spanStart3, spanEnd3, 33);
                        }
                    }
                    ei4Var.d0 = spannableStringBuilder5;
                    ei4Var.e(spannableStringBuilder5);
                    ei4Var.requestLayout();
                }
                ei4Var.setAlpha(f);
            }
        }
        i2 = 0;
        r24[] r24VarArr2 = (r24[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), r24.class);
        length = r24VarArr2.length;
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
        h8c h8cVar22 = this.b;
        i8 = i5;
        if (i8 < 0) {
        }
        if (arrayList4 != null) {
        }
        z2 = true;
        charSequence2 = spannableStringBuilder;
        boVar.setText(F(t() != 15 ? Math.max(cn.M(1.0f), (int) (cn.M(19.0f) - boVar.getPaint().getFontSpacing())) : cn.M(1.0f), boVar.getPaint(), u24.m(charSequence2, boVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.j0 = 1.0f;
        if (TextUtils.isEmpty(str)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.b0 = !isEmpty;
        if (!isEmpty) {
            charSequence3 = z1;
        }
        boolean z52 = this.b0;
        ei4Var = this.N;
        if (!z52) {
        }
        if (this.b0) {
            m = fi7.O5(m, arrayList2, ei4Var.getPaint().getFontMetricsInt(), false);
        }
        ei4Var.setAccentColor(this.g0);
        if (!this.b0) {
        }
        if (message.noforwards) {
        }
        ei4Var.W = false;
        ei4Var.a0 = false;
        ei4Var.e0 = 0;
        if (F != null) {
        }
        ei4Var.setAlpha(f);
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
        wh4 wh4Var;
        SpannableStringBuilder G;
        String G0;
        int i2 = this.I;
        String str = this.J;
        String B0 = (str == null || "?".equals(str) || (G0 = voc.G0(str, null, null)) == null) ? null : voc.B0(G0);
        String M0 = i2 == 1 ? xo6.M0(2131747817, null) : i2 == 2 ? B0 != null ? B0 : "" : null;
        boolean z2 = i2 == 1;
        wh4 wh4Var2 = this.y;
        if (wh4Var2.R != z2) {
            wh4Var2.R = z2;
            wh4Var2.invalidate();
        }
        wh4Var2.setText(M0 == null ? null : G(M0, wh4Var2.getPaint(), cn.M(1.0f), 0));
        this.B0 = i2 != 2 ? 0.0f : 1.0f;
        wh4Var2.setVisibility(M0 == null ? 8 : 0);
        if (i2 == 1) {
            charSequence = xo6.M0(2131747818, null);
        } else {
            if (i2 == 2 || i2 == 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i2 == 2) {
                    String str2 = this.J;
                    if (B0 == null) {
                        a0 = xo6.M0(2131747821, null);
                    } else {
                        boolean[] zArr = new boolean[1];
                        String G02 = voc.G0(str2, null, zArr);
                        a0 = (!zArr[0] || G02 == null) ? xo6.a0(null, null, 2131747819, B0) : xo6.a0(null, null, 2131747820, G02);
                    }
                    spannableStringBuilder.append((CharSequence) a0);
                    spannableStringBuilder.append((CharSequence) " ");
                }
                String M02 = xo6.M0(i2 == 2 ? 2131744887 : 2131747836, null);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) M02);
                int u0 = i2 == 3 ? l8c.u0(l8c.D6, this.b) : 0;
                spannableStringBuilder.setSpan(new a61(this, (byte) 5), length, spannableStringBuilder.length(), 33);
                i = u0;
                charSequence = spannableStringBuilder;
                z = i2 == 1;
                wh4Var = this.H;
                if (wh4Var.R != z) {
                    wh4Var.R = z;
                    wh4Var.invalidate();
                }
                G = charSequence != null ? G(charSequence, wh4Var.getPaint(), 0.0f, i) : null;
                if (i != 0 && j19.B(G)) {
                    for (ClickableSpan clickableSpan : (ClickableSpan[]) G.getSpans(0, G.length(), ClickableSpan.class)) {
                        G.setSpan(clickableSpan, 0, G.getSpanEnd(clickableSpan), 33);
                    }
                }
                if (!TextUtils.equals(wh4Var.getText(), G != null ? G : "")) {
                    wh4Var.b.e(false);
                }
                wh4Var.setText(G);
                wh4Var.setVisibility(charSequence == null ? 8 : 0);
            }
            charSequence = null;
        }
        i = 0;
        if (i2 == 1) {
        }
        wh4Var = this.H;
        if (wh4Var.R != z) {
        }
        if (charSequence != null) {
        }
        if (i != 0) {
            while (r5 < r4) {
            }
        }
        if (!TextUtils.equals(wh4Var.getText(), G != null ? G : "")) {
        }
        wh4Var.setText(G);
        wh4Var.setVisibility(charSequence == null ? 8 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<fi7> getMedia() {
        return this.S;
    }

    public fi7 getMessage() {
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

    public final boolean h(fi7 fi7Var) {
        if (!fi7.X4(fi7Var.k) || fi7Var.s4()) {
            return false;
        }
        boolean z = yxa.a;
        if (!ol6.e(1024) || fi7Var.J3() || fi7Var.C2()) {
            return false;
        }
        if (fi7Var.z0 || fi7Var.y0) {
            return true;
        }
        return fi7Var.B() && ix3.q(this.a).d(fi7Var);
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
        if (xo6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, l8c.h0);
        } else {
            canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, l8c.h0);
        }
    }

    public final void k(Canvas canvas) {
        if (this.p0 < 1.0f) {
            for (sh4 sh4Var : this.F0) {
                if (sh4Var != null) {
                    Paint paint = sh4Var.d;
                    Bitmap bitmap = sh4Var.b;
                    View view = sh4Var.a;
                    if (sh4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, sh4Var.e) * 255.0f));
                        if (sh4Var.c) {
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
        wh4 wh4Var;
        float f3;
        float A;
        sh4 sh4Var;
        sh4 sh4Var2;
        int i5;
        sh4 sh4Var3;
        sh4 sh4Var4;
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
        float y;
        boolean z5;
        int measuredWidth = getMeasuredWidth();
        float f6 = this.h0;
        boolean z6 = xo6.a0;
        int round = Math.round(((((yxa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i11 = yxa.S0 + 20;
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
        textView.setTextColor(or2.f(f6, l8c.u0(l8c.A6, this.b), this.g0));
        float Y1 = cn.Y1(f6, M7, l);
        r(textView, Y1, V1 - ((textView.getMeasuredHeight() * V12) / 2.0f), V12);
        float m = m(2);
        if (this.D0) {
            float f9 = this.p0;
            if (f9 < 1.0f) {
                f2 = cn.V1(0.6f, 1.0f, f9);
                f = u(this.p0, 0.0f, 0.6f);
                wh4Var = this.y;
                int measuredHeight4 = wh4Var.getMeasuredHeight();
                int measuredWidth3 = wh4Var.getMeasuredWidth();
                r(wh4Var, Y1 + measuredWidth2 + cn.M(6.0f), V1 - ((measuredHeight4 * f2) / 2.0f), f2);
                if (this.p0 >= 1.0f) {
                    f3 = V1;
                    int ceil = (int) Math.ceil(Math.max(0.0f, this.y0 - cn.M(6.0f)) / f2);
                    boolean z7 = xo6.a0;
                    Rect rect = this.E0;
                    if (z7) {
                        rect.set(measuredWidth3 - ceil, 0, measuredWidth3, measuredHeight4);
                    } else {
                        rect.set(0, 0, ceil, measuredHeight4);
                    }
                    wh4Var.setClipBounds(rect);
                } else {
                    f3 = V1;
                    if (wh4Var.getClipBounds() != null) {
                        wh4Var.setClipBounds(null);
                    }
                }
                float u = 1.0f - u(f6, 0.0f, 0.5f);
                wh4Var.setAlpha(f * u);
                A = A(this.C0, this.B0);
                if (wh4Var.W != A) {
                    wh4Var.W = A;
                    wh4Var.e();
                }
                sh4[] sh4VarArr = this.F0;
                sh4Var = sh4VarArr[2];
                if (sh4Var != null) {
                    sh4Var.e = (1.0f - this.p0) * u;
                }
                float V13 = cn.V1(M7 + measuredWidth2 + cn.M(6.0f) + this.y0, (measuredWidth - cn.M(14.0f)) - view.getMeasuredWidth(), f6);
                float measuredHeight5 = f3 - (view.getMeasuredHeight() / 2.0f);
                r(view, V13, measuredHeight5, 1.0f);
                float V14 = cn.V1(0.7f, 1.0f, f6);
                r(view2, (V13 - cn.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight5, 1.0f);
                view2.setPivotX(!xo6.a0 ? 0.0f : view2.getMeasuredWidth());
                view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
                view2.setScaleX(V14);
                view2.setScaleY(V14);
                view2.setAlpha(f6);
                float Y12 = cn.Y1(f6, cn.M(14.0f), l);
                float Y13 = cn.Y1(f6, this.m0, this.n0);
                float u2 = u(f6, 0.0f, 0.6f);
                float u3 = u(f6, 0.3f, 1.0f);
                float V15 = cn.V1(1.0f, yxa.S0 / t(), f6);
                View view3 = this.w;
                r(view3, Y12, Y13, V15);
                view3.setVisibility(u2 >= 1.0f ? 0 : 4);
                float f10 = 1.0f - u2;
                view3.setAlpha(m(0) * this.j0 * f10);
                sh4Var2 = sh4VarArr[0];
                if (sh4Var2 != null) {
                    sh4Var2.e = (1.0f - this.p0) * this.j0 * f10;
                }
                float V16 = cn.V1(t() / yxa.S0, 1.0f, f6);
                float Y14 = cn.Y1(f6, this.m0, this.o0);
                i5 = 3;
                float m2 = m(3);
                if (this.A0) {
                    float f11 = this.p0;
                    if (f11 < 1.0f) {
                        Y14 = dg9.d(this.z0, this.x0, V16, Y14);
                        m2 = u(f11, 0.2f, 1.0f);
                    }
                }
                View view4 = this.H;
                r(view4, Y12, Y14, V16);
                view4.setAlpha(m2 * u3);
                sh4Var3 = sh4VarArr[3];
                if (sh4Var3 != null) {
                    sh4Var3.e = (1.0f - this.p0) * u3;
                }
                View view5 = this.M;
                r(view5, Y12, Y13, V16);
                ei4 ei4Var = this.N;
                ei4Var.layout(0, 0, ei4Var.getMeasuredWidth(), ei4Var.getMeasuredHeight());
                view5.setAlpha(m(1) * u3);
                sh4Var4 = sh4VarArr[1];
                if (sh4Var4 != null) {
                    sh4Var4.e = (1.0f - this.p0) * u3;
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
                oh4 oh4Var = this.O;
                oh4Var.layout(0, i13, measuredWidth, oh4Var.getMeasuredHeight() + i13);
                z3 = f6 <= 0.0f && !this.S.isEmpty();
                oh4Var.setVisibility(z3 ? 0 : 4);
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
                    ph4 ph4Var = (ph4) arrayList2.get(i6);
                    float f13 = f5;
                    boolean z9 = i6 < this.e0 && p(i6);
                    float f14 = f4;
                    if (i6 < this.e0 && i6 < textViewArr.length) {
                        boolean[] zArr = this.h;
                        if (z9 != zArr[i6]) {
                            zArr[i6] = z9;
                            if (z9) {
                                z5 = false;
                                if (ph4Var.b) {
                                    ph4Var.c(false, false);
                                    ph4Var.c(true, true);
                                }
                            } else {
                                ((ph4) textViewArr[i6]).a(ph4Var);
                                z5 = false;
                                ((ph4) textViewArr[i6]).c(false, true);
                                ph4Var.c(false, false);
                            }
                            if (!this.S0 && i6 >= this.e0) {
                                ph4Var.c(z5, true);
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
                        ph4Var.c(z5, true);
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
                rh4[] rh4VarArr = this.e;
                if (f6 > 0.0f) {
                    for (int i14 = 0; i14 < this.e0; i14++) {
                        rh4VarArr[i14].setRoundRadius(Math.round(cn.Y1(f6, cn.M(f15), cn.M(10.0f))));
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
                int E = j19.E(2.0f, cn.M(72.0f), i7);
                i8 = 0;
                while (true) {
                    i9 = this.e0;
                    if (i8 < i9) {
                        break;
                    }
                    float f17 = M9;
                    if (i9 >= i5) {
                        y = i8 == 0 ? M2 : (M2 + M10) - E;
                        if (i8 == 2) {
                            f17 = (M9 + M10) - E;
                        }
                    } else {
                        y = dg9.y(52.0f, i8, M2);
                    }
                    if (f6 > 0.0f && i8 < this.K0.length) {
                        y = cn.V1(y, (n() + this.K0[i8]) - oh4Var.getScrollX(), f6);
                        f17 = cn.V1(f17, i13, f6);
                    }
                    rh4 rh4Var = rh4VarArr[i8];
                    int round2 = Math.round(y);
                    int round3 = Math.round(f17);
                    int i15 = M2;
                    rh4Var.layout(round2, round3, rh4Var.getMeasuredWidth() + round2, rh4Var.getMeasuredHeight() + round3);
                    rh4Var.setAlpha(p(i8) ? 0.0f : 1.0f);
                    float u4 = u(f6, 0.2f, 1.0f);
                    if (rh4Var.N != u4) {
                        rh4Var.N = u4;
                        if (rh4Var.K) {
                            rh4Var.invalidate();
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
                    rh4 rh4Var2 = rh4VarArr[i10];
                    int round4 = Math.round(rh4Var2.getRight() - Y15);
                    int round5 = Math.round(rh4Var2.getBottom() - Y15);
                    textView2.layout(round4 - textView2.getMeasuredWidth(), round5 - cn.M(16.0f), round4, round5);
                    textView2.setAlpha((i10 >= this.e0 || p(i10)) ? 0.0f : this.e0 <= 2 ? 1.0f : u(f6, 0.4f, 1.0f));
                    i10++;
                }
            }
        }
        f = m;
        f2 = 1.0f;
        wh4Var = this.y;
        int measuredHeight42 = wh4Var.getMeasuredHeight();
        int measuredWidth32 = wh4Var.getMeasuredWidth();
        r(wh4Var, Y1 + measuredWidth2 + cn.M(6.0f), V1 - ((measuredHeight42 * f2) / 2.0f), f2);
        if (this.p0 >= 1.0f) {
        }
        float u5 = 1.0f - u(f6, 0.0f, 0.5f);
        wh4Var.setAlpha(f * u5);
        A = A(this.C0, this.B0);
        if (wh4Var.W != A) {
        }
        sh4[] sh4VarArr2 = this.F0;
        sh4Var = sh4VarArr2[2];
        if (sh4Var != null) {
        }
        float V132 = cn.V1(M7 + measuredWidth2 + cn.M(6.0f) + this.y0, (measuredWidth - cn.M(14.0f)) - view.getMeasuredWidth(), f6);
        float measuredHeight52 = f3 - (view.getMeasuredHeight() / 2.0f);
        r(view, V132, measuredHeight52, 1.0f);
        float V142 = cn.V1(0.7f, 1.0f, f6);
        r(view2, (V132 - cn.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight52, 1.0f);
        view2.setPivotX(!xo6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(V142);
        view2.setScaleY(V142);
        view2.setAlpha(f6);
        float Y122 = cn.Y1(f6, cn.M(14.0f), l);
        float Y132 = cn.Y1(f6, this.m0, this.n0);
        float u22 = u(f6, 0.0f, 0.6f);
        float u32 = u(f6, 0.3f, 1.0f);
        float V152 = cn.V1(1.0f, yxa.S0 / t(), f6);
        View view32 = this.w;
        r(view32, Y122, Y132, V152);
        view32.setVisibility(u22 >= 1.0f ? 0 : 4);
        float f102 = 1.0f - u22;
        view32.setAlpha(m(0) * this.j0 * f102);
        sh4Var2 = sh4VarArr2[0];
        if (sh4Var2 != null) {
        }
        float V162 = cn.V1(t() / yxa.S0, 1.0f, f6);
        float Y142 = cn.Y1(f6, this.m0, this.o0);
        i5 = 3;
        float m22 = m(3);
        if (this.A0) {
        }
        View view42 = this.H;
        r(view42, Y122, Y142, V162);
        view42.setAlpha(m22 * u32);
        sh4Var3 = sh4VarArr2[3];
        if (sh4Var3 != null) {
        }
        View view52 = this.M;
        r(view52, Y122, Y132, V162);
        ei4 ei4Var2 = this.N;
        ei4Var2.layout(0, 0, ei4Var2.getMeasuredWidth(), ei4Var2.getMeasuredHeight());
        view52.setAlpha(m(1) * u32);
        sh4Var4 = sh4VarArr2[1];
        if (sh4Var4 != null) {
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
        oh4 oh4Var2 = this.O;
        oh4Var2.layout(0, i132, measuredWidth, oh4Var2.getMeasuredHeight() + i132);
        if (f6 <= 0.0f) {
        }
        oh4Var2.setVisibility(z3 ? 0 : 4);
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
        rh4[] rh4VarArr2 = this.e;
        if (f6 > 0.0f) {
        }
        if (z6) {
        }
        int M92 = cn.M(10.0f);
        int M102 = cn.M(72.0f);
        int E2 = j19.E(2.0f, cn.M(72.0f), i7);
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
        int ceil = (int) Math.ceil(j19.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int M3 = textView2.getVisibility() == 8 ? 0 : cn.M(10.0f) + textView2.getMeasuredWidth();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(140.0f), TLObject.FLAG_31);
        wh4 wh4Var = this.y;
        wh4Var.measure(makeMeasureSpec, 0);
        this.y0 = A(this.u0, wh4Var.getVisibility() == 8 ? 0.0f : cn.M(6.0f) + wh4Var.getMeasuredWidth());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (cn.Y1(f, yz6.y(Math.round(((((yxa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil) - Math.round(this.y0), ((l - ceil) - M3) - cn.M(8.0f)) / cn.V1(0.8666667f, 1.0f, this.h0))), TLObject.FLAG_31);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.m0 = cn.M(5.0f) + cn.M(10.0f) + Math.max(cn.M(Math.round(((((yxa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.n0 = cn.M(4.0f) + cn.M(12.0f) + Math.max(cn.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_31);
        wh4 wh4Var2 = this.H;
        wh4Var2.measure(makeMeasureSpec3, 0);
        float M4 = wh4Var2.getVisibility() == 8 ? 0.0f : cn.M(6.0f) + wh4Var2.getMeasuredHeight();
        this.z0 = M4;
        float A = A(this.t0, M4);
        this.x0 = A;
        int i3 = this.n0;
        this.o0 = i3;
        this.n0 = Math.round(A) + i3;
        int i4 = TLObject.FLAG_30;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), 0);
        this.v0 = A(this.r0, r12.getMeasuredHeight());
        int E = j19.E(2.0f, cn.M(72.0f), 2);
        this.k0 = Math.max(cn.M(11.0f) + Math.round(this.v0) + this.m0, this.a0 ? cn.M(94.0f) : 0);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30);
        ei4 ei4Var = this.N;
        ei4Var.measure(makeMeasureSpec4, 0);
        this.G0 = this.b0 ? ei4Var.getMeasuredHeight() : 0;
        Layout layout = ei4Var.getLayout();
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
            float c = c((fi7) arrayList.get(0));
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
                float c2 = c((fi7) arrayList.get(i5));
                this.K0[i5] = i6;
                int[] iArr = this.L0;
                float f4 = this.I0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = dg9.w(4.0f, this.L0[i5], i6);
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
        this.l0 = yz6.c(12.0f, i9, cn.M(yxa.S0 + 44));
        int M5 = cn.M(yxa.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            rh4[] rh4VarArr = this.e;
            if (i11 >= rh4VarArr.length) {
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
            rh4VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M7, TLObject.FLAG_30));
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
            fi7 fi7Var = (fi7) arrayList.get(i);
            boolean h = h(fi7Var);
            ArrayList arrayList2 = this.Q;
            if (h) {
                yg0 yg0Var = (yg0) arrayList2.get(i);
                String str = this.M0[i];
                boolean z2 = this.h0 >= 1.0f ? r2 : z;
                TLRPC.Document I0 = fi7Var.I0();
                xz5 xz5Var = null;
                TLRPC.PhotoSize y = ok4.y(I0.thumbs, cn.b1(z), z, null, r2);
                TLRPC.PhotoSize y2 = ok4.y(I0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                imageReceiver.A0 = r2;
                imageReceiver.x0 = z2;
                imageReceiver.L(r2);
                xz5 b = xz5.b(I0);
                xz5 c = xz5.c(y, I0);
                if (y2 != null && y2 != y) {
                    xz5Var = xz5.c(y2, I0);
                }
                imageReceiver.X(b, "g", c, str, xz5Var, rl4.q(str, "_b"), fi7Var.I1, I0.size, null, fi7Var, 0);
                if (z2) {
                    imageReceiver.v0(false);
                }
            } else {
                y((yg0) arrayList2.get(i), fi7Var, cn.b1(z), false, this.M0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.e0 && i2 < arrayList.size(); i2++) {
            y(this.e[i2], (fi7) arrayList.get(i2), cn.b1(false), false, this.M0[i2], true);
        }
        this.S0 = this.h0 >= 1.0f;
        C();
    }

    public final void r(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(xo6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (xo6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(th4 th4Var) {
        this.T = th4Var;
    }

    public void setMessage(fi7 fi7Var) {
        x(fi7Var, null);
    }

    @Override // f76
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
        th4 th4Var;
        boolean z;
        TLRPC.Message message = this.U.k;
        th4 th4Var2 = this.T;
        if (th4Var2 != null) {
            x08 x08Var = (x08) th4Var2;
            if (x08Var.q3 == 0) {
                i = x08Var.F3.t0.k(message);
                this.I = i;
                th4Var = this.T;
                String str = null;
                if (th4Var != null) {
                    fi7 fi7Var = this.U;
                    x08 x08Var2 = (x08) th4Var;
                    if (x08Var2.q3 == 0) {
                        str = x08Var2.F3.t0.j(fi7Var.k);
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
        th4Var = this.T;
        String str2 = null;
        if (th4Var != null) {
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
            sh4[] sh4VarArr = this.F0;
            if (i >= sh4VarArr.length) {
                return;
            }
            sh4 sh4Var = sh4VarArr[i];
            if (sh4Var != null) {
                sh4Var.b.recycle();
            }
            sh4VarArr[i] = null;
            i++;
        }
    }

    public final void x(fi7 fi7Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        TextView[] textViewArr;
        rh4[] rh4VarArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        ArrayList arrayList4 = arrayList;
        a();
        this.U = fi7Var;
        TLRPC.Message message = fi7Var.k;
        long E0 = fi7.E0(message);
        int i3 = this.a;
        TLObject N0 = E0 < 0 ? pq7.v1(i3).N0(Long.valueOf(-E0)) : pq7.v1(i3).a2(Long.valueOf(E0));
        le0 le0Var = new le0((h8c) null);
        if (N0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) N0;
            le0Var.p(chat);
            str = chat.title;
            i = hh2.F(chat);
        } else if (N0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) N0;
            le0Var.q(user);
            str = uwc.r(user);
            i = uwc.f(user);
        } else {
            str = "";
            i = 0;
        }
        h8c h8cVar = this.b;
        if (i < 7) {
            e = l8c.u0(l8c.l8[i], h8cVar);
        } else {
            gq7 gq7Var = pq7.v1(i3).K3;
            fq7 d = gq7Var != null ? gq7Var.d(i) : null;
            e = d != null ? d.e(0, h8cVar) : l8c.u0(l8c.l8[0], h8cVar);
        }
        this.g0 = e;
        this.c.g(N0, le0Var);
        long c = km3.c(N0);
        TextView textView = this.n;
        pn pnVar = this.d;
        if (c != 0) {
            pnVar.j(c, false);
            pnVar.k(Integer.valueOf(l8c.u0(l8c.t9, h8cVar)));
            textView.setCompoundDrawables(pnVar, null, null, null);
        } else {
            pnVar.g(null, false);
            textView.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = fi7Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = cn.z1(str, arrayList5, h8cVar)) == null) {
            charSequence = str;
        }
        textView.setText(u24.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? xo6.P(j) : xo6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView2 = this.r;
        textView2.setText(P);
        int i4 = message.views;
        String S = i4 > 0 ? xo6.S(null, i4) : null;
        TextView textView3 = this.s;
        textView3.setText(S);
        textView3.setVisibility(message.views > 0 ? 0 : 8);
        this.W = arrayList4;
        boolean z = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(fi7Var);
        }
        this.V = arrayList4;
        ArrayList arrayList6 = this.S;
        arrayList6.clear();
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList4.get(i5);
            i5++;
            fi7 fi7Var2 = (fi7) obj;
            if (o(fi7Var2)) {
                arrayList6.add(fi7Var2);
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
            ph4 ph4Var = (ph4) textViewArr[i6];
            ph4Var.c(false, false);
            ph4Var.a = null;
            this.h[i6] = false;
            i6++;
        }
        int i7 = 0;
        while (true) {
            int size2 = arrayList4.size();
            rh4VarArr = this.e;
            if (i7 >= size2 || (i2 = this.e0) >= rh4VarArr.length) {
                break;
            }
            rh4 rh4Var = rh4VarArr[i2];
            rh4Var.setImageDrawable(null);
            if (y(rh4Var, (fi7) arrayList4.get(i7), cn.M(72.0f), true, "72_72", false)) {
                textViewArr[this.e0].setText(E((fi7) arrayList4.get(i7)));
                boolean z2 = fi7.X4(((fi7) arrayList4.get(i7)).k) && !h((fi7) arrayList4.get(i7));
                if (rh4Var.K != z2) {
                    rh4Var.K = z2;
                    rh4Var.invalidate();
                }
                this.e0++;
            }
            i7++;
        }
        this.a0 = this.e0 > 0;
        int i8 = 0;
        while (i8 < rh4VarArr.length) {
            rh4VarArr[i8].setVisibility(i8 < this.e0 ? 0 : 8);
            if (i8 >= this.e0) {
                rh4VarArr[i8].setImageDrawable(null);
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
            rh4 rh4Var2 = new rh4(getContext());
            rh4Var2.setRoundRadius(cn.M(10.0f));
            rh4Var2.getImageReceiver().n1 = (byte) 2;
            rh4Var2.getImageReceiver().k1 = new lh4(this);
            rh4Var2.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(rh4Var2);
            me meVar = this.P;
            meVar.addView(rh4Var2);
            ph4 ph4Var2 = new ph4(getContext());
            z(ph4Var2, 12, l8c.A6);
            ph4Var2.setTextColor(-1);
            ph4Var2.setGravity(17);
            ph4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(ph4Var2);
            meVar.addView(ph4Var2);
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            yg0 yg0Var = (yg0) arrayList2.get(i10);
            TextView textView5 = (TextView) arrayList3.get(i10);
            yg0Var.setImageDrawable(null);
            boolean z4 = i10 < arrayList6.size() ? z : false;
            yg0Var.setVisibility(z4 ? 0 : 8);
            String E = z4 ? E((fi7) arrayList6.get(i10)) : null;
            ph4 ph4Var3 = (ph4) textView5;
            ph4Var3.c(false, false);
            ph4Var3.a = null;
            textView5.setText(E);
            textView5.setVisibility(TextUtils.isEmpty(E) ? 8 : 0);
            boolean z5 = z4 && h((fi7) arrayList6.get(i10));
            rh4 rh4Var3 = (rh4) yg0Var;
            boolean z6 = z4 && fi7.X4(((fi7) arrayList6.get(i10)).k) && !z5;
            if (rh4Var3.K != z6) {
                rh4Var3.K = z6;
                rh4Var3.invalidate();
            }
            fi7 fi7Var3 = z5 ? (fi7) arrayList6.get(i10) : null;
            rh4Var3.L = i3;
            if (rh4Var3.M != fi7Var3) {
                rh4Var3.M = fi7Var3;
                if (fi7Var3 == null) {
                    vb2.e(rh4Var3);
                }
            }
            i10++;
            z = true;
        }
        cn.r(this.R0);
        setContentDescription(str + ", " + ((Object) textView2.getText()) + ", " + ((Object) this.w.getText()));
        th4 th4Var = this.T;
        if (th4Var != null) {
            x08 x08Var = (x08) th4Var;
            c18 c18Var = x08Var.F3;
            z08 z08Var = (z08) c18Var.Z.get(c18.I1(x08Var.q3, fi7Var));
            if (z08Var == null) {
                z08Var = c18Var.Y;
            }
            this.h0 = Math.max(0.0f, Math.min(1.0f, z08Var.a));
            x08 x08Var2 = (x08) this.T;
            z08 z08Var2 = (z08) x08Var2.F3.a0.get(c18.I1(x08Var2.q3, fi7Var));
            this.i0 = Math.max(0.0f, Math.min(1.0f, z08Var2 != null ? z08Var2.a : 0.0f));
        }
        if (this.h0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        n9c.X(textView, i2, this.b);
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
