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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public abstract class ykb extends FrameLayout implements View.OnClickListener {
    public final gn E;
    private final Path F;
    public Bitmap G;
    public boolean H;
    public wkb a;
    public wkb b;
    public in5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final cg8 h;
    public final n83 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final gn y;

    public ykb(Context context, cg8 cg8Var, n83 n83Var) {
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
        this.F = new Path();
        this.H = false;
        this.h = cg8Var;
        this.n = n83Var;
        this.y = new gn(cg8Var, 0L, 120L, new LinearInterpolator());
        this.E = new gn(cg8Var, 0L, 360L, a73.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(hkb hkbVar) {
        if (hkbVar == null || hkbVar.T0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < hkbVar.T0.size(); i++) {
            if (((dsc) hkbVar.T0.get(i)).N instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                arrayList.add(((dsc) hkbVar.T0.get(i)).N);
            }
        }
        return arrayList;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, wy3 wy3Var) {
        d(storyItem, storyItem != null ? storyItem.media_areas : null, wy3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, wy3 wy3Var) {
        FrameLayout frameLayout;
        View view;
        ArrayList arrayList2 = this.r;
        if (arrayList == arrayList2 && (arrayList == null || arrayList2 == null || arrayList.size() == this.r.size())) {
            return;
        }
        in5 in5Var = this.c;
        if (in5Var != null) {
            in5Var.f(true);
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
        this.E.f(true, 0.0f);
        invalidate();
        b(false);
        this.r = arrayList;
        if (arrayList == null) {
            return;
        }
        this.H = false;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.MediaArea mediaArea = (TL_stories.MediaArea) arrayList.get(i2);
            if (mediaArea != null && mediaArea.coordinates != null) {
                if (mediaArea instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                    fmb fmbVar = new fmb(getContext(), this, (TL_stories.TL_mediaAreaSuggestedReaction) mediaArea, wy3Var);
                    if (storyItem != null) {
                        fmbVar.c(storyItem.views, false);
                    }
                    bdf.a(fmbVar);
                    view = fmbVar;
                } else if (mediaArea instanceof TL_stories.TL_mediaAreaWeather) {
                    TL_stories.TL_mediaAreaWeather tL_mediaAreaWeather = (TL_stories.TL_mediaAreaWeather) mediaArea;
                    fbd fbdVar = new fbd();
                    fbdVar.c = tL_mediaAreaWeather.emoji;
                    fbdVar.d = (float) tL_mediaAreaWeather.temperature_c;
                    tk6 tk6Var = new tk6(getContext(), bm.p);
                    tk6Var.setMaxWidth(bm.q.x);
                    tk6Var.setIsVideo(true);
                    tk6Var.d(znc.t0, fbdVar.c);
                    tk6Var.setText(fbdVar.a());
                    tk6Var.e(3, tL_mediaAreaWeather.color);
                    view = new xkb(getContext(), tk6Var, mediaArea);
                } else {
                    view = new wkb(getContext(), this.h, mediaArea);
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
            wkb wkbVar = this.b;
            float e = this.y.e((wkbVar == null || !wkbVar.s || wkbVar.x) ? false : true);
            wkb wkbVar2 = this.b;
            boolean z = wkbVar2 != null && wkbVar2.x;
            float e2 = this.E.e(z);
            RectF rectF2 = this.w;
            if (e > 0.0f) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), xw7.d4, 31);
                canvas2.drawColor(p0c.p1(e, 402653184));
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof wkb) {
                        gn gnVar = ((wkb) childAt).a;
                        wkb wkbVar3 = this.b;
                        float e3 = gnVar.e(childAt == wkbVar3 && wkbVar3.s);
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
                Bitmap bitmap = this.G;
                if (bitmap == null) {
                    bitmap = ((ag8) this).J.getPlayingBitmap();
                    this.G = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(p0c.p1(e2, 805306368));
                    canvas2.save();
                    this.F.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    wkb wkbVar4 = this.a;
                    float V1 = bm.V1(1.0f, (wkbVar4.y ? wkbVar4.r.a(0.05f) : 1.0f) * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    TL_stories.MediaAreaCoordinates mediaAreaCoordinates = this.a.b.coordinates;
                    float measuredWidth = (mediaAreaCoordinates.flags & 1) != 0 ? (float) ((mediaAreaCoordinates.radius / 100.0d) * r4.getMeasuredWidth()) : r4.getMeasuredHeight() * f;
                    this.F.addRoundRect(rectF, measuredWidth, measuredWidth, Path.Direction.CW);
                    canvas2.clipPath(this.F);
                    RectF rectF3 = bm.P;
                    rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                    int width = this.G.getWidth();
                    int height = this.G.getHeight();
                    Rect rect = this.s;
                    rect.set(0, 0, width, height);
                    canvas2.rotate(-this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    canvas2.drawBitmap(this.G, rect, rectF3, (Paint) null);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(this.a.getX(), this.a.getY());
                    canvas2.rotate(this.a.getRotation(), this.a.getPivotX(), this.a.getPivotY());
                    canvas2.scale(this.a.getScaleX() * V1, this.a.getScaleY() * V1, this.a.getPivotX(), this.a.getPivotY());
                    this.a.b(canvas2);
                    canvas2.restore();
                }
            } else {
                Bitmap bitmap2 = this.G;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.G = null;
                }
            }
            invalidate();
        } else if (view instanceof wkb) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((wkb) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (this.H) {
            return;
        }
        this.H = true;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof wkb) {
                wkb wkbVar = (wkb) childAt;
                mcb mcbVar = wkbVar.I;
                if (wkbVar.w) {
                    bm.r(mcbVar);
                    bm.h3(mcbVar, 400L);
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0405  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        wkb wkbVar;
        float f;
        float f2;
        ArrayList arrayList;
        float f3;
        float f4;
        boolean z3;
        if (view instanceof wkb) {
            int i = 3;
            float f5 = 2.0f;
            if (view instanceof fmb) {
                fmb fmbVar = (fmb) view;
                TL_stories.MediaArea mediaArea = fmbVar.b;
                vg8 vg8Var = ((ag8) this).J;
                boolean z4 = vg8Var.d1;
                ug8 ug8Var = vg8Var.p1;
                if (!z4 && ug8Var.a != null) {
                    vf9 d = vf9.d(mediaArea.reaction);
                    if (!d.equals(vf9.d(ug8Var.a.sent_reaction))) {
                        vg8Var.y0(d);
                    }
                }
                fmbVar.performHapticFeedback(3);
                fmbVar.L.a.u0(false);
                wy3 wy3Var = vg8Var.L0;
                Random random = wy3Var.h;
                FrameLayout frameLayout = wy3Var.H;
                ArrayList arrayList2 = wy3Var.G;
                if (arrayList2.size() <= 12) {
                    vf9 d2 = vf9.d(mediaArea.reaction);
                    String str = d2.f;
                    if (str == null) {
                        str = fc7.V(qm.e(wy3Var.b, d2.g));
                    }
                    float measuredHeight = fmbVar.getMeasuredHeight();
                    float measuredWidth = fmbVar.getMeasuredWidth();
                    View view2 = (View) fmbVar.getParent();
                    if (measuredWidth > view2.getWidth() * 0.5f) {
                        f2 = 0.4f * view2.getWidth();
                        f = f2;
                    } else {
                        f = measuredHeight;
                        f2 = measuredWidth;
                    }
                    String p = wy3.p(str);
                    int hashCode = fmbVar.hashCode();
                    boolean z5 = fmbVar.getTranslationX() > ((float) frameLayout.getMeasuredWidth()) / 2.0f;
                    if (d2.f != null) {
                        arrayList = arrayList2;
                        f3 = f2;
                        f4 = f;
                        z3 = z5;
                        if (wy3Var.d(p, hashCode, null, null, -1, false, false, f2, f, z5)) {
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            vy3 vy3Var = (vy3) o40.h(1, arrayList);
                            vy3Var.getClass();
                            vy3Var.e = f4;
                            vy3Var.d = f3;
                            vy3Var.a = fmbVar.getTranslationX() - (vy3Var.d / 2.0f);
                            float translationY = fmbVar.getTranslationY();
                            float f6 = vy3Var.d;
                            vy3Var.b = translationY - (1.5f * f6);
                            boolean z6 = vy3Var.m;
                            float f7 = vy3Var.a;
                            if (z6) {
                                vy3Var.a = ((-f6) * 1.8f) + f7;
                                return;
                            } else {
                                vy3Var.a = ((-f6) * 0.2f) + f7;
                                return;
                            }
                        }
                    } else {
                        arrayList = arrayList2;
                        f3 = f2;
                        f4 = f;
                        z3 = z5;
                    }
                    if (d2.g == 0 || fmbVar.getAnimatedEmojiDrawable() == null) {
                        return;
                    }
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < arrayList.size()) {
                        float f8 = f5;
                        ArrayList arrayList3 = arrayList;
                        if (((vy3) arrayList.get(i2)).k == d2.g) {
                            i3++;
                        }
                        i2++;
                        arrayList = arrayList3;
                        f5 = f8;
                    }
                    ArrayList arrayList4 = arrayList;
                    float f9 = f5;
                    if (i3 < 4) {
                        vy3 vy3Var2 = new vy3();
                        vy3Var2.j = sm.a(fmbVar.getAnimatedEmojiDrawable(), true, true);
                        if (!vy3Var2.i) {
                            vy3Var2.f = ((random.nextInt() % 101) / 100.0f) * (f3 / 4.0f);
                            vy3Var2.g = ((random.nextInt() % 101) / 100.0f) * (f4 / 4.0f);
                        }
                        vy3Var2.p = hashCode;
                        vy3Var2.q = null;
                        vy3Var2.k = d2.g;
                        vy3Var2.m = z3;
                        vy3Var2.e = f4;
                        vy3Var2.d = f3;
                        vy3Var2.a = fmbVar.getTranslationX() - (vy3Var2.d / f9);
                        float translationY2 = fmbVar.getTranslationY();
                        float f10 = vy3Var2.d;
                        vy3Var2.b = translationY2 - (1.5f * f10);
                        vy3Var2.a = ((-f10) * 1.8f) + vy3Var2.a;
                        if (wy3Var.n) {
                            vy3Var2.j.f(frameLayout);
                        }
                        arrayList4.add(vy3Var2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.b == view) {
                bm.h3(new mcb((Object) this, (byte) 14), 200L);
                TL_stories.MediaArea mediaArea2 = this.b.b;
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaChannelPost) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).channel_id);
                    bundle.putInt("message_id", ((TL_stories.TL_mediaAreaChannelPost) this.b.b).msg_id);
                    ((ag8) this).I.L(new zv1(bundle));
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaUrl) {
                    s11.u(getContext(), ((TL_stories.TL_mediaAreaUrl) this.b.b).url);
                    this.b = null;
                    invalidate();
                    return;
                }
                if (mediaArea2 instanceof TL_stories.TL_mediaAreaStarGift) {
                    String str2 = ((TL_stories.TL_mediaAreaStarGift) mediaArea2).slug;
                    s11.u(getContext(), "https://" + pk7.u1(znc.t0).P2 + "/nft/" + str2);
                    this.b = null;
                    invalidate();
                    return;
                }
                p19 p19Var = new p19(i, (byte) 1);
                p19Var.w = true;
                p19Var.T0 = this.b.b;
                p19Var.setResourceProvider(this.n);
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
                    p19Var.U0 = true;
                    TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                    tL_messageMediaGeo.geo = ((TL_stories.TL_mediaAreaGeoPoint) mediaArea3).geo;
                    tL_message.media = tL_messageMediaGeo;
                }
                p19Var.V0 = false;
                p19Var.H0(new fc7(znc.t0, tL_message, false, false));
                ((ag8) this).I.L(p19Var);
                this.b = null;
                invalidate();
                return;
            }
            wkb wkbVar2 = (wkb) view;
            this.a = wkbVar2;
            this.b = wkbVar2;
            invalidate();
            in5 in5Var = this.c;
            if (in5Var != null) {
                in5Var.f(true);
                this.c = null;
            }
            in5 in5Var2 = new in5(getContext(), 0);
            Paint paint = new Paint(1);
            in5Var2.c0 = paint;
            paint.setPathEffect(new CornerPathEffect(in5Var2.w));
            tx9 tx9Var = new tx9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{687865855}), null, new hn5(in5Var2, (byte) 0));
            in5Var2.b0 = tx9Var;
            tx9Var.setCallback(in5Var2);
            in5Var2.p(0.0f, this.b.getTranslationX() - bm.M(8.0f));
            in5Var2.d = 5000L;
            this.c = in5Var2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TL_stories.MediaArea mediaArea4 = this.b.b;
            if (mediaArea4 instanceof TL_stories.TL_mediaAreaChannelPost) {
                spannableStringBuilder.append((CharSequence) wi6.M0(2131743925, null));
            } else if (mediaArea4 instanceof TL_stories.TL_mediaAreaStarGift) {
                spannableStringBuilder.append((CharSequence) wi6.M0(2131743927, null));
            } else {
                if (mediaArea4 instanceof TL_stories.TL_mediaAreaUrl) {
                    in5Var2.q(true);
                    spannableStringBuilder.append((CharSequence) wi6.M0(2131744071, null));
                    spannableStringBuilder.append((CharSequence) "\n");
                    TL_stories.TL_mediaAreaUrl tL_mediaAreaUrl = (TL_stories.TL_mediaAreaUrl) this.b.b;
                    int length = spannableStringBuilder.length();
                    spannableStringBuilder.append(TextUtils.ellipsize(tL_mediaAreaUrl.url, this.c.getTextPaint(), bm.q.x * 0.6f, TextUtils.TruncateAt.END));
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(p0c.p1(0.6f, -1)), length, spannableStringBuilder.length(), 33);
                    spannableStringBuilder.setSpan(new cn8((byte) 1), length, spannableStringBuilder.length(), 33);
                    in5Var2.n(11.0f, 7.0f, 11.0f, 7.0f);
                    z = true;
                    SpannableString spannableString = new SpannableString(">");
                    gp2 gp2Var = new gp2(R.drawable.photos_arrow, 0);
                    float M = bm.M(!z ? 1.0f : 2.0f);
                    float M2 = bm.M(!z ? 0.0f : 1.0f);
                    gp2Var.r = M;
                    gp2Var.s = M2;
                    spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
                    SpannableString spannableString2 = new SpannableString("<");
                    gp2 gp2Var2 = new gp2(R.drawable.attach_arrow_right, 0);
                    float M3 = bm.M(!z ? -1.0f : -2.0f);
                    float M4 = bm.M(!z ? 0.0f : 1.0f);
                    gp2Var2.r = M3;
                    gp2Var2.s = M4;
                    gp2Var2.I = -1.0f;
                    gp2Var2.J = 1.0f;
                    spannableString2.setSpan(gp2Var2, 0, spannableString2.length(), 33);
                    if (bm.N1(spannableStringBuilder)) {
                        spannableString = spannableString2;
                    }
                    bm.K2(spannableStringBuilder, spannableString, ">");
                    in5Var2.u(spannableStringBuilder);
                    in5Var2.r0 = new ijb((Object) this, (Object) in5Var2, (byte) 4);
                    float f11 = !z ? 100 : 50;
                    z2 = this.b.getTranslationY() - ((float) bm.M(f11)) < ((float) bm.M(100.0f));
                    in5Var2.a = !z2 ? (byte) 1 : (byte) 3;
                    wkbVar = this.b;
                    if ((wkbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) || (!z2 ? (wkbVar.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - bm.M(f11) < bm.M(120.0f) : (this.b.getMeasuredHeight() / 2.0f) + wkbVar.getTranslationY() > getMeasuredHeight() - bm.M(120.0f))) {
                        wkb wkbVar3 = this.b;
                        if (z2) {
                            in5Var2.setTranslationY((wkbVar3.getTranslationY() - (this.b.getMeasuredHeight() / 2.0f)) - bm.M(f11));
                        } else {
                            in5Var2.setTranslationY((this.b.getMeasuredHeight() / 2.0f) + wkbVar3.getTranslationY());
                        }
                    } else {
                        in5Var2.setTranslationY(this.b.getTranslationY() - (this.b.getMeasuredHeight() / 3.0f));
                    }
                    in5Var2.setOnClickListener(new wsa(this, (byte) 19));
                    in5Var2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                    this.d.addView(in5Var2, n6f.c(f11, -1));
                    in5Var2.x();
                    b(true);
                }
                spannableStringBuilder.append((CharSequence) wi6.M0(2131743926, null));
            }
            z = false;
            SpannableString spannableString3 = new SpannableString(">");
            gp2 gp2Var3 = new gp2(R.drawable.photos_arrow, 0);
            float M5 = bm.M(!z ? 1.0f : 2.0f);
            float M22 = bm.M(!z ? 0.0f : 1.0f);
            gp2Var3.r = M5;
            gp2Var3.s = M22;
            spannableString3.setSpan(gp2Var3, 0, spannableString3.length(), 33);
            SpannableString spannableString22 = new SpannableString("<");
            gp2 gp2Var22 = new gp2(R.drawable.attach_arrow_right, 0);
            float M32 = bm.M(!z ? -1.0f : -2.0f);
            float M42 = bm.M(!z ? 0.0f : 1.0f);
            gp2Var22.r = M32;
            gp2Var22.s = M42;
            gp2Var22.I = -1.0f;
            gp2Var22.J = 1.0f;
            spannableString22.setSpan(gp2Var22, 0, spannableString22.length(), 33);
            if (bm.N1(spannableStringBuilder)) {
            }
            bm.K2(spannableStringBuilder, spannableString3, ">");
            in5Var2.u(spannableStringBuilder);
            in5Var2.r0 = new ijb((Object) this, (Object) in5Var2, (byte) 4);
            float f112 = !z ? 100 : 50;
            if (this.b.getTranslationY() - ((float) bm.M(f112)) < ((float) bm.M(100.0f))) {
            }
            in5Var2.a = !z2 ? (byte) 1 : (byte) 3;
            wkbVar = this.b;
            if (wkbVar.b instanceof TL_stories.TL_mediaAreaChannelPost) {
            }
            wkb wkbVar32 = this.b;
            if (z2) {
            }
            in5Var2.setOnClickListener(new wsa(this, (byte) 19));
            in5Var2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            this.d.addView(in5Var2, n6f.c(f112, -1));
            in5Var2.x();
            b(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            } else if (childAt instanceof wkb) {
                wkb wkbVar = (wkb) childAt;
                TL_stories.MediaArea mediaArea = wkbVar.b;
                int measuredWidth = wkbVar.getMeasuredWidth();
                int measuredHeight = wkbVar.getMeasuredHeight();
                wkbVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                wkbVar.setTranslationX((float) ((mediaArea.coordinates.x / 100.0d) * getMeasuredWidth()));
                wkbVar.setTranslationY((float) ((mediaArea.coordinates.y / 100.0d) * getMeasuredHeight()));
                wkbVar.setRotation((float) mediaArea.coordinates.rotation);
            } else if (childAt instanceof xkb) {
                xkb xkbVar = (xkb) childAt;
                TL_stories.MediaArea mediaArea2 = xkbVar.a;
                int measuredWidth2 = xkbVar.getMeasuredWidth();
                int measuredHeight2 = xkbVar.getMeasuredHeight();
                xkbVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                xkbVar.setTranslationX((float) ((mediaArea2.coordinates.x / 100.0d) * getMeasuredWidth()));
                xkbVar.setTranslationY((float) ((mediaArea2.coordinates.y / 100.0d) * getMeasuredHeight()));
                xkbVar.setRotation((float) mediaArea2.coordinates.rotation);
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
            } else if (childAt instanceof wkb) {
                wkb wkbVar = (wkb) getChildAt(i3);
                wkbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((wkbVar.b.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((wkbVar.b.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            } else if (childAt instanceof xkb) {
                xkb xkbVar = (xkb) getChildAt(i3);
                xkbVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((xkbVar.a.coordinates.w / 100.0d) * size), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((xkbVar.a.coordinates.h / 100.0d) * size2), TLObject.FLAG_30));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        in5 in5Var;
        if (getChildCount() == 0 || (in5Var = this.c) == null || !in5Var.W) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            in5 in5Var2 = this.c;
            if (in5Var2 != null) {
                in5Var2.f(true);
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
