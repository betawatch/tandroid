// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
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
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ya4 extends FrameLayout implements aw5 {
    public final zd E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public wa4 I;
    public s67 J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public boolean P;
    public int Q;
    public float R;
    public float S;
    public float T;
    public int U;
    public int V;
    public int W;
    public final int a;
    public int a0;
    public final wqb b;
    public int b0;
    public final df0 c;
    public int c0;
    public final df0[] d;
    public int[] d0;
    public final TextView[] e;
    public int[] e0;
    public final TextView f;
    public String[] f0;
    public float g0;
    public final TextView h;
    public boolean h0;
    public final Paint i0;
    public final TextPaint j0;
    public Drawable k0;
    public boolean l0;
    public boolean m0;
    public final TextView n;
    public boolean n0;
    public final TextView r;
    public final TextView s;
    public final b6 w;
    public final b31 x;
    public final HorizontalScrollView y;

    /* JADX WARN: Multi-variable type inference failed */
    public ya4(int i, wqb wqbVar, Context context) {
        super(context);
        this.d = new df0[3];
        this.e = new TextView[2];
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.T = 1.0f;
        int i2 = 0;
        Object[] objArr = 0;
        this.d0 = new int[0];
        this.e0 = new int[0];
        this.f0 = new String[0];
        byte b = 1;
        this.i0 = new Paint(1);
        this.j0 = new TextPaint(1);
        this.a = i;
        this.b = wqbVar;
        setWillNotDraw(false);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(8.0f));
        addView(df0Var);
        int i3 = brb.G6;
        TextView q = q(context, 15, i3);
        this.f = q;
        op7.i(q);
        q.setTypeface(hm.o());
        q.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        q.setEllipsize(truncateAt);
        addView(q);
        int i4 = brb.q9;
        TextView q2 = q(context, 13, i4);
        this.h = q2;
        q2.setSingleLine(true);
        addView(q2);
        TextView q3 = q(context, 13, i4);
        this.n = q3;
        q3.setSingleLine(true);
        q3.setCompoundDrawablePadding(hm.L(3.0f));
        Drawable mutate = context.getDrawable(R.drawable.msg_views).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(brb.v0(i4, wqbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        q3.setCompoundDrawables(mutate, null, null, null);
        addView(q3);
        TextView q4 = q(context, 15, brb.g9);
        this.r = q4;
        op7.i(q4);
        q4.setMaxLines(3);
        q4.setEllipsize(truncateAt);
        q4.setGravity((nd6.a0 ? 5 : 3) | 48);
        addView(q4);
        b6 b6Var = new b6(context, (byte) 13);
        this.w = b6Var;
        b31 b31Var = new b31(context, wqbVar, (byte) 3);
        this.x = b31Var;
        b31Var.setOnLinkPressListener(new ua4(this, objArr == true ? 1 : 0));
        b31Var.setTextSize(16.0f);
        asb.X(b31Var, i3, wqbVar);
        b31Var.setLinkTextColor(brb.v0(brb.J6, wqbVar));
        b31Var.setIncludeFontPadding(false);
        b31Var.setGravity((nd6.a0 ? 5 : 3) | 48);
        op7.i(b31Var);
        b6Var.addView(b31Var);
        addView(b6Var);
        TextView q5 = q(context, 15, brb.n6);
        this.s = q5;
        q5.setText(nd6.M0(2131745035, null));
        q5.setSingleLine(true);
        addView(q5);
        zd zdVar = new zd((byte) 20, context, this);
        this.E = zdVar;
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.y = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setLayoutDirection(0);
        horizontalScrollView.addView(zdVar, new FrameLayout.LayoutParams(-2, -1));
        horizontalScrollView.setVisibility(4);
        horizontalScrollView.setOnScrollChangeListener(new dw(this, b));
        addView(horizontalScrollView);
        int i5 = 0;
        while (true) {
            df0[] df0VarArr = this.d;
            if (i5 >= df0VarArr.length) {
                break;
            }
            df0 df0Var2 = new df0(context);
            df0VarArr[i5] = df0Var2;
            df0Var2.setRoundRadius(hm.L(8.0f));
            df0Var2.getImageReceiver().l1 = (byte) 1;
            addView(df0Var2);
            i5++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 >= textViewArr.length) {
                this.j0.setTextSize(hm.L(12.0f));
                this.j0.setTypeface(hm.o());
                this.j0.setColor(-1);
                return;
            } else {
                TextView d = d(context);
                textViewArr[i2] = d;
                addView(d);
                i2++;
            }
        }
    }

    public static float b(s67 s67Var) {
        int i;
        int i2;
        TLRPC.WebPage webPage;
        TLRPC.Document F0 = s67Var.F0();
        if (F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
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
            TLRPC.MessageMedia n1 = s67.n1(s67Var.k);
            TLRPC.Photo photo = n1 != null ? n1.photo : null;
            if (photo == null && n1 != null && (webPage = n1.webpage) != null) {
                photo = webPage.photo;
            }
            ArrayList<TLRPC.PhotoSize> arrayList2 = photo != null ? photo.sizes : F0 != null ? F0.thumbs : null;
            TLRPC.PhotoSize w = arrayList2 != null ? ad4.w(arrayList2, hm.Y0(false), false, null, false) : null;
            if (w != null) {
                i = w.w;
                i2 = w.h;
            }
        }
        if (i <= 0 || i2 <= 0) {
            return 1.0f;
        }
        return i / i2;
    }

    public static int g() {
        return hm.L(nd6.a0 ? 14.0f : 60.0f);
    }

    public static boolean h(s67 s67Var) {
        TLRPC.WebPage webPage;
        if (s67Var.I1 != null) {
            return true;
        }
        TLRPC.MessageMedia n1 = s67.n1(s67Var.k);
        TLRPC.Photo photo = n1 != null ? n1.photo : null;
        if (photo == null && n1 != null && (webPage = n1.webpage) != null) {
            photo = webPage.photo;
        }
        if (photo != null) {
            return !photo.sizes.isEmpty();
        }
        TLRPC.Document F0 = s67Var.F0();
        return (F0 == null || F0.thumbs.isEmpty()) ? false : true;
    }

    public static float k(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static void l(View view, float f) {
        Shader.TileMode tileMode;
        RenderEffect createBlurEffect;
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        float L = hm.L(10.0f) * f;
        if (L < 1.0f) {
            createBlurEffect = null;
        } else {
            tileMode = Shader.TileMode.DECAL;
            createBlurEffect = RenderEffect.createBlurEffect(L, L, tileMode);
        }
        view.setRenderEffect(createBlurEffect);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean n(df0 df0Var, s67 s67Var, int i, boolean z, String str, boolean z2) {
        BitmapDrawable bitmapDrawable;
        ep5 ep5Var;
        ep5 ep5Var2;
        String str2;
        String o;
        TLRPC.WebPage webPage;
        BitmapDrawable bitmapDrawable2 = s67Var.I1;
        TLRPC.MessageMedia n1 = s67.n1(s67Var.k);
        ep5 ep5Var3 = null;
        TLRPC.Photo photo = n1 != null ? n1.photo : null;
        TLRPC.Document F0 = s67Var.F0();
        if (photo == null && n1 != null && (webPage = n1.webpage) != null) {
            photo = webPage.photo;
        }
        if (photo != null) {
            TLRPC.PhotoSize w = ad4.w(photo.sizes, i, z, null, true);
            ep5Var = w != null ? ep5.i(w, photo) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = dp5.i(photo.sizes);
            }
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize w2 = z2 ? ad4.w(arrayList, hm.L(72.0f), true, null, true) : ad4.w(arrayList, 40, false, null, false);
            if (w2 != null && w2 != w) {
                ep5Var3 = ep5.i(w2, photo);
            }
        } else {
            if (F0 == null) {
                bitmapDrawable = bitmapDrawable2;
                ep5Var = null;
                ep5Var2 = null;
                if (ep5Var != null && bitmapDrawable == null && ep5Var2 == null) {
                    return false;
                }
                if (z2) {
                    str2 = str;
                    o = te4.o(str2, "_b");
                } else {
                    o = "72_72";
                    str2 = str;
                }
                df0Var.a.Z(ep5Var, str2, ep5Var2, o, bitmapDrawable, 0L, null, s67Var, 1);
                df0Var.f();
                return true;
            }
            TLRPC.PhotoSize w3 = ad4.w(F0.thumbs, i, z, null, true);
            ep5Var = w3 != null ? ep5.c(w3, F0) : null;
            if (bitmapDrawable2 == null) {
                bitmapDrawable2 = dp5.i(F0.thumbs);
            }
            ArrayList<TLRPC.PhotoSize> arrayList2 = F0.thumbs;
            TLRPC.PhotoSize w4 = z2 ? ad4.w(arrayList2, hm.L(72.0f), true, null, true) : ad4.w(arrayList2, 40, false, null, false);
            if (w4 != null && w4 != w3) {
                ep5Var3 = ep5.c(w4, F0);
            }
        }
        bitmapDrawable = bitmapDrawable2;
        ep5Var2 = ep5Var3;
        if (ep5Var != null) {
        }
        if (z2) {
        }
        df0Var.a.Z(ep5Var, str2, ep5Var2, o, bitmapDrawable, 0L, null, s67Var, 1);
        df0Var.f();
        return true;
    }

    public static String r(s67 s67Var) {
        TLRPC.Document F0 = s67Var.F0();
        if (s67.K4(s67Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return hm.g0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.text.Spannable] */
    public static CharSequence s(int i, TextPaint textPaint, CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        charSequence2 = charSequence;
        if (charSequence != null && i > 0) {
            SpannableStringBuilder spannableStringBuilder = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableStringBuilder(charSequence);
            spannableStringBuilder.setSpan(new xa4(textPaint.getFontMetricsInt(), i), 0, spannableStringBuilder.length(), 18);
            charSequence2 = spannableStringBuilder;
        }
        return charSequence2;
    }

    public final void a(boolean z) {
        int L = hm.L(8.0f);
        df0[] df0VarArr = this.d;
        if (!z) {
            df0VarArr[0].getImageReceiver().r0(L, 0, 0, L);
            df0VarArr[1].getImageReceiver().r0(0, L, 0, 0);
            df0VarArr[2].getImageReceiver().r0(0, 0, L, 0);
        } else {
            for (df0 df0Var : df0VarArr) {
                df0Var.setRoundRadius(L);
            }
        }
    }

    public final void c(Canvas canvas) {
        if (!this.P || this.m0) {
            return;
        }
        float U1 = hm.U1(this.R, hm.L(14.0f), hm.L(60.0f));
        if (nd6.a0) {
            canvas.drawLine(0.0f, getHeight() - 1, getWidth() - U1, getHeight() - 1, brb.j0);
        } else {
            canvas.drawLine(U1, getHeight() - 1, getWidth(), getHeight() - 1, brb.j0);
        }
    }

    public final TextView d(Context context) {
        TextView q = q(context, 12, brb.G6);
        q.setTextColor(-1);
        q.setGravity(17);
        q.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
        q.setBackground(brb.b0(hm.L(4.0f), TLObject.FLAG_31));
        return q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float L;
        float f4 = this.g0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            c(canvas);
            return;
        }
        boolean z = nd6.a0;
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
        int i = brb.Fi;
        wqb wqbVar = this.b;
        int v0 = brb.v0(i, wqbVar);
        Paint paint = this.i0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.k0 == null || this.l0 != this.h0) {
            this.l0 = this.h0;
            Drawable mutate = getContext().getDrawable(this.h0 ? R.drawable.news_expanded : R.drawable.news_compact).mutate();
            this.k0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = nd6.M0(this.h0 ? 2131747962 : 2131747965, null);
        float min = Math.min(1.0f, f4 / hm.L(88.0f));
        if (z) {
            f3 = 2.0f;
            L = width - (hm.L(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            L = hm.L(88.0f) / 2.0f;
        }
        float f7 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float R1 = hm.R1(0.6f, 1.0f, min) * (min >= 1.0f ? 1.1f : 1.0f);
        int L2 = hm.L(24.0f);
        canvas.save();
        canvas.scale(R1, R1, L, f7 - hm.L(8.0f));
        float f8 = L2 / f3;
        this.k0.setBounds((int) (L - f8), (int) ((f7 - hm.L(8.0f)) - f8), (int) (L + f8), (int) ((f7 - hm.L(8.0f)) + f8));
        int i2 = (int) (min * 255.0f);
        this.k0.setAlpha(i2);
        this.k0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.j0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, L - (textPaint.measureText(M0) / f3), f7 + hm.L(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(brb.v0(brb.d6, wqbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        c(canvas);
        canvas.restore();
    }

    @Override // aw5
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override // aw5
    public final void f(Canvas canvas, float f) {
        this.m0 = true;
        draw(canvas);
        this.m0 = false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<s67> getMedia() {
        return this.H;
    }

    public s67 getMessage() {
        return this.J;
    }

    public int getMorphHeight() {
        return Math.round(hm.U1(this.R, this.U, this.V));
    }

    public float getProgress() {
        return this.R;
    }

    public final boolean i(int i) {
        if (this.R < 1.0f) {
            return false;
        }
        ArrayList arrayList = this.F;
        return i < arrayList.size() && ((df0) arrayList.get(i)).getImageReceiver().C();
    }

    public final void j(View view, float f, float f2, float f3) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.setPivotX(nd6.a0 ? measuredWidth : 0.0f);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (nd6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int round = Math.round(f);
        int round2 = Math.round(f2);
        view.layout(round, round2, measuredWidth + round, measuredHeight + round2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0417 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0516 A[LOOP:10: B:251:0x0508->B:253:0x0516, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0568 A[EDGE_INSN: B:254:0x0568->B:255:0x0568 BREAK  A[LOOP:10: B:251:0x0508->B:253:0x0516], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04a7 A[ADDED_TO_REGION, EDGE_INSN: B:293:0x04a7->B:216:0x04a7 BREAK  A[LOOP:7: B:202:0x0457->B:213:0x04a4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0223 A[LOOP:2: B:97:0x0221->B:98:0x0223, LOOP_END] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(s67 s67Var, ArrayList arrayList) {
        String str;
        int i;
        int e;
        CharSequence charSequence;
        int i2;
        CharSequence charSequence2;
        int i3;
        int i4;
        int length;
        int i5;
        int i6;
        int i7;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i8;
        CharSequence charSequence3;
        boolean isEmpty;
        boolean z;
        int i9;
        CharSequence charSequence4;
        int i10;
        int size2;
        TextView[] textViewArr;
        df0[] df0VarArr;
        int i11;
        int i12;
        ArrayList arrayList4;
        int size3;
        int size4;
        ArrayList arrayList5;
        int i13;
        wa4 wa4Var;
        int i14;
        CharSequence v1;
        int indexOf;
        ?? v12;
        boolean z2;
        Object[] objArr;
        TextView textView;
        boolean h;
        this.J = s67Var;
        TLRPC.Message message = s67Var.k;
        long B0 = s67.B0(message);
        int i15 = this.a;
        TLObject N0 = B0 < 0 ? ye7.t1(i15).N0(Long.valueOf(-B0)) : ye7.t1(i15).Y1(Long.valueOf(B0));
        rc0 rc0Var = new rc0((wqb) null);
        if (N0 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) N0;
            rc0Var.p(chat);
            str = chat.title;
            i = de2.F(chat);
        } else if (N0 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) N0;
            rc0Var.q(user);
            str = nec.r(user);
            i = nec.f(user);
        } else {
            str = "";
            i = 0;
        }
        wqb wqbVar = this.b;
        if (i < 7) {
            e = brb.v0(brb.r8[i], wqbVar);
        } else {
            pe7 pe7Var = ye7.t1(i15).F3;
            oe7 d = pe7Var != null ? pe7Var.d(i) : null;
            e = d != null ? d.e(0, wqbVar) : brb.v0(brb.r8[0], wqbVar);
        }
        this.Q = e;
        this.c.g(N0, rc0Var);
        ArrayList arrayList6 = s67Var.a2;
        if (arrayList6 == null || arrayList6.isEmpty() || (charSequence = hm.v1(str, arrayList6, wqbVar)) == null) {
            charSequence = str;
        }
        TextView textView2 = this.f;
        textView2.setText(uw3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        String P = (currentTimeMillis < 3600 || currentTimeMillis >= 86400) ? nd6.P(j) : nd6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        TextView textView3 = this.h;
        textView3.setText(P);
        int i16 = message.views;
        String S = i16 > 0 ? nd6.S(null, i16) : null;
        TextView textView4 = this.n;
        textView4.setText(S);
        textView4.setVisibility(message.views > 0 ? 0 : 8);
        boolean z3 = TextUtils.isEmpty(message.message) && message.rich_message == null;
        if (!z3 || message.media == null || s67Var.F3()) {
            i2 = -1;
        } else {
            TLRPC.MessageMedia messageMedia = s67Var.k.media;
            i2 = ((messageMedia instanceof TLRPC.TL_messageMediaPoll) || (messageMedia instanceof TLRPC.TL_messageMediaToDo) || (messageMedia instanceof TLRPC.TL_messageMediaGame) || (messageMedia instanceof TLRPC.TL_messageMediaInvoice)) ? brb.o9 : (s67Var.D != 14 || (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) || (arrayList != null && arrayList.size() > 1)) ? brb.p9 : brb.o9;
        }
        if (!TextUtils.isEmpty(message.message)) {
            charSequence2 = message.message;
        } else if (arrayList == null || arrayList.size() <= 1) {
            charSequence2 = s67Var.D == 14 ? b10.j("🎧 \u2068", s67Var.w1(true), " - ", s67Var.y1(true), "\u2069") : s67Var.v;
        } else {
            int size5 = arrayList.size();
            int i17 = 0;
            boolean z4 = false;
            while (i17 < size5) {
                Object obj = arrayList.get(i17);
                i17++;
                s67 s67Var2 = (s67) obj;
                z4 |= s67.K4(s67Var2.k) || s67Var2.g4();
            }
            charSequence2 = nd6.G(arrayList.size(), z4 ? "Media" : "Photos", new Object[0]);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2 != null ? charSequence2 : "");
        if (!z3 && s67Var.z != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                int size6 = arrayList.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size6) {
                        h = false;
                        break;
                    }
                    Object obj2 = arrayList.get(i18);
                    i18++;
                    if (h((s67) obj2)) {
                        h = true;
                        break;
                    }
                }
            } else {
                h = h(s67Var);
            }
            if (!h) {
                i3 = 0;
                spannableStringBuilder.insert(0, (CharSequence) (s67.K4(s67Var.k) ? "📹 " : s67.Q4(s67Var.k) ? "🎤 " : s67Var.I3() ? "🎧 " : s67.R3(s67Var.k) ? "🖼 " : "📎 "));
                rw3[] rw3VarArr = (rw3[]) spannableStringBuilder.getSpans(i3, spannableStringBuilder.length(), rw3.class);
                for (rw3 rw3Var : rw3VarArr) {
                    spannableStringBuilder.removeSpan(rw3Var);
                }
                for (i4 = 0; i4 < spannableStringBuilder.length(); i4++) {
                    if (spannableStringBuilder.charAt(i4) == '\n') {
                        spannableStringBuilder.replace(i4, i4 + 1, (CharSequence) " ");
                    }
                }
                if (!TextUtils.isEmpty(message.message)) {
                    s67.b(spannableStringBuilder, message.entities, false, true, false, false, 0);
                }
                Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Object.class);
                length = spans.length;
                i5 = 0;
                while (i5 < length) {
                    Object obj3 = spans[i5];
                    if ((obj3 instanceof ClickableSpan) || (obj3 instanceof hbc) || (obj3 instanceof TypefaceSpan) || (obj3 instanceof ql2) || (obj3 instanceof ml2) || (obj3 instanceof f49) || (obj3 instanceof ParagraphStyle)) {
                        z2 = z3;
                        objArr = spans;
                        textView = textView3;
                        spannableStringBuilder.removeSpan(obj3);
                    } else if ((obj3 instanceof bbc) || ((obj3 instanceof StyleSpan) && ((StyleSpan) obj3).getStyle() == 1)) {
                        z2 = z3;
                        objArr = spans;
                        textView = textView3;
                        spannableStringBuilder.removeSpan(obj3);
                    } else {
                        if (obj3 instanceof tpb) {
                            spb spbVar = ((tpb) obj3).b;
                            z2 = z3;
                            if (spbVar.b() == hm.o()) {
                                int spanStart = spannableStringBuilder.getSpanStart(obj3);
                                int spanEnd = spannableStringBuilder.getSpanEnd(obj3);
                                objArr = spans;
                                int spanFlags = spannableStringBuilder.getSpanFlags(obj3);
                                textView = textView3;
                                spb spbVar2 = new spb(spbVar);
                                spbVar2.a &= -2;
                                spannableStringBuilder.removeSpan(obj3);
                                if (spbVar2.a != 0) {
                                    spannableStringBuilder.setSpan(new tpb(spbVar2, 0), spanStart, spanEnd, spanFlags);
                                }
                            }
                        } else {
                            z2 = z3;
                        }
                        objArr = spans;
                        textView = textView3;
                    }
                    i5++;
                    z3 = z2;
                    spans = objArr;
                    textView3 = textView;
                }
                boolean z5 = z3;
                TextView textView5 = textView3;
                if (i2 < 0) {
                    i6 = 0;
                    spannableStringBuilder.setSpan(new kp4(i2, wqbVar), 0, spannableStringBuilder.length(), 33);
                } else {
                    i6 = 0;
                }
                if (arrayList6 != null && !arrayList6.isEmpty()) {
                    indexOf = spannableStringBuilder.toString().toLowerCase().indexOf((String) arrayList6.get(i6));
                    if (indexOf > 40) {
                        int i19 = indexOf - 20;
                        while (true) {
                            if (i19 >= indexOf) {
                                break;
                            }
                            if (Character.isWhitespace(spannableStringBuilder.charAt(i19))) {
                                spannableStringBuilder.delete(0, i19 + 1);
                                spannableStringBuilder.insert(0, (CharSequence) "…");
                                break;
                            }
                            i19++;
                        }
                    }
                    v12 = hm.v1(spannableStringBuilder, arrayList6, wqbVar);
                    if (v12 != 0) {
                        spannableStringBuilder = v12;
                    }
                }
                TextView textView6 = this.r;
                textView6.setText(s((int) (hm.L(19.0f) - textView6.getPaint().getFontSpacing()), textView6.getPaint(), uw3.m(spannableStringBuilder, textView6.getPaint().getFontMetricsInt(), false, null, 0)));
                this.T = 1.0f;
                if (arrayList == null) {
                    i7 = 1;
                    if (arrayList.size() > 1) {
                        arrayList2 = arrayList;
                        arrayList3 = this.H;
                        arrayList3.clear();
                        size = arrayList2.size();
                        i8 = 0;
                        while (i8 < size) {
                            Object obj4 = arrayList2.get(i8);
                            i8++;
                            s67 s67Var3 = (s67) obj4;
                            if (h(s67Var3)) {
                                arrayList3.add(s67Var3);
                            }
                        }
                        if (!TextUtils.isEmpty(message.message)) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(message.message);
                            s67.b(spannableStringBuilder2, message.entities, false, true, false, false, 0);
                            charSequence3 = spannableStringBuilder2;
                        } else if (!z5 || arrayList3.isEmpty()) {
                            charSequence3 = s67Var.v;
                            if (i2 >= 0 && !TextUtils.isEmpty(charSequence3)) {
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(charSequence3);
                                spannableStringBuilder3.setSpan(new kp4(i2, wqbVar), 0, spannableStringBuilder3.length(), 33);
                                charSequence3 = spannableStringBuilder3;
                            }
                        } else {
                            charSequence3 = null;
                        }
                        isEmpty = TextUtils.isEmpty(charSequence3);
                        this.L = !isEmpty;
                        if (!isEmpty && arrayList6 != null && !arrayList6.isEmpty() && (v1 = hm.v1(charSequence3, arrayList6, wqbVar)) != null) {
                            charSequence3 = v1;
                        }
                        z = this.L;
                        b31 b31Var = this.x;
                        if (z) {
                            i9 = 0;
                            charSequence4 = s(hm.L(1.0f), b31Var.getPaint(), new SpannableStringBuilder(uw3.m(charSequence3, b31Var.getPaint().getFontMetricsInt(), false, null, 0)));
                        } else {
                            i9 = 0;
                            charSequence4 = null;
                        }
                        b31Var.setText(charSequence4);
                        b31Var.setAlpha(1.0f);
                        this.O = i9;
                        i10 = 0;
                        while (true) {
                            size2 = arrayList2.size();
                            textViewArr = this.e;
                            df0VarArr = this.d;
                            if (i10 >= size2 || (i14 = this.O) >= df0VarArr.length) {
                                break;
                            }
                            df0 df0Var = df0VarArr[i14];
                            df0Var.setImageDrawable(null);
                            if (n(df0Var, (s67) arrayList2.get(i10), hm.L(72.0f), true, "72_72", false)) {
                                int i20 = this.O;
                                if (i20 < textViewArr.length) {
                                    textViewArr[i20].setText(r((s67) arrayList2.get(i10)));
                                }
                                this.O++;
                            }
                            i10++;
                        }
                        this.K = this.O > 0;
                        i11 = 0;
                        while (i11 < df0VarArr.length) {
                            df0VarArr[i11].setVisibility(i11 < this.O ? 0 : 8);
                            if (i11 >= this.O) {
                                df0VarArr[i11].setImageDrawable(null);
                            }
                            i11++;
                        }
                        boolean z6 = this.O < 3;
                        this.N = z6;
                        a(z6);
                        i12 = 0;
                        while (i12 < textViewArr.length) {
                            TextView textView7 = textViewArr[i12];
                            int i21 = this.O;
                            textView7.setVisibility((i12 >= i21 || i21 > 2 || TextUtils.isEmpty(textView7.getText())) ? 8 : 0);
                            i12++;
                        }
                        this.M = false;
                        this.y.scrollTo(0, 0);
                        while (true) {
                            arrayList4 = this.F;
                            size3 = arrayList4.size();
                            size4 = arrayList3.size();
                            arrayList5 = this.G;
                            if (size3 >= size4) {
                                break;
                            }
                            df0 df0Var2 = new df0(getContext());
                            df0Var2.setRoundRadius(hm.L(10.0f));
                            df0Var2.getImageReceiver().l1 = (byte) 2;
                            df0Var2.getImageReceiver().h1 = new ks3(this, (byte) 19);
                            df0Var2.setTag(Integer.valueOf(arrayList4.size()));
                            arrayList4.add(df0Var2);
                            zd zdVar = this.E;
                            zdVar.addView(df0Var2);
                            TextView d2 = d(getContext());
                            d2.setTag(Integer.valueOf(arrayList5.size()));
                            arrayList5.add(d2);
                            zdVar.addView(d2);
                        }
                        i13 = 0;
                        while (i13 < arrayList4.size()) {
                            df0 df0Var3 = (df0) arrayList4.get(i13);
                            TextView textView8 = (TextView) arrayList5.get(i13);
                            df0Var3.setImageDrawable(null);
                            boolean z7 = i13 < arrayList3.size();
                            df0Var3.setVisibility(z7 ? 0 : 8);
                            String r = z7 ? r((s67) arrayList3.get(i13)) : null;
                            textView8.setText(r);
                            textView8.setVisibility(TextUtils.isEmpty(r) ? 8 : 0);
                            i13++;
                        }
                        setContentDescription(str + ", " + ((Object) textView5.getText()) + ", " + ((Object) textView6.getText()));
                        wa4Var = this.I;
                        if (wa4Var != null) {
                            no7 no7Var = (no7) wa4Var;
                            qo7 qo7Var = no7Var.z3;
                            po7 po7Var = (po7) qo7Var.V.get(qo7.z0(no7Var.n3, s67Var));
                            if (po7Var == null) {
                                po7Var = qo7Var.U;
                            }
                            this.R = Math.max(0.0f, Math.min(1.0f, po7Var.a));
                            no7 no7Var2 = (no7) this.I;
                            po7 po7Var2 = (po7) no7Var2.z3.W.get(qo7.z0(no7Var2.n3, s67Var));
                            this.S = Math.max(0.0f, Math.min(1.0f, po7Var2 != null ? po7Var2.a : 0.0f));
                        }
                        requestLayout();
                    }
                } else {
                    i7 = 1;
                }
                arrayList2 = new ArrayList(i7);
                arrayList2.add(s67Var);
                arrayList3 = this.H;
                arrayList3.clear();
                size = arrayList2.size();
                i8 = 0;
                while (i8 < size) {
                }
                if (!TextUtils.isEmpty(message.message)) {
                }
                isEmpty = TextUtils.isEmpty(charSequence3);
                this.L = !isEmpty;
                if (!isEmpty) {
                    charSequence3 = v1;
                }
                z = this.L;
                b31 b31Var2 = this.x;
                if (z) {
                }
                b31Var2.setText(charSequence4);
                b31Var2.setAlpha(1.0f);
                this.O = i9;
                i10 = 0;
                while (true) {
                    size2 = arrayList2.size();
                    textViewArr = this.e;
                    df0VarArr = this.d;
                    if (i10 >= size2) {
                        break;
                    } else {
                        break;
                    }
                    i10++;
                }
                this.K = this.O > 0;
                i11 = 0;
                while (i11 < df0VarArr.length) {
                }
                if (this.O < 3) {
                }
                this.N = z6;
                a(z6);
                i12 = 0;
                while (i12 < textViewArr.length) {
                }
                this.M = false;
                this.y.scrollTo(0, 0);
                while (true) {
                    arrayList4 = this.F;
                    size3 = arrayList4.size();
                    size4 = arrayList3.size();
                    arrayList5 = this.G;
                    if (size3 >= size4) {
                    }
                    df0 df0Var22 = new df0(getContext());
                    df0Var22.setRoundRadius(hm.L(10.0f));
                    df0Var22.getImageReceiver().l1 = (byte) 2;
                    df0Var22.getImageReceiver().h1 = new ks3(this, (byte) 19);
                    df0Var22.setTag(Integer.valueOf(arrayList4.size()));
                    arrayList4.add(df0Var22);
                    zd zdVar2 = this.E;
                    zdVar2.addView(df0Var22);
                    TextView d22 = d(getContext());
                    d22.setTag(Integer.valueOf(arrayList5.size()));
                    arrayList5.add(d22);
                    zdVar2.addView(d22);
                }
                i13 = 0;
                while (i13 < arrayList4.size()) {
                }
                setContentDescription(str + ", " + ((Object) textView5.getText()) + ", " + ((Object) textView6.getText()));
                wa4Var = this.I;
                if (wa4Var != null) {
                }
                requestLayout();
            }
        }
        i3 = 0;
        rw3[] rw3VarArr2 = (rw3[]) spannableStringBuilder.getSpans(i3, spannableStringBuilder.length(), rw3.class);
        while (r10 < r9) {
        }
        while (i4 < spannableStringBuilder.length()) {
        }
        if (!TextUtils.isEmpty(message.message)) {
        }
        Object[] spans2 = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Object.class);
        length = spans2.length;
        i5 = 0;
        while (i5 < length) {
        }
        boolean z52 = z3;
        TextView textView52 = textView3;
        if (i2 < 0) {
        }
        if (arrayList6 != null) {
            indexOf = spannableStringBuilder.toString().toLowerCase().indexOf((String) arrayList6.get(i6));
            if (indexOf > 40) {
            }
            v12 = hm.v1(spannableStringBuilder, arrayList6, wqbVar);
            if (v12 != 0) {
            }
        }
        TextView textView62 = this.r;
        textView62.setText(s((int) (hm.L(19.0f) - textView62.getPaint().getFontSpacing()), textView62.getPaint(), uw3.m(spannableStringBuilder, textView62.getPaint().getFontMetricsInt(), false, null, 0)));
        this.T = 1.0f;
        if (arrayList == null) {
        }
        arrayList2 = new ArrayList(i7);
        arrayList2.add(s67Var);
        arrayList3 = this.H;
        arrayList3.clear();
        size = arrayList2.size();
        i8 = 0;
        while (i8 < size) {
        }
        if (!TextUtils.isEmpty(message.message)) {
        }
        isEmpty = TextUtils.isEmpty(charSequence3);
        this.L = !isEmpty;
        if (!isEmpty) {
        }
        z = this.L;
        b31 b31Var22 = this.x;
        if (z) {
        }
        b31Var22.setText(charSequence4);
        b31Var22.setAlpha(1.0f);
        this.O = i9;
        i10 = 0;
        while (true) {
            size2 = arrayList2.size();
            textViewArr = this.e;
            df0VarArr = this.d;
            if (i10 >= size2) {
            }
            i10++;
        }
        this.K = this.O > 0;
        i11 = 0;
        while (i11 < df0VarArr.length) {
        }
        if (this.O < 3) {
        }
        this.N = z6;
        a(z6);
        i12 = 0;
        while (i12 < textViewArr.length) {
        }
        this.M = false;
        this.y.scrollTo(0, 0);
        while (true) {
            arrayList4 = this.F;
            size3 = arrayList4.size();
            size4 = arrayList3.size();
            arrayList5 = this.G;
            if (size3 >= size4) {
            }
            df0 df0Var222 = new df0(getContext());
            df0Var222.setRoundRadius(hm.L(10.0f));
            df0Var222.getImageReceiver().l1 = (byte) 2;
            df0Var222.getImageReceiver().h1 = new ks3(this, (byte) 19);
            df0Var222.setTag(Integer.valueOf(arrayList4.size()));
            arrayList4.add(df0Var222);
            zd zdVar22 = this.E;
            zdVar22.addView(df0Var222);
            TextView d222 = d(getContext());
            d222.setTag(Integer.valueOf(arrayList5.size()));
            arrayList5.add(d222);
            zdVar22.addView(d222);
        }
        i13 = 0;
        while (i13 < arrayList4.size()) {
        }
        setContentDescription(str + ", " + ((Object) textView52.getText()) + ", " + ((Object) textView62.getText()));
        wa4Var = this.I;
        if (wa4Var != null) {
        }
        requestLayout();
    }

    public final void o(boolean z, float f) {
        if (this.g0 == f && this.h0 == z) {
            return;
        }
        this.g0 = f;
        this.h0 = z;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        boolean z2;
        HorizontalScrollView horizontalScrollView;
        df0[] df0VarArr;
        int i6;
        boolean z3;
        float y;
        int i7;
        boolean z4;
        HorizontalScrollView horizontalScrollView2;
        float f;
        df0[] df0VarArr2;
        boolean z5;
        int measuredWidth = getMeasuredWidth();
        float f2 = this.R;
        boolean z6 = nd6.a0;
        df0 df0Var = this.c;
        df0Var.setRoundRadius((int) (df0Var.getMeasuredWidth() / 2.0f));
        j(df0Var, hm.L(14.0f), hm.U1(f2, hm.L(10.0f), hm.L(12.0f)), 1.0f);
        float R1 = hm.R1(0.8666667f, 1.0f, this.R);
        TextView textView = this.f;
        textView.setTextColor(co2.f(f2, brb.v0(brb.G6, this.b), this.Q));
        j(textView, hm.U1(f2, hm.L(36.0f), hm.L(60.0f)), hm.U1(f2, hm.L(18.0f), hm.L(22.0f)) - ((textView.getMeasuredHeight() * R1) / 2.0f), R1);
        float L = hm.L(36.0f) + (textView.getMeasuredWidth() * R1) + hm.L(6.0f);
        int L2 = measuredWidth - hm.L(14.0f);
        View view = this.h;
        float R12 = hm.R1(L, L2 - view.getMeasuredWidth(), f2);
        j(view, R12, hm.U1(f2, hm.L(18.0f), hm.L(22.0f)) - (view.getMeasuredHeight() / 2.0f), 1.0f);
        float R13 = hm.R1(0.7f, 1.0f, f2);
        float L3 = R12 - hm.L(10.0f);
        View view2 = this.n;
        j(view2, L3 - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + (hm.U1(f2, hm.L(18.0f), hm.L(22.0f)) - (view.getMeasuredHeight() / 2.0f)), 1.0f);
        view2.setPivotX(nd6.a0 ? 0.0f : view2.getMeasuredWidth());
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(R13);
        view2.setScaleY(R13);
        view2.setAlpha(f2);
        float U1 = hm.U1(f2, hm.L(14.0f), hm.L(60.0f));
        float U12 = hm.U1(f2, hm.L(31.0f), hm.L(36.0f));
        float k = k(f2, 0.0f, 0.6f);
        float k2 = k(f2, 0.3f, 1.0f);
        float R14 = hm.R1(1.0f, 1.0666667f, f2);
        View view3 = this.r;
        j(view3, U1, U12, R14);
        boolean z7 = false;
        view3.setVisibility(k < 1.0f ? 0 : 4);
        view3.setAlpha(this.T * (1.0f - k));
        l(view3, k);
        float R15 = hm.R1(0.875f, 1.0f, f2);
        View view4 = this.w;
        j(view4, U1, U12, R15);
        b31 b31Var = this.x;
        b31Var.layout(0, 0, b31Var.getMeasuredWidth(), b31Var.getMeasuredHeight());
        view4.setAlpha(k2);
        view4.setVisibility((!this.L || k2 <= 0.0f) ? 4 : 0);
        l(view4, 1.0f - k2);
        boolean z8 = true;
        boolean z9 = this.b0 < this.a0;
        float L4 = ((hm.L(4.0f) + view4.getMeasuredHeight()) * R15) + U12;
        View view5 = this.s;
        j(view5, U1, L4, 1.0f);
        float f3 = z9 ? (1.0f - this.S) * k2 : 0.0f;
        view5.setAlpha(f3);
        view5.setVisibility(f3 > 0.0f ? 0 : 4);
        int L5 = this.L ? hm.L(8.0f) + hm.L(36.0f) + view4.getMeasuredHeight() + (z9 ? Math.round((1.0f - this.S) * hm.L(24.0f)) : 0) : hm.L(40.0f);
        HorizontalScrollView horizontalScrollView3 = this.y;
        horizontalScrollView3.layout(0, L5, measuredWidth, horizontalScrollView3.getMeasuredHeight() + L5);
        ArrayList arrayList = this.H;
        boolean z10 = f2 > 0.0f && !arrayList.isEmpty();
        horizontalScrollView3.setVisibility(z10 ? 0 : 4);
        ArrayList arrayList2 = this.F;
        df0[] df0VarArr3 = this.d;
        if (z10 && !this.M && this.e0.length == arrayList.size()) {
            this.M = true;
            float f4 = hm.p;
            if (this.f0.length != arrayList.size()) {
                this.f0 = new String[arrayList.size()];
            }
            int i8 = 0;
            while (i8 < arrayList.size()) {
                String[] strArr = this.f0;
                StringBuilder sb = new StringBuilder();
                boolean z11 = z7;
                sb.append((int) (this.e0[i8] / f4));
                sb.append("_");
                sb.append((int) (this.c0 / f4));
                strArr[i8] = sb.toString();
                s67 s67Var = (s67) arrayList.get(i8);
                if (s67.K4(s67Var.k) && !s67Var.g4()) {
                    boolean z12 = rha.a;
                    if (ga6.e(1024) && !s67Var.x3() && !s67Var.t2() && (s67Var.z0 || s67Var.y0 || (s67Var.B() && sr3.q(this.a).d(s67Var)))) {
                        df0 df0Var2 = (df0) arrayList2.get(i8);
                        String str = this.f0[i8];
                        TLRPC.Document F0 = s67Var.F0();
                        i7 = measuredWidth;
                        z4 = z6;
                        horizontalScrollView2 = horizontalScrollView3;
                        ep5 ep5Var = null;
                        f = f4;
                        df0VarArr2 = df0VarArr3;
                        TLRPC.PhotoSize w = ad4.w(F0.thumbs, hm.Y0(z11), z11, null, true);
                        TLRPC.PhotoSize w2 = ad4.w(F0.thumbs, 40, z11, null, z11);
                        ImageReceiver imageReceiver = df0Var2.getImageReceiver();
                        z5 = true;
                        imageReceiver.x0 = true;
                        imageReceiver.u0 = true;
                        imageReceiver.M(1);
                        ep5 b = ep5.b(F0);
                        ep5 c = ep5.c(w, F0);
                        if (w2 != null && w2 != w) {
                            ep5Var = ep5.c(w2, F0);
                        }
                        imageReceiver.Y(b, "g", c, str, ep5Var, te4.o(str, "_b"), s67Var.I1, F0.size, null, s67Var, 0);
                        imageReceiver.w0(false);
                        i8++;
                        z8 = z5;
                        df0VarArr3 = df0VarArr2;
                        measuredWidth = i7;
                        z6 = z4;
                        horizontalScrollView3 = horizontalScrollView2;
                        f4 = f;
                        z7 = false;
                    }
                }
                i7 = measuredWidth;
                z4 = z6;
                horizontalScrollView2 = horizontalScrollView3;
                f = f4;
                df0VarArr2 = df0VarArr3;
                z5 = z8;
                n((df0) arrayList2.get(i8), s67Var, hm.Y0(z11), false, this.f0[i8], false);
                i8++;
                z8 = z5;
                df0VarArr3 = df0VarArr2;
                measuredWidth = i7;
                z6 = z4;
                horizontalScrollView3 = horizontalScrollView2;
                f4 = f;
                z7 = false;
            }
            i5 = measuredWidth;
            z2 = z6;
            horizontalScrollView = horizontalScrollView3;
            df0VarArr = df0VarArr3;
            z3 = z8;
            for (int i9 = 0; i9 < this.O && i9 < arrayList.size(); i9++) {
                n(df0VarArr[i9], (s67) arrayList.get(i9), hm.Y0(false), false, this.f0[i9], true);
            }
            i6 = 0;
        } else {
            i5 = measuredWidth;
            z2 = z6;
            horizontalScrollView = horizontalScrollView3;
            df0VarArr = df0VarArr3;
            i6 = 0;
            z3 = true;
        }
        int i10 = i6;
        while (i10 < arrayList2.size()) {
            ((df0) arrayList2.get(i10)).setAlpha(i10 < this.O ? i(i10) ? 1.0f : 0.0f : f2);
            ((TextView) this.G.get(i10)).setAlpha(i10 < this.O ? k(f2, 0.6f, 1.0f) : f2);
            i10++;
        }
        boolean z13 = (f2 > 0.0f || this.O < 3) ? z3 : i6;
        if (z13 != this.N) {
            this.N = z13;
            a(z13);
        }
        if (f2 > 0.0f) {
            for (int i11 = i6; i11 < this.O; i11++) {
                df0VarArr[i11].setRoundRadius(Math.round(hm.U1(f2, hm.L(8.0f), hm.L(10.0f))));
            }
        }
        int L6 = hm.L(11.0f);
        if (!z2) {
            L6 = (i5 - L6) - (this.O == 2 ? hm.L(100.0f) : hm.L(72.0f));
        }
        int L7 = hm.L(10.0f);
        int L8 = hm.L(72.0f);
        int D = um8.D(2.0f, hm.L(72.0f), 2);
        int i12 = i6;
        while (true) {
            int i13 = this.O;
            if (i12 >= i13) {
                break;
            }
            float f5 = L7;
            if (i13 >= 3) {
                y = i12 == 0 ? L6 : (L6 + L8) - D;
                if (i12 == 2) {
                    f5 = (L7 + L8) - D;
                }
            } else {
                y = mk9.y(52.0f, i12, L6);
            }
            if (f2 > 0.0f && i12 < this.d0.length) {
                y = hm.R1(y, (g() + this.d0[i12]) - horizontalScrollView.getScrollX(), f2);
                f5 = hm.R1(f5, L5, f2);
            }
            df0 df0Var3 = df0VarArr[i12];
            int round = Math.round(y);
            int round2 = Math.round(f5);
            df0Var3.layout(round, round2, df0Var3.getMeasuredWidth() + round, df0Var3.getMeasuredHeight() + round2);
            df0Var3.setAlpha(i(i12) ? 0.0f : 1.0f);
            i12++;
        }
        int i14 = i6;
        while (true) {
            TextView[] textViewArr = this.e;
            if (i14 >= textViewArr.length) {
                return;
            }
            TextView textView2 = textViewArr[i14];
            df0 df0Var4 = df0VarArr[i14];
            int right = df0Var4.getRight() - hm.L(4.0f);
            int bottom = df0Var4.getBottom() - hm.L(4.0f);
            textView2.layout(right - textView2.getMeasuredWidth(), bottom - hm.L(16.0f), right, bottom);
            textView2.setAlpha(1.0f - k(f2, 0.0f, 0.4f));
            i14++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        float f = this.R;
        int L = size - (this.K ? (this.O == 2 ? hm.L(100.0f) : hm.L(72.0f)) + hm.L(40.0f) : hm.L(25.0f));
        TextView textView = this.h;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        int i4 = TLObject.FLAG_30;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hm.L(57.0f), TLObject.FLAG_31);
        TextView textView2 = this.r;
        textView2.measure(makeMeasureSpec, makeMeasureSpec2);
        this.W = Math.max(1, Math.min(3, textView2.getLineCount()));
        textView2.measure(View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(this.W * 19), TLObject.FLAG_30));
        int D = um8.D(2.0f, hm.L(72.0f), 2);
        this.U = Math.max(hm.L((this.W * 19) + 42), this.K ? hm.L(94.0f) : 0);
        int L2 = size - hm.L(74.0f);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(L2, TLObject.FLAG_30);
        b31 b31Var = this.x;
        b31Var.measure(makeMeasureSpec3, 0);
        this.a0 = this.L ? b31Var.getMeasuredHeight() : 0;
        Layout layout = b31Var.getLayout();
        int lineBottom = (layout == null || layout.getLineCount() <= 10) ? this.a0 : layout.getLineBottom(9);
        this.b0 = lineBottom;
        boolean z = lineBottom < this.a0;
        int round = Math.round(hm.U1(this.S, lineBottom, r6));
        this.w.measure(View.MeasureSpec.makeMeasureSpec(L2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round, TLObject.FLAG_30));
        this.s.measure(0, View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        int round2 = z ? Math.round((1.0f - this.S) * hm.L(24.0f)) : 0;
        ArrayList arrayList = this.H;
        int size2 = arrayList.size();
        if (this.d0.length != size2) {
            this.d0 = new int[size2];
            this.e0 = new int[size2];
        }
        if (size2 == 0) {
            this.c0 = 0;
            i3 = 0;
        } else if (size2 == 1) {
            float b = b((s67) arrayList.get(0));
            float f2 = L2;
            i3 = 0;
            float min = Math.min(f2 / b, Math.min(hm.L(420.0f), f2 * 1.25f));
            this.e0[0] = (int) Math.min(f2, b * min);
            this.c0 = (int) Math.max(min, hm.L(120.0f));
        } else {
            i3 = 0;
            float f3 = L2;
            this.c0 = (int) Math.min(hm.L(220.0f), 0.75f * f3);
            int i5 = 0;
            int i6 = 0;
            while (i5 < size2) {
                float b2 = b((s67) arrayList.get(i5));
                this.d0[i5] = i6;
                int[] iArr = this.e0;
                int i7 = i5;
                float f4 = this.c0;
                iArr[i7] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * b2)));
                i6 = mk9.w(4.0f, this.e0[i7], i6);
                i5 = i7 + 1;
                size2 = size2;
                round = round;
                i4 = TLObject.FLAG_30;
            }
        }
        int i8 = round;
        int i9 = i4;
        this.y.measure(View.MeasureSpec.makeMeasureSpec(size, i9), View.MeasureSpec.makeMeasureSpec(this.c0, i9));
        int L3 = hm.L(36.0f);
        boolean z2 = this.L;
        int i10 = L3 + (z2 ? i8 + round2 : i3);
        if (this.c0 > 0) {
            i10 = (z2 ? hm.L(8.0f) + hm.L(36.0f) + i8 + round2 : hm.L(40.0f)) + this.c0;
        }
        this.V = ow6.e(12.0f, i10, hm.L(60.0f));
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(hm.L(18.0f), TLObject.FLAG_30);
        TextView textView3 = this.n;
        int i11 = i3;
        textView3.measure(i11, makeMeasureSpec4);
        textView.measure(i11, View.MeasureSpec.makeMeasureSpec(hm.L(18.0f), TLObject.FLAG_30));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (hm.U1(f, ow6.x(28.0f, L, ceil), ((L2 - ceil) - (textView3.getVisibility() == 8 ? 0 : hm.L(10.0f) + textView3.getMeasuredWidth())) - hm.L(8.0f)) / hm.R1(0.8666667f, 1.0f, this.R))), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        int round3 = Math.round(hm.U1(f, hm.L(16.0f), hm.L(36.0f)));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(round3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(round3, TLObject.FLAG_30));
        int i12 = 0;
        while (true) {
            df0[] df0VarArr = this.d;
            if (i12 >= df0VarArr.length) {
                break;
            }
            int i13 = this.O;
            int L4 = i13 >= 3 ? D : i13 == 2 ? hm.L(48.0f) : hm.L(72.0f);
            int L5 = (this.O < 3 || i12 <= 0) ? hm.L(72.0f) : D;
            if (i12 < this.O) {
                if (i12 < this.e0.length && f > 0.0f) {
                    L4 = Math.round(hm.U1(f, L4, r9[i12]));
                    L5 = Math.round(hm.U1(f, L5, this.c0));
                }
            }
            df0VarArr[i12].measure(View.MeasureSpec.makeMeasureSpec(L4, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(L5, TLObject.FLAG_30));
            i12++;
        }
        for (TextView textView4 : this.e) {
            textView4.measure(View.MeasureSpec.makeMeasureSpec(this.O == 2 ? hm.L(40.0f) : hm.L(64.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(16.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, Math.round(hm.U1(f, this.U, this.V)));
    }

    public final void p() {
        s67 s67Var;
        wa4 wa4Var = this.I;
        if (wa4Var == null || (s67Var = this.J) == null) {
            return;
        }
        no7 no7Var = (no7) wa4Var;
        qo7 qo7Var = no7Var.z3;
        po7 po7Var = (po7) qo7Var.V.get(qo7.z0(no7Var.n3, s67Var));
        if (po7Var == null) {
            po7Var = qo7Var.U;
        }
        float f = po7Var.a;
        no7 no7Var2 = (no7) this.I;
        po7 po7Var2 = (po7) no7Var2.z3.W.get(qo7.z0(no7Var2.n3, this.J));
        float f2 = po7Var2 != null ? po7Var2.a : 0.0f;
        float max = Math.max(0.0f, Math.min(1.0f, f));
        float max2 = Math.max(0.0f, Math.min(1.0f, f2));
        if (this.R == max && this.S == max2) {
            return;
        }
        this.R = max;
        this.S = max2;
        requestLayout();
        invalidate();
    }

    public final TextView q(Context context, int i, int i2) {
        TextView textView = new TextView(context);
        textView.setTextSize(i);
        asb.X(textView, i2, this.b);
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
        return textView;
    }

    public void setHost(wa4 wa4Var) {
        this.I = wa4Var;
    }

    public void setMessage(s67 s67Var) {
        m(s67Var, null);
    }

    @Override // aw5
    public void setScrimHidden(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}
