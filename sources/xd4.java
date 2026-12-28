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
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xd4 extends FrameLayout implements f16 {
    public static final /* synthetic */ int V0 = 0;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Rect E0;
    public final sd4[] F0;
    public int G0;
    public final wd4 H;
    public int H0;
    public int I;
    public int I0;
    public String J;
    public int J0;
    public boolean K;
    public int[] K0;
    public final Drawable L;
    public int[] L0;
    public final a6 M;
    public String[] M0;
    public final ee4 N;
    public float N0;
    public final od4 O;
    public final Paint O0;
    public final ie P;
    public final TextPaint P0;
    public final ArrayList Q;
    public Drawable Q0;
    public final ArrayList R;
    public final kd4 R0;
    public final ArrayList S;
    public boolean S0;
    public td4 T;
    public boolean T0;
    public xa7 U;
    public boolean U0;
    public ArrayList V;
    public ArrayList W;
    public final int a;
    public boolean a0;
    public final wie b;
    public boolean b0;
    public final cg0 c;
    public boolean c0;
    public final an d;
    public boolean d0;
    public final rd4[] e;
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
    public final mn w;
    public float w0;
    public final TextView x;
    public float x0;
    public final wd4 y;
    public float y0;
    public float z0;

    /* JADX WARN: Multi-variable type inference failed */
    public xd4(int i, wie wieVar, Context context) {
        super(context);
        this.e = new rd4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.j0 = 1.0f;
        this.p0 = 1.0f;
        this.E0 = new Rect();
        this.F0 = new sd4[4];
        int i2 = 0;
        this.K0 = new int[0];
        this.L0 = new int[0];
        this.M0 = new String[0];
        final byte b = 1;
        this.O0 = new Paint(1);
        this.P0 = new TextPaint(1);
        this.R0 = new kd4(this, (byte) 0);
        this.a = i;
        this.b = wieVar;
        setWillNotDraw(false);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(8.0f));
        addView(cg0Var);
        int i3 = aje.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        yv7.i(textView);
        textView.setTypeface(nm.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(nm.M(3.0f));
        addView(textView);
        an anVar = new an(nm.M(16.0f), textView);
        this.d = anVar;
        anVar.setBounds(0, 0, nm.M(16.0f), nm.M(16.0f));
        int i4 = aje.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.r = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.s = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(nm.M(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        this.L = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(aje.u0(i4, wieVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        wd4 wd4Var = new wd4(i4, wieVar, context);
        this.y = wd4Var;
        wd4Var.setSingleLine(true);
        wd4Var.setEllipsize(truncateAt);
        addView(wd4Var);
        wd4 wd4Var2 = new wd4(aje.s6, wieVar, context);
        this.H = wd4Var2;
        wd4Var2.setMaxLines(2);
        wd4Var2.setEllipsize(truncateAt);
        int i5 = aje.D6;
        wd4Var2.setLinkTextColor(aje.u0(i5, wieVar));
        addView(wd4Var2);
        mn mnVar = new mn(context);
        mnVar.setCacheType(26);
        z(mnVar, 15, aje.a9);
        this.w = mnVar;
        yv7.i(mnVar);
        mnVar.setMaxLines(3);
        mnVar.setEllipsize(truncateAt);
        mnVar.setGravity(8388659);
        addView(mnVar);
        a6 a6Var = new a6(context, (byte) 15);
        this.M = a6Var;
        final ee4 ee4Var = new ee4(context, wieVar);
        this.N = ee4Var;
        ee4Var.setMonoCopier(new ld4(this));
        final Object[] objArr = 0 == true ? 1 : 0;
        ee4Var.setOnLinkPressListener(new jd6(this) { // from class: md4
            public final /* synthetic */ xd4 b;

            {
                this.b = this;
            }

            @Override // jd6
            public final void a(ClickableSpan clickableSpan) {
                xa7 xa7Var;
                String url;
                byte b2 = objArr;
                xd4 xd4Var = this.b;
                switch (b2) {
                    case 0:
                        td4 td4Var = xd4Var.T;
                        if (td4Var != null && (xa7Var = xd4Var.U) != null) {
                            if (!((nt7) td4Var).Z1(xa7Var, clickableSpan)) {
                                ((nt7) xd4Var.T).u3.f(ee4Var, xd4Var.U, xd4Var.V, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(xd4Var.N);
                            break;
                        }
                        break;
                    default:
                        if (xd4Var.T != null && xd4Var.U != null) {
                            ee4 ee4Var2 = ee4Var;
                            ee4Var2.performHapticFeedback(0);
                            td4 td4Var2 = xd4Var.T;
                            xa7 xa7Var2 = xd4Var.U;
                            ArrayList arrayList = xd4Var.V;
                            nt7 nt7Var = (nt7) td4Var2;
                            st7 st7Var = nt7Var.F3;
                            pt7 pt7Var = (pt7) st7Var.Z.get(st7.I1(nt7Var.q3, xa7Var2));
                            if (!(pt7Var != null ? pt7Var.b() : st7Var.Y.b())) {
                                gu7 gu7Var = nt7Var.u3;
                                st7 st7Var2 = gu7Var.a;
                                if (clickableSpan != null && st7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof k3f)) {
                                        if (!(clickableSpan instanceof gt4)) {
                                            if (!(clickableSpan instanceof h3f)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        gu7Var.k(ee4Var2, xa7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        gu7Var.l(ee4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((h3f) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        gu7Var.k(ee4Var2, xa7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        bu1 d = gu7Var.d(ee4Var2, clickableSpan);
                                                                        TLObject g2 = gu7Var.a().g2(substring);
                                                                        zn1 zn1Var = new zn1(gu7Var, d, ee4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(st7Var2.getCurrentAccount());
                                                                        tjd tjdVar = new tjd();
                                                                        tjdVar.username = substring;
                                                                        d.b = new fv2(connectionsManager, connectionsManager.sendRequest(tjdVar, new ip0((Object) gu7Var, (Object) g2, (Object) zn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 4)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                gu7Var.i(ee4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            gu7Var.m(ee4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        gu7Var.l(ee4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            gt4 gt4Var = (gt4) clickableSpan;
                                            gu7Var.j(ee4Var2, xa7Var2, arrayList, gt4Var, gt4Var.b);
                                            break;
                                        }
                                    } else if (!gu7Var.c(xa7Var2, clickableSpan)) {
                                        gu7Var.f(ee4Var2, xa7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ee4Var.setOnLinkLongPressListener(new jd6(this) { // from class: md4
            public final /* synthetic */ xd4 b;

            {
                this.b = this;
            }

            @Override // jd6
            public final void a(ClickableSpan clickableSpan) {
                xa7 xa7Var;
                String url;
                byte b2 = b;
                xd4 xd4Var = this.b;
                switch (b2) {
                    case 0:
                        td4 td4Var = xd4Var.T;
                        if (td4Var != null && (xa7Var = xd4Var.U) != null) {
                            if (!((nt7) td4Var).Z1(xa7Var, clickableSpan)) {
                                ((nt7) xd4Var.T).u3.f(ee4Var, xd4Var.U, xd4Var.V, clickableSpan, false);
                                break;
                            }
                        } else {
                            clickableSpan.onClick(xd4Var.N);
                            break;
                        }
                        break;
                    default:
                        if (xd4Var.T != null && xd4Var.U != null) {
                            ee4 ee4Var2 = ee4Var;
                            ee4Var2.performHapticFeedback(0);
                            td4 td4Var2 = xd4Var.T;
                            xa7 xa7Var2 = xd4Var.U;
                            ArrayList arrayList = xd4Var.V;
                            nt7 nt7Var = (nt7) td4Var2;
                            st7 st7Var = nt7Var.F3;
                            pt7 pt7Var = (pt7) st7Var.Z.get(st7.I1(nt7Var.q3, xa7Var2));
                            if (!(pt7Var != null ? pt7Var.b() : st7Var.Y.b())) {
                                gu7 gu7Var = nt7Var.u3;
                                st7 st7Var2 = gu7Var.a;
                                if (clickableSpan != null && st7Var2.getParentActivity() != null) {
                                    if (!(clickableSpan instanceof k3f)) {
                                        if (!(clickableSpan instanceof gt4)) {
                                            if (!(clickableSpan instanceof h3f)) {
                                                if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                                    if (!url.startsWith("tel:")) {
                                                        gu7Var.k(ee4Var2, xa7Var2, arrayList, clickableSpan, url);
                                                        break;
                                                    } else {
                                                        gu7Var.l(ee4Var2, clickableSpan, url.substring(4));
                                                        break;
                                                    }
                                                }
                                            } else {
                                                String url2 = ((h3f) clickableSpan).getURL();
                                                if (url2 != null) {
                                                    if (!url2.startsWith("tel:")) {
                                                        if (!url2.startsWith("tonaddress:")) {
                                                            if (!url2.startsWith("card:")) {
                                                                if (!url2.startsWith("/") && !url2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) && !url2.startsWith(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                                                                    if (!url2.startsWith("@")) {
                                                                        gu7Var.k(ee4Var2, xa7Var2, arrayList, clickableSpan, url2);
                                                                        break;
                                                                    } else {
                                                                        String substring = url2.substring(1);
                                                                        bu1 d = gu7Var.d(ee4Var2, clickableSpan);
                                                                        TLObject g2 = gu7Var.a().g2(substring);
                                                                        zn1 zn1Var = new zn1(gu7Var, d, ee4Var2, substring, clickableSpan, (byte) 7);
                                                                        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(st7Var2.getCurrentAccount());
                                                                        tjd tjdVar = new tjd();
                                                                        tjdVar.username = substring;
                                                                        d.b = new fv2(connectionsManager, connectionsManager.sendRequest(tjdVar, new ip0((Object) gu7Var, (Object) g2, (Object) zn1Var, (Object) substring, (Object) connectionsManager, (Object) d, (byte) 4)), (byte) 2);
                                                                        d.d();
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                gu7Var.i(ee4Var2, clickableSpan, url2.substring(5));
                                                                break;
                                                            }
                                                        } else {
                                                            gu7Var.m(ee4Var2, clickableSpan, url2.substring(11));
                                                            break;
                                                        }
                                                    } else {
                                                        gu7Var.l(ee4Var2, clickableSpan, url2.substring(4));
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            gt4 gt4Var = (gt4) clickableSpan;
                                            gu7Var.j(ee4Var2, xa7Var2, arrayList, gt4Var, gt4Var.b);
                                            break;
                                        }
                                    } else if (!gu7Var.c(xa7Var2, clickableSpan)) {
                                        gu7Var.f(ee4Var2, xa7Var2, arrayList, clickableSpan, true);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        ee4Var.setTextSize(1, fna.S0);
        cke.X(ee4Var, i3, wieVar);
        ee4Var.setLinkTextColor(aje.u0(i5, wieVar));
        ee4Var.setIncludeFontPadding(false);
        ee4Var.setGravity(8388659);
        yv7.i(ee4Var);
        a6Var.addView(ee4Var);
        addView(a6Var);
        int i6 = aje.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(ki6.M0(2131744895, null));
        textView4.setSingleLine(true);
        addView(textView4);
        ie ieVar = new ie((byte) 21, context, (Object) this);
        this.P = ieVar;
        od4 od4Var = new od4(context, (byte) 0);
        this.O = od4Var;
        od4Var.setHorizontalScrollBarEnabled(false);
        od4Var.setLayoutDirection(0);
        od4Var.addView(ieVar, new FrameLayout.LayoutParams(-2, -1));
        od4Var.setVisibility(4);
        od4Var.setOnScrollChangeListener(new mw(this, b));
        addView(od4Var);
        int i7 = 0;
        while (true) {
            rd4[] rd4VarArr = this.e;
            if (i7 >= rd4VarArr.length) {
                break;
            }
            rd4 rd4Var = new rd4(context);
            rd4VarArr[i7] = rd4Var;
            rd4Var.setRoundRadius(nm.M(8.0f));
            rd4Var.getImageReceiver().n1 = (byte) 1;
            addView(rd4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 >= textViewArr.length) {
                this.P0.setTextSize(nm.M(12.0f));
                this.P0.setTypeface(nm.o());
                this.P0.setColor(-1);
                a();
                return;
            }
            TextView pd4Var = new pd4(context);
            z(pd4Var, 12, aje.A6);
            pd4Var.setTextColor(-1);
            pd4Var.setGravity(17);
            textViewArr[i2] = pd4Var;
            addView(pd4Var);
            i2++;
        }
    }

    public static String E(xa7 xa7Var) {
        TLRPC.Document I0 = xa7Var.I0();
        if (xa7.Y4(xa7Var.k) && I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return nm.h0((int) documentAttribute2.duration, false, false);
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
            spannableStringBuilder.setSpan(new ud4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        so2 so2Var = new so2(R.drawable.msg_translate, 0);
        so2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        so2Var.s = f;
        if (i != 0) {
            so2Var.y = i;
        }
        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(xa7 xa7Var) {
        int i;
        int i2;
        TLRPC.Document I0 = xa7Var.I0();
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
            TLRPC.Photo s = s(xa7Var);
            ArrayList<TLRPC.PhotoSize> arrayList2 = s != null ? s.sizes : I0 != null ? I0.thumbs : null;
            TLRPC.PhotoSize y = arrayList2 != null ? og4.y(arrayList2, nm.b1(false), false, null, false) : null;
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
        return nm.M(fna.S0 + 44);
    }

    public static int n() {
        return ki6.a0 ? nm.M(14.0f) : l();
    }

    public static boolean o(xa7 xa7Var) {
        if (xa7Var.I1 != null) {
            return true;
        }
        if (s(xa7Var) != null) {
            return !r0.sizes.isEmpty();
        }
        TLRPC.Document I0 = xa7Var.I0();
        return (I0 == null || I0.thumbs.isEmpty()) ? false : true;
    }

    public static TLRPC.Photo s(xa7 xa7Var) {
        j2d j2dVar;
        TLRPC.Message message = xa7Var.k;
        if (message != null && message.rich_message != null) {
            return xa7.H1(message);
        }
        TLRPC.MessageMedia s1 = xa7.s1(message);
        TLRPC.Photo photo = s1 != null ? s1.photo : null;
        return (photo != null || s1 == null || (j2dVar = s1.webpage) == null) ? photo : j2dVar.photo;
    }

    public static int t() {
        return Math.max(11, fna.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean y(cg0 cg0Var, xa7 xa7Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        yt5 yt5Var;
        yt5 yt5Var2;
        boolean z3;
        String str2;
        String q;
        String str3;
        BitmapDrawable bitmapDrawable2 = xa7Var.I1;
        TLRPC.Photo s = s(xa7Var);
        TLRPC.Document I0 = xa7Var.I0();
        yt5 yt5Var3 = null;
        if (s != null) {
            TLRPC.PhotoSize y = og4.y(s.sizes, i, z, null, true);
            yt5 i2 = y != null ? yt5.i(y, s) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = xt5.i(s.sizes);
            }
            TLRPC.PhotoSize y2 = (z2 || i > nm.M(72.0f)) ? og4.y(s.sizes, nm.M(72.0f), true, null, true) : og4.y(s.sizes, 40, false, null, false);
            if (y2 != null && y2 != y) {
                yt5Var3 = yt5.i(y2, s);
            }
            z3 = i > nm.M(72.0f) && y2 != null && y2.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            yt5Var = i2;
        } else {
            if (I0 == null) {
                bitmapDrawable = bitmapDrawable2;
                yt5Var = null;
                yt5Var2 = null;
                z3 = false;
                if (yt5Var != null && bitmapDrawable == null && yt5Var2 == null) {
                    return false;
                }
                if (!z2) {
                    q = "72_72";
                    str2 = str;
                } else {
                    if (z3) {
                        str2 = str;
                        str3 = str2;
                        cg0Var.a.X(yt5Var, str2, yt5Var2, str3, bitmapDrawable, 0L, null, xa7Var, 1);
                        cg0Var.f();
                        return true;
                    }
                    str2 = str;
                    q = rh4.q(str2, "_b");
                }
                str3 = q;
                cg0Var.a.X(yt5Var, str2, yt5Var2, str3, bitmapDrawable, 0L, null, xa7Var, 1);
                cg0Var.f();
                return true;
            }
            TLRPC.PhotoSize y3 = og4.y(I0.thumbs, i, z, null, true);
            yt5 c = y3 != null ? yt5.c(y3, I0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = xt5.i(I0.thumbs);
            }
            TLRPC.PhotoSize y4 = (z2 || i > nm.M(72.0f)) ? og4.y(I0.thumbs, nm.M(72.0f), true, null, true) : og4.y(I0.thumbs, 40, false, null, false);
            if (y4 != null && y4 != y3) {
                yt5Var3 = yt5.c(y4, I0);
            }
            z3 = i > nm.M(72.0f) && y4 != null && y4.w >= 90;
            bitmapDrawable = bitmapDrawable2;
            yt5Var = c;
        }
        yt5Var2 = yt5Var3;
        if (yt5Var != null) {
        }
        if (!z2) {
        }
        str3 = q;
        cg0Var.a.X(yt5Var, str2, yt5Var2, str3, bitmapDrawable, 0L, null, xa7Var, 1);
        cg0Var.f();
        return true;
    }

    public final float A(float f, float f2) {
        float f3 = this.p0;
        return f3 >= 1.0f ? f2 : nm.V1(f, f2, f3);
    }

    public final void B() {
        xa7 xa7Var;
        td4 td4Var = this.T;
        if (td4Var == null || (xa7Var = this.U) == null) {
            return;
        }
        nt7 nt7Var = (nt7) td4Var;
        st7 st7Var = nt7Var.F3;
        pt7 pt7Var = (pt7) st7Var.Z.get(st7.I1(nt7Var.q3, xa7Var));
        if (pt7Var == null) {
            pt7Var = st7Var.Y;
        }
        float f = pt7Var.a;
        nt7 nt7Var2 = (nt7) this.T;
        pt7 pt7Var2 = (pt7) nt7Var2.F3.a0.get(st7.I1(nt7Var2.q3, this.U));
        float f2 = pt7Var2 != null ? pt7Var2.a : 0.0f;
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
                if (xa7.Y4(((xa7) arrayList.get(i)).k)) {
                    ImageReceiver imageReceiver = ((cg0) arrayList2.get(i)).getImageReceiver();
                    imageReceiver.x0 = z;
                    if (z) {
                        imageReceiver.u0(false);
                    } else {
                        imageReceiver.v0();
                        m92.e((View) arrayList2.get(i));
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
        kd4 kd4Var = this.R0;
        nm.r(kd4Var);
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
                if (xa7.Y4(((xa7) arrayList.get(i2)).k)) {
                    rn l = ((cg0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((pd4) this.R.get(i2)).d(nm.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                nm.i3(kd4Var, 250L);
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
            wd4 wd4Var = this.H;
            wd4 wd4Var2 = this.y;
            if (z4) {
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.u0 = this.y0;
                this.C0 = A(this.C0, this.B0);
                w();
                sd4[] sd4VarArr = this.F0;
                if (z3) {
                    sd4VarArr[0] = sd4.a(this.w);
                    sd4 a = sd4.a(this.M);
                    sd4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                sd4VarArr[2] = sd4.a(wd4Var2);
                sd4VarArr[3] = sd4.a(wd4Var);
            }
            boolean z5 = wd4Var.getVisibility() == 0;
            boolean z6 = wd4Var2.getVisibility() == 0;
            if (z3) {
                f();
            }
            g();
            this.A0 = z4 && !z5 && wd4Var.getVisibility() == 0;
            this.D0 = z4 && !z6 && wd4Var2.getVisibility() == 0;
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
            ofFloat.addUpdateListener(new nd4(this, r1));
            this.q0.addListener(new ch2((Object) this, (byte) 26));
            r1 = (this.A0 || this.D0) ? (byte) 1 : (byte) 0;
            this.q0.setDuration(r1 != 0 ? 380L : 320L);
            this.q0.setInterpolator(r1 != 0 ? h63.f : h63.h);
            this.q0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.J0;
        int i2 = fna.S0;
        if (i == i2) {
            return;
        }
        this.J0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.n.setTextSize(1, h50.A(i2, 2.0f, 13.0f, 3.0f));
        this.r.setTextSize(1, f);
        TextView textView = this.s;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.L;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.w.setTextSize(1, t());
        this.N.setTextSize(1, fna.S0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.H.setTextSize(1, fna.S0 - 1);
    }

    public final void b(boolean z) {
        int M = nm.M(8.0f);
        rd4[] rd4VarArr = this.e;
        if (!z) {
            rd4VarArr[0].getImageReceiver().p0(M, 0, 0, M);
            rd4VarArr[1].getImageReceiver().p0(0, M, 0, 0);
            rd4VarArr[2].getImageReceiver().p0(0, 0, M, 0);
        } else {
            for (rd4 rd4Var : rd4VarArr) {
                rd4Var.setRoundRadius(M);
            }
        }
    }

    @Override // f16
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
        boolean z = ki6.a0;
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
        int i = aje.xi;
        wie wieVar = this.b;
        int u0 = aje.u0(i, wieVar);
        Paint paint = this.O0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.Q0 == null) {
            Drawable mutate = getContext().getDrawable(R.drawable.news_compact).mutate();
            this.Q0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = ki6.M0(2131747877, null);
        float min = Math.min(1.0f, f4 / nm.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (nm.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = nm.M(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float V1 = nm.V1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int M2 = nm.M(24.0f);
        canvas.save();
        canvas.scale(V1, V1, M, f7 - nm.M(8.0f));
        float f8 = M2 / f3;
        this.Q0.setBounds((int) (M - f8), (int) ((f7 - nm.M(8.0f)) - f8), (int) (M + f8), (int) ((f7 - nm.M(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.Q0.setAlpha(i2);
        this.Q0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.P0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f7 + nm.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(aje.u0(aje.X5, wieVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override // f16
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
        wie wieVar;
        float f;
        ArrayList<TLRPC.MessageEntity> arrayList2;
        CharSequence charSequence3;
        ?? r6;
        boolean isEmpty;
        ee4 ee4Var;
        CharSequence m;
        CharSequence F;
        CharSequence z1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        Object[] objArr;
        int i10;
        boolean o;
        xa7 xa7Var = this.U;
        TLRPC.Message message = xa7Var.k;
        long E0 = xa7.E0(message);
        ArrayList arrayList4 = xa7Var.b2;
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
        if (!z3 || message.media == null || xa7Var.S3()) {
            i = -1;
        } else {
            ArrayList arrayList6 = this.W;
            TLRPC.MessageMedia messageMedia = xa7Var.k.media;
            i = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? aje.i9 : (xa7Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList6 != null && arrayList6.size() > 1)) ? aje.j9 : aje.i9;
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList7 = this.W;
            if (arrayList7 == null || arrayList7.size() <= 1) {
                charSequence = xa7Var.D == 14 ? h50.j("🎧 \u2068", xa7Var.B1(true), " - ", xa7Var.D1(true), "\u2069") : xa7Var.v;
            } else {
                int size = arrayList7.size();
                boolean z4 = false;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList7.get(i11);
                    i11++;
                    xa7 xa7Var2 = (xa7) obj;
                    z4 |= xa7.Y4(xa7Var2.k) || xa7Var2.t4();
                }
                charSequence = ki6.G(arrayList7.size(), z4 ? "Media" : "Photos", new Object[0]);
            }
        } else {
            charSequence = str;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence);
        boolean isEmpty2 = TextUtils.isEmpty(str);
        mn mnVar = this.w;
        if (!isEmpty2 && arrayList5 != null && !arrayList5.isEmpty() && spannableStringBuilder2.length() == str.length()) {
            xa7.P5(spannableStringBuilder2, arrayList5, mnVar.getPaint().getFontMetricsInt(), false);
        }
        if (!z3 && xa7Var.z != null) {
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
                    if (o((xa7) obj2)) {
                        o = true;
                        break;
                    }
                }
            } else {
                o = o(xa7Var);
            }
            if (!o) {
                i2 = 0;
                spannableStringBuilder2.insert(0, (CharSequence) (xa7.Y4(xa7Var.k) ? "📹 " : xa7.e5(xa7Var.k) ? "🎤 " : xa7Var.V3() ? "🎧 " : xa7.e4(xa7Var.k) ? "🖼 " : "📎 "));
                kz3[] kz3VarArr = (kz3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), kz3.class);
                length = kz3VarArr.length;
                for (i3 = i2; i3 < length; i3++) {
                    spannableStringBuilder2.removeSpan(kz3VarArr[i3]);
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
                    xa7.b(spannableStringBuilder, arrayList5, false, true, false, false, 0);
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
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof g3f) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof cm2) || (obj3 instanceof yl2) || (obj3 instanceof ea9) || (obj3 instanceof ParagraphStyle)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof a3f) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        arrayList3 = arrayList5;
                        objArr = spans;
                        i10 = length2;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof the) {
                            she sheVar = ((the) obj3).b;
                            arrayList3 = arrayList5;
                            if (sheVar.b() == nm.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                i10 = length2;
                                she sheVar2 = new she(sheVar);
                                sheVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (sheVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new the(sheVar2, 0), spanStart, spanEnd, spanFlags);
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
                wie wieVar2 = this.b;
                i8 = i5;
                if (i8 < 0) {
                    i9 = 0;
                    spannableStringBuilder.setSpan(new at4(i8, wieVar2), 0, spannableStringBuilder.length(), 33);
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
                    charSequence2 = nm.z1(spannableStringBuilder, arrayList4, wieVar2);
                }
                charSequence2 = spannableStringBuilder;
                mnVar.setText(F(t() != 15 ? Math.max(nm.M(1.0f), (int) (nm.M(19.0f) - mnVar.getPaint().getFontSpacing())) : nm.M(1.0f), mnVar.getPaint(), nz3.m(charSequence2, mnVar.getPaint().getFontMetricsInt(), false, null, 0)));
                this.j0 = 1.0f;
                if (TextUtils.isEmpty(str)) {
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(str);
                    r6 = 0;
                    wieVar = wieVar2;
                    arrayList2 = arrayList9;
                    xa7.b(spannableStringBuilder3, arrayList2, false, true, false, false, 0);
                    charSequence3 = spannableStringBuilder3;
                    f = 1.0f;
                } else {
                    wieVar = wieVar2;
                    f = 1.0f;
                    Object obj4 = null;
                    arrayList2 = arrayList9;
                    if (!z || this.S.isEmpty()) {
                        charSequence3 = xa7Var.v;
                        r6 = obj4;
                        if (i8 >= 0) {
                            r6 = obj4;
                            if (!TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder4.setSpan(new at4(i8, wieVar), 0, spannableStringBuilder4.length(), 33);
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
                if (!isEmpty && arrayList4 != null && !arrayList4.isEmpty() && (z1 = nm.z1(charSequence3, arrayList4, wieVar)) != null) {
                    charSequence3 = z1;
                }
                boolean z5 = this.b0;
                ee4Var = this.N;
                m = !z5 ? nz3.m(charSequence3, ee4Var.getPaint().getFontMetricsInt(), false, r6, 0) : r6;
                if (this.b0 && !TextUtils.isEmpty(str) && arrayList2 != null && !arrayList2.isEmpty() && m.length() == str.length()) {
                    m = xa7.P5(m, arrayList2, ee4Var.getPaint().getFontMetricsInt(), false);
                }
                ee4Var.setAccentColor(this.g0);
                F = !this.b0 ? F(nm.M(f), ee4Var.getPaint(), new SpannableStringBuilder(m)) : r6;
                boolean z6 = (!message.noforwards || gj7.w1(this.a).I2(E0)) ? z2 : false;
                ee4Var.W = false;
                ee4Var.a0 = false;
                ee4Var.e0 = 0;
                if (F != null) {
                    ee4Var.d0 = r6;
                    ee4Var.setText((CharSequence) r6);
                } else {
                    SpannableStringBuilder spannableStringBuilder5 = F instanceof SpannableStringBuilder ? (SpannableStringBuilder) F : new SpannableStringBuilder(F);
                    for (cm2 cm2Var : (cm2[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), cm2.class)) {
                        int spanStart2 = spannableStringBuilder5.getSpanStart(cm2Var);
                        int spanEnd2 = spannableStringBuilder5.getSpanEnd(cm2Var);
                        if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                            spannableStringBuilder5.setSpan(new ae4(cm2Var, spanStart2 == 0 ? z2 : false, (spanEnd2 >= spannableStringBuilder5.length() || spanEnd2 + 1 >= spannableStringBuilder5.length()) ? z2 : false, z6, ee4Var.getPaint()), spanStart2, spanEnd2, 33);
                        }
                    }
                    for (fa9 fa9Var : (fa9[]) spannableStringBuilder5.getSpans(0, spannableStringBuilder5.length(), fa9.class)) {
                        int spanStart3 = spannableStringBuilder5.getSpanStart(fa9Var);
                        int spanEnd3 = spannableStringBuilder5.getSpanEnd(fa9Var);
                        if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                            fa9Var.b = false;
                            spannableStringBuilder5.setSpan(new de4(nm.M(fna.S0 - 2)), spanStart3, spanEnd3, 33);
                        }
                    }
                    ee4Var.d0 = spannableStringBuilder5;
                    ee4Var.f(spannableStringBuilder5);
                    ee4Var.requestLayout();
                }
                ee4Var.setAlpha(f);
            }
        }
        i2 = 0;
        kz3[] kz3VarArr2 = (kz3[]) spannableStringBuilder2.getSpans(i2, spannableStringBuilder2.length(), kz3.class);
        length = kz3VarArr2.length;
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
        wie wieVar22 = this.b;
        i8 = i5;
        if (i8 < 0) {
        }
        if (arrayList4 != null) {
        }
        z2 = true;
        charSequence2 = spannableStringBuilder;
        mnVar.setText(F(t() != 15 ? Math.max(nm.M(1.0f), (int) (nm.M(19.0f) - mnVar.getPaint().getFontSpacing())) : nm.M(1.0f), mnVar.getPaint(), nz3.m(charSequence2, mnVar.getPaint().getFontMetricsInt(), false, null, 0)));
        this.j0 = 1.0f;
        if (TextUtils.isEmpty(str)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.b0 = !isEmpty;
        if (!isEmpty) {
            charSequence3 = z1;
        }
        boolean z52 = this.b0;
        ee4Var = this.N;
        if (!z52) {
        }
        if (this.b0) {
            m = xa7.P5(m, arrayList2, ee4Var.getPaint().getFontMetricsInt(), false);
        }
        ee4Var.setAccentColor(this.g0);
        if (!this.b0) {
        }
        if (message.noforwards) {
        }
        ee4Var.W = false;
        ee4Var.a0 = false;
        ee4Var.e0 = 0;
        if (F != null) {
        }
        ee4Var.setAlpha(f);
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
        wd4 wd4Var;
        SpannableStringBuilder G;
        String G0;
        int i2 = this.I;
        String str = this.J;
        String B0 = (str == null || "?".equals(str) || (G0 = yye.G0(str, null, null)) == null) ? null : yye.B0(G0);
        String M0 = i2 == 1 ? ki6.M0(2131747820, null) : i2 == 2 ? B0 != null ? B0 : "" : null;
        boolean z2 = i2 == 1;
        wd4 wd4Var2 = this.y;
        if (wd4Var2.R != z2) {
            wd4Var2.R = z2;
            wd4Var2.invalidate();
        }
        wd4Var2.setText(M0 == null ? null : G(M0, wd4Var2.getPaint(), nm.M(1.0f), 0));
        this.B0 = i2 != 2 ? 0.0f : 1.0f;
        wd4Var2.setVisibility(M0 == null ? 8 : 0);
        if (i2 == 1) {
            charSequence = ki6.M0(2131747821, null);
        } else {
            if (i2 == 2 || i2 == 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (i2 == 2) {
                    String str2 = this.J;
                    if (B0 == null) {
                        a0 = ki6.M0(2131747824, null);
                    } else {
                        boolean[] zArr = new boolean[1];
                        String G02 = yye.G0(str2, null, zArr);
                        a0 = (!zArr[0] || G02 == null) ? ki6.a0(null, null, 2131747822, B0) : ki6.a0(null, null, 2131747823, G02);
                    }
                    spannableStringBuilder.append((CharSequence) a0);
                    spannableStringBuilder.append((CharSequence) " ");
                }
                String M02 = ki6.M0(i2 == 2 ? 2131744890 : 2131747839, null);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) M02);
                int u0 = i2 == 3 ? aje.u0(aje.D6, this.b) : 0;
                spannableStringBuilder.setSpan(new r41(this, (byte) 5), length, spannableStringBuilder.length(), 33);
                i = u0;
                charSequence = spannableStringBuilder;
                z = i2 == 1;
                wd4Var = this.H;
                if (wd4Var.R != z) {
                    wd4Var.R = z;
                    wd4Var.invalidate();
                }
                G = charSequence != null ? G(charSequence, wd4Var.getPaint(), 0.0f, i) : null;
                if (i != 0 && vs8.B(G)) {
                    for (ClickableSpan clickableSpan : (ClickableSpan[]) G.getSpans(0, G.length(), ClickableSpan.class)) {
                        G.setSpan(clickableSpan, 0, G.getSpanEnd(clickableSpan), 33);
                    }
                }
                if (!TextUtils.equals(wd4Var.getText(), G != null ? G : "")) {
                    wd4Var.b.e(false);
                }
                wd4Var.setText(G);
                wd4Var.setVisibility(charSequence == null ? 8 : 0);
            }
            charSequence = null;
        }
        i = 0;
        if (i2 == 1) {
        }
        wd4Var = this.H;
        if (wd4Var.R != z) {
        }
        if (charSequence != null) {
        }
        if (i != 0) {
            while (r5 < r4) {
            }
        }
        if (!TextUtils.equals(wd4Var.getText(), G != null ? G : "")) {
        }
        wd4Var.setText(G);
        wd4Var.setVisibility(charSequence == null ? 8 : 0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<xa7> getMedia() {
        return this.S;
    }

    public xa7 getMessage() {
        return this.U;
    }

    public int getMorphHeight() {
        return Math.round(nm.Y1(this.h0, this.k0, this.l0));
    }

    public float getProgress() {
        return this.h0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.x;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(xa7 xa7Var) {
        if (!xa7.Y4(xa7Var.k) || xa7Var.t4()) {
            return false;
        }
        boolean z = fna.a;
        if (!crh.e(1024) || xa7Var.K3() || xa7Var.D2()) {
            return false;
        }
        if (xa7Var.z0 || xa7Var.y0) {
            return true;
        }
        return xa7Var.B() && au3.q(this.a).d(xa7Var);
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
        float Y1 = nm.Y1(this.h0, nm.M(14.0f), l());
        if (ki6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, aje.h0);
        } else {
            canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, aje.h0);
        }
    }

    public final void k(Canvas canvas) {
        if (this.p0 < 1.0f) {
            for (sd4 sd4Var : this.F0) {
                if (sd4Var != null) {
                    Paint paint = sd4Var.d;
                    Bitmap bitmap = sd4Var.b;
                    View view = sd4Var.a;
                    if (sd4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, sd4Var.e) * 255.0f));
                        if (sd4Var.c) {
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
        nm.r(this.R0);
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
        wd4 wd4Var;
        float f3;
        float A;
        sd4 sd4Var;
        sd4 sd4Var2;
        int i5;
        sd4 sd4Var3;
        sd4 sd4Var4;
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
        boolean z6 = ki6.a0;
        int round = Math.round(((((fna.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int i11 = fna.S0 + 20;
        float f7 = round;
        int M3 = nm.M(f7);
        View view = this.r;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.n;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + nm.M(10.0f);
        float M4 = nm.M(12.0f);
        int M5 = nm.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.s;
        float V1 = nm.V1(max, (Math.max(M5, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + M4, f6);
        float f8 = i11;
        int M6 = nm.M(f8) / 2;
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M6);
        r(cg0Var, nm.M(14.0f), nm.V1(max - (nm.M(f7) / 2.0f), nm.M(12.0f), f6), nm.V1(f7, f8, f6) / f8);
        float V12 = nm.V1(0.8666667f, 1.0f, this.h0);
        float measuredWidth2 = textView.getMeasuredWidth() * V12;
        int M7 = nm.M(round + 20);
        int l = l();
        textView.setTextColor(ro2.f(f6, aje.u0(aje.A6, this.b), this.g0));
        float Y1 = nm.Y1(f6, M7, l);
        r(textView, Y1, V1 - ((textView.getMeasuredHeight() * V12) / 2.0f), V12);
        float m = m(2);
        if (this.D0) {
            float f9 = this.p0;
            if (f9 < 1.0f) {
                f2 = nm.V1(0.6f, 1.0f, f9);
                f = u(this.p0, 0.0f, 0.6f);
                wd4Var = this.y;
                int measuredHeight4 = wd4Var.getMeasuredHeight();
                int measuredWidth3 = wd4Var.getMeasuredWidth();
                r(wd4Var, Y1 + measuredWidth2 + nm.M(6.0f), V1 - ((measuredHeight4 * f2) / 2.0f), f2);
                if (this.p0 >= 1.0f) {
                    f3 = V1;
                    int ceil = (int) Math.ceil(Math.max(0.0f, this.y0 - nm.M(6.0f)) / f2);
                    boolean z7 = ki6.a0;
                    Rect rect = this.E0;
                    if (z7) {
                        rect.set(measuredWidth3 - ceil, 0, measuredWidth3, measuredHeight4);
                    } else {
                        rect.set(0, 0, ceil, measuredHeight4);
                    }
                    wd4Var.setClipBounds(rect);
                } else {
                    f3 = V1;
                    if (wd4Var.getClipBounds() != null) {
                        wd4Var.setClipBounds(null);
                    }
                }
                float u = 1.0f - u(f6, 0.0f, 0.5f);
                wd4Var.setAlpha(f * u);
                A = A(this.C0, this.B0);
                if (wd4Var.W != A) {
                    wd4Var.W = A;
                    wd4Var.f();
                }
                sd4[] sd4VarArr = this.F0;
                sd4Var = sd4VarArr[2];
                if (sd4Var != null) {
                    sd4Var.e = (1.0f - this.p0) * u;
                }
                float V13 = nm.V1(M7 + measuredWidth2 + nm.M(6.0f) + this.y0, (measuredWidth - nm.M(14.0f)) - view.getMeasuredWidth(), f6);
                float measuredHeight5 = f3 - (view.getMeasuredHeight() / 2.0f);
                r(view, V13, measuredHeight5, 1.0f);
                float V14 = nm.V1(0.7f, 1.0f, f6);
                r(view2, (V13 - nm.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight5, 1.0f);
                view2.setPivotX(!ki6.a0 ? 0.0f : view2.getMeasuredWidth());
                view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
                view2.setScaleX(V14);
                view2.setScaleY(V14);
                view2.setAlpha(f6);
                float Y12 = nm.Y1(f6, nm.M(14.0f), l);
                float Y13 = nm.Y1(f6, this.m0, this.n0);
                float u2 = u(f6, 0.0f, 0.6f);
                float u3 = u(f6, 0.3f, 1.0f);
                float V15 = nm.V1(1.0f, fna.S0 / t(), f6);
                View view3 = this.w;
                r(view3, Y12, Y13, V15);
                view3.setVisibility(u2 >= 1.0f ? 0 : 4);
                float f10 = 1.0f - u2;
                view3.setAlpha(m(0) * this.j0 * f10);
                sd4Var2 = sd4VarArr[0];
                if (sd4Var2 != null) {
                    sd4Var2.e = (1.0f - this.p0) * this.j0 * f10;
                }
                float V16 = nm.V1(t() / fna.S0, 1.0f, f6);
                float Y14 = nm.Y1(f6, this.m0, this.o0);
                i5 = 3;
                float m2 = m(3);
                if (this.A0) {
                    float f11 = this.p0;
                    if (f11 < 1.0f) {
                        Y14 = g59.d(this.z0, this.x0, V16, Y14);
                        m2 = u(f11, 0.2f, 1.0f);
                    }
                }
                View view4 = this.H;
                r(view4, Y12, Y14, V16);
                view4.setAlpha(m2 * u3);
                sd4Var3 = sd4VarArr[3];
                if (sd4Var3 != null) {
                    sd4Var3.e = (1.0f - this.p0) * u3;
                }
                View view5 = this.M;
                r(view5, Y12, Y13, V16);
                ee4 ee4Var = this.N;
                ee4Var.layout(0, 0, ee4Var.getMeasuredWidth(), ee4Var.getMeasuredHeight());
                view5.setAlpha(m(1) * u3);
                sd4Var4 = sd4VarArr[1];
                if (sd4Var4 != null) {
                    sd4Var4.e = (1.0f - this.p0) * u3;
                }
                view5.setVisibility((this.b0 || u3 <= 0.0f) ? 4 : 0);
                boolean z8 = this.H0 >= this.G0;
                f4 = 4.0f;
                float M8 = ((nm.M(4.0f) + view5.getMeasuredHeight()) * V16) + Y13;
                View view6 = this.x;
                r(view6, Y12, M8, 1.0f);
                float f12 = !z8 ? (1.0f - this.i0) * u3 : 0.0f;
                view6.setAlpha(f12);
                view6.setVisibility(f12 <= 0.0f ? 0 : 4);
                int measuredHeight6 = view5.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.i0) * (nm.M(4.0f) + Math.max(nm.M(20.0f), view6.getMeasuredHeight()))) : 0);
                z2 = this.b0;
                int i12 = this.n0;
                f5 = 8.0f;
                if (z2) {
                    M = nm.M(4.0f);
                } else {
                    i12 += measuredHeight6;
                    M = nm.M(8.0f);
                }
                int i13 = M + i12;
                od4 od4Var = this.O;
                od4Var.layout(0, i13, measuredWidth, od4Var.getMeasuredHeight() + i13);
                z3 = f6 <= 0.0f && !this.S.isEmpty();
                od4Var.setVisibility(z3 ? 0 : 4);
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
                    pd4 pd4Var = (pd4) arrayList2.get(i6);
                    float f13 = f5;
                    boolean z9 = i6 < this.e0 && p(i6);
                    float f14 = f4;
                    if (i6 < this.e0 && i6 < textViewArr.length) {
                        boolean[] zArr = this.h;
                        if (z9 != zArr[i6]) {
                            zArr[i6] = z9;
                            if (z9) {
                                z5 = false;
                                if (pd4Var.b) {
                                    pd4Var.c(false, false);
                                    pd4Var.c(true, true);
                                }
                            } else {
                                ((pd4) textViewArr[i6]).a(pd4Var);
                                z5 = false;
                                ((pd4) textViewArr[i6]).c(false, true);
                                pd4Var.c(false, false);
                            }
                            if (!this.S0 && i6 >= this.e0) {
                                pd4Var.c(z5, true);
                            }
                            ((cg0) arrayList.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                            ((TextView) arrayList2.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
                            i6++;
                            f5 = f13;
                            f4 = f14;
                        }
                    }
                    z5 = false;
                    if (!this.S0) {
                        pd4Var.c(z5, true);
                    }
                    ((cg0) arrayList.get(i6)).setAlpha(i6 >= this.e0 ? p(i6) ? 1.0f : 0.0f : f6);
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
                rd4[] rd4VarArr = this.e;
                if (f6 > 0.0f) {
                    for (int i14 = 0; i14 < this.e0; i14++) {
                        rd4VarArr[i14].setRoundRadius(Math.round(nm.Y1(f6, nm.M(f15), nm.M(10.0f))));
                    }
                }
                if (z6) {
                    i7 = 2;
                    M2 = (measuredWidth - nm.M(11.0f)) - (this.e0 == 2 ? nm.M(100.0f) : nm.M(72.0f));
                } else {
                    M2 = nm.M(11.0f);
                    i7 = 2;
                }
                int M9 = nm.M(10.0f);
                int M10 = nm.M(72.0f);
                int E = vs8.E(2.0f, nm.M(72.0f), i7);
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
                        x = g59.x(52.0f, i8, M2);
                    }
                    if (f6 > 0.0f && i8 < this.K0.length) {
                        x = nm.V1(x, (n() + this.K0[i8]) - od4Var.getScrollX(), f6);
                        f17 = nm.V1(f17, i13, f6);
                    }
                    rd4 rd4Var = rd4VarArr[i8];
                    int round2 = Math.round(x);
                    int round3 = Math.round(f17);
                    int i15 = M2;
                    rd4Var.layout(round2, round3, rd4Var.getMeasuredWidth() + round2, rd4Var.getMeasuredHeight() + round3);
                    rd4Var.setAlpha(p(i8) ? 0.0f : 1.0f);
                    float u4 = u(f6, 0.2f, 1.0f);
                    if (rd4Var.N != u4) {
                        rd4Var.N = u4;
                        if (rd4Var.K) {
                            rd4Var.invalidate();
                        }
                    }
                    i8++;
                    M2 = i15;
                    i5 = 3;
                }
                float Y15 = nm.Y1(f6, nm.M(f16), nm.M(6.0f));
                i10 = 0;
                while (i10 < textViewArr.length) {
                    TextView textView2 = textViewArr[i10];
                    rd4 rd4Var2 = rd4VarArr[i10];
                    int round4 = Math.round(rd4Var2.getRight() - Y15);
                    int round5 = Math.round(rd4Var2.getBottom() - Y15);
                    textView2.layout(round4 - textView2.getMeasuredWidth(), round5 - nm.M(16.0f), round4, round5);
                    textView2.setAlpha((i10 >= this.e0 || p(i10)) ? 0.0f : this.e0 <= 2 ? 1.0f : u(f6, 0.4f, 1.0f));
                    i10++;
                }
            }
        }
        f = m;
        f2 = 1.0f;
        wd4Var = this.y;
        int measuredHeight42 = wd4Var.getMeasuredHeight();
        int measuredWidth32 = wd4Var.getMeasuredWidth();
        r(wd4Var, Y1 + measuredWidth2 + nm.M(6.0f), V1 - ((measuredHeight42 * f2) / 2.0f), f2);
        if (this.p0 >= 1.0f) {
        }
        float u5 = 1.0f - u(f6, 0.0f, 0.5f);
        wd4Var.setAlpha(f * u5);
        A = A(this.C0, this.B0);
        if (wd4Var.W != A) {
        }
        sd4[] sd4VarArr2 = this.F0;
        sd4Var = sd4VarArr2[2];
        if (sd4Var != null) {
        }
        float V132 = nm.V1(M7 + measuredWidth2 + nm.M(6.0f) + this.y0, (measuredWidth - nm.M(14.0f)) - view.getMeasuredWidth(), f6);
        float measuredHeight52 = f3 - (view.getMeasuredHeight() / 2.0f);
        r(view, V132, measuredHeight52, 1.0f);
        float V142 = nm.V1(0.7f, 1.0f, f6);
        r(view2, (V132 - nm.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight52, 1.0f);
        view2.setPivotX(!ki6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(V142);
        view2.setScaleY(V142);
        view2.setAlpha(f6);
        float Y122 = nm.Y1(f6, nm.M(14.0f), l);
        float Y132 = nm.Y1(f6, this.m0, this.n0);
        float u22 = u(f6, 0.0f, 0.6f);
        float u32 = u(f6, 0.3f, 1.0f);
        float V152 = nm.V1(1.0f, fna.S0 / t(), f6);
        View view32 = this.w;
        r(view32, Y122, Y132, V152);
        view32.setVisibility(u22 >= 1.0f ? 0 : 4);
        float f102 = 1.0f - u22;
        view32.setAlpha(m(0) * this.j0 * f102);
        sd4Var2 = sd4VarArr2[0];
        if (sd4Var2 != null) {
        }
        float V162 = nm.V1(t() / fna.S0, 1.0f, f6);
        float Y142 = nm.Y1(f6, this.m0, this.o0);
        i5 = 3;
        float m22 = m(3);
        if (this.A0) {
        }
        View view42 = this.H;
        r(view42, Y122, Y142, V162);
        view42.setAlpha(m22 * u32);
        sd4Var3 = sd4VarArr2[3];
        if (sd4Var3 != null) {
        }
        View view52 = this.M;
        r(view52, Y122, Y132, V162);
        ee4 ee4Var2 = this.N;
        ee4Var2.layout(0, 0, ee4Var2.getMeasuredWidth(), ee4Var2.getMeasuredHeight());
        view52.setAlpha(m(1) * u32);
        sd4Var4 = sd4VarArr2[1];
        if (sd4Var4 != null) {
        }
        view52.setVisibility((this.b0 || u32 <= 0.0f) ? 4 : 0);
        if (this.H0 >= this.G0) {
        }
        f4 = 4.0f;
        float M82 = ((nm.M(4.0f) + view52.getMeasuredHeight()) * V162) + Y132;
        View view62 = this.x;
        r(view62, Y122, M82, 1.0f);
        if (!z8) {
        }
        view62.setAlpha(f12);
        view62.setVisibility(f12 <= 0.0f ? 0 : 4);
        int measuredHeight62 = view52.getMeasuredHeight() + (!z8 ? Math.round((1.0f - this.i0) * (nm.M(4.0f) + Math.max(nm.M(20.0f), view62.getMeasuredHeight()))) : 0);
        z2 = this.b0;
        int i122 = this.n0;
        f5 = 8.0f;
        if (z2) {
        }
        int i132 = M + i122;
        od4 od4Var2 = this.O;
        od4Var2.layout(0, i132, measuredWidth, od4Var2.getMeasuredHeight() + i132);
        if (f6 <= 0.0f) {
        }
        od4Var2.setVisibility(z3 ? 0 : 4);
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
        rd4[] rd4VarArr2 = this.e;
        if (f6 > 0.0f) {
        }
        if (z6) {
        }
        int M92 = nm.M(10.0f);
        int M102 = nm.M(72.0f);
        int E2 = vs8.E(2.0f, nm.M(72.0f), i7);
        i8 = 0;
        while (true) {
            i9 = this.e0;
            if (i8 < i9) {
            }
            i8++;
            M2 = i15;
            i5 = 3;
        }
        float Y152 = nm.Y1(f6, nm.M(f162), nm.M(6.0f));
        i10 = 0;
        while (i10 < textViewArr.length) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f = this.h0;
        int M2 = size - (this.a0 ? (this.e0 == 2 ? nm.M(100.0f) : nm.M(72.0f)) + nm.M(40.0f) : nm.M(25.0f));
        int l = (size - l()) - nm.M(14.0f);
        TextView textView = this.r;
        int ceil = (int) Math.ceil(vs8.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        int M3 = textView2.getVisibility() == 8 ? 0 : nm.M(10.0f) + textView2.getMeasuredWidth();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(140.0f), TLObject.FLAG_31);
        wd4 wd4Var = this.y;
        wd4Var.measure(makeMeasureSpec, 0);
        this.y0 = A(this.u0, wd4Var.getVisibility() == 8 ? 0.0f : nm.M(6.0f) + wd4Var.getMeasuredWidth());
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (nm.Y1(f, ss6.A(Math.round(((((fna.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, M2, ceil) - Math.round(this.y0), ((l - ceil) - M3) - nm.M(8.0f)) / nm.V1(0.8666667f, 1.0f, this.h0))), TLObject.FLAG_31);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.m0 = nm.M(5.0f) + nm.M(10.0f) + Math.max(nm.M(Math.round(((((fna.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.n0 = nm.M(4.0f) + nm.M(12.0f) + Math.max(nm.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_31);
        wd4 wd4Var2 = this.H;
        wd4Var2.measure(makeMeasureSpec3, 0);
        float M4 = wd4Var2.getVisibility() == 8 ? 0.0f : nm.M(6.0f) + wd4Var2.getMeasuredHeight();
        this.z0 = M4;
        float A = A(this.t0, M4);
        this.x0 = A;
        int i3 = this.n0;
        this.o0 = i3;
        this.n0 = Math.round(A) + i3;
        int i4 = TLObject.FLAG_30;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_30), 0);
        this.v0 = A(this.r0, r12.getMeasuredHeight());
        int E = vs8.E(2.0f, nm.M(72.0f), 2);
        this.k0 = Math.max(nm.M(11.0f) + Math.round(this.v0) + this.m0, this.a0 ? nm.M(94.0f) : 0);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30);
        ee4 ee4Var = this.N;
        ee4Var.measure(makeMeasureSpec4, 0);
        this.G0 = this.b0 ? ee4Var.getMeasuredHeight() : 0;
        Layout layout = ee4Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.G0 : layout.getLineBottom(9);
        this.H0 = lineBottom;
        boolean z = lineBottom < this.G0;
        float A2 = A(this.s0, Math.round(nm.Y1(this.i0, lineBottom, r13)));
        this.w0 = A2;
        int round = Math.round(A2);
        this.M.measure(View.MeasureSpec.makeMeasureSpec(l, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.x.measure(0, 0);
        int round2 = z ? Math.round((1.0f - this.i0) * (nm.M(4.0f) + Math.max(nm.M(20.0f), r9.getMeasuredHeight()))) : 0;
        ArrayList arrayList = this.S;
        int size2 = arrayList.size();
        if (this.K0.length != size2) {
            this.K0 = new int[size2];
            this.L0 = new int[size2];
        }
        if (size2 == 0) {
            this.I0 = 0;
        } else if (size2 == 1) {
            float c = c((xa7) arrayList.get(0));
            float f2 = l;
            float min = Math.min(f2 / c, Math.min(nm.M(420.0f), 1.25f * f2));
            this.L0[0] = (int) Math.min(f2, c * min);
            this.I0 = (int) Math.max(min, nm.M(120.0f));
        } else {
            float f3 = l;
            this.I0 = (int) Math.min(nm.M(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float c2 = c((xa7) arrayList.get(i5));
                this.K0[i5] = i6;
                int[] iArr = this.L0;
                float f4 = this.I0;
                iArr[i5] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i6 = g59.v(4.0f, this.L0[i5], i6);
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
                M = nm.M(8.0f);
            } else {
                M = nm.M(4.0f);
            }
            i9 = M + i8 + this.I0;
        }
        this.l0 = ss6.e(12.0f, i9, nm.M(fna.S0 + 44));
        int M5 = nm.M(fna.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M5, TLObject.FLAG_30));
        int i11 = 0;
        while (true) {
            rd4[] rd4VarArr = this.e;
            if (i11 >= rd4VarArr.length) {
                break;
            }
            int i12 = this.e0;
            int M6 = i12 >= 3 ? E : i12 == 2 ? nm.M(48.0f) : nm.M(72.0f);
            int M7 = (this.e0 < 3 || i11 <= 0) ? nm.M(72.0f) : E;
            if (i11 < this.e0) {
                if (i11 < this.L0.length && f > 0.0f) {
                    M6 = Math.round(nm.Y1(f, M6, r8[i11]));
                    M7 = Math.round(nm.Y1(f, M7, this.I0));
                }
            }
            rd4VarArr[i11].measure(View.MeasureSpec.makeMeasureSpec(M6, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(M7, TLObject.FLAG_30));
            i11++;
        }
        for (TextView textView4 : this.f) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.e0 == 2 ? nm.M(40.0f) : nm.M(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(nm.Y1(f, this.k0, this.l0)));
    }

    public final boolean p(int i) {
        if (this.h0 < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.Q;
        return i < arrayList.size() && ((cg0) arrayList.get(i)).getImageReceiver().B();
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
            Point point = nm.q;
            int min = (int) (Math.min(point.x, point.y) / nm.p);
            strArr[i] = min + "_" + ((int) (min * 1.34f));
            xa7 xa7Var = (xa7) arrayList.get(i);
            boolean h = h(xa7Var);
            ArrayList arrayList2 = this.Q;
            if (h) {
                cg0 cg0Var = (cg0) arrayList2.get(i);
                String str = this.M0[i];
                boolean z2 = this.h0 >= 1.0f ? r2 : z;
                TLRPC.Document I0 = xa7Var.I0();
                yt5 yt5Var = null;
                TLRPC.PhotoSize y = og4.y(I0.thumbs, nm.b1(z), z, null, r2);
                TLRPC.PhotoSize y2 = og4.y(I0.thumbs, 40, z, null, z);
                ImageReceiver imageReceiver = cg0Var.getImageReceiver();
                imageReceiver.A0 = r2;
                imageReceiver.x0 = z2;
                imageReceiver.L(r2);
                yt5 b = yt5.b(I0);
                yt5 c = yt5.c(y, I0);
                if (y2 != null && y2 != y) {
                    yt5Var = yt5.c(y2, I0);
                }
                imageReceiver.W(b, "g", c, str, yt5Var, rh4.q(str, "_b"), xa7Var.I1, I0.size, null, xa7Var, 0);
                if (z2) {
                    imageReceiver.u0(false);
                }
            } else {
                y((cg0) arrayList2.get(i), xa7Var, nm.b1(z), false, this.M0[i], false);
            }
            i++;
            r2 = 1;
            z = false;
        }
        for (int i2 = 0; i2 < this.e0 && i2 < arrayList.size(); i2++) {
            y(this.e[i2], (xa7) arrayList.get(i2), nm.b1(false), false, this.M0[i2], true);
        }
        this.S0 = this.h0 >= 1.0f;
        C();
    }

    public final void r(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(ki6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (ki6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(td4 td4Var) {
        this.T = td4Var;
    }

    public void setMessage(xa7 xa7Var) {
        x(xa7Var, null);
    }

    @Override // f16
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
        td4 td4Var;
        boolean z;
        TLRPC.Message message = this.U.k;
        td4 td4Var2 = this.T;
        if (td4Var2 != null) {
            nt7 nt7Var = (nt7) td4Var2;
            if (nt7Var.q3 == 0) {
                i = nt7Var.F3.u0.k(message);
                this.I = i;
                td4Var = this.T;
                String str = null;
                if (td4Var != null) {
                    xa7 xa7Var = this.U;
                    nt7 nt7Var2 = (nt7) td4Var;
                    if (nt7Var2.q3 == 0) {
                        str = nt7Var2.F3.u0.j(xa7Var.k);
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
        td4Var = this.T;
        String str2 = null;
        if (td4Var != null) {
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
            sd4[] sd4VarArr = this.F0;
            if (i >= sd4VarArr.length) {
                return;
            }
            sd4 sd4Var = sd4VarArr[i];
            if (sd4Var != null) {
                sd4Var.b.recycle();
            }
            sd4VarArr[i] = null;
            i++;
        }
    }

    public final void x(xa7 xa7Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        TextView[] textViewArr;
        rd4[] rd4VarArr;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        ArrayList arrayList4 = arrayList;
        a();
        this.U = xa7Var;
        TLRPC.Message message = xa7Var.k;
        long E0 = xa7.E0(message);
        int i3 = this.a;
        TLObject O0 = E0 < 0 ? gj7.w1(i3).O0(Long.valueOf(-E0)) : gj7.w1(i3).b2(Long.valueOf(E0));
        sd0 sd0Var = new sd0((wie) null);
        if (O0 instanceof tub) {
            tub tubVar = (tub) O0;
            sd0Var.o(tubVar);
            str = tubVar.title;
            i = pe2.F(tubVar);
        } else if (O0 instanceof qzc) {
            qzc qzcVar = (qzc) O0;
            sd0Var.p(qzcVar);
            str = n6f.r(qzcVar);
            i = n6f.f(qzcVar);
        } else {
            str = "";
            i = 0;
        }
        wie wieVar = this.b;
        if (i < 7) {
            e = aje.u0(aje.l8[i], wieVar);
        } else {
            l01 l01Var = gj7.w1(i3).K3;
            xi7 g = l01Var != null ? l01Var.g(i) : null;
            e = g != null ? g.e(0, wieVar) : aje.u0(aje.l8[0], wieVar);
        }
        this.g0 = e;
        this.c.g(O0, sd0Var);
        long c = fj3.c(O0);
        TextView textView = this.n;
        an anVar = this.d;
        if (c != 0) {
            anVar.j(c, false);
            anVar.k(Integer.valueOf(aje.u0(aje.t9, wieVar)));
            textView.setCompoundDrawables(anVar, null, null, null);
        } else {
            anVar.g(null, false);
            textView.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = xa7Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = nm.z1(str, arrayList5, wieVar)) == null) {
            charSequence = str;
        }
        textView.setText(nz3.m(charSequence, textView.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? ki6.P(j) : ki6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView2 = this.r;
        textView2.setText(P);
        int i4 = message.views;
        String S = i4 > 0 ? ki6.S(null, i4) : null;
        TextView textView3 = this.s;
        textView3.setText(S);
        textView3.setVisibility(message.views > 0 ? 0 : 8);
        this.W = arrayList4;
        boolean z = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(xa7Var);
        }
        this.V = arrayList4;
        ArrayList arrayList6 = this.S;
        arrayList6.clear();
        int size = arrayList4.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList4.get(i5);
            i5++;
            xa7 xa7Var2 = (xa7) obj;
            if (o(xa7Var2)) {
                arrayList6.add(xa7Var2);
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
            pd4 pd4Var = (pd4) textViewArr[i6];
            pd4Var.c(false, false);
            pd4Var.a = null;
            this.h[i6] = false;
            i6++;
        }
        int i7 = 0;
        while (true) {
            int size2 = arrayList4.size();
            rd4VarArr = this.e;
            if (i7 >= size2 || (i2 = this.e0) >= rd4VarArr.length) {
                break;
            }
            rd4 rd4Var = rd4VarArr[i2];
            rd4Var.setImageDrawable(null);
            if (y(rd4Var, (xa7) arrayList4.get(i7), nm.M(72.0f), true, "72_72", false)) {
                textViewArr[this.e0].setText(E((xa7) arrayList4.get(i7)));
                boolean z2 = xa7.Y4(((xa7) arrayList4.get(i7)).k) && !h((xa7) arrayList4.get(i7));
                if (rd4Var.K != z2) {
                    rd4Var.K = z2;
                    rd4Var.invalidate();
                }
                this.e0++;
            }
            i7++;
        }
        this.a0 = this.e0 > 0;
        int i8 = 0;
        while (i8 < rd4VarArr.length) {
            rd4VarArr[i8].setVisibility(i8 < this.e0 ? 0 : 8);
            if (i8 >= this.e0) {
                rd4VarArr[i8].setImageDrawable(null);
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
            rd4 rd4Var2 = new rd4(getContext());
            rd4Var2.setRoundRadius(nm.M(10.0f));
            rd4Var2.getImageReceiver().n1 = (byte) 2;
            rd4Var2.getImageReceiver().k1 = new ld4(this);
            rd4Var2.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(rd4Var2);
            ie ieVar = this.P;
            ieVar.addView(rd4Var2);
            pd4 pd4Var2 = new pd4(getContext());
            z(pd4Var2, 12, aje.A6);
            pd4Var2.setTextColor(-1);
            pd4Var2.setGravity(17);
            pd4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(pd4Var2);
            ieVar.addView(pd4Var2);
        }
        int i10 = 0;
        while (i10 < arrayList2.size()) {
            cg0 cg0Var = (cg0) arrayList2.get(i10);
            TextView textView5 = (TextView) arrayList3.get(i10);
            cg0Var.setImageDrawable(null);
            boolean z4 = i10 < arrayList6.size() ? z : false;
            cg0Var.setVisibility(z4 ? 0 : 8);
            String E = z4 ? E((xa7) arrayList6.get(i10)) : null;
            pd4 pd4Var3 = (pd4) textView5;
            pd4Var3.c(false, false);
            pd4Var3.a = null;
            textView5.setText(E);
            textView5.setVisibility(TextUtils.isEmpty(E) ? 8 : 0);
            boolean z5 = z4 && h((xa7) arrayList6.get(i10));
            rd4 rd4Var3 = (rd4) cg0Var;
            boolean z6 = z4 && xa7.Y4(((xa7) arrayList6.get(i10)).k) && !z5;
            if (rd4Var3.K != z6) {
                rd4Var3.K = z6;
                rd4Var3.invalidate();
            }
            xa7 xa7Var3 = z5 ? (xa7) arrayList6.get(i10) : null;
            rd4Var3.L = i3;
            if (rd4Var3.M != xa7Var3) {
                rd4Var3.M = xa7Var3;
                if (xa7Var3 == null) {
                    m92.e(rd4Var3);
                }
            }
            i10++;
            z = true;
        }
        nm.r(this.R0);
        setContentDescription(str + ", " + ((Object) textView2.getText()) + ", " + ((Object) this.w.getText()));
        td4 td4Var = this.T;
        if (td4Var != null) {
            nt7 nt7Var = (nt7) td4Var;
            st7 st7Var = nt7Var.F3;
            pt7 pt7Var = (pt7) st7Var.Z.get(st7.I1(nt7Var.q3, xa7Var));
            if (pt7Var == null) {
                pt7Var = st7Var.Y;
            }
            this.h0 = Math.max(0.0f, Math.min(1.0f, pt7Var.a));
            nt7 nt7Var2 = (nt7) this.T;
            pt7 pt7Var2 = (pt7) nt7Var2.F3.a0.get(st7.I1(nt7Var2.q3, xa7Var));
            this.i0 = Math.max(0.0f, Math.min(1.0f, pt7Var2 != null ? pt7Var2.a : 0.0f));
        }
        if (this.h0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        cke.X(textView, i2, this.b);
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
