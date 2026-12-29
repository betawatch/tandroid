// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Random;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class yib extends FrameLayout implements View.OnClickListener {
    public final sn H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public wib a;
    public wib b;
    public an5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final ag8 h;
    public final y73 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final sn y;

    public yib(Context context, ag8 ag8Var, y73 y73Var) {
        super(context);
        this.a = null;
        this.b = null;
        this.c = null;
        this.e = new Matrix();
        this.f = new float[2];
        this.s = new Rect();
        this.w = new RectF();
        Paint paint = new Paint(1);
        this.x = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        this.I = new Path();
        this.K = false;
        this.h = ag8Var;
        this.n = y73Var;
        this.y = new sn(ag8Var, 0L, 120L, new LinearInterpolator());
        this.H = new sn(ag8Var, 0L, 360L, i63.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(fib fibVar) {
        if (fibVar == null || fibVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fibVar.T0.size(); i++) {
            if (((wdf) fibVar.T0.get(i)).N instanceof wdc) {
                arrayList.add(((wdf) fibVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, sz3 sz3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, sz3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, sz3 sz3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        an5 an5Var = this.c;
        if (an5Var != null) {
            an5Var.f(true);
            this.c = null;
        }
        int i = 0;
        while (true) {
            int childCount = getChildCount();
            frameLayout = this.d;
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (childAt != frameLayout) {
                removeView(childAt);
                i--;
            }
            i++;
        }
        this.b = null;
        this.H.f(true, 0.0f);
        invalidate();
        b(false);
        this.r = arrayList;
        if (arrayList == null) {
            return;
        }
        this.K = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            mdc mdcVar = (mdc) arrayList.get(i2);
            if (mdcVar != null && mdcVar.coordinates != null) {
                if (mdcVar instanceof wdc) {
                    akb akbVar = new akb(getContext(), this, (wdc) mdcVar, sz3Var);
                    if (storyItem != null) {
                        akbVar.c(storyItem.views, false);
                    }
                    u0i.a(akbVar);
                    view = akbVar;
                } else if (mdcVar instanceof zdc) {
                    zdc zdcVar = (zdc) mdcVar;
                    hyf hyfVar = new hyf();
                    hyfVar.c = zdcVar.emoji;
                    hyfVar.d = (float) zdcVar.temperature_c;
                    cl6 cl6Var = new cl6(getContext(), nm.p);
                    cl6Var.setMaxWidth(nm.q.x);
                    cl6Var.setIsVideo(true);
                    cl6Var.d(t9f.w0, hyfVar.c);
                    cl6Var.setText(hyfVar.a());
                    cl6Var.e(3, zdcVar.color);
                    view = new xib(getContext(), cl6Var, mdcVar);
                } else {
                    view = new wib(getContext(), this.h, mdcVar);
                }
                view.setOnClickListener(this);
                addView(view);
                double d = mdcVar.coordinates.w;
            }
        }
        frameLayout.bringToFront();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        RectF rectF;
        float f;
        if (view == this.d) {
            wib wibVar = this.b;
            float e = this.y.e((wibVar == null || !wibVar.s || wibVar.x) ? false : true);
            wib wibVar2 = this.b;
            boolean z = wibVar2 != null && wibVar2.x;
            float e2 = this.H.e(z);
            RectF rectF2 = this.w;
            if (e > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ex7.d4, 31);
                canvas2.drawColor(yle.q1(e, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof wib) {
                        sn snVar = ((wib) childAt).a;
                        wib wibVar3 = this.b;
                        float e3 = snVar.e(childAt == wibVar3 && wibVar3.s);
                        if (e3 > 0.0f) {
                            canvas2.save();
                            rectF.set(childAt.getX(), childAt.getY(), childAt.getX() + childAt.getMeasuredWidth(), childAt.getY() + childAt.getMeasuredHeight());
                            canvas2.rotate(childAt.getRotation(), rectF.centerX(), rectF.centerY());
                            int i2 = (int) (e3 * 255.0f);
                            Paint paint = this.x;
                            paint.setAlpha(i2);
                            canvas2.drawRoundRect(rectF, rectF.height() * 0.2f, rectF.height() * 0.2f, paint);
                            canvas2.restore();
                        }
                    }
                }
                f = 0.2f;
                canvas2.restore();
            } else {
                canvas2 = canvas;
                rectF = rectF2;
                f = 0.2f;
            }
            if ((z || e2 > 0.0f) && this.a != null) {
                Bitmap bitmap = this.J;
                if (bitmap == null) {
                    bitmap = ((yf8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(yle.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    wib wibVar4 = this.a;
                    float V1 = nm.V1(1.0f, (wibVar4.y ? wibVar4.r.a(0.05f) : 1.0f) * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    ndc ndcVar = this.a.b.coordinates;
                    float measuredWidth = (ndcVar.flags & 1) != 0 ? (float) ((ndcVar.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.I.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = nm.P;
                    rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                    int width = this.J.getWidth();
                    int height = this.J.getHeight();
                    Rect rect = this.s;
                    rect.set(0, 0, width, height);
                    canvas2.rotate(-this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    canvas2.drawBitmap(this.J, rect, rectF3, (Paint) null);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(this.a.getX(), this.a.getY());
                    canvas2.rotate(this.a.getRotation(), this.a.getPivotX(), this.a.getPivotY());
                    canvas2.scale(this.a.getScaleX() * V1, this.a.getScaleY() * V1, this.a.getPivotX(), this.a.getPivotY());
                    this.a.b(canvas2);
                    canvas2.restore();
                }
            } else {
                Bitmap bitmap2 = this.J;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.J = null;
                }
            }
            invalidate();
        } else if (view instanceof wib) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((wib) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (this.K) {
            return;
        }
        this.K = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof wib) {
                wib wibVar = (wib) childAt;
                vib vibVar = wibVar.L;
                if (wibVar.w) {
                    nm.r(vibVar);
                    nm.i3(vibVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0409  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        wib wibVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof wib) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof akb) {
                akb akbVar = (akb) view;
                mdc mdcVar = akbVar.b;
                tg8 tg8Var = ((yf8) this).M;
                boolean z3 = tg8Var.g1;
                sg8 sg8Var = tg8Var.s1;
                if (!z3 && sg8Var.a != null) {
                    af9 e = af9.e(mdcVar.reaction);
                    if (!e.equals(af9.e(sg8Var.a.sent_reaction))) {
                        tg8Var.y0(e);
                    }
                }
                akbVar.performHapticFeedback(3);
                akbVar.O.a.u0(false);
                sz3 sz3Var = tg8Var.O0;
                Random random = sz3Var.h;
                FrameLayout frameLayout = sz3Var.K;
                ArrayList arrayList2 = sz3Var.J;
                if (arrayList2.size() <= 12) {
                    af9 e2 = af9.e(mdcVar.reaction);
                    String str = e2.f;
                    if (str == null) {
                        str = dc7.V(cn.e(sz3Var.b, e2.g));
                    }
                    float measuredHeight = akbVar.getMeasuredHeight();
                    float measuredWidth = akbVar.getMeasuredWidth();
                    View view2 = (View) akbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = sz3.p(str);
                    int hashCode = akbVar.hashCode();
                    boolean z4 = akbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (e2.f != null) {
                        boolean d = sz3Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            rz3 rz3Var = (rz3) h50.g(1, arrayList2);
                            rz3Var.getClass();
                            rz3Var.e = f4;
                            rz3Var.d = f3;
                            rz3Var.a = akbVar.getTranslationX() - (rz3Var.d / 2.0f);
                            float translationY = akbVar.getTranslationY();
                            float f6 = rz3Var.d;
                            rz3Var.b = translationY - (1.5f * f6);
                            boolean z5 = rz3Var.m;
                            float f7 = rz3Var.a;
                            if (z5) {
                                rz3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                rz3Var.a = ((-f6) * 0.2f) + f7;
                                return;
                            }
                        }
                        arrayList = arrayList2;
                    } else {
                        i = hashCode;
                        arrayList = arrayList2;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                    }
                    if (e2.g == 0 || akbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        sz3 sz3Var2 = sz3Var;
                        float f8 = f5;
                        if (((rz3) arrayList.get(i3)).k == e2.g) {
                            i4++;
                        }
                        i3++;
                        sz3Var = sz3Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    sz3 sz3Var3 = sz3Var;
                    if (i4 < 4) {
                        rz3 rz3Var2 = new rz3();
                        rz3Var2.j = en.a(akbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!rz3Var2.i) {
                            rz3Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            rz3Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        rz3Var2.p = i;
                        rz3Var2.q = null;
                        rz3Var2.k = e2.g;
                        rz3Var2.m = z2;
                        rz3Var2.e = f4;
                        rz3Var2.d = f3;
                        rz3Var2.a = akbVar.getTranslationX() - (rz3Var2.d / f9);
                        float translationY2 = akbVar.getTranslationY();
                        float f10 = rz3Var2.d;
                        rz3Var2.b = translationY2 - (1.5f * f10);
                        rz3Var2.a = ((-f10) * 1.8f) + rz3Var2.a;
                        if (sz3Var3.n) {
                            rz3Var2.j.f(frameLayout);
                        }
                        arrayList.add(rz3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                nm.i3(new vib(this, (byte) 0), 200L);
                mdc mdcVar2 = this.b.b;
                if (mdcVar2 instanceof sdc) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((sdc) this.b.b).channel_id);
                    bundle.putInt("message_id", ((sdc) this.b.b).msg_id);
                    ((yf8) this).L.L(new yv1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mdcVar2 instanceof xdc) {
                    f21.u(getContext(), ((xdc) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mdcVar2 instanceof vdc) {
                    String str2 = ((vdc) mdcVar2).slug;
                    f21.u(getContext(), "https://" + mk7.w1(t9f.w0).S2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                d19 d19Var = new d19(i2, (byte) 1);
                d19Var.w = true;
                d19Var.W0 = this.b.b;
                d19Var.setResourceProvider(this.n);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                mdc mdcVar3 = this.b.b;
                if (mdcVar3 instanceof ydc) {
                    ydc ydcVar = (ydc) mdcVar3;
                    TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                    tL_messageMediaVenue.venue_id = ydcVar.venue_id;
                    tL_messageMediaVenue.venue_type = ydcVar.venue_type;
                    tL_messageMediaVenue.title = ydcVar.title;
                    tL_messageMediaVenue.address = ydcVar.address;
                    tL_messageMediaVenue.provider = ydcVar.provider;
                    tL_messageMediaVenue.geo = ydcVar.geo;
                    tL_message.media = tL_messageMediaVenue;
                } else if (!(mdcVar3 instanceof tdc)) {
                    this.b = null;
                    invalidate();
                    return;
                } else {
                    d19Var.X0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((tdc) mdcVar3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                d19Var.Y0 = false;
                d19Var.O0(new dc7(t9f.w0, tL_message, false, false));
                ((yf8) this).L.L(d19Var);
                this.b = null;
                invalidate();
                return;
            }
            wib wibVar2 = (wib) view;
            this.a = wibVar2;
            this.b = wibVar2;
            invalidate();
            an5 an5Var = this.c;
            if (an5Var != null) {
                an5Var.f(true);
                this.c = null;
            }
            an5 an5Var2 = new an5(getContext(), 0);
            Paint paint = new Paint(1);
            an5Var2.f0 = paint;
            paint.setPathEffect(new CornerPathEffect(an5Var2.w));
            qw9 qw9Var = new qw9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new zm5(an5Var2, r7));
            an5Var2.e0 = qw9Var;
            qw9Var.setCallback(an5Var2);
            an5Var2.q(0.0f, this.b.getTranslationX() - nm.M(8.0f));
            an5Var2.d = 5000L;
            this.c = an5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            mdc mdcVar4 = this.b.b;
            if (mdcVar4 instanceof sdc) {
                spannableStringBuilder.append((CharSequence) fj6.M0(2131743863, null));
            } else if (mdcVar4 instanceof vdc) {
                spannableStringBuilder.append((CharSequence) fj6.M0(2131743865, null));
            } else {
                if (mdcVar4 instanceof xdc) {
                    an5Var2.r(true);
                    spannableStringBuilder.append((CharSequence) fj6.M0(2131744009, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    xdc xdcVar = (xdc) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(xdcVar.url, this.c.getTextPaint(), nm.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(yle.q1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new sm8((byte) 1), length, spannableStringBuilder.length(), 33);
                    an5Var2.o(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    to2 to2Var = new to2(R.drawable.photos_arrow, 0);
                    float M = nm.M(!z ? 1.0f : 2.0f);
                    float M2 = nm.M(!z ? 0.0f : 1.0f);
                    to2Var.r = M;
                    to2Var.s = M2;
                    spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    to2 to2Var2 = new to2(R.drawable.attach_arrow_right, 0);
                    float M3 = nm.M(!z ? -1.0f : -2.0f);
                    float M4 = nm.M(z ? 0.0f : 1.0f);
                    to2Var2.r = M3;
                    to2Var2.s = M4;
                    to2Var2.L = -1.0f;
                    to2Var2.M = 1.0f;
                    spannableString2.setSpan(to2Var2, 0, spannableString2.length(), 33);
                    if (nm.N1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    nm.L2(spannableStringBuilder, spannableString, ">");
                    an5Var2.v(spannableStringBuilder);
                    an5Var2.u0 = new ufb(this, an5Var2, (byte) 18);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) nm.M(f11)) < ((float) nm.M(100.0f)) ? (byte) 1 : (byte) 0;
                    an5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    wibVar = this.b;
                    if ((wibVar.b instanceof sdc) || (r7 == 0 ? (wibVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - nm.M(f11) >= nm.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + wibVar.getTranslationY() <= getMeasuredHeight() - nm.M(120.0f))) {
                        wib wibVar3 = this.b;
                        if (r7 == 0) {
                            an5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + wibVar3.getTranslationY());
                        } else {
                            an5Var2.setTranslationY((wibVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - nm.M(f11));
                        }
                    } else {
                        an5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    an5Var2.setOnClickListener(new yka(this, (byte) 21));
                    an5Var2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                    this.d.addView(an5Var2, euh.c(f11, -1));
                    an5Var2.y();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) fj6.M0(2131743864, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            to2 to2Var3 = new to2(R.drawable.photos_arrow, 0);
            float M5 = nm.M(!z ? 1.0f : 2.0f);
            float M22 = nm.M(!z ? 0.0f : 1.0f);
            to2Var3.r = M5;
            to2Var3.s = M22;
            spannableString3.setSpan(to2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            to2 to2Var22 = new to2(R.drawable.attach_arrow_right, 0);
            float M32 = nm.M(!z ? -1.0f : -2.0f);
            float M42 = nm.M(z ? 0.0f : 1.0f);
            to2Var22.r = M32;
            to2Var22.s = M42;
            to2Var22.L = -1.0f;
            to2Var22.M = 1.0f;
            spannableString22.setSpan(to2Var22, 0, spannableString22.length(), 33);
            if (nm.N1(spannableStringBuilder)) {
            }
            nm.L2(spannableStringBuilder, spannableString3, ">");
            an5Var2.v(spannableStringBuilder);
            an5Var2.u0 = new ufb(this, an5Var2, (byte) 18);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) nm.M(f112)) < ((float) nm.M(100.0f))) {
            }
            an5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            wibVar = this.b;
            if (wibVar.b instanceof sdc) {
            }
            wib wibVar32 = this.b;
            if (r7 == 0) {
            }
            an5Var2.setOnClickListener(new yka(this, (byte) 21));
            an5Var2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            this.d.addView(an5Var2, euh.c(f112, -1));
            an5Var2.y();
            b(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.J;
        if (bitmap != null) {
            bitmap.recycle();
            this.J = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            } else if (childAt instanceof wib) {
                wib wibVar = (wib) childAt;
                mdc mdcVar = wibVar.b;
                int measuredWidth = wibVar.getMeasuredWidth();
                int measuredHeight = wibVar.getMeasuredHeight();
                wibVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                wibVar.setTranslationX((float) ((mdcVar.coordinates.x / 100.0d) * getMeasuredWidth()));
                wibVar.setTranslationY((float) ((mdcVar.coordinates.y / 100.0d) * getMeasuredHeight()));
                wibVar.setRotation((float) mdcVar.coordinates.rotation);
            } else if (childAt instanceof xib) {
                xib xibVar = (xib) childAt;
                mdc mdcVar2 = xibVar.a;
                int measuredWidth2 = xibVar.getMeasuredWidth();
                int measuredHeight2 = xibVar.getMeasuredHeight();
                xibVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                xibVar.setTranslationX((float) ((mdcVar2.coordinates.x / 100.0d) * getMeasuredWidth()));
                xibVar.setTranslationY((float) ((mdcVar2.coordinates.y / 100.0d) * getMeasuredHeight()));
                xibVar.setRotation((float) mdcVar2.coordinates.rotation);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            FrameLayout frameLayout = this.d;
            if (childAt == frameLayout) {
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof wib) {
                wib wibVar = (wib) getChildAt(i3);
                wibVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((wibVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((wibVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof xib) {
                xib xibVar = (xib) getChildAt(i3);
                xibVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((xibVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((xibVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        an5 an5Var;
        if (getChildCount() == 0 || (an5Var = this.c) == null || !an5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            an5 an5Var2 = this.c;
            if (an5Var2 != null) {
                an5Var2.f(true);
                this.c = null;
            }
            this.b = null;
            invalidate();
            b(false);
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
