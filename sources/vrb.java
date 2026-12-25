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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class vrb extends FrameLayout implements View.OnClickListener {
    public final io H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public trb a;
    public trb b;
    public ss5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final ql8 h;
    public final ab3 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final io y;

    public vrb(Context context, ql8 ql8Var, ab3 ab3Var) {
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
        this.h = ql8Var;
        this.n = ab3Var;
        this.y = new io(ql8Var, 0L, 120L, new LinearInterpolator());
        this.H = new io(ql8Var, 0L, 360L, k93.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(crb crbVar) {
        if (crbVar == null || crbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < crbVar.T0.size(); i++) {
            if (((zyc) crbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((zyc) crbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, w24 w24Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, w24Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, w24 w24Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        ss5 ss5Var = this.c;
        if (ss5Var != null) {
            ss5Var.f(true);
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
            TL_stories.MediaArea mediaArea = (TL_stories.MediaArea) arrayList.get(i2);
            if (mediaArea != null && mediaArea.coordinates != null) {
                if (mediaArea instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                    ctb ctbVar = new ctb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, w24Var);
                    if (storyItem != null) {
                        ctbVar.c(storyItem.views, false);
                    }
                    slf.a(ctbVar);
                    view = ctbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    kjd kjdVar = new kjd();
                    kjdVar.c = tL_mediaAreaWeather.emoji;
                    kjdVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    sq6 sq6Var = new sq6(getContext(), cn.p);
                    sq6Var.setMaxWidth(cn.q.x);
                    sq6Var.setIsVideo(true);
                    sq6Var.d(yuc.w0, kjdVar.c);
                    sq6Var.setText(kjdVar.a());
                    sq6Var.e(3, tL_mediaAreaWeather.color);
                    view = new urb(getContext(), sq6Var, mediaArea);
                } else {
                    view = new trb(getContext(), this.h, mediaArea);
                }
                view.setOnClickListener(this);
                addView(view);
                double d = mediaArea.coordinates.w;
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
            trb trbVar = this.b;
            float e = this.y.e((trbVar == null || !trbVar.s || trbVar.x) ? false : true);
            trb trbVar2 = this.b;
            boolean z = trbVar2 != null && trbVar2.x;
            float e2 = this.H.e(z);
            RectF rectF2 = this.w;
            if (e > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), v28.d4, 31);
                canvas2.drawColor(d7c.q1(e, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof trb) {
                        io ioVar = ((trb) childAt).a;
                        trb trbVar3 = this.b;
                        float e3 = ioVar.e(childAt == trbVar3 && trbVar3.s);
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
                    bitmap = ((ol8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(d7c.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    trb trbVar4 = this.a;
                    float V1 = cn.V1(1.0f, (trbVar4.y ? trbVar4.r.a(0.05f) : 1.0f) * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.I.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = cn.P;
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
        } else if (view instanceof trb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((trb) view).a(canvas);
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
            if (childAt instanceof trb) {
                trb trbVar = (trb) childAt;
                gab gabVar = trbVar.L;
                if (trbVar.w) {
                    cn.r(gabVar);
                    cn.h3(gabVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x040b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        trb trbVar;
        float f;
        float f2;
        int i;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z2;
        if (view instanceof trb) {
            int i2 = 3;
            float f5 = 2.0f;
            int i3 = 0;
            if (view instanceof ctb) {
                ctb ctbVar = (ctb) view;
                TL_stories.MediaArea mediaArea = ctbVar.b;
                jm8 jm8Var = ((ol8) this).M;
                boolean z3 = jm8Var.g1;
                im8 im8Var = jm8Var.s1;
                if (!z3 && im8Var.a != null) {
                    pl9 d = pl9.d(mediaArea.reaction);
                    if (!d.equals(pl9.d(im8Var.a.sent_reaction))) {
                        jm8Var.y0(d);
                    }
                }
                ctbVar.performHapticFeedback(3);
                ctbVar.O.a.v0(false);
                w24 w24Var = jm8Var.O0;
                Random random = w24Var.h;
                FrameLayout frameLayout = w24Var.K;
                ArrayList arrayList2 = w24Var.J;
                if (arrayList2.size() <= 12) {
                    pl9 d2 = pl9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = qh7.V(rn.e(w24Var.b, d2.g));
                    }
                    float measuredHeight = ctbVar.getMeasuredHeight();
                    float measuredWidth = ctbVar.getMeasuredWidth();
                    View view2 = (View) ctbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = view2.getWidth() * 0.4f;
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = w24.p(str);
                    int hashCode = ctbVar.hashCode();
                    boolean z4 = ctbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        boolean d3 = w24Var.d(p, hashCode, null, null, -1, false, false, f2, f, z4);
                        i = hashCode;
                        f3 = f2;
                        f4 = f;
                        z2 = z4;
                        if (d3) {
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            v24 v24Var = (v24) y50.g(1, arrayList2);
                            v24Var.getClass();
                            v24Var.e = f4;
                            v24Var.d = f3;
                            v24Var.a = ctbVar.getTranslationX() - (v24Var.d / 2.0f);
                            float translationY = ctbVar.getTranslationY();
                            float f6 = v24Var.d;
                            v24Var.b = translationY - (1.5f * f6);
                            boolean z5 = v24Var.m;
                            float f7 = v24Var.a;
                            if (z5) {
                                v24Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                v24Var.a = ((-f6) * 0.2f) + f7;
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
                    if (d2.g == 0 || ctbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i4 = 0;
                    while (i3 < arrayList.size()) {
                        w24 w24Var2 = w24Var;
                        float f8 = f5;
                        if (((v24) arrayList.get(i3)).k == d2.g) {
                            i4++;
                        }
                        i3++;
                        w24Var = w24Var2;
                        f5 = f8;
                    }
                    float f9 = f5;
                    w24 w24Var3 = w24Var;
                    if (i4 < 4) {
                        v24 v24Var2 = new v24();
                        v24Var2.j = tn.a(ctbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!v24Var2.i) {
                            v24Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            v24Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        v24Var2.p = i;
                        v24Var2.q = null;
                        v24Var2.k = d2.g;
                        v24Var2.m = z2;
                        v24Var2.e = f4;
                        v24Var2.d = f3;
                        v24Var2.a = ctbVar.getTranslationX() - (v24Var2.d / f9);
                        float translationY2 = ctbVar.getTranslationY();
                        float f10 = v24Var2.d;
                        v24Var2.b = translationY2 - (1.5f * f10);
                        v24Var2.a = ((-f10) * 1.8f) + v24Var2.a;
                        if (w24Var3.n) {
                            v24Var2.j.f(frameLayout);
                        }
                        arrayList.add(v24Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                cn.h3(new gab((Object) this, (byte) 27), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((ol8) this).L.L(new wx1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    k31.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    k31.u(getContext(), "https://" + cq7.w1(yuc.w0).S2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                j79 j79Var = new j79(i2, (byte) 1);
                j79Var.w = true;
                j79Var.W0 = this.b.b;
                j79Var.setResourceProvider(this.n);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                TL_stories.MediaArea mediaArea3 = this.b.b;
                if (mediaArea3 instanceof TL_stories.TL_mediaAreaVenue) {
                    TL_stories.TL_mediaAreaVenue tL_mediaAreaVenue = (TL_stories.TL_mediaAreaVenue) mediaArea3;
                    TLRPC.TL_messageMediaVenue tL_messageMediaVenue = new TLRPC.TL_messageMediaVenue();
                    tL_messageMediaVenue.venue_id = tL_mediaAreaVenue.venue_id;
                    tL_messageMediaVenue.venue_type = tL_mediaAreaVenue.venue_type;
                    tL_messageMediaVenue.title = tL_mediaAreaVenue.title;
                    tL_messageMediaVenue.address = tL_mediaAreaVenue.address;
                    tL_messageMediaVenue.provider = tL_mediaAreaVenue.provider;
                    tL_messageMediaVenue.geo = tL_mediaAreaVenue.geo;
                    tL_message.media = tL_messageMediaVenue;
                } else if (!(mediaArea3 instanceof TL_stories.TL_mediaAreaGeoPoint)) {
                    this.b = null;
                    invalidate();
                    return;
                } else {
                    j79Var.X0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                j79Var.Y0 = false;
                j79Var.O0(new qh7(yuc.w0, tL_message, false, false));
                ((ol8) this).L.L(j79Var);
                this.b = null;
                invalidate();
                return;
            }
            trb trbVar2 = (trb) view;
            this.a = trbVar2;
            this.b = trbVar2;
            invalidate();
            ss5 ss5Var = this.c;
            if (ss5Var != null) {
                ss5Var.f(true);
                this.c = null;
            }
            ss5 ss5Var2 = new ss5(getContext(), 0);
            Paint paint = new Paint(1);
            ss5Var2.f0 = paint;
            paint.setPathEffect(new CornerPathEffect(ss5Var2.w));
            k3a k3aVar = new k3a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new rs5(ss5Var2, r7));
            ss5Var2.e0 = k3aVar;
            k3aVar.setCallback(ss5Var2);
            ss5Var2.q(0.0f, this.b.getTranslationX() - cn.M(8.0f));
            ss5Var2.d = 5000L;
            this.c = ss5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) uo6.M0(2131743897, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) uo6.M0(2131743899, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    ss5Var2.r(true);
                    spannableStringBuilder.append((CharSequence) uo6.M0(2131744043, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), cn.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(d7c.q1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new os8((byte) 1), length, spannableStringBuilder.length(), 33);
                    ss5Var2.o(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    nr2 nr2Var = new nr2(R.drawable.photos_arrow, 0);
                    float M = cn.M(!z ? 1.0f : 2.0f);
                    float M2 = cn.M(!z ? 0.0f : 1.0f);
                    nr2Var.r = M;
                    nr2Var.s = M2;
                    spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    nr2 nr2Var2 = new nr2(R.drawable.attach_arrow_right, 0);
                    float M3 = cn.M(!z ? -1.0f : -2.0f);
                    float M4 = cn.M(z ? 0.0f : 1.0f);
                    nr2Var2.r = M3;
                    nr2Var2.s = M4;
                    nr2Var2.L = -1.0f;
                    nr2Var2.M = 1.0f;
                    spannableString2.setSpan(nr2Var2, 0, spannableString2.length(), 33);
                    if (cn.N1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    cn.K2(spannableStringBuilder, spannableString, ">");
                    ss5Var2.v(spannableStringBuilder);
                    ss5Var2.u0 = new epb(this, ss5Var2, (byte) 14);
                    float f11 = !z ? 100 : 50;
                    r7 = this.b.getTranslationY() - ((float) cn.M(f11)) < ((float) cn.M(100.0f)) ? (byte) 1 : (byte) 0;
                    ss5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
                    trbVar = this.b;
                    if ((trbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (r7 == 0 ? (trbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - cn.M(f11) >= cn.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + trbVar.getTranslationY() <= getMeasuredHeight() - cn.M(120.0f))) {
                        trb trbVar3 = this.b;
                        if (r7 == 0) {
                            ss5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + trbVar3.getTranslationY());
                        } else {
                            ss5Var2.setTranslationY((trbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - cn.M(f11));
                        }
                    } else {
                        ss5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    ss5Var2.setOnClickListener(new usa(this, (byte) 21));
                    ss5Var2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
                    this.d.addView(ss5Var2, eff.c(f11, -1));
                    ss5Var2.y();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) uo6.M0(2131743898, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            nr2 nr2Var3 = new nr2(R.drawable.photos_arrow, 0);
            float M5 = cn.M(!z ? 1.0f : 2.0f);
            float M22 = cn.M(!z ? 0.0f : 1.0f);
            nr2Var3.r = M5;
            nr2Var3.s = M22;
            spannableString3.setSpan(nr2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            nr2 nr2Var22 = new nr2(R.drawable.attach_arrow_right, 0);
            float M32 = cn.M(!z ? -1.0f : -2.0f);
            float M42 = cn.M(z ? 0.0f : 1.0f);
            nr2Var22.r = M32;
            nr2Var22.s = M42;
            nr2Var22.L = -1.0f;
            nr2Var22.M = 1.0f;
            spannableString22.setSpan(nr2Var22, 0, spannableString22.length(), 33);
            if (cn.N1(spannableStringBuilder)) {
            }
            cn.K2(spannableStringBuilder, spannableString3, ">");
            ss5Var2.v(spannableStringBuilder);
            ss5Var2.u0 = new epb(this, ss5Var2, (byte) 14);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) cn.M(f112)) < ((float) cn.M(100.0f))) {
            }
            ss5Var2.a = r7 == 0 ? (byte) 1 : (byte) 3;
            trbVar = this.b;
            if (trbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            trb trbVar32 = this.b;
            if (r7 == 0) {
            }
            ss5Var2.setOnClickListener(new usa(this, (byte) 21));
            ss5Var2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            this.d.addView(ss5Var2, eff.c(f112, -1));
            ss5Var2.y();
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
            } else if (childAt instanceof trb) {
                trb trbVar = (trb) childAt;
                TL_stories.MediaArea mediaArea = trbVar.b;
                int measuredWidth = trbVar.getMeasuredWidth();
                int measuredHeight = trbVar.getMeasuredHeight();
                trbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                trbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                trbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                trbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof urb) {
                urb urbVar = (urb) childAt;
                TL_stories.MediaArea mediaArea2 = urbVar.a;
                int measuredWidth2 = urbVar.getMeasuredWidth();
                int measuredHeight2 = urbVar.getMeasuredHeight();
                urbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                urbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                urbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                urbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof trb) {
                trb trbVar = (trb) getChildAt(i3);
                trbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((trbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((trbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof urb) {
                urb urbVar = (urb) getChildAt(i3);
                urbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((urbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((urbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ss5 ss5Var;
        if (getChildCount() == 0 || (ss5Var = this.c) == null || !ss5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            ss5 ss5Var2 = this.c;
            if (ss5Var2 != null) {
                ss5Var2.f(true);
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
